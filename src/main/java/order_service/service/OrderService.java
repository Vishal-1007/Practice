package order_service.service;

import order_service.dto.CreateOrderRequest;
import order_service.dto.OrderResponse;
import order_service.entity.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest req, String key);

    OrderResponse getOrder(Long id);

    Page<OrderResponse> getOrders(OrderStatus status, Pageable pageable);

    OrderResponse cancelOrder(Long id);
}