package com.example.springboot2;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class WeatherApiController {

    private final LocationRepository locationRepository;
    private final WeatherRepository weatherRepository;

    public WeatherApiController(LocationRepository locationRepository, WeatherRepository weatherRepository) {
        this.locationRepository = locationRepository;
        this.weatherRepository = weatherRepository;
    }

    @GetMapping("/locations")
    public List<LocationDto> getLocations() {
        return locationRepository.findAll().stream()
                .map(l -> new LocationDto(l.getId(), l.getCountry(), l.getCity()))
                .toList();
    }

    @GetMapping("/locations/{id}")
    public LocationDto getLocation(@PathVariable long id) {
        Location l = findLocationOr404(id);
        return new LocationDto(l.getId(), l.getCountry(), l.getCity());
    }

    @PostMapping("/locations")
    public ResponseEntity<LocationDto> createLocation(@RequestBody LocationCreateDto req) {
        if (req.city() == null || req.city().isBlank() || req.country() == null || req.country().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "City and country are required");
        }
        Location saved = locationRepository.save(new Location(req.city().trim(), req.country().trim()));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new LocationDto(saved.getId(), saved.getCountry(), saved.getCity()));
    }

    @GetMapping("/locations/{id}/weather")
    public List<WeatherDto> getWeather(@PathVariable long id) {
        Location l = findLocationOr404(id);
        return l.getWeatherDataList().stream()
                .map(w -> new WeatherDto(w.getId(), l.getId(), w.getTemperature(), w.getDate()))
                .toList();
    }

    @PostMapping("/locations/{id}/weather")
    public ResponseEntity<WeatherDto> addWeather(@PathVariable long id, @RequestBody WeatherCreateDto req) {
        Location l = findLocationOr404(id);
        if (req.date() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date is required");
        }
        Weather w = new Weather(req.temperature(), req.date());
        l.addWeather(w);
        locationRepository.save(l);
        Weather saved = l.getWeatherDataList().getLast();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new WeatherDto(saved.getId(), l.getId(), saved.getTemperature(), saved.getDate()));
    }

    private Location findLocationOr404(long id) {
        return locationRepository.findAll().stream()
                .filter(l -> l.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Location not found: " + id));
    }
}