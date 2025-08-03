package com.ecom.commonRepository.dao;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.dto.ProductFeedDto;
import com.ecom.commonEntity.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ProductDao {
    @Autowired
    private MasterDao masterDao;

    public Product saveProduct(Product product) {
        return masterDao.getProductRepo().save(product);
    }

    public Page<ProductFeedDto> productFindAllByStatus(Status status, Pageable pageable){
        return masterDao.getProductRepo().fetchAllProductsByStatus(status, pageable);
    }

    public Optional<Product> productFindById(long id){
        return masterDao.getProductRepo().findById(id);
    }

    public Optional<Product> productFindByIdAndStatus(long id,Status status){
        return masterDao.getProductRepo().findByproductIdAndStatus(id,status);
    }
}
