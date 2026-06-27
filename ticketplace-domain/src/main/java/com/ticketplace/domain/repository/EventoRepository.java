package com.ticketplace.domain.repository;

import com.ticketplace.domain.enums.CategoriaEvento;
import com.ticketplace.domain.enums.EstadoEvento;
import com.ticketplace.domain.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByEstado(EstadoEvento estado);
    List<Evento> findByCategoria(CategoriaEvento categoria);
    List<Evento> findByOrganizadorId(Long organizadorId);
}
