package com.example.orderservice.service;

import com.example.orderservice.dto.*;
import com.example.orderservice.dto.converter.ClientConverter;
import com.example.orderservice.dto.converter.OrderConverter;
import com.example.orderservice.feign.NotificationClient;
import com.example.orderservice.feign.PaymentClient;
import com.example.orderservice.feign.ProductClient;
import com.example.orderservice.model.Order;
import com.example.orderservice.model.OrderItem;
import com.example.orderservice.model.OrderStatus;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService implements IOrderService , CommandLineRunner {
    //@Autowired
//    private final OrderRepository orderRepository;
//    private final ClientService clientService;
//
//    public OrderService(ClientService clientService , OrderRepository orderRepository) {
//        this.clientService = clientService;
//        this.orderRepository = orderRepository;
//    }
    private final ProductClient productClient;
    private final PaymentClient paymentClient;
    private final NotificationClient notificationClient;
    private final OrderRepository orderRepository;
    private final ClientService clientService;

    public OrderService(ProductClient productClient,
                        PaymentClient paymentClient,
                        NotificationClient notificationClient,
                        OrderRepository orderRepository,
                        ClientService clientService) {
        this.productClient = productClient;
        this.paymentClient = paymentClient;
        this.notificationClient = notificationClient;
        this.orderRepository = orderRepository;
        this.clientService = clientService;
    }

    @Override
    public String createOrder(ClientDto client, List<OrderItem> productIds) {
        if (productIds.isEmpty()) {
            throw new RuntimeException("array vide ");
        }
//        List<OrderItem> items = new ArrayList<>();
//
//        items.add(new OrderItem(1L, 2));
//        items.add(new OrderItem(5L, 1));

        double total = 0;
        for ( OrderItem orderItem : productIds) {
            ProductDto product = productClient.getProduct(orderItem.getProductId());
            if (product.getStock()< orderItem.getQuantity()) {
                throw new RuntimeException("quantite insuffisant");
            }
            System.out.println("####################");
            System.out.println(product.getPrice());
            System.out.println("####################");
            total += product.getPrice() * orderItem.getQuantity();
        }


        clientService.saveClient(client);
        Order order = new Order();
        order.setClient(ClientConverter.toModel(client));
        order.setProductIds(productIds);
        order.setTotal(total);
        order.setStatus(OrderStatus.PENDING);
        orderRepository.save(order);

        PaymentResponse res = paymentClient.pay(new PaymentRequest(total, order.getId()));

        String message = res.getStatus().equals("SUCCESS") ? "SUCCESS" : "FAILED";
        updateStatus(order.getId(), OrderStatus.valueOf(message));
        notificationClient.sendNotification(new NotificationRequest(client.getEmail(),message,order.getId(),total,client.getNom()+" "+client.getPrenom()));
        return "SUCCESS";
    }

    @Override
    public List<OrderDto> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return OrderConverter.toListDto(orders);
    }

    @Override
    public void updateStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.getById(orderId);
        if (order == null) {
            throw new RuntimeException("Order not found");
        }
        order.setStatus(status);
        orderRepository.save(order);

    }

    @Override
    public OrderDto getOrderById(Long orderId) {
        Order order = orderRepository.getById(orderId);
        return OrderConverter.toDto(order);
    }

    @Override
    public void deleteOrderById(Long orderId) {
        orderRepository.deleteById(orderId);
    }

    @Override
    public void run(String... args) throws Exception{
        orderRepository.deleteAll();
    }
}
