package com.ecom.commonEntity.dto;

import com.ecom.commonEntity.Enum.Status;
import lombok.Data;

@Data
public class ProductFeedDto {
    private Long productId;
    private String productName;
    private String imageUrl;
    private Double price;
    private Long catId;
    private String catName;
    private Status status;

    public ProductFeedDto(Long productId, String productName, String imageUrl, Double price, Long catId, String catName, Status status) {
        this.productId = productId;
        this.productName = productName;
        this.imageUrl = imageUrl;
        this.price = price;
        this.catId = catId;
        this.catName = catName;
        this.status = status;
    }
}
