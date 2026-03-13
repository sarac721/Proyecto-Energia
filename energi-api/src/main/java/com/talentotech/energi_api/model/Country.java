package com.talentotech.energi_api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "countries")
public class Country {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(nullable = false, unique = true)
private String name;

@Column(nullable = false, length = 10)
private String countryCode;

@ManyToOne
@JoinColumn(name = "region_id", nullable = false)
private Region region;

//--------------------------------------------------------------------------

public Country(){}

public Country(String name, String countryCode, Region region) {
    this.name = name;
    this.countryCode = countryCode;
    this.region = region;
}


public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public String getCountryCode() {
    return countryCode;
}

public void setCountryCode(String countryCode) {
    this.countryCode = countryCode;
}

public Region getRegion() {
    return region;
}

public void setRegion(Region region) {
    this.region = region;
}



}
