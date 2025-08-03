package com.ecom.commonRepository.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

    Category findByCatName(String name);

    List<Category> findAllByStatus(Status status);

    Optional<Category> findBycatIdAndStatus(long id, Status status);

}
