package com.ecom.commonEntity.dto;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AddressDto {
    private long addressId;
    private String zipCode;
    private Long country;
    private Long state;
    private Long city;
    private Long user;
    private Status status;

    public static Address toEntity(AddressDto addressDto, User user, Country country, State state, City city) {
        return Address.builder()
                .user(user)
                .zipCode(addressDto.getZipCode())
                .country(country)
                .state(state)
                .city(city)
                .status(Status.ACTIVE)
                .build();
    }

    public static AddressDto toDto(Address address) {
        return AddressDto.builder()
                .addressId(address.getAddressId())
                .zipCode(address.getZipCode())
                .user(address.getUser().getUserId())
                .country(address.getCountry().getCountry_id())
                .state(address.getState().getState_id())
                .city(address.getCity().getCity_id())
                .status(address.getStatus())
                .build();
    }

public static void updateAddress(AddressDto addressDto, Address address, Country country, State state, City city) {

//        address.setCountry(country);
//        address.setState(state);
//        address.setCity(city);

        if (addressDto.getCountry() != null) {
            address.setCountry(country);
        }

        if (addressDto.getState() != null) {
            address.setState(state);
        }

        if (addressDto.getCity() != null) {
            address.setCity(city);
        }

        if (addressDto.getZipCode() != null) {
            address.setZipCode(addressDto.getZipCode());
        }

    }
}
