package com.samuel.comparador_calzado.config;

import com.samuel.comparador_calzado.model.Categoria;
import com.samuel.comparador_calzado.model.Precio;
import com.samuel.comparador_calzado.model.Producto;
import com.samuel.comparador_calzado.model.Tienda;
import com.samuel.comparador_calzado.repository.PrecioRepository;
import com.samuel.comparador_calzado.repository.ProductoRepository;
import com.samuel.comparador_calzado.repository.TiendaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;

@Component
public class DatosIniciales implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DatosIniciales.class);

    private final TiendaRepository tiendaRepository;
    private final ProductoRepository productoRepository;
    private final PrecioRepository precioRepository;

    public DatosIniciales(TiendaRepository tiendaRepository,
                          ProductoRepository productoRepository,
                          PrecioRepository precioRepository) {
        this.tiendaRepository = tiendaRepository;
        this.productoRepository = productoRepository;
        this.precioRepository = precioRepository;
    }

    @Override
    public void run(String... args) {
        if (tiendaRepository.count() > 0) {
            log.info("La base de datos ya tiene datos; no se cargan los datos de ejemplo.");
            return;
        }

        Tienda cumbre = tiendaRepository.save(new Tienda("Tienda Cumbre", "https://cumbre.example.com"));
        Tienda senda = tiendaRepository.save(new Tienda("Senda Outdoor", "https://senda.example.com"));
        Tienda roca = tiendaRepository.save(new Tienda("Roca y Trail", "https://rocaytrail.example.com"));

        Producto speedcross = productoRepository.save(
                new Producto("Salomon", "Speedcross 6", Categoria.ZAPATILLA_TRAIL));
        Producto bushido = productoRepository.save(
                new Producto("La Sportiva", "Bushido III", Categoria.ZAPATILLA_TRAIL));
        Producto moab = productoRepository.save(
                new Producto("Merrell", "Moab 3", Categoria.ZAPATILLA_TREKKING));
        Producto quest = productoRepository.save(
                new Producto("Salomon", "Quest 4 GTX", Categoria.BOTA_TREKKING));

        Instant ahora = Instant.now();

        guardarPrecio(speedcross, cumbre, "149.95", ahora.minus(Duration.ofDays(20)));
        guardarPrecio(speedcross, cumbre, "139.95", ahora.minus(Duration.ofDays(10)));
        guardarPrecio(speedcross, cumbre, "124.95", ahora.minus(Duration.ofDays(1)));
        guardarPrecio(speedcross, senda, "144.90", ahora.minus(Duration.ofDays(5)));

        guardarPrecio(bushido, roca, "159.00", ahora.minus(Duration.ofDays(15)));
        guardarPrecio(bushido, roca, "151.00", ahora.minus(Duration.ofDays(2)));
        guardarPrecio(bushido, cumbre, "155.95", ahora.minus(Duration.ofDays(3)));

        guardarPrecio(moab, senda, "119.99", ahora.minus(Duration.ofDays(12)));
        guardarPrecio(moab, senda, "99.99", ahora.minus(Duration.ofDays(1)));

        guardarPrecio(quest, roca, "229.90", ahora.minus(Duration.ofDays(8)));
        guardarPrecio(quest, cumbre, "219.00", ahora.minus(Duration.ofDays(4)));

        log.info("Datos de ejemplo cargados: {} tiendas, {} productos, {} precios.",
                tiendaRepository.count(), productoRepository.count(), precioRepository.count());
    }

    private void guardarPrecio(Producto producto, Tienda tienda, String importe, Instant fecha) {
        precioRepository.save(new Precio(producto, tienda, new BigDecimal(importe), fecha, null));
    }
}