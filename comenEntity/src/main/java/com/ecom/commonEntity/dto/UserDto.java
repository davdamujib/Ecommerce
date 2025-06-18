package com.ecom.commonEntity.dto;

import com.ecom.commonEntity.entity.User;
import com.ecom.commonEntity.Enum.Status;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private long userId;

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private String mobile;

    private String gender;

    private String address;

    private String city;

    private String state;

    private String country;

    private String zipCode;

    private Status status;

    public static User toEntity(UserDto userDto){
        return User.builder()
                .firstName(userDto.getFirstName())
                .lastName(userDto.getLastName())
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .mobile(userDto.getMobile())
                .gender(userDto.getGender())
                .address(userDto.getAddress())
                .city(userDto.getCity())
                .state(userDto.getState())
                .country(userDto.getCountry())
                .zipCode(userDto.getZipCode())
                .status(Status.ACTIVE)
                .build();
    }

    public static UserDto toDto(User user){
        return UserDto.builder()
                .userId(user.getUserId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .password(user.getPassword())
                .mobile(user.getMobile())
                .gender(user.getGender())
                .address(user.getAddress())
                .city(user.getCity())
                .state(user.getState())
                .country(user.getCountry())
                .zipCode(user.getZipCode())
                .status(user.getStatus())
                .build();
    }

    public static void updateUser(UserDto userDto, User user) {
        if (userDto.getFirstName() != null) {
            user.setFirstName(userDto.getFirstName());
        }
        if (userDto.getLastName() != null) {
            user.setLastName(userDto.getLastName());
        }
        if (userDto.getEmail() != null) {
            user.setEmail(userDto.getEmail());
        }
        if (userDto.getPassword() != null) {
            user.setPassword(userDto.getPassword());
        }
        if (userDto.getMobile() != null) {
            user.setMobile(userDto.getMobile());
        }
        if (userDto.getGender() != null) {
            user.setGender(userDto.getGender());
        }
        if (userDto.getAddress() != null) {
            user.setAddress(userDto.getAddress());
        }
        if (userDto.getCity() != null) {
            user.setCity(userDto.getCity());
        }
        if (userDto.getState() != null) {
            user.setState(userDto.getState());
        }
        if (userDto.getCountry() != null) {
            user.setCountry(userDto.getCountry());
        }
        if (userDto.getZipCode() != null) {
            user.setZipCode(userDto.getZipCode());
        }

        user.setUpdatedAt(LocalDateTime.now());
    }

}
