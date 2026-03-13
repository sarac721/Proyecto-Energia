package com.talentotech.energi_api.model;

import java.math.BigDecimal;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "energy_data", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"country_id", "energy_type_id", "year_id"})
})
public class EnergyData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "country_id",nullable = false)
    private Country country;

    @ManyToOne
    @JoinColumn(name = "energy_type_id",nullable = false)
    private EnergyType energyType;

    @ManyToOne
    @JoinColumn(name = "year_id",nullable = false)
    private YearEntity year;

    @Column(name = "production_twh", precision = 19, scale = 4)
    private BigDecimal productionTwh;

    @Column(name = "consumption_twh", precision = 19, scale = 4)
    private BigDecimal consumptionTwh;

    @Column(name = "capacity_gw", precision = 19, scale = 4)
    private BigDecimal capacityGw;//mayor capacidad instalada

    @Column(name = "share_percentage", precision = 8, scale = 5)
    private BigDecimal sharePercentage;//porcentajes para los reportes

    //-------------------------------------------------------------------------//

    public EnergyData(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public EnergyType getEnergyType() {
        return energyType;
    }

    public void setEnergyType(EnergyType energyType) {
        this.energyType = energyType;
    }

    public YearEntity getYear() {
        return year;
    }

    public void setYear(YearEntity year) {
        this.year = year;
    }

    public BigDecimal getProductionTwh() {
        return productionTwh;
    }

    public void setProductionTwh(BigDecimal productionTwh) {
        this.productionTwh = productionTwh;
    }

    public BigDecimal getConsumptionTwh() {
        return consumptionTwh;
    }

    public void setConsumptionTwh(BigDecimal consumptionTwh) {
        this.consumptionTwh = consumptionTwh;
    }

    public BigDecimal getCapacityGw() {
        return capacityGw;
    }

    public void setCapacityGw(BigDecimal capacityGw) {
        this.capacityGw = capacityGw;
    }

    public BigDecimal getSharePercentage() {
        return sharePercentage;
    }

    public void setSharePercentage(BigDecimal sharePercentage) {
        this.sharePercentage = sharePercentage;
    }

    



}
