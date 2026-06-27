package com.ticketplace.admin.service;

import com.ticketplace.domain.enums.EstadoEvento;
import com.ticketplace.domain.model.Evento;
import com.ticketplace.domain.repository.EventoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    public List<Evento> listarTodos() {
        return eventoRepository.findAll();
    }

    public Optional<Evento> buscarPorId(Long id) {
        return eventoRepository.findById(id);
    }

    public Evento guardar(Evento evento) {
        return eventoRepository.save(evento);
    }

    public void eliminar(Long id) {
        eventoRepository.deleteById(id);
    }

    public List<Evento> listarPorEstado(EstadoEvento estado) {
        return eventoRepository.findByEstado(estado);
    }
}
