package com.ecom.orderService.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    Optional<Product> findByproductIdAndStatus(long id, Status status);

}