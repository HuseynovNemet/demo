package com.jetacademy.demo.rest;

import com.jetacademy.demo.dao.entity.CustomersEntity;
import com.jetacademy.demo.dao.entity.WorkersEntity;
import com.jetacademy.demo.dao.repository.CustomersRepository;
import com.jetacademy.demo.dao.repository.WorkersRepository;
import com.jetacademy.demo.dto.CustomersDto;
import com.jetacademy.demo.mapper.CustomersMapper;
import com.jetacademy.demo.service.CustomersService;
import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/workers")
public class Controller {

    private final WorkersRepository workersRepository;
    private final CustomersRepository customersRepository;
    private final CustomersService customersService;
    private final CustomersMapper customersMapper;

//    @PostMapping("/add")
//    public List<WorkersEntity>addWorker(@RequestBody List<WorkersEntity> worker){
//         return workersRepository.saveAll(worker);
//}
//    @GetMapping("/getall")
//    public List<WorkersEntity>getAll() {
//        return workersRepository.findAll();
//    }

    @PostMapping("/addcus")
    public CustomersDto addCustomer(@RequestBody CustomersDto dto) {
        var a = customersService.addCustomer(dto);
        return customersMapper.toDto(a);
    }

    @GetMapping("/getby/{id}")
    public CustomersDto getCustomer(@PathVariable Long id) {
        return customersService.findCustomer(id);
    }
}