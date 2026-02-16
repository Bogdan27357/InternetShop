package ru.synergy.db.internetshop.application.command;

import ru.synergy.db.internetshop.application.command.order.ChangeOrderStatusCommand;
import ru.synergy.db.internetshop.application.command.order.PlaceOrderCommand;
import ru.synergy.db.internetshop.domain.cart.Cart;
import ru.synergy.db.internetshop.domain.order.Order;
import ru.synergy.db.internetshop.domain.order.OrderItem;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryCartRepository;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryOrderRepository;

import java.util.List;

public class OrderCommandHandler {
    private final InMemoryOrderRepository orderRepository;
    private final InMemoryCartRepository cartRepository;

    public OrderCommandHandler(InMemoryOrderRepository orderRepository, InMemoryCartRepository cartRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
    }

    public void handle(PlaceOrderCommand command) {
        Cart cart = cartRepository.findById(command.getCartId())
                .orElseThrow(() -> new IllegalStateException("Cart not found: " + command.getCartId()));
        if (cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cannot place order from empty cart");
        }

        List<OrderItem> orderItems = cart.getItems().values().stream()
                .map(item -> new OrderItem(item.getProductId(), item.getQuantity(), item.getUnitPrice()))
                .toList();

        Order order = new Order(command.getOrderId(), command.getCustomerId(), orderItems);
        orderRepository.save(order);

        cart.clear();
        cartRepository.save(cart);
    }

    public void handle(ChangeOrderStatusCommand command) {
        Order order = orderRepository.findById(command.getOrderId())
                .orElseThrow(() -> new IllegalStateException("Order not found: " + command.getOrderId()));
        order.changeStatus(command.getStatus());
        orderRepository.save(order);
    }
}
