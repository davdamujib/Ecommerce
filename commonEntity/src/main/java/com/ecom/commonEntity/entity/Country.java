package com.ecom.commonEntity.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long country_id;
    private String country_name;

//    @OneToMany(mappedBy = "country")
//    private List<State> states;
//
//    @OneToMany(mappedBy = "country")
//    @JsonIgnore
//    private List<Address> addresses;
}
