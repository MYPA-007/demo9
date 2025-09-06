package com.myntra.controller;

import com.myntra.dto.OrderRequest;
import com.myntra.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String createOrder(@RequestBody OrderRequest orderRequest)
    {
        service.submitOrder(orderRequest);
        return "successfully order placed";
    }

}
