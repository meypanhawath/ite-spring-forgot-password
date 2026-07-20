package co.istad.productapi.restcontrollers;

import co.istad.productapi.dto.order.CreateOrderRequest;
import co.istad.productapi.dto.order.OrderResponse;
import co.istad.productapi.service.OrderService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/orders")
public class OrderRestController {
    private final OrderService orderService;
    @GetMapping
    public List<OrderResponse> getOrders() {
        return orderService.getAllOrders();
    }
    @PostMapping
    public OrderResponse createOrder(@RequestBody CreateOrderRequest request){
        return orderService.createOrder(request);
    }



}
