package ar.edu.unahur.obj2.operaciones;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class DecoratorTest {

    @Test
    void geolocalizacionAumentaCincoLaSeveridad() {

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "192.168.0.1",
                50,
                1000);

        IAlerta enriquecida = new Geolocalizacion(alerta);

        Integer severidad = enriquecida.severidadTotal();

        assertEquals(55, severidad);
    }

    @Test
    void historialForenseAumentaQuinceLaSeveridad() {

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "192.168.0.1",
                50,
                1000);

        IAlerta enriquecida = new HistorialForense(alerta);

        Integer severidad = enriquecida.severidadTotal();

        assertEquals(65, severidad);
    }

    @Test
    void sandboxAumentaTreintaYCincoLaSeveridad() {

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "192.168.0.1",
                50,
                1000);

        IAlerta enriquecida = new Sandbox(alerta);

        Integer severidad = enriquecida.severidadTotal();

        assertEquals(85, severidad);
    }

    @Test
    void variosEnriquecimientosSeAcumulan() {

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "192.168.0.1",
                50,
                1000);

        IAlerta enriquecida = new HistorialForense(
                new Geolocalizacion(alerta));

        Integer severidad = enriquecida.severidadTotal();

        assertEquals(70, severidad);
    }

    @Test
    void sandboxConLocalhostLanzaExcepcion() {

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "127.0.0.1",
                50,
                1000);

        IAlerta enriquecida = new Sandbox(alerta);

        assertThrows(
                EnriquecimientoIncompatibleException.class,
                () -> enriquecida.severidadTotal());
    }

}
