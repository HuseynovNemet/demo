package com.jetacademy.demo.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "author")
@AllArgsConstructor
@NoArgsConstructor
public class AuthorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String author_name;
    @OneToMany(mappedBy = "authorEntity",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<BookEntity> books = new ArrayList<>();

}
