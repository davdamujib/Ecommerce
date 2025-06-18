package com.ecom.product.services;

import com.ecom.commonEntity.dto.ProductDto;
import com.ecom.commonEntity.model.ResponseModel;
import org.springframework.stereotype.Service;

@Service
public interface ProductServiceInterface {
    public ResponseModel addProduct(ProductDto productDto);
    public ResponseModel getAllProduct();
    public ResponseModel getProduct(long id);
    public ResponseModel updateProduct(ProductDto productDto);
    public ResponseModel deleteProduct(long id);
}
