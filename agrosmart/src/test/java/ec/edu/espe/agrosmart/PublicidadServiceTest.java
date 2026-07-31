package ec.edu.espe.agrosmart;

import ec.edu.espe.agrosmart.repository.ProductoRepository;
import ec.edu.espe.agrosmart.service.AgroSmartAIService;
import ec.edu.espe.agrosmart.service.ProductoService;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;
import static org.mockito.Mockito.*;

class PublicidadServiceTest {

    @Test
    void generarPublicidad_cuandoProveedorFunciona_devuelveTexto(){
        // Arrange
        AgroSmartAIService ia =
                mock(AgroSmartAIService.class);

        when(ia.generarPublicidad(
                "Cacao",
                "exportadores"
        ))
                .thenReturn("Compra cacao premium");

        ProductoService service =
                new ProductoService(
                        mock(ProductoRepository.class),
                        ia
                );

        // Act + Assert
        StepVerifier.create(
                        service.generarPublicidad(
                                "Cacao",
                                "exportadores"
                        )
                )
                .expectNext("Compra cacao premium")
                .verifyComplete();

    }

    @Test
    void generarPublicidad_cuandoProveedorFalla_emiteMensajeRespaldo(){


        // Arrange
        AgroSmartAIService ia =
                mock(AgroSmartAIService.class);

        when(ia.generarPublicidad(any(), any()))
                .thenThrow(
                        new RuntimeException("429 Too Many Requests")
                );

        ProductoService service =
                new ProductoService(
                        mock(ProductoRepository.class),
                        ia
                );

        // Act + Assert
        StepVerifier.create(
                        service.generarPublicidad(
                                "Cacao",
                                "exportadores"
                        )
                )
                .expectNextMatches(
                        texto -> texto.contains("no disponible")
                )
                .verifyComplete();
    }
}