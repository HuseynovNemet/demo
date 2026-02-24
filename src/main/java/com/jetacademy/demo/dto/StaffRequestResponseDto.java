package com.jetacademy.demo.dto;

import lombok.Data;

@Data
public class StaffRequestResponseDto {

    private String name;
    private Integer age;
    private Double salary;
    private Long companyId;
}
