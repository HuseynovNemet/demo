package com.jetacademy.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@AllArgsConstructor
@Setter
@Getter

public class BookDto {

    String book_name;
    String book_genre;
    Long author_id;

}
