package com.jetacademy.demo.service;

import com.jetacademy.demo.dao.entity.StudentEntity;
import com.jetacademy.demo.dao.repository.StudentRepository;
import com.jetacademy.demo.dto.StudentDto;
import com.jetacademy.demo.mapper.StudentMapper;
import com.jetacademy.demo.specification.StudentSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentMapper studentMapper;
    private final StudentRepository studentRepository;

    public List<StudentDto> findStudentList (String name, String surname, Integer age){
        Specification<StudentEntity> spec = Specification
                .where(StudentSpecification.hasName(name))
                .and(StudentSpecification.hasSurname(surname))
                .and(StudentSpecification.hasAge(age));
        return studentRepository.findAll(spec).stream().map(studentMapper::toDto).toList();
    }

    public Page<StudentDto> findStudentPage(String name, String surname, Integer age, Integer page , Integer size){
        Specification<StudentEntity> spec = Specification
                .where(StudentSpecification.hasName(name))
                .and(StudentSpecification.hasSurname(surname))
                .and(StudentSpecification.hasAge(age));
        Pageable pageable = PageRequest.of(page,size, Sort.by("name"));
        return studentRepository.findAll(spec,pageable).map(studentMapper::toDto);
    }

}
