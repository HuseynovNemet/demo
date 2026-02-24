package com.jetacademy.demo.rest;

import com.jetacademy.demo.dto.BookDto;
import com.jetacademy.demo.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api1")

public class BookController {

    private final BookService bookService;

    @PostMapping("/add")
    public void addBook(@RequestBody BookDto dto){
        bookService.addBook(dto);
    }
}
