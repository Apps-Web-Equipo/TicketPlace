package com.ticketplace.domain.model;

import com.ticketplace.domain.enums.EstadoBoleto;
import jakarta.persistence.*;

@Entity
public class BoletoCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String codigoQr;

    @Enumerated(EnumType.STRING)
    private EstadoBoleto estado;

    @ManyToOne
    @JoinColumn(name = "compra_id")
    private Compra compra;

    @ManyToOne
    @JoinColumn(name = "boleto_id")
    private Boleto boleto;

    public BoletoCliente() {}

    public BoletoCliente(String codigoQr, EstadoBoleto estado, Compra compra, Boleto boleto) {
        this.codigoQr = codigoQr;
        this.estado = estado;
        this.compra = compra;
        this.boleto = boleto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigoQr() { return codigoQr; }
    public void setCodigoQr(String codigoQr) { this.codigoQr = codigoQr; }

    public EstadoBoleto getEstado() { return estado; }
    public void setEstado(EstadoBoleto estado) { this.estado = estado; }

    public Compra getCompra() { return compra; }
    public void setCompra(Compra compra) { this.compra = compra; }

    public Boleto getBoleto() { return boleto; }
    public void setBoleto(Boleto boleto) { this.boleto = boleto; }
}
