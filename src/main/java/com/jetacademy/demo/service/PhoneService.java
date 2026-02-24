package com.jetacademy.demo.service;

import com.jetacademy.demo.dao.entity.PhoneEntity;
import com.jetacademy.demo.dao.repository.PhoneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PhoneService {

    private final PhoneRepository phoneRepository;

    public List<PhoneEntity> findPhone(String model){
        return phoneRepository.findPhone(model);
    }
}
