package com.ecom.product.services.impl;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.dto.CategoryDto;
import com.ecom.commonEntity.entity.Category;
import com.ecom.commonEntity.model.ResponseModel;
import com.ecom.commonRepository.dao.CategoryDao;
import com.ecom.product.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryDao categoryDao;

    // ADD CATEGORY
    @Override
    public ResponseModel addCategory(CategoryDto categoryDto) {
        try {
            Category existCategory = categoryDao.categoryFindByName(categoryDto.getCatName());

            if (existCategory == null) {
                Category category = CategoryDto.toEntity(categoryDto);
                Category saveCategory = categoryDao.save(category);
                return new ResponseModel(HttpStatus.OK, CategoryDto.toDto(saveCategory), "Category Added Successfully");
            } else {
                return new ResponseModel(HttpStatus.BAD_REQUEST, null, "Category Already Exists");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }

    // GET ALL CATEGORY
    @Override
    public ResponseModel getAllCategory() {
        try {
            List<Category> categories = categoryDao.CategoryFindAllByStatus(Status.ACTIVE);
            List<CategoryDto> categoryDto = categories.stream().map(CategoryDto::toDto).toList();

            return new ResponseModel(HttpStatus.OK, categoryDto, "Success");
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }

    // GET CATEGORY
    @Override
    public ResponseModel getCategory(long id) {
        try {
            Optional<Category> existCategory = categoryDao.CategoryFindByCatIdAndStatus(id, Status.ACTIVE);

            if (existCategory.isPresent()) {
                Category category = existCategory.get();
                return new ResponseModel(HttpStatus.OK, CategoryDto.toDto(category), "Category Fetched Successfully");
            } else {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Category Not Found");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }

    // UPDATE CATEGORY
    @Override
    public ResponseModel updateCategory(CategoryDto categoryDto) {
        try {
            Optional<Category> existCategory = categoryDao.CategoryFindByCatIdAndStatus(categoryDto.getCatId(), Status.ACTIVE);

            if (existCategory.isPresent()) {
                Category categoryWithSameName = categoryDao.categoryFindByName(categoryDto.getCatName());
                if (categoryWithSameName == null) {
                    Category categoryToUpdate = existCategory.get();
                    categoryToUpdate.setCatName(categoryDto.getCatName());
                    Category updatedCategory = categoryDao.save(categoryToUpdate);

                    return new ResponseModel(HttpStatus.OK, CategoryDto.toDto(updatedCategory), "Category Updated Successfully");
                } else {
                    return new ResponseModel(HttpStatus.NOT_MODIFIED, null, "Category Name Already Exists");
                }
            } else {
                return new ResponseModel(HttpStatus.NOT_MODIFIED, null, "Category Does Not Exist");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }

    // DELETE CATEGORY
    @Override
    public ResponseModel deleteCategory(long id) {
        try {
            Optional<Category> existCategory = categoryDao.CategoryFindByCatIdAndStatus(id, Status.ACTIVE);

            if (existCategory.isPresent()) {
                Category category = existCategory.get();
                category.setStatus(Status.INACTIVE);
                categoryDao.save(category);

                return new ResponseModel(HttpStatus.OK, null, "Category Deleted Successfully");
            } else {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Category Not Found");
            }
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "An error occurred: " + e.getMessage());
        }
    }
}