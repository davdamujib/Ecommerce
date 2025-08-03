package com.ecom.commonEntity.dto;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.User;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserDetailsDto {
    private long userId;

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private String mobile;

    private String gender;

    private long addressId;

    private String zipCode;

    private String countryName;

    private String stateName;

    private String cityName;

    private Status status;

    public static UserDetailsDto fromRow(Object[] row) {
        return UserDetailsDto.builder()
                .userId((Long) row[0])
                .firstName((String) row[1])
                .lastName((String) row[2])
                .mobile((String) row[3])
                .email((String) row[4])
                .password((String) row[5])
                .gender((String) row[6])
                .addressId((Long) row[8])
                .zipCode((String) row[9])
//                .status(Status.valueOf((String) row[6]))
                .countryName((String) row[10])
                .stateName((String) row[11])
                .cityName((String) row[12])
                .status(Status.valueOf((String) row[7]))
                .build();
    }

//    public static UserDetailsDto responseDto(User user){
//        return UserDetailsDto.builder()
//                .userId(user.getUserId())
//                .firstName(user.getFirstName())
//                .lastName(user.getLastName())
//                .mobile(user.getMobile())
//                .email(user.getEmail())
//                .password(user.getPassword())
//                .gender(user.getGender())
//                .addressId(user.)
//                .zipCode((String) row[9])
////                .status(Status.valueOf((String) row[6]))
//                .countryName((String) row[10])
//                .stateName((String) row[11])
//                .cityName((String) row[12])
//                .status(Status.valueOf((String) row[7]))
//                .build();
//    }
}
