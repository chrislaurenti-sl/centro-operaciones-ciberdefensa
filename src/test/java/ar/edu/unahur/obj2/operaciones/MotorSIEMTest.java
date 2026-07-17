package ar.edu.unahur.obj2.operaciones;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class MotorSIEMTest {

    @Test
    void motorRapidoAsignaAlertaYLaQuitaDePendientes() {

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "192.168.0.1",
                50,
                1000);

        List<IAlerta> pendientes = new ArrayList<>();
        pendientes.add(alerta);

        MotorSIEM motor = new MotorRapido(pendientes);

        Analista analista = new Analista(
                "1",
                new AnalistaNivel1());

        motor.asignarTrabajo(analista);

        assertEquals(0, pendientes.size());
        assertEquals(1, analista.getHistorialAlertas().size());
    }

    @Test
    void motorForenseEnriqueceLaAlerta() {

        IAlerta alerta = new Alerta(
                "CVE-2024-123",
                "192.168.0.1",
                50,
                1000);

        List<IAlerta> pendientes = new ArrayList<>();
        pendientes.add(alerta);

        MotorSIEM motor = new MotorForense(pendientes);

        Analista analista = new Analista(
                "1",
                new AnalistaNivel1());

        motor.asignarTrabajo(analista);

        assertEquals(
                70,
                analista.getHistorialAlertas()
                        .get(0)
                        .severidadTotal());
    }

    @Test
    void analistaSinCriterioLanzaExcepcion() {

        List<IAlerta> pendientes = new ArrayList<>();

        MotorSIEM motor = new MotorRapido(pendientes);

        Analista analista = new Analista(
                "1",
                null);

        assertThrows(
                AnalistaSinCriterioException.class,
                () -> motor.asignarTrabajo(analista));
    }

}
