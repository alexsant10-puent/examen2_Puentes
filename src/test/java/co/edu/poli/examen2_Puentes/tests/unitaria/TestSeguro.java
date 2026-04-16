package co.edu.poli.examen2_Puentes.tests.unitaria;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import co.edu.poli.examen2_Puentes.modelo.*;

public class TestSeguro {

    @Test
    void bloquear_cambiaEstadoAFalso() {
        Asegurado asegurado = new Asegurado("1", "Test");

        Seguro s = new SeguroVehiculo("123", "2025-12-25", true, asegurado, "Toyota");

        String mensaje = s.bloquear();

        assertFalse(s.isEstado());
        assertTrue(mensaje.contains("BLOQUEADO"));
    }

    @Test
    void activar_cambiaEstadoAVerdadero() {
        Asegurado asegurado = new Asegurado("1", "Test");

        Seguro s = new SeguroVehiculo("123", "2025-12-25", false, asegurado, "Toyota");

        String mensaje = s.activar();

        assertTrue(s.isEstado());
        assertTrue(mensaje.contains("ACTIVADO"));
    }

    @Test
    void getters_retornaValoresCorrectos() {
        Asegurado asegurado = new Asegurado("1", "Test");

        Seguro s = new SeguroVehiculo("123", "2025-12-25", true, asegurado, "Toyota");

        assertEquals("123", s.getNumero());
        assertEquals("2025-12-25", s.getFechaExpedicion());
        assertTrue(s.isEstado());
        assertEquals(asegurado, s.getAsegurado());
    }

    @Test
    void setters_modificanValores() {
        Asegurado asegurado = new Asegurado("1", "Test");
        Asegurado nuevo = new Asegurado("2", "Nuevo");

        Seguro s = new SeguroVehiculo("123", "2025-12-25", true, asegurado, "Toyota");

        s.setNumero("999");
        s.setFechaExpedicion("2030-01-01");
        s.setEstado(false);
        s.setAsegurado(nuevo);

        assertEquals("999", s.getNumero());
        assertEquals("2030-01-01", s.getFechaExpedicion());
        assertFalse(s.isEstado());
        assertEquals(nuevo, s.getAsegurado());
    }

    @Test
    void toString_contieneDatos() {
        Asegurado asegurado = new Asegurado("1", "Test");

        Seguro s = new SeguroVehiculo("123", "2025-12-25", true, asegurado, "Toyota");

        String texto = s.toString();

        assertTrue(texto.contains("123"));
        assertTrue(texto.contains("2025-12-25"));
    }
}