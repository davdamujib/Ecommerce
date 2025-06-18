package com.ecom.product.controler;

import com.ecom.commonEntity.dto.CategoryDto;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.product.services.CategoryServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product/service/category")
public class Controler {

    @Autowired
    private CategoryServiceInterface categoryServiceInterface;

    @PostMapping("/")
    public ResponseModel addCategory(@RequestBody CategoryDto categoryDto){
        return categoryServiceInterface.addCategory(categoryDto);
    }

    @GetMapping("/")
    public ResponseModel getAllCategory(){
        return categoryServiceInterface.getAllCategory();
    }

    @GetMapping("/{id}")
    public ResponseModel getCategory(@PathVariable long id){
        return categoryServiceInterface.getCategory(id);
    }

    @PutMapping("/")
    public ResponseModel updateCategory(@RequestBody CategoryDto categoryDto){
        return categoryServiceInterface.updateCategory(categoryDto);
    }

    @DeleteMapping("/{id}")
    public ResponseModel deleteCategory(@PathVariable long id){
        return categoryServiceInterface.deleteCategory(id);
    }

}
