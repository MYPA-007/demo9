package com.myntra.service;

import com.myntra.client.FeignClientS;
import com.myntra.dto.OrderRequest;
import com.myntra.model.OrderEntity;
import com.myntra.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repo;
    private final FeignClientS client;

    public void submitOrder(OrderRequest orderRequest)
    {
      var clientResponse=  client.isInStock( orderRequest.skuCode(),orderRequest.quantity());

       if(clientResponse) //true or false
       {
           OrderEntity order=new OrderEntity();
           order.setOrderNumber(UUID.randomUUID().toString());
           order.setPrice(orderRequest.price());
           order.setQuantity(orderRequest.quantity());
           order.setSkuCode(orderRequest.skuCode());
           repo.save(order);
       }
       else{
           throw new RuntimeException("Not In Stock "+orderRequest.skuCode());
       }

    }
}
