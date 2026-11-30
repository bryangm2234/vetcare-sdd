package com.vetcare.web.client;

import java.util.Map;

/**
 * Traduce los tipos de cita que muestran los formularios web a los que acepta ms-agenda.
 *
 * <p>Los formularios ofrecen Consulta general, Vacunación, Control, Cirugía y Peluquería,
 * pero ms-agenda solo distingue {@code CONSULTA} y {@code PELUQUERIA} (enum {@code TipoCita}).
 * Enviar otro valor hace que ms-agenda rechace la petición con 400. Los tipos clínicos se
 * envían como {@code CONSULTA} y su nombre se conserva al inicio del motivo.
 */
public final class TiposCita {

    public static final String CONSULTA = "CONSULTA";
    public static final String PELUQUERIA = "PELUQUERIA";

    private static final Map<String, String> ETIQUETAS = Map.of(
            "VACUNACION", "Vacunación",
            "CONTROL", "Control",
            "CIRUGIA", "Cirugía");

    private TiposCita() {
    }

    /** Tipo aceptado por ms-agenda para el valor elegido en el formulario. */
    public static String paraAgenda(String tipoFormulario) {
        return esPeluqueria(tipoFormulario) ? PELUQUERIA : CONSULTA;
    }

    public static boolean esPeluqueria(String valor) {
        return PELUQUERIA.equalsIgnoreCase(valor == null ? null : valor.trim());
    }

    /** Antepone el tipo clínico al motivo (p. ej. "[Vacunación] Refuerzo anual") cuando no es una consulta general. */
    public static String motivoConTipo(String tipoFormulario, String motivo) {
        String etiqueta = tipoFormulario == null ? null : ETIQUETAS.get(tipoFormulario.trim().toUpperCase());
        String texto = motivo == null ? "" : motivo.trim();
        if (etiqueta == null || texto.startsWith("[" + etiqueta + "]")) {
            return texto;
        }
        return texto.isEmpty() ? "[" + etiqueta + "]" : "[" + etiqueta + "] " + texto;
    }
}
