package com.talentotech.energi_api.projection;

//esto es para la consulta 5 de participacion
public interface EnergyParticipationProjection {

    String getSource();
    Double getProduction();
    Double getConsumption();
    Double getParticipationPercentage();

}
