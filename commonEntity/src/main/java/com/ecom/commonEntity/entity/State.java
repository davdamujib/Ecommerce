package com.ecom.commonEntity.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class State {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long state_id;

    private String state_name;

    @ManyToOne
    @JoinColumn(name = "country_id")
//    @JsonIgnore
    private Country country;

//    @OneToMany(mappedBy = "state")
//    @JsonIgnore
//    private List<City> cities;
//
//    @OneToMany(mappedBy = "state")
//    @JsonIgnore
//    private List<Address> addresses;
}
