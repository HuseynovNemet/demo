package com.jetacademy.demo.service;

import com.jetacademy.demo.dao.entity.AuthorEntity;
import com.jetacademy.demo.dao.repository.AuthorRepository;
import com.jetacademy.demo.dao.repository.StaffRepository;
import com.jetacademy.demo.dto.AuthorRequestDto;
import com.jetacademy.demo.dto.AuthorResponseDto;
import com.jetacademy.demo.dto.StaffRequestResponseDto;
import com.jetacademy.demo.mapper.AuthorMapper;
import com.jetacademy.demo.mapper.StaffMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class StaffService {

    private final StaffRepository staffRepository;
    private final StaffMapper staffMapper;

    public void addStaff(StaffRequestResponseDto dto){
        staffRepository.save(staffMapper.toEntity(dto));
    }

    public StaffRequestResponseDto getStaff(Long id){
         return staffMapper.toDto(staffRepository.findById(id).orElseThrow());
    }

}
