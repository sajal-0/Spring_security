package com.springsecurity.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeatherResponseDto {

    private Long id;
    private String city;
    private String country;
    private Double temperature;
    private Double humidity;
    private Double windSpeed;
    private String condition;
    private LocalDateTime recordedAt;
}

