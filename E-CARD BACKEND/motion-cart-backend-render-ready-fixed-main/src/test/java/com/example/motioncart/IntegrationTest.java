package com.example.motioncart;

import com.example.motioncart.entity.Product;
import com.example.motioncart.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class IntegrationTest {
    @Autowired
    private ProductRepository productRepository;

    @Test
    public void testH2SaveAndFind(){
        Product p = Product.builder().name("IT Product").description("it").price(9.9).stock(10).build();
        productRepository.save(p);
        assertThat(productRepository.findById(p.getId())).isPresent();
    }
}
