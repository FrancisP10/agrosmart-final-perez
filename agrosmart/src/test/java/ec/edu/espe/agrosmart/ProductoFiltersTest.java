package ec.edu.espe.agrosmart;
import static org.junit.jupiter.api.Assertions.*;
        import java.math.BigDecimal;
import java.util.List;
import ec.edu.espe.agrosmart.domain.Producto;
import ec.edu.espe.agrosmart.domain.ProductoFilters;
import org.junit.jupiter.api.Test;

class ProductoFiltersTest {

    @Test
    void isValid_conPrecioPositivoYCorrreo_debeSerTrue() {

        // Arrange
        Producto producto = new Producto(
                1L,
                "Cacao",
                "Agricola",
                new BigDecimal("10.50"),
                List.of("ventas@agrosmart.ec")
        );

        // Act
        boolean resultado = ProductoFilters.IS_VALID.test(producto);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void isValid_conPrecioCero_debeSerFalse() {

        // Arrange
        Producto producto = new Producto(
                1L,
                "Cacao",
                "Agricola",
                BigDecimal.ZERO,
                List.of("ventas@agrosmart.ec")
        );

        // Act
        boolean resultado = ProductoFilters.IS_VALID.test(producto);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void isValid_sinCorreos_debeSerFalse() {

        // Arrange
        Producto producto = new Producto(
                1L,
                "Cacao",
                "Agricola",
                new BigDecimal("10.50"),
                List.of()
        );

        // Act
        boolean resultado = ProductoFilters.IS_VALID.test(producto);

        // Assert
        assertFalse(resultado);
    }
}