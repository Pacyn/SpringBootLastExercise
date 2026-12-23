package com.example.springboot2;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private float temperature;
    private LocalDateTime date;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public Weather(float temperature, LocalDateTime date) {
        this.temperature = temperature;
        this.date = date;
    }

    public Weather(){}

    public int getId() {
        return this.id;
    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
    }

    public float getTemperature() {
        return this.temperature;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public LocalDateTime getDate() {
        return this.date;
    }

    public Location getLocation() {
        return this.location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
