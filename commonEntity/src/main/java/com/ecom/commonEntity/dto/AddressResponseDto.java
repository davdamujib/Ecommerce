package com.ecom.commonEntity.dto;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Address;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressResponseDto {
    private Long addressId;

    private String zipCode;

    private Long countryId;

    private String countryName;

    private Long stateId;

    private String stateName;

    private Long cityId;

    private String cityName;

    private Status status;

    public static AddressResponseDto responseDto(Address address) {
        return AddressResponseDto.builder()
                .addressId(address.getAddressId())
                .zipCode(address.getZipCode())
                .countryId(address.getCountry().getCountry_id())
                .countryName(address.getCountry().getCountry_name())
                .stateId(address.getState().getState_id())
                .stateName(address.getState().getState_name())
                .cityId(address.getCity().getCity_id())
                .cityName(address.getCity().getCity_name())
                .status(address.getStatus())
                .build();
    }
}
