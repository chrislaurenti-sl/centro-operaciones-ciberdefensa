package ar.edu.unahur.obj2.operaciones;

import java.util.List;

public abstract class MotorSIEM {

    protected List<IAlerta> alertasPendientes;

    public MotorSIEM(List<IAlerta> alertasPendientes) {
        this.alertasPendientes = alertasPendientes;
    }

    public final void asignarTrabajo(Analista analista) {

        if (analista.getCriterioDeTriaje() == null) {
            throw new AnalistaSinCriterioException(
                    "El analista no tiene criterio asignado");
        }

        IAlerta alerta = buscarAlerta(analista);

        IAlerta alertaEnriquecida = enriquecer(alerta);

        analista.procesarAlerta(alertaEnriquecida);

        alertasPendientes.remove(alerta);
    }

    protected abstract IAlerta enriquecer(IAlerta alerta);

    private IAlerta buscarAlerta(Analista analista) {
        return alertasPendientes.stream()
                .filter(a -> analista.getCriterioDeTriaje().acepta(a))
                .findFirst()
                .orElseThrow();
    }

}
