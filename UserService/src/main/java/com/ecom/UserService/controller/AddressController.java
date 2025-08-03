package com.ecom.UserService.controller;

import com.ecom.UserService.service.AddressService;
import com.ecom.commonEntity.dto.AddressDto;
import com.ecom.commonEntity.model.ResponseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping("/")
    public ResponseModel addAddress(@RequestBody AddressDto addressDto){
        return addressService.addAddress(addressDto);
    }

    @GetMapping("/")
    public ResponseModel getAllAddress(){
        return addressService.getAllAddress();
    }

    @GetMapping("/{userId}")
    public ResponseModel getAddress(@PathVariable Long userId){
        return addressService.getAddress(userId);
    }

    @PutMapping("/")
    public ResponseModel updateAddress(@RequestBody AddressDto addressDto){
        return addressService.updateAddress(addressDto);
    }

    @DeleteMapping("/{addressId}")
    public ResponseModel deleteAddress(@PathVariable Long addressId){
        return addressService.deleteAddress(addressId);
    }

    @GetMapping("/country/")
    public ResponseModel getAllCountry(){
        return addressService.getAllCountry();
    }

    @GetMapping("/state/{country_id}")
    public ResponseModel getAllState(@PathVariable Long country_id){
        return addressService.getAllState(country_id);
    }

    @GetMapping("/city/{state_id}")
    public ResponseModel getAllCity(@PathVariable Long state_id){
        return addressService.getAllCity(state_id);
    }
}
