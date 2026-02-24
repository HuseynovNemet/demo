package com.jetacademy.demo.service;

import com.jetacademy.demo.dao.entity.CustomersEntity;
import com.jetacademy.demo.dao.repository.CustomersRepository;
import com.jetacademy.demo.dto.CustomersDto;
import com.jetacademy.demo.mapper.CustomersMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomersService {

    private final CustomersMapper customersMapper;
    private final CustomersRepository customersRepository;

//    public CustomersEntity addCustomer(CustomersDto dto) {
////        CustomersEntity entity = customersMapper.toEntity(dto);
////        CustomersEntity savedEntity = customersRepository.save(entity);
//        return customersRepository.save(customersMapper.toEntity(dto));
//    }
public CustomersEntity addCustomer(CustomersDto dto) {

    if (dto.getUser_name() == null || dto.getUser_name().isEmpty()) {
        throw new RuntimeException("userName sahəsi boş ola bilməz!");
    }
    if (dto.getAge() == null) {
        throw new RuntimeException("age sahəsi boş ola bilməz!");
    }
    if (dto.getBalance() == null) {
        throw new RuntimeException("balance sahəsi boş ola bilməz!");
    }

    return customersRepository.save(customersMapper.toEntity(dto));
}



    public CustomersDto findCustomer(Long id){
        var customersEntity = customersRepository.findById(id).get();
        return customersMapper.toDto(customersEntity);
    }


}











