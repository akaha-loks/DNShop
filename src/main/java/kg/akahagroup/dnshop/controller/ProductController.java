package kg.akahagroup.dnshop.controller;

import kg.akahagroup.dnshop.service.ProductService;
import org.springframework.stereotype.Controller;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


}
