package com.ecom.commonRepository.repository;

import com.ecom.commonEntity.Enum.Status;
import com.ecom.commonEntity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUserIdAndStatus(long id, Status status);

//    @Query("Select u.name")
//    List<Address> findAllAddressesByUserStatus(@Param("status") Status status);

    @Query(value = "SELECT u.user_id, u.first_name, u.last_name, u.mobile, u.email, u.password, u.gender, u.status, " +
            "a.address_id, a.zip_code, " +
            "c.country_name, s.state_name, ci.city_name " +
            "FROM user as u " +
            "JOIN address as a " +
            "ON u.user_id = a.user_id " +
            "JOIN country c " +
            "ON c.country_id = a.country_id " +
            "JOIN state s " +
            "ON s.state_id = a.state_id " +
            "JOIN city ci " +
            "ON ci.city_id = a.city_id " +
            "WHERE u.status = 'ACTIVE' AND a.status = 'ACTIVE'", nativeQuery = true)
    List<Object[]> fetchActiveUsersWithAddressInfo();
}
