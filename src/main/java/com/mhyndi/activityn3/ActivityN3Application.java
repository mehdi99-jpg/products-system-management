package com.mhyndi.activityn3;

import com.mhyndi.activityn3.entity.Product;
import com.mhyndi.activityn3.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;

//@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
@SpringBootApplication
public class ActivityN3Application {

    public static void main(String[] args) {
        SpringApplication.run(ActivityN3Application.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                    .name("Computer")
                    .price(7600)
                    .quantity(34)
                    .build());
            productRepository.save(Product.builder()
                    .name("Printer")
                    .price(1600)
                    .quantity(134)
                    .build());
            productRepository.save(Product.builder()
                    .name("Smartphone")
                    .price(1600)
                    .quantity(34)
                    .build());
            productRepository.findAll().forEach(p -> {
                System.out.println(p.toString());
            });
        };
    }
}
