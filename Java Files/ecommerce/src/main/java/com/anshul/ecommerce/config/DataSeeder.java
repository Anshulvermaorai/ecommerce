package com.anshul.ecommerce.config;

import com.anshul.ecommerce.model.Product;
import com.anshul.ecommerce.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {
            // Check if data already exists to avoid duplicates
            if (repository.count() == 0) {
                System.out.println("🌱 Seeding Database with E-Commerce Products...");

                Product p1 = new Product();
                p1.setName("iPhone 15 Pro");
                p1.setDescription("Titanium design, A17 Pro chip.");
                p1.setPrice(134900.00);
                p1.setStock(50);

                Product p2 = new Product();
                p2.setName("Sony WH-1000XM5");
                p2.setDescription("Industry-leading noise canceling headphones.");
                p2.setPrice(29990.00);
                p2.setStock(100);

                Product p3 = new Product();
                p3.setName("Samsung Odyssey G7");
                p3.setDescription("32-inch Curved Gaming Monitor.");
                p3.setPrice(45500.00);
                p3.setStock(20);

                repository.saveAll(List.of(p1, p2, p3));
                System.out.println("✅ Database Seeded Successfully!");
            } else {
                System.out.println("✨ Database already has data. Skipping seeding.");
            }
        };
    }
}