package me.enset.bdccensetspringmvc;

import me.enset.bdccensetspringmvc.entities.Product;
import me.enset.bdccensetspringmvc.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void shouldSaveAndFindProduct() {
        Product product = Product.builder()
                .name("Keyboard")
                .price(300)
                .quantity(5)
                .build();

        Product savedProduct = productRepository.save(product);

        assertThat(savedProduct.getId()).isNotNull();
        assertThat(productRepository.findById(savedProduct.getId())).isPresent();
    }

    @Test
    void shouldReturnAllProducts() {
        productRepository.save(Product.builder()
                .name("Monitor")
                .price(1500)
                .quantity(3)
                .build());

        assertThat(productRepository.findAll()).hasSize(1);
    }
}
