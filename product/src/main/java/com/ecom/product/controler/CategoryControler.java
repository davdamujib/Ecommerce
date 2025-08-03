package com.ecom.product.controler;

import com.ecom.commonEntity.dto.CategoryDto;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.product.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
public class CategoryControler {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/")
    public ResponseModel addCategory(@RequestBody CategoryDto categoryDto){
        return categoryService.addCategory(categoryDto);
    }

    @GetMapping("/")
    public ResponseModel getAllCategory(){
        return categoryService.getAllCategory();
    }

    @GetMapping("/{id}")
    public ResponseModel getCategory(@PathVariable long id){
        return categoryService.getCategory(id);
    }

    @PutMapping("/")
    public ResponseModel updateCategory(@RequestBody CategoryDto categoryDto){
        return categoryService.updateCategory(categoryDto);
    }

    @DeleteMapping("/{id}")
    public ResponseModel deleteCategory(@PathVariable long id){
        return categoryService.deleteCategory(id);
    }

}
