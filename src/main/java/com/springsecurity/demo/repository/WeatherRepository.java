package com.springsecurity.demo.repository;

import com.springsecurity.demo.entity.Weather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Long> {

     // Find weather by city
    List<Weather> findByCity(String city);

    // Find weather by country
    List<Weather> findByCountry(String country);

    // Find weather by city and country
    Optional<Weather> findByCityAndCountry(String city, String country);

    // Find weather records where temperature is greater than given value
    List<Weather> findByTemperatureGreaterThan(Double temperature);

    // Search city ignoring case
    List<Weather> findByCityContainingIgnoreCase(String city);
}

