package com.jetacademy.demo.dto;

import com.jetacademy.demo.Location;
import com.jetacademy.demo.Weather;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {

    public Location pickupLocation;
    public Location dropoffLocation;
    public Double distanceKm;
    public Weather cityWeather;

}
