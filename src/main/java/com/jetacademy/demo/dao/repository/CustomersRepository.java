package com.jetacademy.demo.dao.repository;

import com.jetacademy.demo.dao.entity.CustomersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomersRepository extends JpaRepository<CustomersEntity,Long> {
    Long id(Long id);
}
