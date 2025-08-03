package com.ecom.orderService.dao;

import com.ecom.orderService.repository.*;
import com.ecom.orderService.service.impl.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MasterDao {
    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private OrderItemRepository orderItemRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private CartItemsRepository cartItemsRepo;

    @Autowired
    private AddressRepository addressRepo;

    @Autowired
    private MailService mailService;

    public OrderRepository getOrderRepo() {
        return orderRepo;
    }

    public OrderItemRepository getOrderItemRepo() {
        return orderItemRepo;
    }

    public UserRepository getUserRepo() {
        return userRepo;
    }

    public ProductRepository getProductRepo() {
        return productRepo;
    }

    public CartRepository getCartRepo() {
        return cartRepo;
    }

    public CartItemsRepository getCartItemsRepo() {
        return cartItemsRepo;
    }

    public AddressRepository getAddressRepo() {
        return addressRepo;
    }

    public MailService getMailService() {
        return mailService;
    }
}
