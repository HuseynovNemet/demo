package com.jetacademy.demo.dao.repository;

import com.jetacademy.demo.dao.entity.WorkersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkersRepository extends JpaRepository<WorkersEntity,Long> {
}
