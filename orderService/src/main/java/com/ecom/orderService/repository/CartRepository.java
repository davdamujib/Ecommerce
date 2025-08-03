package com.ecom.orderService.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart,Long> {

    Optional<Cart> findByUser_UserIdAndUser_Status(@Param("userId") Long userId, @Param("status") Status status);

//    Optional<Cart> findByUser_UserIdAndUser_Status(Long userId, Status status);


//    @Query("SELECT c FROM Cart c WHERE c.user.userId = :userId AND c.user.status = :status")
//    List<Cart> findByUserId(@Param("userId") Long userId, @Param("status") Status status);

    @Query("SELECT c FROM Cart c JOIN c.user u WHERE u.status = :status")
    List<Cart> findAllUser(@Param("status") Status status);
}
