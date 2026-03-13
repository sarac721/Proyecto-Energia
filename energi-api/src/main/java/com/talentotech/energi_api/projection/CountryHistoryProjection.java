package com.talentotech.energi_api.projection;

//esto es para las graficas y filtros del home
public interface CountryHistoryProjection {

    Integer getYear();
    Double getProduction();
    Double getConsumption();
    Double getCapacity();

}
