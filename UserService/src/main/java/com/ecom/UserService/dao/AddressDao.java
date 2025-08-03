package com.ecom.UserService.dao;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AddressDao {
    @Autowired
    private MasterDao masterDao;

    public Address saveAddress(Address address){
        return masterDao.getAddressRepository().save(address);
    }

    public List<Address> addressFindAll(){
        return masterDao.getAddressRepository().findAll();
    }

    public Optional<Address> addressFindById(long id){
        return masterDao.getAddressRepository().findById(id);
    }

    public List<Address> fetchAddressByUser(Long userId, Status status){
        return masterDao.getAddressRepository().findAddressByUserAndStatus(userId,status);
    }

    public void deleteAddress(Long addressId){
        masterDao.getAddressRepository().deleteById(addressId);
    }

    public List<Country> findAllCountry(){
        return masterDao.getCountryRepository().findAll();
    }

    public Optional<Country> findByIdCountry(long country_id){
        return masterDao.getCountryRepository().findById(country_id);
    }

    public List<State> fetchAllState(Long country_id){
        return masterDao.getStateRepository().fetchState(country_id);
    }

    public Optional<State> findByIdState(long state_id){
        return masterDao.getStateRepository().findById(state_id);
    }

    public List<City> fetchAllCity(Long state_id){
        return masterDao.getCityRepository().fetchCity(state_id);
    }

    public Optional<City> findByIdCity(long city_id){
        return masterDao.getCityRepository().findById(city_id);
    }
}