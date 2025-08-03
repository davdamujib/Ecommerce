package com.ecom.commonEntity.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long city_id;

    private String city_name;

    @ManyToOne
    @JoinColumn(name = "state_id")
//    @JsonIgnore
    private State state;

//    @OneToMany(mappedBy = "city")
//    @JsonIgnore
//    private List<Address> addresses;
}
