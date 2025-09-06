package com.myntra.controller;

import com.myntra.dto.ProductRequest;
import com.myntra.dto.ProductResponse;
import com.myntra.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@RequestBody ProductRequest pr)
    {
      return  service.createProduct(pr);
    }

    @GetMapping("/get")
    public List<ProductResponse> getAllProducts()
    {
        return service.getAllProduct();
    }

}
