package com.jetacademy.demo.dao.repository;

import com.jetacademy.demo.dao.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface BookRepository extends JpaRepository<BookEntity,Long> {
}
