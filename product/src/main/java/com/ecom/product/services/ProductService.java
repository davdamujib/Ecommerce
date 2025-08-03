package com.ecom.product.services;

import com.ecom.commonEntity.dto.ProductDto;
import com.ecom.commonEntity.model.ResponseModel;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {
    public ResponseModel addProduct(ProductDto productDto);
    public ResponseModel getAllProduct(int page, int size);
    public ResponseModel getProduct(long id);
    public ResponseModel updateProduct(ProductDto productDto);
    public ResponseModel deleteProduct(long id);
}
