package com.jetacademy.demo.mapper;

import com.jetacademy.demo.dao.entity.StudentEntity;
import com.jetacademy.demo.dto.StudentDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StudentMapper {

    public StudentDto toDto (StudentEntity entity){
        StudentDto dto = new StudentDto();
        dto.setName(entity.getName());
        dto.setSurname(entity.getSurname());
        dto.setAge(entity.getAge());
        return dto;
    }

    public StudentEntity toEntity(StudentDto dto){
        StudentEntity entity = new StudentEntity();
        entity.setName(dto.getName());
        entity.setSurname(dto.getSurname());
        entity.setAge(dto.getAge());
        return entity;
    }

}
