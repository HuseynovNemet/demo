package com.jetacademy.demo.dto;

import lombok.Data;

import java.util.List;

@Data
public class CompanyResponseDto {

    private String name;
    private List<StaffRequestResponseDto> staffs;
}
