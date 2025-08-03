package com.ecom.UserService.controller;

import com.ecom.commonEntity.dto.UserDto;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.UserService.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/")
    public ResponseModel saveUser(@RequestBody UserDto userDto){
    return userService.addUser(userDto);
    }

    @GetMapping("/")
    public ResponseModel getAllUsers(){
        return userService.getAllUsers();
    }

    @PutMapping("/")
    public ResponseModel updateUser(@RequestBody UserDto userDto){
        return userService.updateUser(userDto);
    }

    @PatchMapping("/{id}")
    public ResponseModel blockUser(@PathVariable Long id){
        return userService.blockUser(id);
    }

    @GetMapping("/{id}")
    public ResponseModel getUser(@PathVariable Long id){
        return userService.getUser(id);
    }

    @DeleteMapping("/{id}")
    public ResponseModel deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }

}
