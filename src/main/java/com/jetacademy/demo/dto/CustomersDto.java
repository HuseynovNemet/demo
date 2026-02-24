package com.jetacademy.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomersDto {

    public String user_name;
    public Integer age;
    public Double balance;

}
