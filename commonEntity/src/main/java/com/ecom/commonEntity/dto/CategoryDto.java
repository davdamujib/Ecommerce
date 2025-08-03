package com.ecom.commonEntity.dto;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {
    private long catId;
    private String catName;
    private Status status;

    public static Category toEntity(CategoryDto categoryDto){
        return Category.builder()
//                .catId(builder().catId)
                .catName(categoryDto.getCatName())
                .status(Status.ACTIVE)
                .build();

    }

    public static CategoryDto toDto(Category category){
        return CategoryDto.builder()
                .catId(category.getCatId())
                .catName(category.getCatName())
                .status(category.getStatus())
                .build();
    }
}
