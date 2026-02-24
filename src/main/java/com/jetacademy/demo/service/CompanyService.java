package com.jetacademy.demo.service;

import com.jetacademy.demo.dao.entity.AuthorEntity;
import com.jetacademy.demo.dao.repository.AuthorRepository;
import com.jetacademy.demo.dao.repository.CompanyRepository;
import com.jetacademy.demo.dto.AuthorRequestDto;
import com.jetacademy.demo.dto.AuthorResponseDto;
import com.jetacademy.demo.dto.CompanyRequestDto;
import com.jetacademy.demo.dto.CompanyResponseDto;
import com.jetacademy.demo.mapper.AuthorMapper;
import com.jetacademy.demo.mapper.CompanyMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    public void addCompany(CompanyRequestDto dto){
        companyRepository.save(companyMapper.toEntity(dto));
    }

    public CompanyResponseDto getCompany(Long id){
        return companyMapper.toDto(companyRepository.findById(id).orElseThrow());
    }
}
