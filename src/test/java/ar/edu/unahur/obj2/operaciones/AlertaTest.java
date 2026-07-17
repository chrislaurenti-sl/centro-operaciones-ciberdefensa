package ar.edu.unahur.obj2.operaciones;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class AlertaTest {

    @Test
    void crearAlertaValida() {

        Alerta alerta = new Alerta("CVE-2024-123", "192.168.0.1", 80, 1000);

        Integer severidad = alerta.severidadTotal();

        assertEquals(80, severidad);
    }

    @Test
    void crearAlertaConCodigoVacioLanzaExcepcion() {

        assertThrows(AlertaInvalidaException.class,
                () -> new Alerta("", "192.168.0.1", 80, 1000));
    }

    @Test
    void crearAlertaConIpVaciaLanzaExcepcion() {

        assertThrows(AlertaInvalidaException.class,
                () -> new Alerta("CVE-2024-123", "", 80, 1000));
    }

    @Test
    void crearAlertaConSeveridadNegativaLanzaExcepcion() {

        assertThrows(AlertaInvalidaException.class,
                () -> new Alerta("CVE-2024-123", "192.168.0.1", -1, 1000));
    }

    @Test
    void alertaConSeveridadMayorANoventaEsCritica() {

        Alerta alerta = new Alerta("CVE-2024-123", "192.168.0.1", 91, 1000);

        Boolean critica = alerta.esCritica();

        assertTrue(critica);
    }

}
