package com.ecom.commonEntity.dto;

import com.ecom.commonEntity.Enum.OrderStatus;
import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.OrderItem;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderResponseDto {
    private Long orderId;

    private Long userId;

    private String fullName;

    private String mobile;

    private String email;

    private Status status;

    private Long addressId;

    private String zipCode;

    private String countryName;

    private String stateName;

    private String cityName;

    private Long orderItemId;

    private Long productId;

    private String productName;

    private String imageUrl;

    private Double productPrice;

    private Double totalAmount;

    private int quantity;

    private OrderStatus orderStatus;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

//    private List<OrderItem> orderItems;

    public static OrderResponseDto responseDto(OrderItem orderItem){
        return OrderResponseDto.builder()
                .orderId(orderItem.getOrders().getOrderId())
                .userId(orderItem.getOrders().getUser().getUserId())
                .fullName(orderItem.getOrders().getUser().getFirstName() + " " + orderItem.getOrders().getUser().getLastName())
                .mobile(orderItem.getOrders().getUser().getMobile())
                .email(orderItem.getOrders().getUser().getEmail())
                .addressId(orderItem.getOrders().getAddress().getAddressId())
                .zipCode(orderItem.getOrders().getAddress().getZipCode())
                .countryName(orderItem.getOrders().getAddress().getCountry().getCountry_name())
                .stateName(orderItem.getOrders().getAddress().getState().getState_name())
                .cityName(orderItem.getOrders().getAddress().getCity().getCity_name())
                .totalAmount(orderItem.getOrders().getTotalAmount())
//                .orderItems(orderItem.stream()
//                        .map(item -> OrderItem.builder()
//                                .orderItemId(item.getOrderItemId())
//                                .product(item.getProduct())
//                                .quantity(item.getQuantity())
//                                .price(item.getPrice())
//                                .build())
//                        .toList())
                .orderItemId(orderItem.getOrderItemId())
                .productId(orderItem.getProduct().getProductId())
                .productName(orderItem.getProduct().getProductName())
                .imageUrl(orderItem.getProduct().getImageUrl())
                .quantity(orderItem.getQuantity())
                .productPrice(orderItem.getPrice())
                .orderStatus(orderItem.getOrderStatus())
                .createdAt(orderItem.getOrders().getCreatedAt())
                .updatedAt(orderItem.getUpdatedAt())
                .status(orderItem.getOrders().getUser().getStatus())
                .build();
    }
}
