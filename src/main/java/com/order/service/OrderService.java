package com.order.service;

import com.order.entity.Order;
import com.order.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public Order placeOrder(Order order) {

        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:8081/menu";

        Object response = restTemplate.getForObject(url, Object.class);

        System.out.println("Menu from Restaurant Service: " + response);

        return repo.save(order);
    }
}
