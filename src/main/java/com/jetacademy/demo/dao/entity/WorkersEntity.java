package com.jetacademy.demo.dao.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "workers")
@Data
public class WorkersEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName;
    private int age;
    private String region;
}
