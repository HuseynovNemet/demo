package com.jetacademy.demo.mapper;

import com.jetacademy.demo.dao.entity.CompanyEntity;
import com.jetacademy.demo.dto.CompanyRequestDto;
import com.jetacademy.demo.dto.CompanyResponseDto;
import com.jetacademy.demo.dto.StaffRequestResponseDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CompanyMapper {
    private final StaffMapper staffMapper;
    @Transactional
    public CompanyEntity toEntity (CompanyRequestDto dto){
        CompanyEntity companyEntity = new CompanyEntity();
        companyEntity.setName(dto.getName());
        return  companyEntity;
    }
    @Transactional
    public CompanyResponseDto toDto(CompanyEntity entity){

        CompanyResponseDto dto = new CompanyResponseDto();

        dto.setName(entity.getName());
        List<StaffRequestResponseDto> staffs = entity.getStaffs().
                stream()
                .map(s->staffMapper.toDto(s))
                .toList();
        dto.setStaffs(staffs);
        return dto;
    }

}
