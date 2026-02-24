package com.jetacademy.demo.dao.repository;

import com.jetacademy.demo.dao.entity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface AuthorRepository extends JpaRepository<AuthorEntity,Long> {
}
