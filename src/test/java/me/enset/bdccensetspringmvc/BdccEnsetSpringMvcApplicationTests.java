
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
                .name("Monitor")
                .price(1500)
                .quantity(3)
                .build();

        Product savedProduct = productRepository.save(product);

        assertThat(savedProduct.getId()).isNotNull();

        Product foundProduct = productRepository
                .findById(savedProduct.getId())
                .orElseThrow();

        assertThat(foundProduct.getName()).isEqualTo("Monitor");
    }

    @Test
    void shouldReturnAllProducts() {

        productRepository.save(Product.builder()
                .name("Monitor")
                .price(1500)
                .quantity(3)
                .build());

        productRepository.save(Product.builder()
                .name("Keyboard")
                .price(300)
                .quantity(10)
                .build());

        assertThat(productRepository.findAll()).hasSize(2);
    }
}
