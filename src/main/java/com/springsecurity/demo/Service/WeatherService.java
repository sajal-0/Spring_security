package com.springsecurity.demo.Service;

import com.springsecurity.demo.entity.Weather;
import com.springsecurity.demo.repository.WeatherRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class WeatherService {

    @Autowired
    private WeatherRepository weatherRepository;

    // Add weather
    public Weather addWeather(Weather weather) {
        return weatherRepository.save(weather);
    }

    // Get all weather records
    public List<Weather> getAllWeather() {
        return weatherRepository.findAll();
    }

    // Get weather by ID
    public Weather getWeatherById(Long id) {
        return weatherRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Weather not found with ID: " + id));
    }

    // Get weather by city
    public List<Weather> getWeatherByCity(String city) {
        return weatherRepository.findByCity(city);
    }

    // Get weather by country
    public List<Weather> getWeatherByCountry(String country) {
        return weatherRepository.findByCountry(country);
    }

    // Update weather
    public Weather updateWeather(Long id, Weather updatedWeather) {

        Weather existing = getWeatherById(id);

        existing.setCity(updatedWeather.getCity());
        existing.setCountry(updatedWeather.getCountry());
        existing.setTemperature(updatedWeather.getTemperature());
        existing.setHumidity(updatedWeather.getHumidity());
        existing.setWindSpeed(updatedWeather.getWindSpeed());
        existing.setCondition(updatedWeather.getCondition());

        return weatherRepository.save(existing);
    }

    // Delete weather
    public void deleteWeather(Long id) {

        if (!weatherRepository.existsById(id)) {
            throw new RuntimeException("Weather not found with ID: " + id);
        }

        weatherRepository.deleteById(id);
    }
}
