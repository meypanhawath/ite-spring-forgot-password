package co.istad.productapi.service.impl;

import co.istad.productapi.dto.order.CreateOrderRequest;
import co.istad.productapi.dto.order.OrderItemResponse;
import co.istad.productapi.dto.order.OrderResponse;
import co.istad.productapi.entity.Order;
import co.istad.productapi.entity.OrderLine;
import co.istad.productapi.entity.OrderStatus;
import co.istad.productapi.mapper.OrderMapper;
import co.istad.productapi.repository.OrderRepository;
import co.istad.productapi.repository.ProductRepository;
import co.istad.productapi.repository.UserRepository;
import co.istad.productapi.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;


    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {

        Order order = orderMapper.toOrderEntity(request);
        order.setOrderedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);


        var customer = userRepository.findById(request.customerId())
                .orElseThrow(()->new NoSuchElementException("Customer with id ="+request.customerId()+" not found!"));
        order.setCustomer(customer);


        var orderLines = request.items().stream()
                .map(item-> {

                    var product = productRepository.findById(item.productId())
                            .orElseThrow(()-> new NoSuchElementException("Product with id ="+item.productId()+" not found!"));

                            if(!product.getIsAvailable())
                        throw new NoSuchElementException("Product with id ="+item.productId()+" not available!");



                    product.setQty(product.getQty()- item.qty());
                    var orderLine = new OrderLine();
                        orderLine.setProduct(product);
                        orderLine.setUnitPrice(product.getPrice());
                        orderLine.setQty(item.qty());
                        orderLine.setOrder(order);
                    return orderLine;
                }

                ).toList();

            order.setItems(orderLines);

        BigDecimal discount = request.discount()==null ?
                                BigDecimal.ZERO :
                            request.discount();







        Order savedOrder = orderRepository.save(order);






















        return orderMapper.toOrderResponse(savedOrder);
    }
    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream().map(orderMapper::toOrderResponse)
                .toList();
    }

    @Override
    public List<OrderResponse> getAllOrdersByCustomerId(Integer customerId) {
        return List.of();
    }
}
