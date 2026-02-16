package ru.synergy.db.internetshop.application.command;

import ru.synergy.db.internetshop.application.command.cart.AddCartItemCommand;
import ru.synergy.db.internetshop.application.command.cart.ChangeCartItemQuantityCommand;
import ru.synergy.db.internetshop.application.command.cart.CreateCartCommand;
import ru.synergy.db.internetshop.domain.cart.Cart;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryCartRepository;

public class CartCommandHandler {
    private final InMemoryCartRepository cartRepository;

    public CartCommandHandler(InMemoryCartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public void handle(CreateCartCommand command) {
        Cart cart = new Cart(command.getCartId(), command.getCustomerId());
        cartRepository.save(cart);
    }

    public void handle(AddCartItemCommand command) {
        Cart cart = cartRepository.findById(command.getCartId())
                .orElseThrow(() -> new IllegalStateException("Cart not found: " + command.getCartId()));
        cart.addItem(command.getProductId(), command.getQuantity(), command.getUnitPrice());
        cartRepository.save(cart);
    }

    public void handle(ChangeCartItemQuantityCommand command) {
        Cart cart = cartRepository.findById(command.getCartId())
                .orElseThrow(() -> new IllegalStateException("Cart not found: " + command.getCartId()));
        cart.changeItemQuantity(command.getProductId(), command.getNewQuantity());
        cartRepository.save(cart);
    }
}
