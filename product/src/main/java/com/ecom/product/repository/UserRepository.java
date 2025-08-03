package com.ecom.product.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
//   // @Query(value = "Select * from user where status=?1",nativeQuery = true)
//    List<User> findAllByStatus(Status status);
//
    @Query("SELECT u from User u WHERE u.userId = :userId AND u.status = :status")
    Optional<User> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") Status status);
//
//
//    Optional<User> findByEmailOrMobile(String email,String mobile);
//
//    Optional<User> findByEmailAndPasswordAndStatus(String email,String password,Status status);
}
