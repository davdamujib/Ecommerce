package com.ecom.commonRepository.dao;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserDao {

    @Autowired
    private MasterDao masterDao;

    public User saveUser(User user){
        return masterDao.getUserRepo().save(user);
    }

//    public List<User> getUser(){
//        return masterDao.getUserRepository().findAll();
//    }

    public List<Object[]> userFindAllByStatus(){
        return masterDao.getUserRepo().fetchActiveUsersWithAddressInfo();
    }

    public Optional<User> userFindByIdAndStatus(Long id, Status status){
        return masterDao.getUserRepo().findByUserIdAndStatus(id,status);
    }

    public Optional<User> userFindById(Long id){
        return masterDao.getUserRepo().findById(id);
    }

    public void deleteUser(Long id){
        masterDao.getUserRepo().deleteById(id);
    }
}