package com.ecom.UserService.service;

import com.ecom.commonEntity.dto.AddressDto;
import com.ecom.commonEntity.model.ResponseModel;

public interface AddressService {
    ResponseModel addAddress(AddressDto addressDto);
    ResponseModel getAllAddress();
    ResponseModel getAddress(Long userId);
    ResponseModel updateAddress(AddressDto addressDto);
    ResponseModel deleteAddress(Long addressId);
    ResponseModel getAllCountry();
    ResponseModel getAllState(Long country_id);
    ResponseModel getAllCity(Long state_id);
}
