package ru.synergy.db.internetshop.application.command;

import ru.synergy.db.internetshop.application.command.product.AdjustProductStockCommand;
import ru.synergy.db.internetshop.application.command.product.CreateProductCommand;
import ru.synergy.db.internetshop.application.command.product.UpdateProductPriceCommand;
import ru.synergy.db.internetshop.domain.product.Product;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryProductRepository;

public class ProductCommandHandler {
    private final InMemoryProductRepository productRepository;

    public ProductCommandHandler(InMemoryProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void handle(CreateProductCommand command) {
        Product product = new Product(
                command.getProductId(),
                command.getName(),
                command.getPrice(),
                command.getInitialStock()
        );
        productRepository.save(product);
    }

    public void handle(UpdateProductPriceCommand command) {
        Product product = productRepository.findById(command.getProductId())
                .orElseThrow(() -> new IllegalStateException("Product not found: " + command.getProductId()));
        product.changePrice(command.getNewPrice());
        productRepository.save(product);
    }

    public void handle(AdjustProductStockCommand command) {
        Product product = productRepository.findById(command.getProductId())
                .orElseThrow(() -> new IllegalStateException("Product not found: " + command.getProductId()));
        product.adjustStock(command.getDelta());
        productRepository.save(product);
    }
}
