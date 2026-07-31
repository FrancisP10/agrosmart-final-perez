package ec.edu.espe.agrosmart.service;

import ec.edu.espe.agrosmart.domain.Producto;
import ec.edu.espe.agrosmart.domain.ProductoFilters;
import ec.edu.espe.agrosmart.exception.ProductoNoEncontradoException;
import ec.edu.espe.agrosmart.mapper.ProductoMapper;
import ec.edu.espe.agrosmart.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import java.math.BigDecimal;
import java.util.Collections;

@Service
public class ProductoService {
    private final ProductoRepository repository;
    private static final Producto PRODUCTO_GENERICO =
            new Producto(
                    0L,
                    "PRODUCTO GENERICO",
                    "QUINUA",
                    BigDecimal.ZERO,
                    Collections.emptyList()
            );

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public Flux<Producto> obtenerProductosComercializables() {
        return Mono.fromCallable(repository::findAll)

                // JPA/Hibernate es bloqueante.
                // boundedElastic mueve la consulta fuera del hilo event-loop de Netty.
                .subscribeOn(Schedulers.boundedElastic())

                // Convierte la lista obtenida de la BD en un flujo reactivo.
                .flatMapMany(Flux::fromIterable)

                // Convierte entidad Hibernate a objeto de dominio inmutable.
                .map(ProductoMapper::toDominio)

                // Genera un nuevo Producto con nombre en mayúsculas sin modificar el original.
                .map(ProductoFilters.A_MAYUSCULAS)

                // Solo permite productos con precio mayor a cero y correos configurados.
                .filter(ProductoFilters.IS_VALID)

                // Registro de trazabilidad sin modificar el producto.
                .doOnNext(ProductoFilters.LOG_PRODUCTO)

                // Si ningún producto pasa el filtro devuelve un producto genérico.
                .defaultIfEmpty(PRODUCTO_GENERICO);
    }

    public Mono<Producto> buscarPorId(Long id) {
        return Mono.fromCallable(() -> repository.findById(id))

                // La consulta JPA se ejecuta fuera del event loop.
                .subscribeOn(Schedulers.boundedElastic())

                // Optional vacío se transforma en Mono vacío.
                .flatMap(Mono::justOrEmpty)

                // Convierte entidad en modelo inmutable.
                .map(ProductoMapper::toDominio)

                // Si no existe, mantiene el flujo reactivo con un error.
                .switchIfEmpty(
                        Mono.error(
                                new ProductoNoEncontradoException(id)
                        )
                );
    }
}