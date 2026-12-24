
package tomcatt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class App extends SpringBootServletInitializer {

    // Required for external Tomcat deployment
    @Override
    protected SpringApplicationBuilder configure(
            SpringApplicationBuilder application) {
        return application.sources(App.class);
    }

    // Application entry point
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    // Insert sample products when the database is empty
    @Bean
    CommandLineRunner addSampleProducts(ProductRepository repository) {
        return args -> {

            if (repository.count() == 0) {

                repository.save(new Product(
                    "Wireless Headphones",
                    "Premium sound quality headphones",
                    1999,
                    "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500"
                ));

                repository.save(new Product(
                    "Smart Watch",
                    "Stylish smartwatch for everyday use",
                    2499,
                    "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500"
                ));

                repository.save(new Product(
                    "Running Shoes",
                    "Comfortable running shoes",
                    1499,
                    "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500"
                ));

                repository.save(new Product(
                    "Laptop",
                    "Powerful laptop for work and study",
                    45999,
                    "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500"
                ));

                repository.save(new Product(
                    "Camera",
                    "Capture your best moments",
                    25999,
                    "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=500"
                ));

                repository.save(new Product(
                    "Backpack",
                    "Modern travel and college backpack",
                    999,
                    "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500"
                ));
            }
        };
    }
}
