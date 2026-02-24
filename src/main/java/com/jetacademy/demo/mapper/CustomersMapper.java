package com.jetacademy.demo.mapper;

import com.jetacademy.demo.dao.entity.CustomersEntity;
import com.jetacademy.demo.dto.CustomersDto;
import org.springframework.stereotype.Component;

@Component
public class CustomersMapper {

    public CustomersEntity toEntity(CustomersDto dto) {
        CustomersEntity customersEntity = new CustomersEntity();
        customersEntity.setUser_name(dto.getUser_name());
        customersEntity.setAge(dto.getAge());
        customersEntity.setBalance(dto.getBalance());
        return customersEntity;
    }

    public CustomersDto toDto(CustomersEntity e){
        return new CustomersDto(e.getUser_name(),e.getAge(),e.getBalance());
    }

}
