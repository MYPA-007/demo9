package com.myntra.service;

import com.myntra.dto.ProductRequest;
import com.myntra.dto.ProductResponse;
import com.myntra.entity.ProductEntity;
import com.myntra.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private  final ProductRepository repo;

    public ProductResponse createProduct(ProductRequest productRequest)
    {
        ProductEntity entity1=ProductEntity.builder()
                .productName(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price())
                .build();
        repo.save(entity1);

       return  new ProductResponse(entity1.getId(), entity1.getProductName(),entity1.getPrice(),entity1.getDescription());
    }

    public List<ProductResponse> getAllProduct()
    {
        return repo.findAll()
                .stream()
                 .map(x-> new ProductResponse(x.getId(),x.getProductName(),x.getPrice(),x.getDescription()))
                 .toList();
    }

}
