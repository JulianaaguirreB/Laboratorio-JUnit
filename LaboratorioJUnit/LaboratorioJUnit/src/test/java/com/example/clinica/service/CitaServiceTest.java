package com.example.clinica.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.clinica.exception.CitaNoEncontradaException;
import com.example.clinica.exception.MotivoInvalidoException;
import com.example.clinica.model.Cita;
import com.example.clinica.model.EstadoCita;
import com.example.clinica.repository.CitaRepository;

public class CitaServiceTest {

    boolean jre21_implement_tests;

    private CitaService service;

    @BeforeEach
    void setUp() {
        service = new CitaService(new CitaRepository());
    }

    // --- registrarCita ---

    /**
     * Prueba ruta exitosa de registrarCita.
     * Paso 1: Se llama registrarCita con datos válidos.
     * Paso 2: Se verifica que la cita retornada tiene los datos correctos y estado PENDIENTE.
     */
    @Test
    void registrarCita_motivoValido_retornaCitaPendiente() {
        Cita resultado = service.registrarCita("Juan Perez", "Primera visita");

        assertNotNull(resultado);
        assertEquals("Juan Perez", resultado.getPaciente());
        assertEquals("Primera visita", resultado.getMotivo());
        assertEquals(EstadoCita.PENDIENTE, resultado.getEstado());
    }

    /**
     * Prueba ruta de error de registrarCita con motivo nulo.
     * Paso 1: Se llama registrarCita con motivo null.
     * Paso 2: Se verifica que lanza MotivoInvalidoException.
     */
    @Test
    void registrarCita_motivoNulo_lanzaExcepcion() {
        assertThrows(MotivoInvalidoException.class,
                () -> service.registrarCita("Maria Lopez", null));
    }

    // --- eliminarCita ---

    /**
     * Prueba ruta exitosa de eliminarCita con ID existente.
     * Paso 1: Se registra una cita para obtener su ID.
     * Paso 2: Se elimina y se verifica que retorna true y el repositorio queda vacío.
     */
    @Test
    void eliminarCita_idExistente_retornaTrue() {
        Cita cita = service.registrarCita("Ana Torres", "Dolor de cabeza severo");

        boolean resultado = service.eliminarCita(cita.getId());

        assertTrue(resultado);
        assertEquals(0, service.getCitas().size());
    }

    /**
     * Prueba ruta de error de eliminarCita con ID inexistente.
     * Paso 1: Se llama eliminarCita con un ID que no existe.
     * Paso 2: Se verifica que retorna false.
     */
    @Test
    void eliminarCita_idInexistente_retornaFalse() {
        assertFalse(service.eliminarCita(999L));
    }

    // --- buscarCitasPorMotivo ---

    /**
     * Prueba ruta exitosa de buscarCitasPorMotivo con coincidencias.
     * Paso 1: Se registran dos citas; solo una contiene "visita" en el motivo.
     * Paso 2: Se verifica que la lista tiene 1 elemento con los datos correctos.
     */
    @Test
    void buscarCitasPorMotivo_conCoincidencia_retornaListaCorrecta() {
        Cita esperada = service.registrarCita("Luis Gomez", "Primera visita general");
                        service.registrarCita("Sara Diaz",  "Chequeo de rutina anual");

        List<Cita> resultado = service.buscarCitasPorMotivo("visita");

        assertEquals(1, resultado.size());
        assertEquals(esperada.getPaciente(), resultado.get(0).getPaciente());
        assertEquals(esperada.getMotivo(),   resultado.get(0).getMotivo());
    }

    /**
     * Prueba ruta de error de buscarCitasPorMotivo con texto nulo.
     * Paso 1: Se llama buscarCitasPorMotivo con null.
     * Paso 2: Se verifica que lanza MotivoInvalidoException.
     */
    @Test
    void buscarCitasPorMotivo_textoNulo_lanzaExcepcion() {
        assertThrows(MotivoInvalidoException.class,
                () -> service.buscarCitasPorMotivo(null));
    }

    // --- marcarCitaComoRealizada ---

    /**
     * Prueba ruta exitosa de marcarCitaComoRealizada con ID existente.
     * Paso 1: Se registra una cita (estado PENDIENTE).
     * Paso 2: Se marca como realizada y se verifica que retorna true y el estado cambió.
     */
    @Test
    void marcarCitaComoRealizada_idExistente_retornaTrueYCambiaEstado() {
        Cita cita = service.registrarCita("Elena Rios", "Revision postoperatoria urgente");

        boolean resultado = service.marcarCitaComoRealizada(cita.getId());

        assertTrue(resultado);
        assertEquals(EstadoCita.REALIZADA, service.getCitas().get(0).getEstado());
    }

    /**
     * Prueba ruta de error de marcarCitaComoRealizada con ID inexistente.
     * Paso 1: Se llama marcarCitaComoRealizada con un ID que no existe.
     * Paso 2: Se verifica que lanza CitaNoEncontradaException.
     */
    @Test
    void marcarCitaComoRealizada_idInexistente_lanzaExcepcion() {
        assertThrows(CitaNoEncontradaException.class,
                () -> service.marcarCitaComoRealizada(42L));
    }

    // --- getCitas ---

    /**
     * Prueba ruta exitosa de getCitas con citas registradas.
     * Paso 1: Se registran dos citas.
     * Paso 2: Se verifica que la lista retornada tiene 2 elementos con los datos correctos.
     */
    @Test
    void getCitas_conCitas_retornaListaCompleta() {
        service.registrarCita("Roberto Vega",  "Consulta general de salud");
        service.registrarCita("Lucia Herrera", "Seguimiento tratamiento cronico");

        List<Cita> resultado = service.getCitas();

        assertEquals(2, resultado.size());
        assertEquals("Roberto Vega",  resultado.get(0).getPaciente());
        assertEquals("Lucia Herrera", resultado.get(1).getPaciente());
    }

    /**
     * Prueba ruta de getCitas con repositorio vacío.
     * Paso 1: No se registra ninguna cita.
     * Paso 2: Se verifica que la lista retornada está vacía.
     */
    @Test
    void getCitas_repositorioVacio_retornaListaVacia() {
        assertTrue(service.getCitas().isEmpty());
    }

    void junit_test_end() {}
}