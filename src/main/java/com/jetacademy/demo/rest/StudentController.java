package com.jetacademy.demo.rest;
import com.jetacademy.demo.dao.entity.PhoneEntity;
import com.jetacademy.demo.dto.StudentDto;
import com.jetacademy.demo.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api1/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/findlist")
    public List<StudentDto> findStudentList(@RequestParam (required = false) String name,
                                        @RequestParam (required = false) String surname,
                                        @RequestParam (required = false) Integer age){
        return studentService.findStudentList(name, surname, age);
    }
    @GetMapping("/findpage")
    public Page<StudentDto> findStudentPage(@RequestParam (required = false) String name,
                                            @RequestParam (required = false) String surname,
                                            @RequestParam (required = false) Integer age,
                                            @RequestParam Integer page,
                                            @RequestParam Integer size){
        return studentService.findStudentPage(name, surname, age, page, size);
    }
}
