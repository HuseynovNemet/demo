package com.jetacademy.demo.dto;

import com.jetacademy.demo.dao.entity.BookEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Data
@Setter
@Getter
public class AuthorResponseDto {

    String author_name;
    List<String> books = new ArrayList<>();

    public AuthorResponseDto(String author_name, List<String> books) {
        this.author_name = author_name;
        this.books = books;
    }

    public AuthorResponseDto() {

    }
}
