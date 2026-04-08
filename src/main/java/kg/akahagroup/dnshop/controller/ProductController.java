package kg.akahagroup.dnshop.controller;

import org.springframework.ui.Model;
import kg.akahagroup.dnshop.service.CartService;
import kg.akahagroup.dnshop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProductController {

    private final ProductService productService;
    private final CartService cartService;

    public ProductController(ProductService productService, CartService cartService) {
        this.productService = productService;
        this.cartService = cartService;
    }

    @GetMapping("/")
    public String showProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "products";
    }

    @GetMapping("/product/{id}")
    public String showProduct(Model model, @PathVariable("id") Long productId) {
        model.addAttribute("product", productService.getProductById(productId));
        return "product";
    }
}
