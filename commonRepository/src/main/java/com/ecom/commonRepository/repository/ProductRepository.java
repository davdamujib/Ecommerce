package com.ecom.commonRepository.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.dto.ProductFeedDto;
import com.ecom.commonEntity.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    Optional<Product> findByproductIdAndStatus(long id, Status status);

//    List<Product> findAllByStatus(Status status);

//    @Query("SELECT new com.ecom.commonEntity.dto.ProductFeedDto(" +
//            "p.productId,p.productName,p.imageUrl,p.price," +
//            "p.category.catId,p.category.catName,p.status) " +
//            "FROM Product p WHERE p.status = 'ACTIVE' ")
//    Page<ProductFeedDto> fetchAllProductsByStatus(Pageable pageable);

    @Query("SELECT new com.ecom.commonEntity.dto.ProductFeedDto(" +
            "p.productId, p.productName, p.imageUrl, p.price, " +
            "p.category.catId, p.category.catName, p.status) " +
            "FROM Product p WHERE p.status = :status")
    Page<ProductFeedDto> fetchAllProductsByStatus(@Param("status") Status status, Pageable pageable);

}