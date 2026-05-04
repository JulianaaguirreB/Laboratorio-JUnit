package com.example.clinica;

import com.example.clinica.model.Cita;
import com.example.clinica.repository.CitaRepository;
import com.example.clinica.service.CitaService;

public class Main {
    public static void main(String[] args) {
        CitaRepository citaRepository = new CitaRepository();
        CitaService citaService = new CitaService(citaRepository);

        Cita cita = citaService.registrarCita("Juan Perez", "Primera visita");
        System.out.println(citaService.buscarCitasPorMotivo("Primera"));
        
        citaService.marcarCitaComoRealizada(cita.getId());
        
        Cita cita2 = citaService.registrarCita("Juan Perez", "Segunda visita");
        System.out.println(cita);
        System.out.println(cita2);

    }
}
