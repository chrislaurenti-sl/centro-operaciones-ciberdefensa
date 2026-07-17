package ar.edu.unahur.obj2.operaciones;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class CriteriosDeTriajeTest {

    @Test
    void nivel1AceptaCualquierAlerta() {

        ICriterioDeTriaje criterio = new AnalistaNivel1();

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "10.0.0.5",
                10,
                1000);

        Boolean acepta = criterio.acepta(alerta);

        assertTrue(acepta);
    }

    @Test
    void especialistaCriticoAceptaSeveridadMayorA75() {

        ICriterioDeTriaje criterio = new EspecialistaAmenazasCriticas();

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "10.0.0.5",
                80,
                1000);

        Boolean acepta = criterio.acepta(alerta);

        assertTrue(acepta);
    }

    @Test
    void especialistaCriticoRechazaSeveridadMenorA75() {

        ICriterioDeTriaje criterio = new EspecialistaAmenazasCriticas();

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "10.0.0.5",
                50,
                1000);

        Boolean acepta = criterio.acepta(alerta);

        assertFalse(acepta);
    }

    @Test
    void infraestructuraAceptaIpCritica() {

        ICriterioDeTriaje criterio = new EspecialistaInfraestructura(
                List.of("192.168.0.1", "10.0.0.5"));

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "192.168.0.1",
                20,
                1000);

        Boolean acepta = criterio.acepta(alerta);

        assertTrue(acepta);
    }

    @Test
    void infraestructuraRechazaIpNoCritica() {

        ICriterioDeTriaje criterio = new EspecialistaInfraestructura(
                List.of("192.168.0.1", "10.0.0.5"));

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "8.8.8.8",
                20,
                1000);

        Boolean acepta = criterio.acepta(alerta);

        assertFalse(acepta);
    }

    @Test
    void defensaHibridaAceptaSiEsCritico() {

        ICriterioDeTriaje criterio = new DefensaHibrida(
                new EspecialistaAmenazasCriticas(),
                new EspecialistaInfraestructura(
                        List.of("192.168.0.1")));

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "8.8.8.8",
                90,
                1000);

        Boolean acepta = criterio.acepta(alerta);

        assertTrue(acepta);
    }

    @Test
    void defensaHibridaAceptaSiEsInfraestructura() {

        ICriterioDeTriaje criterio = new DefensaHibrida(
                new EspecialistaAmenazasCriticas(),
                new EspecialistaInfraestructura(
                        List.of("192.168.0.1")));

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "192.168.0.1",
                20,
                1000);

        Boolean acepta = criterio.acepta(alerta);

        assertTrue(acepta);
    }

    @Test
    void defensaHibridaRechazaSiNoCumpleNinguno() {

        ICriterioDeTriaje criterio = new DefensaHibrida(
                new EspecialistaAmenazasCriticas(),
                new EspecialistaInfraestructura(
                        List.of("192.168.0.1")));

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "8.8.8.8",
                20,
                1000);

        Boolean acepta = criterio.acepta(alerta);

        assertFalse(acepta);
    }

}
