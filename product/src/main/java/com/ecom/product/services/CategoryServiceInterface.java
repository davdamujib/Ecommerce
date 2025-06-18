package com.ecom.product.services;

import com.ecom.commonEntity.dto.CategoryDto;
import com.ecom.commonEntity.model.ResponseModel;

public interface CategoryServiceInterface {
    public ResponseModel addCategory(CategoryDto categoryDto);
    public ResponseModel getAllCategory();
    public ResponseModel getCategory(long id);
    public ResponseModel updateCategory(CategoryDto categoryDto);
    public ResponseModel deleteCategory(long id);
}
