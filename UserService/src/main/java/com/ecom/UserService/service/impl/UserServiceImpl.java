package com.ecom.UserService.service.impl;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.dto.UserDetailsDto;
import com.ecom.commonEntity.dto.UserDto;
import com.ecom.commonEntity.entity.User;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.UserService.service.UserService;
import com.ecom.commonRepository.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public ResponseModel addUser(UserDto userDto) {

        try {

            User user = UserDto.toEntity(userDto);
            User saveUser = userDao.saveUser(user);

            return new ResponseModel(
                    HttpStatus.OK,
                    UserDto.toDto(saveUser),
                    "User Add Successfully"
            );
        } catch (DataIntegrityViolationException e) {
            return new ResponseModel(
                    HttpStatus.CONFLICT,
                    null,
                    "Email already exists"
            );

        }
    }


    //Get All Users
    @Override
    public ResponseModel getAllUsers() {
        List<Object[]> users = userDao.userFindAllByStatus();

        if (users == null || users.isEmpty()) {
            return new ResponseModel(HttpStatus.NO_CONTENT, null, "No active users found.");
        }

        List<UserDetailsDto> userDtos = users.stream()
                .map(UserDetailsDto::fromRow)
                .toList();

        return new ResponseModel(HttpStatus.OK, userDtos, "Success");
    }


    @Override
    public ResponseModel updateUser(UserDto userDto) {
        try {
            Optional<User> existUser = userDao.userFindByIdAndStatus(userDto.getUserId(), Status.ACTIVE);
            if (existUser.isPresent()) {
                User user = existUser.get();

                UserDto.updateUser(userDto, user);
                User saveUser = userDao.saveUser(user);

                return new ResponseModel(HttpStatus.OK, UserDto.toDto(saveUser), "User Updated Successfully");
            }
            return new ResponseModel(HttpStatus.NOT_FOUND, null, "User Not Exist");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "User Not Updated due to Some Error");
        }
    }

    @Override
    public ResponseModel blockUser(Long id) {
        try {
            Optional<User> existUser = userDao.userFindById(id);

            if (existUser.isPresent()) {
                User user = existUser.get();

                if (user.getStatus() == Status.ACTIVE) {
                    user.setStatus(Status.INACTIVE);
                } else {
                    user.setStatus(Status.ACTIVE);
                }
                userDao.saveUser(user);
                return new ResponseModel(HttpStatus.OK, null, "User Block Successfully");
            }
            return new ResponseModel(HttpStatus.NOT_FOUND, null, "User Not Exist");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "User Not Block Due to Some Error");
        }
    }

    @Override
    public ResponseModel getUser(Long id) {
        try {
            Optional<User> existUser = userDao.userFindByIdAndStatus(id, Status.ACTIVE);
            if (existUser.isPresent()) {
                User user = existUser.get();
                return new ResponseModel(HttpStatus.OK, UserDto.toDto(user), "User Found");
            }
            return new ResponseModel(HttpStatus.NOT_FOUND, null, "User Not Found");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "User Not Founded Due to Some Error");
        }
    }

    @Override
    public ResponseModel deleteUser(Long id) {
       try {
           Optional<User> existUser = userDao.userFindById(id);
           if (existUser.isPresent()) {
               userDao.deleteUser(id);
               return new ResponseModel(HttpStatus.OK, null, "User Deleted Successfully");
           } else {
               return new ResponseModel(HttpStatus.NOT_FOUND, null, "User Not Exist");
           }
       } catch (Exception e) {
           e.printStackTrace();
           return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR,null,"User Not Deleted Due to some Error");
       }
    }

}
