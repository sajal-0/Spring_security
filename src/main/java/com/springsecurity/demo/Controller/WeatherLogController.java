package com.springsecurity.demo.Controller;

import com.springsecurity.demo.Service.WeatherLogService;
import com.springsecurity.demo.entity.WeatherLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/logs")
public class WeatherLogController {

    @Autowired
    private WeatherLogService weatherLogService;

    @PostMapping
    public WeatherLog createLog(@RequestBody WeatherLog log, Principal principal) {
        log.setPerformBy(principal.getName());
        log.setTimestamp(LocalDate.now());
        return weatherLogService.createLog(log);
    }

    @GetMapping("/{id}")
    public WeatherLog getLogById(@PathVariable Long id) {
        return weatherLogService.getLogById(id);
    }
}

