package com.ecom.product.Repo;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long> {
    Optional<Product> findByproductIDAndStatus(long id, Status status);

    List<Product> findAllByStatus(Status status);
}
