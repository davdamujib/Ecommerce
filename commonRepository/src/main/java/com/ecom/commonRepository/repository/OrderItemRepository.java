package com.ecom.commonRepository.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {

    @Query("SELECT o from OrderItem o WHERE o.orders.user.userId = :userId AND o.orders.user.status = :status")
    List<OrderItem> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") Status status);

//    @Query("SELECT o from OrderItem o WHERE o.orders.orderId = :orderId ")
    List<OrderItem> findByOrders_OrderId(Long orderId);

//    List<OrderItem> findByOrders_OrderId(Long orderId);
}
