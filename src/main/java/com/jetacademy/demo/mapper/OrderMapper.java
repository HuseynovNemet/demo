package com.jetacademy.demo.mapper;

import com.jetacademy.demo.dao.entity.OrderEntity;
import com.jetacademy.demo.dto.OrderDto;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.Mapping;

@Component
public class OrderMapper {

    public OrderEntity toEntity(OrderDto dto) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setPickupLocation(dto.getPickupLocation());
        orderEntity.setDropoffLocation(dto.getDropoffLocation());
        orderEntity.setDistanceKm(dto.getDistanceKm());
        orderEntity.setCityWeather(dto.getCityWeather());
        return orderEntity;
    }

    public OrderDto toDto(OrderEntity orderEntity) {
        OrderDto orderDto = new OrderDto();
        orderDto.setPickupLocation(orderEntity.getPickupLocation());
        orderDto.setDropoffLocation(orderEntity.getDropoffLocation());
        orderDto.setDistanceKm(orderEntity.getDistanceKm());
        orderDto.setCityWeather(orderEntity.getCityWeather());
        return orderDto;
    }
}
