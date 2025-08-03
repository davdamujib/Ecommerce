package com.ecom.commonRepository.repository;

import com.ecom.commonEntity.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem,Long> {


//    @Query("SELECT c FROM CartItem c WHERE c.user.userId = :userId AND c.user.status = :status")
//    List<CartItem> findByUserId(@Param("userId") Long userId, @Param("status")Status status);

    List<CartItem> findByCart_CartId(Long cartId);

//    @Query("SELECT ci FROM CartItem ci " +
//            "JOIN ci.cart c " +
//            "JOIN c.user u " +
//            "WHERE c.user.userId = :userId")
    List<CartItem> findByCart_User_UserId(Long userId);

//    @Query("SELECT ci FROM CartItem ci " +
//            "JOIN ci.cart c " +
//            "JOIN c.user u " +
//            "WHERE c.user.userId = :userId AND ci.product.productId = :productId")
    Optional<CartItem> findByCart_User_UserIdAndProduct_ProductId(Long userId, Long productId);

//    @Query("SELECT c FROM CartItem c WHERE c.cart.cartId = :cartId")
//    List<CartItem> findByCartId(@Param("cartId") Long cartId);
}