package com.ticketplace.domain.model;

import com.ticketplace.domain.enums.RolUsuario;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Cliente extends Usuario {

    @OneToMany(mappedBy = "cliente")
    private List<Compra> compras;

    public Cliente() {}

    public Cliente(String nombre, String email, String contrasenia, String telefono) {
        super(nombre, email, contrasenia, telefono, RolUsuario.CLIENTE);
    }

    public List<Compra> getCompras() { return compras; }
    public void setCompras(List<Compra> compras) { this.compras = compras; }
}
