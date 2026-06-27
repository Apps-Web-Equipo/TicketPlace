package com.ticketplace.domain.model;

import com.ticketplace.domain.enums.RolUsuario;
import jakarta.persistence.Entity;

@Entity
public class Administrador extends Usuario {

    public Administrador() {}

    public Administrador(String nombre, String email, String contrasenia, String telefono) {
        super(nombre, email, contrasenia, telefono, RolUsuario.ADMIN);
    }
}
