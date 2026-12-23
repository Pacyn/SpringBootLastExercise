package com.example.springboot2;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface WeatherRepository extends JpaRepository<Weather, Long> {

    Page<Weather> findByDateAndLocation(
            LocalDateTime date, Location location, Pageable pageable
    );

}
