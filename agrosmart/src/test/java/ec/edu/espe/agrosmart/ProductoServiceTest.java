package ec.edu.espe.agrosmart;

import ec.edu.espe.agrosmart.entity.ProductoEntity;
import ec.edu.espe.agrosmart.exception.ProductoNoEncontradoException;
import ec.edu.espe.agrosmart.repository.ProductoRepository;
import ec.edu.espe.agrosmart.service.ProductoService;
import ec.edu.espe.agrosmart.service.AgroSmartAIService;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.*;

class ProductoServiceTest {

    @Test
    void buscarPorId_idInexistente_debeLanzarProductoNoEncontradoException() {

        // Arrange
        ProductoRepository repo = mock(ProductoRepository.class);
        AgroSmartAIService ia = mock(AgroSmartAIService.class);

        when(repo.findById(999L))
                .thenReturn(Optional.empty());

        ProductoService service =
                new ProductoService(repo, ia);

        // Act + Assert
        StepVerifier.create(service.buscarPorId(999L))
                .expectError(ProductoNoEncontradoException.class)
                .verify();
    }

    @Test
    void obtenerProductosComercializables_conTresValidos_debeEmitirTresProductos() {
        // Arrange
        ProductoRepository repo = mock(ProductoRepository.class);
        AgroSmartAIService ia = mock(AgroSmartAIService.class);

        ProductoEntity p1 = crearProductoEntity(1L);
        ProductoEntity p2 = crearProductoEntity(2L);
        ProductoEntity p3 = crearProductoEntity(3L);

        when(repo.findAll())
                .thenReturn(List.of(
                        p1,
                        p2,
                        p3
                ));

        ProductoService service =
                new ProductoService(repo, ia);

        // Act + Assert
        StepVerifier.create(service.obtenerProductosComercializables())
                .expectNextCount(3)
                .verifyComplete();
    }

    private ProductoEntity crearProductoEntity(Long id){
        ProductoEntity producto = new ProductoEntity();
        producto.setIdProducto(id);
        producto.setNombreProducto("Cacao fino de aroma");
        producto.setCategoria("Cacao");
        producto.setPrecioUsd(new BigDecimal("120.50"));
        producto.setStockKg(100);
        producto.setCorreosNotificacion("ventas@agrosmart.ec");
        return producto;
    }
}