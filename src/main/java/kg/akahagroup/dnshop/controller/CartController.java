package kg.akahagroup.dnshop.controller;

import kg.akahagroup.dnshop.service.CartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/cart")
    public String showCart(Model model){
        Long cartId = 1L;

        model.addAttribute("cart", cartService.getCart(cartId));
        model.addAttribute("total", cartService.getTotalPrice(cartId));

        return "cart";
    }

    @PostMapping("/cart/add/{productId}")
    public String addToCart(@PathVariable Long productId) {
        Long cartId = 1L;

        cartService.addProduct(cartId, productId);

        return "redirect:/cart";
    }

    @PostMapping("/cart/remove/{productId}")
    public String removeFromCart(@PathVariable Long productId) {
        Long cartId = 1L;

        cartService.removeProduct(cartId, productId);

        return "redirect:/cart";
    }
}
