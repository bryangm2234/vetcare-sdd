package com.vetcare.web.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TiposCitaTest {

    @ParameterizedTest
    @CsvSource({
            "CONSULTA_GENERAL, CONSULTA",
            "VACUNACION, CONSULTA",
            "CONTROL, CONSULTA",
            "CIRUGIA, CONSULTA",
            "CONSULTA, CONSULTA",
            "PELUQUERIA, PELUQUERIA",
            "peluqueria, PELUQUERIA"
    })
    void traduceElTipoDelFormularioAlDeLaAgenda(String formulario, String esperado) {
        assertEquals(esperado, TiposCita.paraAgenda(formulario));
    }

    @ParameterizedTest
    @CsvSource({
            "VACUNACION, Refuerzo anual, [Vacunación] Refuerzo anual",
            "CIRUGIA, Esterilización, [Cirugía] Esterilización",
            "CONTROL, '  Revisión  ', [Control] Revisión",
            "CONSULTA_GENERAL, Chequeo, Chequeo",
            "PELUQUERIA, Baño, Baño",
            "VACUNACION, [Vacunación] Rabia, [Vacunación] Rabia"
    })
    void conservaElTipoClinicoEnElMotivo(String tipo, String motivo, String esperado) {
        assertEquals(esperado, TiposCita.motivoConTipo(tipo, motivo));
    }
}
