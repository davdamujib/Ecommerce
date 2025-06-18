package com.ecom.UserService.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    List<User> findAllByStatus(Status status);

    Optional<User> findByUserIdAndStatus(long id, Status status);
}
