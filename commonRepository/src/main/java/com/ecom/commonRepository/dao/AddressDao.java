package com.ecom.commonRepository.dao;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Address;
import com.ecom.commonEntity.entity.City;
import com.ecom.commonEntity.entity.Country;
import com.ecom.commonEntity.entity.State;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AddressDao {

    @Autowired
    private MasterDao masterDao;

    public Address saveAddress(Address address){
        return masterDao.getAddressRepo().save(address);
    }

    public List<Address> addressFindAll(){
        return masterDao.getAddressRepo().findAll();
    }

    public Optional<Address> addressFindById(long id){
        return masterDao.getAddressRepo().findById(id);
    }

    public List<Address> fetchAddressByUser(Long userId, Status status){
        return masterDao.getAddressRepo().findByUser_UserIdAndUser_Status(userId,status);
    }

    public Optional<Address> findByUserIdAndAddressId(Long userId, Long addressId){
        return masterDao.getAddressRepo().findByUser_UserIdAndAddressId(userId,addressId);
    }

//    public void deleteAddress(Long addressId){
//        masterDao.getAddressRepo().deleteById(addressId);
//    }

    public Optional<Country> findCountryById(Long countryId){
        return masterDao.getCountryRepo().findById(countryId);
    }

    public List<Country> findAllCountry(){
        return masterDao.getCountryRepo().findAll();
    }

    public Optional<Country> findByIdCountry(long country_id){
        return masterDao.getCountryRepo().findById(country_id);
    }

    public Optional<State> findStateById(Long stateId){
        return masterDao.getStateRepo().findById(stateId);
    }

    public List<State> fetchAllState(Long country_id){
        return masterDao.getStateRepo().findByCountry_CountryId(country_id);
    }

    public Optional<State> findByIdState(long state_id){
        return masterDao.getStateRepo().findById(state_id);
    }

    public Optional<City> findCityById(Long cityId){
        return masterDao.getCityRepo().findById(cityId);
    }

    public List<City> fetchAllCity(Long state_id){
        return masterDao.getCityRepo().findByState_StateId(state_id);
    }

    public Optional<City> findByIdCity(long city_id){
        return masterDao.getCityRepo().findById(city_id);
    }
}