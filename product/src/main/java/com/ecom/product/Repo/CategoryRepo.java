package com.ecom.product.Repo;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface CategoryRepo extends JpaRepository<Category,Long> {

    Category findByName(String name);

    List<Category> findAllByStatus(Status status);

    Optional<Category> findBycatIdAndStatus(long id, Status status);

}
