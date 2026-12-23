package com.example.springboot2;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LocationRepository extends JpaRepository<Location, Long> {

    Page<Location> findByCountry(String country, Pageable pageable);

    Optional<Location> findByCity(String city);

}
