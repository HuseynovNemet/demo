package com.jetacademy.demo.rest;

import com.jetacademy.demo.dto.OrderDto;
import com.jetacademy.demo.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/hello")
    public String test() {
        return "Server is working!";
    }

    @PostMapping("/create")
    public void addOrder(@RequestBody OrderDto dto){
        orderService.setOrder(dto);
    }
}
