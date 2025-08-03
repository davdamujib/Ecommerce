package com.ecom.UserService.dao;

import com.ecom.UserService.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MasterDao {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private StateRepository stateRepository;

    @Autowired
    private CityRepository cityRepository;

    public UserRepository getUserRepository() {
        return userRepository;
    }

    public AddressRepository getAddressRepository() {
        return addressRepository;
    }

    public CountryRepository getCountryRepository() {
        return countryRepository;
    }

    public StateRepository getStateRepository() {
        return stateRepository;
    }

    public CityRepository getCityRepository() {
        return cityRepository;
    }
}
