package com.jetacademy.demo.rest;

import com.jetacademy.demo.dto.CompanyRequestDto;
import com.jetacademy.demo.dto.CompanyResponseDto;
import com.jetacademy.demo.dto.StaffRequestResponseDto;
import com.jetacademy.demo.service.CompanyService;
import com.jetacademy.demo.service.StaffService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api1/cs")
public class CompanyController {

    private final CompanyService companyService;
    private final StaffService staffService;

    @PostMapping("/add")
    public void addCompany(@RequestBody CompanyRequestDto dto){
        companyService.addCompany(dto);
    }

    @GetMapping("/get/{id}")
    public CompanyResponseDto getCompany(@PathVariable Long id){
       return companyService.getCompany(id);
    }

    @PostMapping("/adds")
    public void addStaff(@RequestBody StaffRequestResponseDto dto){
        staffService.addStaff(dto);
    }

    @GetMapping("/gets/{id}")
    public StaffRequestResponseDto getStaff(@PathVariable Long id){
        return staffService.getStaff(id);
    }

}
