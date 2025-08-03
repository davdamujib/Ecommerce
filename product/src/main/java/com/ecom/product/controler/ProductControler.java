package com.ecom.product.controler;

import com.ecom.commonEntity.dto.ProductDto;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.product.services.impl.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/product")
public class ProductControler {

    @Autowired
    private ProductServiceImpl productServiceImpl;

    @PostMapping("/")
    public ResponseModel addProduct(@RequestBody ProductDto productDto){
        return productServiceImpl.addProduct(productDto);
    }

    @GetMapping("/")
    public ResponseModel getAllProduct(@RequestParam int page, @RequestParam int size){
        return productServiceImpl.getAllProduct(page,size);
    }

    @PutMapping("/")
    public ResponseModel updateProduct(@RequestBody ProductDto productDto){
        return productServiceImpl.updateProduct(productDto);
    }

    @DeleteMapping("/{id}")
    public ResponseModel deleteProduct(@PathVariable long id){
        return productServiceImpl.deleteProduct(id);
    }
}
