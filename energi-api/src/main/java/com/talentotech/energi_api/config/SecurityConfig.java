package com.talentotech.energi_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http
        .csrf(csrf -> csrf.disable()) // si no se desactiva falla POST/PUT/DELETE
        .authorizeHttpRequests(auth -> auth
        .requestMatchers("/api/import/run").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/top-wind").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/region-percentage").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/region-source").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/solar-trend").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/years").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/countries").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/regions").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/energy_types").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/countries/region/**").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/stats/{countryName}").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/energy/participation-global").permitAll()
        



        .anyRequest().authenticated())
        .formLogin(form -> form.disable())
        .httpBasic(basic -> basic.disable());
        return http.build(); 
          
    }

}
