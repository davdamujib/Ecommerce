package com.ecom.commonEntity.dto;

import com.ecom.commonEntity.entity.Cart;
import com.ecom.commonEntity.entity.CartItem;
import com.ecom.commonEntity.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CartItemsDTO {

    private Long cartItemId;
    private Long cartId;
    private Long productId;
    private String productName;
    private String imageUrl;
    private Double price;
    private int quantity;

    public static CartItem toEntity(CartItemsDTO dto, Cart cart, Product product) {
        return CartItem.builder()
                .cart(cart)
                .product(product)
                .quantity(dto.getQuantity())
                .price(product.getPrice()) // Optionally override this with dto.getPrice()
                .build();
    }

    public static CartItemsDTO toDto(CartItem cartItem) {
        return CartItemsDTO.builder()
                .cartItemId(cartItem.getCartItemsId())
                .cartId(cartItem.getCart().getCartId())
                .productId(cartItem.getProduct().getProductId())
                .productName(cartItem.getProduct().getProductName())
                .imageUrl(cartItem.getProduct().getImageUrl())
                .price(cartItem.getPrice())
                .quantity(cartItem.getQuantity())
                .build();
    }
}
