package com.jetacademy.demo.dao.repository;

import com.jetacademy.demo.dao.entity.PhoneEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PhoneRepository extends JpaRepository<PhoneEntity,Long> {

    @Query( value = "select p from PhoneEntity p where p.model = :model and p.price>2000")
    List<PhoneEntity> findPhone(@Param("model") String model);
}
