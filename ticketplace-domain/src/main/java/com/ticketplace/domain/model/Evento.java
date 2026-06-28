package com.ticketplace.domain.model;

import com.ticketplace.domain.enums.CategoriaEvento;
import com.ticketplace.domain.enums.EstadoEvento;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @NotNull
    private LocalDateTime fecha;



    private String portadaUrl;

    private String croquisUrl;



    @Enumerated(EnumType.STRING)
    private CategoriaEvento categoria;

    @Enumerated(EnumType.STRING)
    private EstadoEvento estado;

    @ManyToOne
    @JoinColumn(name = "organizador_id")
    private Organizador organizador;

    @ManyToOne
    @JoinColumn(name = "lugar_id")
    private Lugar lugar;

    @OneToMany(mappedBy = "evento")
    private List<Boleto> boletos;

    public Evento() {}

    public Evento(String nombre, String descripcion, LocalDateTime fecha,
                  String portadaUrl, String croquisUrl, CategoriaEvento categoria,
                  EstadoEvento estado, Organizador organizador, Lugar lugar) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.portadaUrl = portadaUrl;
        this.croquisUrl = croquisUrl;
        this.categoria = categoria;
        this.estado = estado;
        this.organizador = organizador;
        this.lugar = lugar;
    }



    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }



    public String getPortadaUrl() {
        return portadaUrl;
    }

    public void setPortadaUrl(String portadaUrl) {
        this.portadaUrl = portadaUrl;
    }

    public String getCroquisUrl() {
        return croquisUrl;
    }

    public void setCroquisUrl(String croquisUrl) {
        this.croquisUrl = croquisUrl;
    }



    public CategoriaEvento getCategoria() { return categoria; }
    public void setCategoria(CategoriaEvento categoria) { this.categoria = categoria; }

    public EstadoEvento getEstado() { return estado; }
    public void setEstado(EstadoEvento estado) { this.estado = estado; }

    public Organizador getOrganizador() { return organizador; }
    public void setOrganizador(Organizador organizador) { this.organizador = organizador; }

    public Lugar getLugar() { return lugar; }
    public void setLugar(Lugar lugar) { this.lugar = lugar; }

    public List<Boleto> getBoletos() { return boletos; }
    public void setBoletos(List<Boleto> boletos) { this.boletos = boletos; }
}
