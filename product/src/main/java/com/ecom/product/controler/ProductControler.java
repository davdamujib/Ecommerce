package com.ecom.product.controler;

import com.ecom.commonEntity.dto.ProductDto;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.product.services.impl.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product/service")
public class ProductControler {

    @Autowired
    private ProductService productService;

    @PostMapping("/")
    public ResponseModel addProduct(@RequestBody ProductDto productDto){
        return productService.addProduct(productDto);
    }

    @GetMapping("/")
    public ResponseModel getAllProduct(){
        return productService.getAllProduct();
    }

    @PutMapping("/")
    public ResponseModel updateProduct(@RequestBody ProductDto productDto){
        return productService.updateProduct(productDto);
    }

    @DeleteMapping("/{id}")
    public ResponseModel deleteProduct(@PathVariable long id){
        return productService.deleteProduct(id);
    }
}
