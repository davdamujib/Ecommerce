package com.ecom.product.dao;

import com.ecom.product.Repo.CategoryRepo;
import com.ecom.product.Repo.ProductRepo;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Data
public class MasterDao {
    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private ProductRepo productRepo;
}
