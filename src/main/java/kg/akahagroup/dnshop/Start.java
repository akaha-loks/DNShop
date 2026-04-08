package kg.akahagroup.dnshop;

import kg.akahagroup.dnshop.model.Cart;
import kg.akahagroup.dnshop.model.Product;
import kg.akahagroup.dnshop.repository.CartRepository;
import kg.akahagroup.dnshop.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Start implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CartRepository cartRepository;

    public Start(ProductRepository productRepository,
                 CartRepository cartRepository) {
        this.productRepository = productRepository;
        this.cartRepository = cartRepository;
    }

    @Override
    public void run(String... args) {

        if (productRepository.count() == 0) {
            Product product1 = new Product();
            product1.setName("Смартфон Samsung Galaxy S23");
            product1.setPrice(95000.0);

            Product product2 = new Product();
            product2.setName("Ноутбук ASUS ROG");
            product2.setPrice(120000.0);

            productRepository.save(product1);
            productRepository.save(product2);

            System.out.println("Добавлены товары");
        }

        if (cartRepository.count() == 0) {
            Cart cart = new Cart();
            cartRepository.save(cart);

            System.out.println("Создана корзина");
        }
    }
}