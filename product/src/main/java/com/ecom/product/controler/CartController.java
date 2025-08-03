package com.ecom.product.controler;


import com.ecom.commonEntity.dto.CartDto;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.product.services.CartItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    @Autowired
    private CartItemService cartItemService;

    @PostMapping("/")
    public ResponseModel addToCart(@RequestBody CartDto cartDto) {
        return cartItemService.addToCart(cartDto);
    }

    @GetMapping("/{userId}")
    public ResponseModel getCartByUserId(@PathVariable Long userId) {
        return cartItemService.getCartByUserId(userId);
    }

    @DeleteMapping("/remove/{cartId}")
    public ResponseModel removeCartItem(@PathVariable Long cartId) {
        return cartItemService.removeCartItem(cartId);
    }

    @DeleteMapping("/{userId}")
    public ResponseModel clearCart(@PathVariable Long userId) {
        return cartItemService.clearCartByUserId(userId);
    }

    @PutMapping("/")
    public ResponseModel updateQuantity(@RequestParam Long cartItemId, @RequestParam int quantity) {
        return cartItemService.updateQuantity(cartItemId, quantity);
    }

}
