package ru.synergy.db.internetshop;

import org.junit.jupiter.api.Test;
import ru.synergy.db.internetshop.application.command.CartCommandHandler;
import ru.synergy.db.internetshop.application.command.OrderCommandHandler;
import ru.synergy.db.internetshop.application.command.ProductCommandHandler;
import ru.synergy.db.internetshop.application.command.cart.AddCartItemCommand;
import ru.synergy.db.internetshop.application.command.cart.CreateCartCommand;
import ru.synergy.db.internetshop.application.command.order.ChangeOrderStatusCommand;
import ru.synergy.db.internetshop.application.command.order.PlaceOrderCommand;
import ru.synergy.db.internetshop.application.command.product.CreateProductCommand;
import ru.synergy.db.internetshop.application.query.CartQueryHandler;
import ru.synergy.db.internetshop.application.query.OrderQueryHandler;
import ru.synergy.db.internetshop.application.query.ProductQueryHandler;
import ru.synergy.db.internetshop.application.query.cart.GetCartQuery;
import ru.synergy.db.internetshop.application.query.order.GetOrdersByCustomerQuery;
import ru.synergy.db.internetshop.application.query.product.GetProductQuery;
import ru.synergy.db.internetshop.application.query.projection.CartProjection;
import ru.synergy.db.internetshop.application.query.projection.OrderProjection;
import ru.synergy.db.internetshop.application.query.projection.ProductProjection;
import ru.synergy.db.internetshop.domain.order.OrderStatus;
import ru.synergy.db.internetshop.infrastructure.events.InMemoryEventStore;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryCartRepository;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryOrderRepository;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryProductRepository;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CqrsIntegrationTest {
    @Test
    void projectionsProvideQueryAccessAfterCommands() {
        InMemoryEventStore eventStore = new InMemoryEventStore();
        ProductProjection productProjection = new ProductProjection();
        CartProjection cartProjection = new CartProjection();
        OrderProjection orderProjection = new OrderProjection();
        eventStore.subscribe(productProjection);
        eventStore.subscribe(cartProjection);
        eventStore.subscribe(orderProjection);

        ProductCommandHandler productHandler = new ProductCommandHandler(new InMemoryProductRepository(eventStore));
        CartCommandHandler cartHandler = new CartCommandHandler(new InMemoryCartRepository(eventStore));
        OrderCommandHandler orderHandler = new OrderCommandHandler(
                new InMemoryOrderRepository(eventStore),
                new InMemoryCartRepository(eventStore)
        );

        ProductQueryHandler productQueries = new ProductQueryHandler(productProjection);
        CartQueryHandler cartQueries = new CartQueryHandler(cartProjection);
        OrderQueryHandler orderQueries = new OrderQueryHandler(orderProjection);

        productHandler.handle(new CreateProductCommand("product-1", "Headphones", BigDecimal.valueOf(5000), 15));
        cartHandler.handle(new CreateCartCommand("cart-1", "customer-1"));
        cartHandler.handle(new AddCartItemCommand("cart-1", "product-1", 1, BigDecimal.valueOf(5000)));
        orderHandler.handle(new PlaceOrderCommand("order-1", "customer-1", "cart-1"));
        orderHandler.handle(new ChangeOrderStatusCommand("order-1", OrderStatus.SHIPPED));

        var product = productQueries.handle(new GetProductQuery("product-1"));
        var cart = cartQueries.handle(new GetCartQuery("cart-1"));
        var orders = orderQueries.handle(new GetOrdersByCustomerQuery("customer-1"));

        assertEquals("Headphones", product.getName());
        assertEquals(0, cart.getItems().size());
        assertEquals(1, orders.size());
        assertEquals(OrderStatus.SHIPPED, orders.get(0).getStatus());
    }
}
