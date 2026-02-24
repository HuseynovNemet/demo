package com.jetacademy.demo.dao.entity;

import com.jetacademy.demo.Location;
import com.jetacademy.demo.Weather;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private Location pickupLocation;
    @Enumerated(EnumType.STRING)
    private Location dropoffLocation;
    private Double distanceKm;
    private Double price;
    @Enumerated(EnumType.STRING)
    private Weather cityWeather;

}
