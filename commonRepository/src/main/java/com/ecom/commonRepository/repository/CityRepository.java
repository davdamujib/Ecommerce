package com.ecom.commonRepository.repository;

import com.ecom.commonEntity.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CityRepository extends JpaRepository<City,Long> {

//    @Query("SELECT ci FROM City ci where ci.state.state_id = :state_id")
    List<City> findByState_StateId(long state_id);

//    List<City> findByState_StateId(Long stateId);

}