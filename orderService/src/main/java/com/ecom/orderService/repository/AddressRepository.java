package com.ecom.orderService.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address,Long> {

//    @Query("SELECT a FROM Address a WHERE a.user.userId = :userId And a.status = :status")
//    Optional<Address> findAddressByUser(@Param("userId") Long userId, @Param("status") Status status);

    Optional<Address> findByUser_UserIdAndAddressId(long userId, Long addressId);
}