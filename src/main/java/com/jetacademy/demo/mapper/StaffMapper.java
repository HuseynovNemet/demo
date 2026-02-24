package com.jetacademy.demo.mapper;

import com.jetacademy.demo.dao.entity.CompanyEntity;
import com.jetacademy.demo.dao.entity.StaffEntity;
import com.jetacademy.demo.dao.repository.CompanyRepository;
import com.jetacademy.demo.dto.StaffRequestResponseDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StaffMapper {
    private final CompanyRepository companyRepository;
    @Transactional
    public StaffEntity toEntity(StaffRequestResponseDto dto){
        StaffEntity entity = new StaffEntity();
        entity.setName(dto.getName());
        entity.setAge(dto.getAge());
        entity.setSalary(dto.getSalary());
        entity.setCompanyEntity(companyRepository.findById(dto.getCompanyId()).orElseThrow());
        return entity;
    }
    @Transactional
    public StaffRequestResponseDto toDto(StaffEntity entity){
        StaffRequestResponseDto staff = new StaffRequestResponseDto();
        staff.setName(entity.getName());
        staff.setAge(entity.getAge());
        staff.setSalary(entity.getSalary());
        staff.setCompanyId(entity.getCompanyEntity().getId());
        return staff;
    }

//    public StaffEntity toEntity(StaffRequestResponseDto dto){
//        return StaffEntity.builder()
//                .name(dto.getName())
//                .age(dto.getAge())
//                .salary(dto.getSalary())
//                .companyEntity(companyRepository.findById(dto.getCompanyId()).orElseThrow())
//                .build();
//    }

}
