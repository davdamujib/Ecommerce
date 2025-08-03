package com.ecom.commonRepository.dao;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CartDao {

    @Autowired
    private MasterDao masterDao;

    public Cart saveCart(Cart cart){
        return masterDao.getCartRepo().save(cart);
    }

    public Optional<Cart> findById(Long cartId){
        return masterDao.getCartRepo().findById(cartId);
    }

    public Optional<Cart> findByUserIdAndStatus(Long userId, Status status){
        return masterDao.getCartRepo().findByUser_UserIdAndUser_Status(userId,status);
    }

    public List<Cart> findAllByUserStatus(Status status){
        return masterDao.getCartRepo().findByUser_Status(status);
    }

//    public List<Cart> findByUserId(Long userId, Status status){
//        return masterDao.getCartRepo().findByUserId(userId,status);
//    }

    public void deleteByIdCart(Long cartId){
        masterDao.getCartRepo().deleteById(cartId);
    }
}