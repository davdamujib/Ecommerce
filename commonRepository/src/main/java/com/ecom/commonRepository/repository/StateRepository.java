package com.ecom.commonRepository.repository;

import com.ecom.commonEntity.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StateRepository extends JpaRepository<State,Long> {

//    @Query("SELECT s FROM State s where s.country.country_id = :country_id")
    List<State> findByCountry_CountryId(long country_id);

//    List<State> findByCountry_CountryId(Long countryId);
}
