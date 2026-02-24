package com.jetacademy.demo.rest;

import com.jetacademy.demo.dao.entity.AuthorEntity;
import com.jetacademy.demo.dto.AuthorRequestDto;
import com.jetacademy.demo.dto.AuthorResponseDto;
import com.jetacademy.demo.service.AuthorService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api2")
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping("/add")
    public void addAuthor(@RequestBody AuthorRequestDto dto){
        authorService.addAuthor(dto);
    }

    @GetMapping("/find/{id}")
    public AuthorResponseDto findAuthor(@PathVariable Long id){
        return authorService.findAuthor(id);
    }

}
