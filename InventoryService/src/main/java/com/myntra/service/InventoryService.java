package com.myntra.service;

import com.myntra.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository repo; //constructor Injection happends inside

    public boolean inStock( String skuCode, Integer quantity)
    {
        return repo.existsBySkuCodeAndQuantityIsGreaterThanEqual(skuCode,quantity);
    }
}
