package com.ecom.UserService.service;


import com.ecom.commonEntity.dto.UserDto;
import com.ecom.commonEntity.model.ResponseModel;

public interface UserService {
    ResponseModel addUser(UserDto userDto);
    ResponseModel getAllUsers();
    ResponseModel updateUser(UserDto userDto);
    ResponseModel blockUser(Long id);
    ResponseModel getUser(Long id);
    ResponseModel deleteUser(Long id);
}
