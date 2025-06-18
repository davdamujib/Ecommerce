package com.ecom.commonEntity.dto;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Product;
import com.ecom.commonEntity.entity.Category;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductDto {

    private long productID;
    private String name;
    private String description;
    private CategoryDto category;
    private Double price;
    private int qty;
    private String imageURL;
    private int taxRate;
    private Status status;

    public static Product toEntity(ProductDto productDto){
        return Product.builder()
                .name(productDto.getName())
                .description(productDto.getDescription())
                .category(CategoryDto.toEntity(productDto.getCategory()))
                .price(productDto.getPrice())
                .qty(productDto.getQty())
                .imageURL(productDto.getImageURL())
                .taxRate(productDto.getTaxRate())
                .status(Status.ACTIVE)
                .build();
    }

    public static ProductDto toDto(Product product){
        return ProductDto.builder()
                .productID(product.getProductID())
                .name(product.getName())
                .description(product.getDescription())
                .category(CategoryDto.toDto(product.getCategory()))
                .price(product.getPrice())
                .qty(product.getQty())
                .imageURL(product.getImageURL())
                .taxRate(product.getTaxRate())
                .status(product.getStatus())
                .build();
    }
}
