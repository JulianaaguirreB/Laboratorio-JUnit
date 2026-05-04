package com.example.clinica.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.example.clinica.model.Cita;

public class CitaRepository {

    private final Map<Long, Cita> citas = new LinkedHashMap<>();
    private Long lastId = 1L;

    public Long nextId() {
        return lastId++;
    }

    public Cita save(Cita cita) {
        if (cita.getId() == null) {
            Long id = nextId();
            cita.setId(id);
        }
        citas.put(cita.getId(), cita);
        return cita;
    }

    // El uso de Optional es para reducir problemas de NullPointerException
    public Optional<Cita> findById(Long id) {
        return Optional.ofNullable(citas.get(id));
    }

    public List<Cita> findAll() {
        return new ArrayList<>(citas.values());
    }

    public boolean deleteById(Long id) {
        if (citas.containsKey(id)) {
            citas.remove(id);
            return true;
        }
        return false;
    }

    public List<Cita> findByMotivo(String texto) {
        return citas.values().stream()
                .filter(c -> c.getMotivo().contains(texto))
                .collect(Collectors.toList());
    }
}
