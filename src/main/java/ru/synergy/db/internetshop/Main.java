package ru.synergy.db.internetshop;

import ru.synergy.db.internetshop.application.command.CartCommandHandler;
import ru.synergy.db.internetshop.application.command.OrderCommandHandler;
import ru.synergy.db.internetshop.application.command.ProductCommandHandler;
import ru.synergy.db.internetshop.application.command.cart.AddCartItemCommand;
import ru.synergy.db.internetshop.application.command.cart.CreateCartCommand;
import ru.synergy.db.internetshop.application.command.order.ChangeOrderStatusCommand;
import ru.synergy.db.internetshop.application.command.order.PlaceOrderCommand;
import ru.synergy.db.internetshop.application.command.product.AdjustProductStockCommand;
import ru.synergy.db.internetshop.application.command.product.CreateProductCommand;
import ru.synergy.db.internetshop.application.command.product.UpdateProductPriceCommand;
import ru.synergy.db.internetshop.application.query.CartQueryHandler;
import ru.synergy.db.internetshop.application.query.OrderQueryHandler;
import ru.synergy.db.internetshop.application.query.ProductQueryHandler;
import ru.synergy.db.internetshop.application.query.cart.GetCartQuery;
import ru.synergy.db.internetshop.application.query.order.GetOrdersByCustomerQuery;
import ru.synergy.db.internetshop.application.query.product.GetProductQuery;
import ru.synergy.db.internetshop.application.query.projection.CartProjection;
import ru.synergy.db.internetshop.application.query.projection.OrderProjection;
import ru.synergy.db.internetshop.application.query.projection.ProductProjection;
import ru.synergy.db.internetshop.application.service.CustomerApplicationService;
import ru.synergy.db.internetshop.domain.customer.Customer;
import ru.synergy.db.internetshop.domain.customer.User;
import ru.synergy.db.internetshop.domain.order.OrderStatus;
import ru.synergy.db.internetshop.infrastructure.events.InMemoryEventStore;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryCartRepository;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryCustomerRepository;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryOrderRepository;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryProductRepository;

import java.math.BigDecimal;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        InMemoryEventStore eventStore = new InMemoryEventStore();

        ProductProjection productProjection = new ProductProjection();
        CartProjection cartProjection = new CartProjection();
        OrderProjection orderProjection = new OrderProjection();
        eventStore.subscribe(productProjection);
        eventStore.subscribe(cartProjection);
        eventStore.subscribe(orderProjection);

        InMemoryProductRepository productRepository = new InMemoryProductRepository(eventStore);
        InMemoryCartRepository cartRepository = new InMemoryCartRepository(eventStore);
        InMemoryOrderRepository orderRepository = new InMemoryOrderRepository(eventStore);
        InMemoryCustomerRepository customerRepository = new InMemoryCustomerRepository();

        ProductCommandHandler productCommands = new ProductCommandHandler(productRepository);
        CartCommandHandler cartCommands = new CartCommandHandler(cartRepository);
        OrderCommandHandler orderCommands = new OrderCommandHandler(orderRepository, cartRepository);

        ProductQueryHandler productQueries = new ProductQueryHandler(productProjection);
        CartQueryHandler cartQueries = new CartQueryHandler(cartProjection);
        OrderQueryHandler orderQueries = new OrderQueryHandler(orderProjection);

        CustomerApplicationService customerService = new CustomerApplicationService(customerRepository);

        String customerId = "cust-" + UUID.randomUUID();
        String productId = "prod-" + UUID.randomUUID();
        String cartId = "cart-" + UUID.randomUUID();
        String orderId = "order-" + UUID.randomUUID();

        Customer customer = new Customer(customerId, new User("user-1", "Bogdan Student", "bogdan@example.com"));
        customerRepository.save(customer);

        productCommands.handle(new CreateProductCommand(productId, "Gaming Mouse", BigDecimal.valueOf(3500), 20));
        productCommands.handle(new UpdateProductPriceCommand(productId, BigDecimal.valueOf(3300)));
        productCommands.handle(new AdjustProductStockCommand(productId, -2));

        cartCommands.handle(new CreateCartCommand(cartId, customerId));
        customerService.assignCart(customerId, cartId);
        cartCommands.handle(new AddCartItemCommand(cartId, productId, 2, BigDecimal.valueOf(3300)));

        orderCommands.handle(new PlaceOrderCommand(orderId, customerId, cartId));
        customerService.registerOrder(customerId, orderId);
        orderCommands.handle(new ChangeOrderStatusCommand(orderId, OrderStatus.PAID));

        var productView = productQueries.handle(new GetProductQuery(productId));
        var cartView = cartQueries.handle(new GetCartQuery(cartId));
        var orders = orderQueries.handle(new GetOrdersByCustomerQuery(customerId));
        var customerView = customerRepository.findById(customerId).orElseThrow();

        System.out.println("=== DDD + CQRS + Event Sourcing demo ===");
        System.out.println("Product: " + productView.getName() + ", price=" + productView.getPrice() + ", stock=" + productView.getStock());
        System.out.println("Customer cart id: " + customerView.getCartId());
        System.out.println("Cart items after checkout: " + cartView.getItems().size());
        System.out.println("Customer orders in history: " + customerView.getOrderHistory().size());
        System.out.println("Orders in read model: " + orders.size() + ", latest status=" + orders.get(0).getStatus());
    }
}
