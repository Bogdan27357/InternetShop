package ru.synergy.db.internetshop;

import org.junit.jupiter.api.Test;
import ru.synergy.db.internetshop.domain.cart.Cart;
import ru.synergy.db.internetshop.domain.customer.Customer;
import ru.synergy.db.internetshop.domain.customer.User;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DomainModelTest {
    @Test
    void cartIsLinkedToCustomerAndContainsProducts() {
        Customer customer = new Customer("customer-1", new User("user-1", "Ivan Petrov", "ivan@mail.com"));
        Cart cart = new Cart("cart-1", customer.getId());
        customer.assignCart(cart.getId());

        cart.addItem("product-1", 2, BigDecimal.valueOf(100));

        assertEquals("cart-1", customer.getCartId());
        assertEquals("customer-1", cart.getCustomerId());
        assertEquals(1, cart.getItems().size());
        assertEquals(2, cart.getItems().get("product-1").getQuantity());
    }
}
