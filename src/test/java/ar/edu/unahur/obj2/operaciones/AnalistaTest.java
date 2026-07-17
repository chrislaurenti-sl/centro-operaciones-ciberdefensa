package ar.edu.unahur.obj2.operaciones;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AnalistaTest {

    @Test
    void analistaGuardaAlertasProcesadas() {

        Analista analista = new Analista(
                "123",
                new AnalistaNivel1());

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "192.168.0.1",
                50,
                1000);

        analista.procesarAlerta(alerta);

        assertEquals(1, analista.getHistorialAlertas().size());
    }

}
