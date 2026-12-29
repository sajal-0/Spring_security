package com.springsecurity.demo.Service;

import com.springsecurity.demo.entity.WeatherLog;
import com.springsecurity.demo.repository.WeatherLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Service;

@Service
public class WeatherLogService {

    @Autowired
    private WeatherLogRepository weatherLogRepository;

    public WeatherLog createLog(WeatherLog log) {
        return weatherLogRepository.save(log);
    }

    @PostAuthorize("returnObject.performBy == authentication.name or hasRole('ADMIN')")
    public WeatherLog getLogById(Long id) {
        return weatherLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("WeatherLog not found with id: " + id));
    }
}

