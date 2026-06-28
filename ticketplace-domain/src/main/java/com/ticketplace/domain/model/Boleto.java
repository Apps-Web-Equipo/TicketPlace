package com.ticketplace.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.List;

@Entity
public class Boleto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombre;

    @Column(precision = 10, scale = 2)
    private BigDecimal precio;

    @PositiveOrZero
    private int capacidadMax;

    @PositiveOrZero
    private int disponibles;

    @ManyToOne
    @JoinColumn(name = "evento_id")
    private Evento evento;

    @OneToMany(mappedBy = "boleto")
    private List<BoletoCliente> boletosCliente;

    public Boleto() {}



    public Boleto(String nombre, BigDecimal precio, int capacidadMax, int disponibles, Evento evento) {
        this.nombre = nombre;
        this.precio = precio;
        this.capacidadMax = capacidadMax;
        this.disponibles = disponibles;
        this.evento = evento;

    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public int getCapacidadMax() { return capacidadMax; }
    public void setCapacidadMax(int capacidadMax) { this.capacidadMax = capacidadMax; }

    public int getDisponibles() { return disponibles; }
    public void setDisponibles(int disponibles) { this.disponibles = disponibles; }

    public Evento getEvento() { return evento; }
    public void setEvento(Evento evento) { this.evento = evento; }

    public List<BoletoCliente> getBoletosCliente() { return boletosCliente; }
    public void setBoletosCliente(List<BoletoCliente> boletosCliente) { this.boletosCliente = boletosCliente; }
}
