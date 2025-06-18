package com.ecom.product.dao;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class ProductDao {
    @Autowired
    private MasterDao masterDao;

    public Product saveProduct(Product product) {
        return masterDao.getProductRepo().save(product);
    }

    public List<Product> productFindAllByStatus(Status status){
        return masterDao.getProductRepo().findAllByStatus(Status.ACTIVE);
    }

    public Optional<Product> productFindById(long id){
        return masterDao.getProductRepo().findById(id);
    }

    public Optional<Product> productFindByIdAndStatus(long id,Status status){
        return masterDao.getProductRepo().findByproductIDAndStatus(id,status);
    }
}
