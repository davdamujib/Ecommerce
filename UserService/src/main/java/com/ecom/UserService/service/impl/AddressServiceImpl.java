package com.ecom.UserService.service.impl;

import com.ecom.UserService.service.AddressService;
import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.dto.AddressDto;
import com.ecom.commonEntity.dto.AddressResponseDto;
import com.ecom.commonEntity.entity.*;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.commonRepository.dao.AddressDao;
import com.ecom.commonRepository.dao.MasterDao;
import com.ecom.commonRepository.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressDao addressDao;

    @Autowired
    private UserDao userDao;

//    @Autowired
//    private MasterDao masterDao;

    @Override
    public ResponseModel addAddress(AddressDto addressDto) {
        try {
            User user = userDao.userFindByIdAndStatus(addressDto.getUser(), Status.ACTIVE)
                    .orElseThrow(() -> new IllegalArgumentException("User not found or inactive"));

            Country country = addressDao.findCountryById(addressDto.getCountry())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid Country"));

            State state = addressDao.findStateById(addressDto.getState())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid State"));

            City city = addressDao.findCityById(addressDto.getCity())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid City"));

            if (!state.getCountry().getCountry_id().equals(country.getCountry_id())) {
                throw new IllegalArgumentException("State does not belong to the specified Country");
            }

            if (!city.getState().getState_id().equals(state.getState_id())) {
                throw new IllegalArgumentException("City does not belong to the specified State");
            }

//            List<Address> oldAddresses = addressDao.fetchAddressByUser(user.getUserId(), Status.ACTIVE);
//
//            for (Address oldAddress : oldAddresses) {
//                oldAddress.setStatus(Status.INACTIVE);
//                addressDao.saveAddress(oldAddress);
//            }

            Address address = AddressDto.toEntity(addressDto, user, country, state, city);
            address.setStatus(Status.ACTIVE);
            Address savedAddress = addressDao.saveAddress(address);

            return new ResponseModel(
                    HttpStatus.OK,
                    AddressResponseDto.responseDto(savedAddress),
                    "Address added successfully"
            );

        } catch (IllegalArgumentException e) {
            return new ResponseModel(HttpStatus.BAD_REQUEST, null, e.getMessage());
        } catch (Exception e) {
            return new ResponseModel(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null,
                    "Exception occurred while adding address: " + e.getMessage()
            );
        }
    }


    @Override
    public ResponseModel getAllAddress() {
        try {
            List<AddressResponseDto> addressDtos = addressDao.addressFindAll().stream()
                    .map(AddressResponseDto::responseDto)
                    .toList();

            return new ResponseModel(
                    HttpStatus.OK,
                    addressDtos,
                    "Addresses fetched successfully"
            );
        } catch (Exception e) {
            return new ResponseModel(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null,
                    "Exception occurred while fetching addresses: " + e.getMessage()
            );
        }
    }


    @Override
    public ResponseModel getAddress(Long userId) {
        try {
            List<AddressResponseDto> userAddresses = addressDao.fetchAddressByUser(userId,Status.ACTIVE)
                    .stream()
                    .map(AddressResponseDto::responseDto)
                    .toList();

            if (userAddresses.isEmpty()) {
                return new ResponseModel(
                        HttpStatus.NOT_FOUND,
                        null,
                        "User ID not found or no addresses available"
                );
            }

            return new ResponseModel(
                    HttpStatus.OK,
                    userAddresses,
                    "Addresses fetched successfully"
            );
        } catch (Exception e) {
            return new ResponseModel(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null,
                    "Exception occurred while fetching addresses: " + e.getMessage()
            );
        }
    }

    @Override
    public ResponseModel updateAddress(AddressDto addressDto) {
        try {
            Address address = addressDao.addressFindById(addressDto.getAddressId())
                    .orElseThrow(() -> new NoSuchElementException("Address ID not found"));

            Country country = Optional.ofNullable(addressDto.getCountry())
                    .map(countryId -> addressDao.findByIdCountry(countryId)
                            .orElseThrow(() -> new IllegalArgumentException("Country not found")))
                    .orElse(address.getCountry());

            State state = Optional.ofNullable(addressDto.getState())
                    .map(stateId -> addressDao.findByIdState(stateId)
                            .orElseThrow(() -> new IllegalArgumentException("State not found")))
                    .orElse(address.getState());

            City city = Optional.ofNullable(addressDto.getCity())
                    .map(cityId -> addressDao.findByIdCity(cityId)
                            .orElseThrow(() -> new IllegalArgumentException("City not found")))
                    .orElse(address.getCity());

            if (!state.getCountry().getCountry_id().equals(country.getCountry_id())) {
                throw new IllegalArgumentException("State does not belong to the specified Country");
            }

            if (!city.getState().getState_id().equals(state.getState_id())) {
                throw new IllegalArgumentException("City does not belong to the specified State");
            }

            AddressDto.updateAddress(addressDto, address, country, state, city);

            Address savedAddress = addressDao.saveAddress(address);

            return new ResponseModel(
                    HttpStatus.OK,
                    AddressResponseDto.responseDto(savedAddress),
                    "Address updated successfully"
            );

        } catch (NoSuchElementException e) {
            return new ResponseModel(HttpStatus.NOT_FOUND, null, e.getMessage());
        } catch (IllegalArgumentException e) {
            return new ResponseModel(HttpStatus.BAD_REQUEST, null, e.getMessage());
        } catch (Exception e) {
            return new ResponseModel(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null,
                    "Exception occurred while updating address: " + e.getMessage()
            );
        }
    }

    @Override
    public ResponseModel deleteAddress(Long addressId) {

        Address address = addressDao.addressFindById(addressId)
                .orElseThrow(() -> new NoSuchElementException("Address ID not found or already inactive"));

        address.setStatus(Status.INACTIVE);

        addressDao.saveAddress(address);

        return new ResponseModel(
                HttpStatus.OK,
                null,
                "Address has been deleted successfully"
        );
    }

    @Override
    public ResponseModel getAllCountry() {
        try {
            List<Country> countries = addressDao.findAllCountry();

            if (countries.isEmpty()) {
                return new ResponseModel(
                        HttpStatus.NOT_FOUND,
                        null,
                        "No countries found"
                );
            }

            return new ResponseModel(
                    HttpStatus.OK,
                    countries,
                    "Countries fetched successfully"
            );
        } catch (Exception e) {
            return new ResponseModel(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null,
                    "Exception occurred while fetching countries: " + e.getMessage()
            );
        }
    }

    @Override
    public ResponseModel getAllState(Long countryId) {
        try {
            if (countryId == null) {
                return new ResponseModel(
                        HttpStatus.BAD_REQUEST,
                        null,
                        "countryId is required"
                );
            }

            List<State> states = addressDao.fetchAllState(countryId);

            if (states.isEmpty()) {
                return new ResponseModel(
                        HttpStatus.NOT_FOUND,
                        null,
                        "No states found for the given countryId"
                );
            }

            return new ResponseModel(
                    HttpStatus.OK,
                    states,
                    "States fetched successfully"
            );

        } catch (Exception e) {
            return new ResponseModel(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null,
                    "Exception occurred while fetching states: " + e.getMessage()
            );
        }
    }

    @Override
    public ResponseModel getAllCity(Long stateId) {
        try {
            if (stateId == null) {
                return new ResponseModel(
                        HttpStatus.BAD_REQUEST,
                        null,
                        "stateId is required"
                );
            }

            List<City> cities = addressDao.fetchAllCity(stateId);

            if (cities == null || cities.isEmpty()) {
                return new ResponseModel(
                        HttpStatus.NOT_FOUND,
                        null,
                        "No cities found for the given stateId"
                );
            }

            return new ResponseModel(
                    HttpStatus.OK,
                    cities,
                    "Cities fetched successfully"
            );

        } catch (Exception e) {
            return new ResponseModel(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null,
                    "Exception occurred while fetching cities: " + e.getMessage()
            );
        }
    }
}