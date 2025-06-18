package com.ecom.product.dao;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Category;
import jdk.jshell.Snippet;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class CategoryDao {

    @Autowired
    private MasterDao masterDao;

    public Category save(Category category){
        return masterDao.getCategoryRepo().save(category);
    }

    public Category categoryFindByName(String name){
        return masterDao.getCategoryRepo().findByName(name);
    }

    public List<Category> CategoryFindAllByStatus(Status status){
        return masterDao.getCategoryRepo().findAllByStatus(status);
    }

    public Optional<Category> CategoryFindByCatIdAndStatus(long id, Status status){
        return masterDao.getCategoryRepo().findBycatIdAndStatus(id,status);
    }
}
