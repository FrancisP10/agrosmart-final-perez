package ec.edu.espe.agrosmart;

import ec.edu.espe.agrosmart.entity.ProductoEntity;
import ec.edu.espe.agrosmart.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.math.BigDecimal;

@SpringBootApplication
public class AgrosmartApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgrosmartApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(ProductoRepository repository) {
        return args -> {

            if (repository.count() == 0) {

                // Producto válido 1
                ProductoEntity p1 = new ProductoEntity();
                p1.setNombreProducto("Quinua Blanca Andina");
                p1.setPrecioUsd(new BigDecimal("4.50"));
                p1.setStockKg(100);
                p1.setCategoria("Quinua");
                p1.setCorreosNotificacion("ventas@agrosmart.com");

                // Producto válido 2
                ProductoEntity p2 = new ProductoEntity();
                p2.setNombreProducto("Quinua Roja Premium");
                p2.setPrecioUsd(new BigDecimal("5.20"));
                p2.setStockKg(80);
                p2.setCategoria("Quinua");
                p2.setCorreosNotificacion("cliente@agrosmart.com");

                // Producto válido 3
                ProductoEntity p3 = new ProductoEntity();
                p3.setNombreProducto("Quinua Negra Orgánica");
                p3.setPrecioUsd(new BigDecimal("6.00"));
                p3.setStockKg(60);
                p3.setCategoria("Quinua");
                p3.setCorreosNotificacion("info@agrosmart.com");

                // Producto inválido 1 (precio 0)
                ProductoEntity p4 = new ProductoEntity();
                p4.setNombreProducto("Quinua Precio Cero");
                p4.setPrecioUsd(new BigDecimal("0.00"));
                p4.setStockKg(50);
                p4.setCategoria("Quinua");
                p4.setCorreosNotificacion("");

                // Producto inválido 2 (correos vacíos)
                ProductoEntity p5 = new ProductoEntity();
                p5.setNombreProducto("Quinua Sin Correos");
                p5.setPrecioUsd(new BigDecimal("3.00"));
                p5.setStockKg(40);
                p5.setCategoria("Quinua");
                p5.setCorreosNotificacion("");

                repository.save(p1);
                repository.save(p2);
                repository.save(p3);
                repository.save(p4);
                repository.save(p5);

                System.out.println("Datos de prueba AgroSmart insertados correctamente");
            }
        };
    }
}