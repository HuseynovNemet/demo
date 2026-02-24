package com.jetacademy.demo.service;

import com.jetacademy.demo.dao.entity.AuthorEntity;
import com.jetacademy.demo.dao.repository.AuthorRepository;
import com.jetacademy.demo.dto.AuthorRequestDto;
import com.jetacademy.demo.dto.AuthorResponseDto;
import com.jetacademy.demo.mapper.AuthorMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class AuthorService {

    private final AuthorMapper authorMapper;
    private final AuthorRepository authorRepository;

    public void addAuthor(AuthorRequestDto dto){
        authorRepository.save(authorMapper.toEntity(dto));
    }

    public AuthorResponseDto findAuthor(Long id){
        var a = authorRepository.findById(id).
                orElseThrow(()->new RuntimeException("Author not found!"));
        return authorMapper.toDto(a);
    }
}
