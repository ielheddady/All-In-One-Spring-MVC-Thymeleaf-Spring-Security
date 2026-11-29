package me.enset.bdccensetspringmvc.web;

import me.enset.bdccensetspringmvc.entities.Product;
import me.enset.bdccensetspringmvc.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping({"/", "/index"})
    public String index(Model model) {
        model.addAttribute("productList", productRepository.findAll());
        return "products";
    }
}
