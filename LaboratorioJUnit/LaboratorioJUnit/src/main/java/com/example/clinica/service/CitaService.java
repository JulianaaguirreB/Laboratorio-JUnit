package com.example.clinica.service;

import java.util.List;

import com.example.clinica.exception.CitaNoEncontradaException;
import com.example.clinica.exception.MotivoInvalidoException;
import com.example.clinica.model.Cita;
import com.example.clinica.repository.CitaRepository;

// Servicio principal que maneja la lógica de negocio de las citas médicas
public class CitaService {

    // Repositorio donde se guardan y consultan las citas
    private final CitaRepository repository;

    // Constructor: recibe el repositorio que va a usar
    public CitaService(CitaRepository repository) {
        this.repository = repository;
    }

    // Registra una nueva cita en el sistema
    // El motivo no puede ser nulo ni tener 3 caracteres o menos, si no lanza excepción
    // Retorna la cita creada con estado PENDIENTE
    public Cita registrarCita(String paciente, String motivo) {
        if (motivo == null || motivo.trim().length() <= 3) {
            throw new MotivoInvalidoException(
                    "El motivo de consulta debe tener más de 3 caracteres.");
        }

        Cita cita = new Cita(null, paciente, motivo);
        return repository.save(cita);
    }

    // Elimina la cita con el ID dado
    // Retorna true si la encontró y eliminó, false si no existía
    public boolean eliminarCita(Long id) {
        return repository.deleteById(id);
    }

    // Busca citas cuyo motivo contenga el texto dado
    // El texto no puede ser nulo ni tener 3 caracteres o menos, si no lanza excepción
    // Retorna la lista de citas que coinciden, en orden de registro
    public List<Cita> buscarCitasPorMotivo(String texto) {
        if (texto == null || texto.trim().length() <= 3) {
            throw new MotivoInvalidoException(
                    "El texto de búsqueda debe tener más de 3 caracteres.");
        }
        return repository.findByMotivo(texto);
    }

    // Marca la cita con el ID dado como realizada
    // Si no existe la cita, lanza CitaNoEncontradaException
    // Retorna true si la operación fue exitosa
    public boolean marcarCitaComoRealizada(Long id) {
        Cita cita = repository.findById(id)
                .orElseThrow(() -> new CitaNoEncontradaException(id));
        cita.realizar();
        repository.save(cita);
        return true;
    }

    // Retorna todas las citas registradas en orden de registro
    public List<Cita> getCitas() {
        return repository.findAll();
    }
}