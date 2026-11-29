package me.enset.bdccensetspringmvc.web;

import jakarta.validation.Valid;
import me.enset.bdccensetspringmvc.entities.Product;
import me.enset.bdccensetspringmvc.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping({"/", "/index"})
    public String index(@RequestParam(defaultValue = "") String keyword, Model model) {
        List<Product> products = keyword.isBlank()
                ? productRepository.findAll()
                : productRepository.findByNameContainingIgnoreCase(keyword);

        model.addAttribute("productList", products);
        model.addAttribute("keyword", keyword);
        return "products";
    }

    @PostMapping("/admin/delete")
    public String deleteProduct(@RequestParam("id") Long id,
                                RedirectAttributes redirectAttributes) {
        productRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Le produit a été supprimé.");
        return "redirect:/index";
    }

    @GetMapping("/products/new")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "new-product";
    }

    @PostMapping("/products")
    public String saveProduct(@Valid @ModelAttribute("product") Product product,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "new-product";
        }

        productRepository.save(product);
        redirectAttributes.addFlashAttribute("successMessage", "Le produit a été ajouté.");
        return "redirect:/index";
    }

    @GetMapping("/products/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Product product = findProductOr404(id);
        model.addAttribute("product", product);
        return "edit-product";
    }

    @PostMapping("/products/update/{id}")
    public String updateProduct(@PathVariable Long id,
                                @Valid @ModelAttribute("product") Product formProduct,
                                BindingResult bindingResult,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            formProduct.setId(id);
            return "edit-product";
        }

        Product existingProduct = findProductOr404(id);
        existingProduct.setName(formProduct.getName());
        existingProduct.setPrice(formProduct.getPrice());
        existingProduct.setQuantity(formProduct.getQuantity());

        productRepository.save(existingProduct);
        redirectAttributes.addFlashAttribute("successMessage", "Le produit a été modifié.");
        return "redirect:/index";
    }

    private Product findProductOr404(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Produit introuvable"));
    }
}
