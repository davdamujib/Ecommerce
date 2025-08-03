package com.ecom.product.services;

import com.ecom.commonEntity.dto.CartDto;
import com.ecom.commonEntity.dto.CartItemsDTO;
import com.ecom.commonEntity.model.ResponseModel;


public interface CartItemService {

    ResponseModel addToCart(CartDto cartDto);

    ResponseModel getCartByUserId(Long userId);

    ResponseModel removeCartItem(Long cartId);

    ResponseModel clearCartByUserId(Long userId);

    ResponseModel updateQuantity(Long cartId, int quantity);

}