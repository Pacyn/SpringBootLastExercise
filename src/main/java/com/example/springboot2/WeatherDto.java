package com.example.springboot2;

import java.time.LocalDateTime;

public record WeatherDto(long id, long locationId, float temperature, LocalDateTime date) {}
