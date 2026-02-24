package com.jetacademy.demo.mapper;

import com.jetacademy.demo.dao.entity.AuthorEntity;
import com.jetacademy.demo.dto.AuthorRequestDto;
import com.jetacademy.demo.dto.AuthorResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
@RequiredArgsConstructor

public class AuthorMapper {

    public AuthorEntity toEntity(AuthorRequestDto dto){
       AuthorEntity authorEntity = new AuthorEntity();
       authorEntity.setAuthor_name(dto.getAuthor_name());
       return authorEntity;
    }

    public AuthorResponseDto toDto(AuthorEntity entity){
        AuthorResponseDto dto = new AuthorResponseDto();
        dto.setAuthor_name(entity.getAuthor_name());
        dto.setBooks(entity.getBooks().stream()
                .map(z->z.getBook_name())
                .toList());
        return dto;

    }



}
