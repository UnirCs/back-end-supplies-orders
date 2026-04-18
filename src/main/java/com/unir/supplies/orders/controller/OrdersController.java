package com.unir.supplies.orders.controller;

import com.unir.supplies.orders.controller.model.CreateOrderRequestDto;
import com.unir.supplies.orders.controller.model.CreateOrderResponseDto;
import com.unir.supplies.orders.controller.model.GetOrdersResponseDto;
import com.unir.supplies.orders.service.CreateOrdersService;
import com.unir.supplies.orders.service.GetOrdersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
public class OrdersController {

    private final CreateOrdersService createOrdersService;
    private final GetOrdersService getOrdersService;

    @GetMapping("orders")
    public ResponseEntity<GetOrdersResponseDto> getRecentOrders() {
        return ResponseEntity.ok(getOrdersService.getRecentOrders());
    }

    @PostMapping("orders")
    public ResponseEntity<CreateOrderResponseDto> createOrder(@RequestBody CreateOrderRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(createOrdersService.createOrder(request));
    }
}
