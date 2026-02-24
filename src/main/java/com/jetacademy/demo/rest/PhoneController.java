package com.jetacademy.demo.rest;

import com.jetacademy.demo.dao.entity.PhoneEntity;
import com.jetacademy.demo.service.PhoneService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api1/phone")
public class PhoneController {

    private final PhoneService phoneService;

    @GetMapping("/find")
    public List<PhoneEntity> findPhone(@RequestParam String model){
        return phoneService.findPhone(model);
    }
}
