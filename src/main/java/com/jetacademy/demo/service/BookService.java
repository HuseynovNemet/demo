package com.jetacademy.demo.service;

import com.jetacademy.demo.dao.repository.BookRepository;
import com.jetacademy.demo.dto.BookDto;
import com.jetacademy.demo.mapper.BookMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookMapper bookMapper;
    private final BookRepository bookRepository;

    public void addBook(BookDto dto){
        bookRepository.save(bookMapper.toEntity(dto));
    }
}
