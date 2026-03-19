package order_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import order_service.dto.CreateOrderRequest;
import order_service.dto.OrderResponse;
import order_service.entity.OrderStatus;
import order_service.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping("/create")
    public ResponseEntity<OrderResponse> create(
            @Valid @RequestBody CreateOrderRequest req,
            @RequestHeader(value = "Idempotency-Key", required = false) String key) {

        return new ResponseEntity<>(service.createOrder(req, key), HttpStatus.CREATED);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<OrderResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrder(id));
    }

    @GetMapping("/getAll")
    public ResponseEntity<Page<OrderResponse>> getAll(
            @RequestParam(required = false) OrderStatus status,
            Pageable pageable) {

        return ResponseEntity.ok(service.getOrders(status, pageable));
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<OrderResponse> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelOrder(id));
    }
}