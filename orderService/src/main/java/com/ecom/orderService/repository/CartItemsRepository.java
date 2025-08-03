package com.ecom.orderService.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemsRepository extends JpaRepository<CartItem,Long> {

    @Query("SELECT c FROM CartItem c WHERE c.cart.user.userId = :userId AND c.cart.user.status = :status")
    List<CartItem> findByUserId(@Param("userId") Long userId, @Param("status") Status status);

    @Query("SELECT c FROM CartItem c WHERE c.cart.cartId = :cartId")
    List<CartItem> findByCartId(@Param("cartId") Long cartId);

}