package com.example.springboot2;

import java.time.LocalDateTime;

public record WeatherCreateDto(float temperature, LocalDateTime date) {}
