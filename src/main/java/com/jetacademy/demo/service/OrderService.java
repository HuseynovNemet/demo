package com.jetacademy.demo.service;

import com.jetacademy.demo.Weather;
import com.jetacademy.demo.dao.entity.OrderEntity;
import com.jetacademy.demo.dao.repository.OrderRepository;
import com.jetacademy.demo.dto.OrderDto;
import com.jetacademy.demo.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class OrderService {

    private final OrderMapper orderMapper;
    private final OrderRepository orderRepository;

    private Double basePrice = 2.0;
    private Double pricePerKm = 1.5;

    public void setOrder(OrderDto dto){

    OrderEntity orderEntity = orderMapper.toEntity(dto);
    if (dto.getCityWeather()==Weather.RAINY || dto.getCityWeather() == Weather.SNOWY){
    orderEntity.setPrice(1.3 * (basePrice + ( pricePerKm* dto.getDistanceKm())));
    }
    else {
        orderEntity.setPrice(basePrice + ( pricePerKm* dto.getDistanceKm()));
    }
    orderRepository.save(orderEntity);
    }
}
