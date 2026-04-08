package kg.akahagroup.dnshop.service;

import kg.akahagroup.dnshop.model.Cart;
import kg.akahagroup.dnshop.model.CartItem;
import kg.akahagroup.dnshop.model.Product;
import kg.akahagroup.dnshop.repository.CartRepository;
import kg.akahagroup.dnshop.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository,
                       ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public Cart getCart(Long id){
        return cartRepository.findById(id)
                .orElseThrow();
    }

    public void addProduct(Long cartId, Long productId){
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        Product product = productRepository.findById(productId)
                .orElseThrow();

        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(item.getQuantity() + 1);
                cartRepository.save(cart);
                return;
            }
        }

        CartItem newItem = new CartItem();
        newItem.setProduct(product);
        newItem.setQuantity(1);

        cart.getItems().add(newItem);

        cartRepository.save(cart);
    }

    public void removeProduct(Long cartId, Long productId){
        Cart cart = cartRepository.findById(cartId).orElseThrow();

        for (CartItem item : cart.getItems()) {
            if (item.getProduct().getId().equals(productId)) {

                if (item.getQuantity() > 1) {
                    item.setQuantity(item.getQuantity() - 1);
                } else {
                    cart.getItems().remove(item);
                }

                cartRepository.save(cart);
                return;
            }
        }
    }

    public double getTotalPrice(Long cartId){
        Cart cart = cartRepository.findById(cartId).orElseThrow();

        double total = 0;

        for (CartItem item : cart.getItems()){
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        return total;
    }


}
