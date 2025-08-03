package com.ecom.commonRepository.dao;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderItemDao {

    @Autowired
    private MasterDao masterDao;

    public OrderItem saveOrderItem(OrderItem orders){
        return masterDao.getOrderItemRepo().save(orders);
    }

    public List<OrderItem> saveAllOrderItem(List<OrderItem> orderItem){
        return masterDao.getOrderItemRepo().saveAll(orderItem);
    }

    public List<OrderItem> findByUserIdAndStatusOrderItem(Long userId, Status status) {
        return masterDao.getOrderItemRepo().findByUserIdAndStatus(userId, status);
    }

    public Optional<OrderItem> findById(Long orderItemId){
        return masterDao.getOrderItemRepo().findById(orderItemId);
    }

    public List<OrderItem> findByOrderId(Long orderId) {
        return masterDao.getOrderItemRepo().findByOrders_OrderId(orderId);
    }

    public List<OrderItem> findAllOrder(){
        return masterDao.getOrderItemRepo().findAll();
    }
}
