package com.samuel.comparador_calzado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(
        name = "precios",
        indexes = @Index(
                name = "idx_precio_producto_fecha",
                columnList = "producto_id, fecha_registro"
        )
)
public class Precio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "producto_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_precio_producto")
    )
    private Producto producto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "tienda_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_precio_tienda")
    )
    private Tienda tienda;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal importe;

    @Column(name = "fecha_registro", nullable = false)
    private Instant fechaRegistro;

    @Column(name = "url_oferta", length = 500)
    private String urlOferta;

    protected Precio() {
        // Constructor vacío obligatorio para JPA
    }

    public Precio(Producto producto, Tienda tienda, BigDecimal importe,
                  Instant fechaRegistro, String urlOferta) {
        this.producto = producto;
        this.tienda = tienda;
        this.importe = importe;
        this.fechaRegistro = fechaRegistro;
        this.urlOferta = urlOferta;
    }

    public Long getId() {
        return id;
    }

    public Producto getProducto() {
        return producto;
    }

    public Tienda getTienda() {
        return tienda;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public Instant getFechaRegistro() {
        return fechaRegistro;
    }

    public String getUrlOferta() {
        return urlOferta;
    }
}