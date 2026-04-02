package kg.akahagroup.dnshop.controller;

import kg.akahagroup.dnshop.service.CartService;
import org.springframework.stereotype.Controller;

@Controller
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }


}
