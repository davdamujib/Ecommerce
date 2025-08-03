package com.ecom.commonRepository.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address,Long> {

//    List<Address> findAllByStatus(Status status);
//
//    Optional<Address> findByAddressId(long id);

//    List<Address> findByUser_UserIdAndUser_Status(Long userId, Status status);

//    @Query("SELECT a FROM Address a WHERE a.user.userId = :userId And a.user.status = :status")
    List<Address> findByUser_UserIdAndUser_Status(Long userId, Status status);

    Optional<Address> findByUser_UserIdAndAddressId(long userId, Long addressId);
}