package ec.edu.espe.agrosmart;
import static org.junit.jupiter.api.Assertions.*;
        import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import ec.edu.espe.agrosmart.domain.Producto;
import org.junit.jupiter.api.Test;

class ProductoTest {
    @Test
    void getDatos_alCrearProducto_debeMantenerValores() {

        // Arrange
        List<String> correos = new ArrayList<>();
        correos.add("ventas@agrosmart.ec");

        Producto producto = new Producto(
                1L,
                "Cacao fino",
                "Cacao",
                new BigDecimal("120.50"),
                correos
        );
        // Act + Assert
        assertEquals(1L, producto.getId());
        assertEquals("Cacao fino", producto.getNombre());
        assertEquals("Cacao", producto.getCategoria());
        assertEquals(new BigDecimal("120.50"), producto.getPrecioUsd());
    }

    @Test
    void getCorreosNotificacion_alMutarListaOriginal_noDebeAfectarAlProducto() {
        // Arrange
        List<String> correos = new ArrayList<>();
        correos.add("ventas@agrosmart.ec");
        Producto producto = new Producto(
                1L,
                "Cacao fino",
                "Cacao",
                new BigDecimal("120.50"),
                correos
        );
        // Act
        correos.add("intruso@mail.com");

        // Assert
        assertEquals(1, producto.getCorreosNotificacion().size());
        assertNotSame(correos, producto.getCorreosNotificacion());
    }

    @Test
    void getCorreosNotificacion_alModificarGetter_debeSerInmodificable() {

        // Arrange
        Producto producto = new Producto(
                1L,
                "Cacao fino",
                "Cacao",
                new BigDecimal("120.50"),
                List.of("ventas@agrosmart.ec")
        );

        // Act + Assert
        List<String> salida = producto.getCorreosNotificacion();
        assertThrows(
                UnsupportedOperationException.class,
                () -> salida.add("nuevo@mail.com")
        );
    }
}