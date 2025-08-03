package com.ecom.product.services.impl;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.dto.ProductDto;
import com.ecom.commonEntity.dto.ProductFeedDto;
import com.ecom.commonEntity.entity.Category;
import com.ecom.commonEntity.entity.Product;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.commonRepository.dao.CategoryDao;
import com.ecom.commonRepository.dao.ProductDao;
import com.ecom.product.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductDao productDao;

    @Autowired
    private CategoryDao categoryDao;

    @Override
    public ResponseModel addProduct(ProductDto productDto) {
        try {
            Optional<Category> category = categoryDao.CategoryFindByCatIdAndStatus(productDto.getCategory().getCatId(), Status.ACTIVE);

            if (category.isPresent()) {
                Product product = ProductDto.toEntity(productDto);
                product.setCategory(category.get());
                Product save = productDao.saveProduct(product);
                return new ResponseModel(HttpStatus.OK, ProductDto.toDto(save), "Product Add Successfully");
            }

            return new ResponseModel(HttpStatus.NOT_FOUND, null, "Category not found with ID");
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }

    @Override
    public ResponseModel getAllProduct(int page, int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<ProductFeedDto> products = productDao.productFindAllByStatus(Status.ACTIVE, pageable);
//            List<ProductDto> dto = products.stream().map(ProductDto::toDto).toList();

            return new ResponseModel(HttpStatus.OK, products.getContent(), "SUCCESS");
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }

    @Override
    public ResponseModel getProduct(long id) {
        try {
            Optional<Product> isExistProduct = productDao.productFindByIdAndStatus(id, Status.ACTIVE);

            if (isExistProduct.isPresent()) {
                Product product = isExistProduct.get();
                return new ResponseModel(HttpStatus.OK, ProductDto.toDto(product), "SUCCESS");
            }

            return new ResponseModel(HttpStatus.NOT_FOUND, null, "Product Not Found");
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }

    @Override
    public ResponseModel updateProduct(ProductDto productDto) {
        try {
            Optional<Product> existProduct = productDao.productFindByIdAndStatus(productDto.getProductId(), Status.ACTIVE);
            Optional<Category> existCategory = categoryDao.CategoryFindByCatIdAndStatus(productDto.getCategory().getCatId(), Status.ACTIVE);

            if (existProduct.isPresent()) {
                if (existCategory.isPresent()) {
                    Product product = existProduct.get();
                    product.setProductName(productDto.getProductName());
                    product.setDescription(productDto.getDescription());
                    product.setPrice(productDto.getPrice());
                    product.setQty(productDto.getQty());
                    product.setImageUrl(productDto.getImageUrl());
                    product.setTaxRate(productDto.getTaxRate());
                    product.setCategory(existCategory.get());
                    Product update = productDao.saveProduct(product);

                    return new ResponseModel(HttpStatus.OK, ProductDto.toDto(update), "Product Updated Successfully");
                } else {
                    return new ResponseModel(HttpStatus.NOT_FOUND, null, "Category Not Exist");
                }
            }

            return new ResponseModel(HttpStatus.NOT_FOUND, null, "Product Not Exist");
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }

    @Override
    public ResponseModel deleteProduct(long id) {
        try {
            Optional<Product> product = productDao.productFindByIdAndStatus(id, Status.ACTIVE);

            if (product.isEmpty()) {
                return new ResponseModel(HttpStatus.CONFLICT, null, "Conflict: Product not found");
            }

            Product product1 = product.get();
            product1.setStatus(Status.INACTIVE);
            productDao.saveProduct(product1);

            return new ResponseModel(HttpStatus.OK, null, "Success");
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }
}
