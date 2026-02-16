package com.kodewala.Order_service.service;

import com.kodewala.Order_service.dto.*;
import com.kodewala.Order_service.entity.Order;
import com.kodewala.Order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repository;

    public OrderServiceImpl(OrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public OrderResponse createOrder(OrderRequest request) {

        Order order = new Order();
        order.setStatus(request.getStatus());
        order.setItemName(request.getItemName());
        order.setPrice(request.getPrice());
        order.setQty(request.getQty());
        order.setDescription(request.getDescription());

        Order saved = repository.save(order);

        return mapToResponse(saved);
    }

    @Override
    public List<OrderResponse> getAllOrders() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse getOrderById(Long id) {

        Order order = repository.findById(id).orElse(null);

        return mapToResponse(order);
    }

    @Override
    public OrderResponse updateOrder(Long id, OrderRequest request) {

        Order order = repository.findById(id).orElse(null);

        if (order != null) {
            order.setStatus(request.getStatus());
            order.setItemName(request.getItemName());
            order.setPrice(request.getPrice());
            order.setQty(request.getQty());
            order.setDescription(request.getDescription());

            Order updated = repository.save(order);
            return mapToResponse(updated);
        }

        return null;
    }

    @Override
    public void deleteOrder(Long id) {
        repository.deleteById(id);
    }

    private OrderResponse mapToResponse(Order order) {

        if (order == null) return null;

        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getOrderId());
        response.setStatus(order.getStatus());
        response.setItemName(order.getItemName());
        response.setPrice(order.getPrice());
        response.setQty(order.getQty());
        response.setDescription(order.getDescription());

        return response;
    }
}