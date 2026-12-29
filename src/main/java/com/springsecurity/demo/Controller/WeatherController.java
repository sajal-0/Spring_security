package com.springsecurity.demo.Controller;

import com.springsecurity.demo.Service.WeatherService;
import com.springsecurity.demo.entity.Weather;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/weather")
public class WeatherController {

        @Autowired
        private WeatherService weatherService;

        // Add weather
        @PostMapping
        @PreAuthorize("hasAuthority('WEATHER_WRITE')")
        public ResponseEntity<Weather> addWeather(
                @RequestBody Weather weather) {

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(weatherService.addWeather(weather));
        }

        // Get all weather
        @GetMapping
        @PreAuthorize("hasAuthority('WEATHER_READ')")
        public ResponseEntity<List<Weather>> getAllWeather() {

            return ResponseEntity.ok(weatherService.getAllWeather());
        }

        // Get weather by ID
        @GetMapping("/{id}")
        public ResponseEntity<Weather> getWeatherById(
                @PathVariable Long id) {

            return ResponseEntity.ok(weatherService.getWeatherById(id));
        }

        // Get weather by city
        @GetMapping("/city/{city}")
        public ResponseEntity<List<Weather>> getWeatherByCity(
                @PathVariable String city) {

            return ResponseEntity.ok(weatherService.getWeatherByCity(city));
        }

        // Get weather by country
        @GetMapping("/country/{country}")
        @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
        public ResponseEntity<List<Weather>> getWeatherByCountry(
                @PathVariable String country) {

            return ResponseEntity.ok(weatherService.getWeatherByCountry(country));
        }

        // Update weather
        @PutMapping("/{id}")
        public ResponseEntity<Weather> updateWeather(
                @PathVariable Long id,
                @RequestBody Weather weather) {

            return ResponseEntity.ok(
                    weatherService.updateWeather(id, weather));
        }

        // Delete weather
        @DeleteMapping("/{id}")
        @PreAuthorize("hasRole('ADMIN')")
        public ResponseEntity<String> deleteWeather(
                @PathVariable Long id) {

            weatherService.deleteWeather(id);

            return ResponseEntity.ok("Weather deleted successfully");
        }

        @GetMapping("/health")
        public String getHealth(){
            return "ggg";
        }
    }
