package com.ecom.UserService.service;


import com.ecom.commonEntity.dto.UserDto;
import com.ecom.commonEntity.model.ResponseModel;

public interface UserService {
    ResponseModel saveUser(UserDto userDto);
    ResponseModel getAllUsers();
    ResponseModel updateUser(UserDto userDto);
    ResponseModel blockUser(long id);
    ResponseModel userFindById(long id);
    ResponseModel deleteUser(long id);
}
