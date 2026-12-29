package com.springsecurity.demo.repository;

import com.springsecurity.demo.entity.WeatherLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherLogRepository extends JpaRepository<WeatherLog, Long> {
}

