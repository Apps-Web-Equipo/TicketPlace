package com.ticketplace.domain.model;

import com.ticketplace.domain.enums.EstadoPago;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaCompra;

    @Column(precision = 10, scale = 2)
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    private EstadoPago estadoPago;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @OneToMany(mappedBy = "compra")
    private List<BoletoCliente> boletosCliente;

    public Compra() {}

    public Compra(LocalDateTime fechaCompra, BigDecimal total, EstadoPago estadoPago, Cliente cliente) {
        this.fechaCompra = fechaCompra;
        this.total = total;
        this.estadoPago = estadoPago;
        this.cliente = cliente;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getFechaCompra() { return fechaCompra; }
    public void setFechaCompra(LocalDateTime fechaCompra) { this.fechaCompra = fechaCompra; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public EstadoPago getEstadoPago() { return estadoPago; }
    public void setEstadoPago(EstadoPago estadoPago) { this.estadoPago = estadoPago; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public List<BoletoCliente> getBoletosCliente() { return boletosCliente; }
    public void setBoletosCliente(List<BoletoCliente> boletosCliente) { this.boletosCliente = boletosCliente; }
}
