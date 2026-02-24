package com.jetacademy.demo.mapper;

import com.jetacademy.demo.dao.entity.AuthorEntity;
import com.jetacademy.demo.dao.entity.BookEntity;
import com.jetacademy.demo.dao.repository.AuthorRepository;
import com.jetacademy.demo.dto.BookDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookMapper {

    private final AuthorRepository authorRepository;

    public BookDto toDto(BookEntity e){
        return new BookDto(e.getBook_name(), e.getBook_genre(),e.getId());
    }

    public BookEntity toEntity(BookDto dto){
        BookEntity bookEntity = new BookEntity();
        bookEntity.setBook_name(dto.getBook_name());
        bookEntity.setBook_genre(dto.getBook_genre());
        bookEntity.setAuthorEntity(authorRepository.findById(dto.getAuthor_id())
                .orElseThrow(() -> new RuntimeException("Müəllif tapılmadı!")));
        return bookEntity;

    }
}
