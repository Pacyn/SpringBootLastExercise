package com.example.springboot2;

import jakarta.persistence.*;
import org.hibernate.engine.internal.Cascade;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String country;
    private String city;

    @OneToMany(mappedBy = "location",
            cascade = CascadeType.ALL)
    List<Weather> weatherArray = new ArrayList<>();

    Location(){}

    public Location(String city, String country) {
        this.city = city;
        this.country = country;
    }

    public void addWeather(Weather weather) {
        weatherArray.add(weather);
        weather.setLocation(this);
    }

    public int getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<Weather> getWeatherDataList() {
        return weatherArray;
    }

    public void setWeatherDataList(List<Weather> weatherDataList) {
        this.weatherArray = weatherDataList;
    }
}
