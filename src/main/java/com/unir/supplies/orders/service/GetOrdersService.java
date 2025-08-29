package com.unir.supplies.orders.service;

import com.unir.supplies.orders.controller.model.GetOrdersResponseDto;
import com.unir.supplies.orders.controller.model.PurchasedItem;
import com.unir.supplies.orders.controller.model.RecentOrder;
import com.unir.supplies.orders.facade.SuppliesCatalogueFacade;
import com.unir.supplies.orders.facade.model.SupplyDto;
import com.unir.supplies.orders.repository.OrderJpaRepository;
import com.unir.supplies.orders.repository.model.Order;
import com.unir.supplies.orders.repository.model.OrderItem;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetOrdersService {

    private final OrderJpaRepository orderJpaRepository;
    private final SuppliesCatalogueFacade suppliesCatalogueFacade;

    @Transactional(readOnly = true)
    public GetOrdersResponseDto getRecentOrders() {
        List<Order> recentOrders = orderJpaRepository.findByOwnerIdOrderByOrderDateDesc(1, Limit.of(5)); // Se debera obtener de contexto de seguridad
        return GetOrdersResponseDto.builder()
                .recentOrders(recentOrders.stream().map(this::getRecentOrder).toList())
                .build();
    }

    private RecentOrder getRecentOrder(Order order) {
        List<OrderItem> orderItems = order.getOrderItems();
        List<PurchasedItem> purchasedItems = orderItems.stream().map(this::getSupplyData).toList();
        return RecentOrder.builder()
                .id(order.getName())
                .status(order.getStatus().name())
                .total(order.getTotal().doubleValue())
                .date(order.getOrderDate().toLocalDate().toString())
                .comment(order.getComment())
                .items(purchasedItems)
                .build();
    }

    private PurchasedItem getSupplyData(OrderItem orderItem) {
        SupplyDto supply = suppliesCatalogueFacade.getSupply(orderItem.getIdCatalogue());
        return PurchasedItem.builder()
                .name(supply.getName())
                .price(supply.getPrice().doubleValue())
                .quantity(orderItem.getQuantity())
                .build();
    }
}
