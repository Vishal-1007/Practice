package order_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import order_service.dto.CreateOrderRequest;
import order_service.dto.OrderResponse;
import order_service.entity.Order;
import order_service.entity.OrderStatus;
import order_service.exception.DuplicateOrderException;
import order_service.exception.InvalidOrderStateException;
import order_service.exception.OrderNotFoundException;
import order_service.mappers.OrderMapper;
import order_service.repository.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repo;

    @Override
    public OrderResponse createOrder(CreateOrderRequest req, String key) {
        log.info("Creating order for user {} and product {}", req.getUserId(), req.getProductId());

        if (key != null && repo.findByIdempotencyKey(key).isPresent()) {
            throw new DuplicateOrderException("Duplicate order request for idempotency key: " + key);
        }

        Order order = Order.builder()
                .userId(req.getUserId())
                .productId(req.getProductId())
                .quantity(req.getQuantity())
                .price(req.getPrice())
                .status(OrderStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .idempotencyKey(key)
                .build();

        return OrderMapper.toResponse(repo.save(order));
    }

    @Override
    public OrderResponse getOrder(Long id) {
        return repo.findById(id)
                .map(OrderMapper::toResponse)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id " + id));
    }

    @Override
    public Page<OrderResponse> getOrders(OrderStatus status, Pageable pageable) {
        Page<Order> page = (status != null)
                ? repo.findByStatus(status, pageable)
                : repo.findAll(pageable);

        return page.map(OrderMapper::toResponse);
    }

    @Override
    public OrderResponse cancelOrder(Long id) {
        Order order = repo.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id " + id));

        if (order.getStatus() == OrderStatus.COMPLETED) {
            throw new InvalidOrderStateException("Cannot cancel completed order with id " + id);
        }

        order.setStatus(OrderStatus.CANCELLED);
        return OrderMapper.toResponse(repo.save(order));
    }
}