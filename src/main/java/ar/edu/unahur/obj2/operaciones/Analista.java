package ar.edu.unahur.obj2.operaciones;

import java.util.ArrayList;
import java.util.List;

public class Analista {

    private final String legajo;
    private ICriterioDeTriaje criterioDeTriaje;
    private List<IAlerta> historialAlertas;

    public Analista(String legajo, ICriterioDeTriaje criterioDeTriaje) {
        this.legajo = legajo;
        this.criterioDeTriaje = criterioDeTriaje;
        this.historialAlertas = new ArrayList<>();
    }

    public void procesarAlerta(IAlerta alerta) {
        historialAlertas.add(alerta);
    }

    public ICriterioDeTriaje getCriterioDeTriaje() {
        return criterioDeTriaje;
    }

    public void setCriterioDeTriaje(ICriterioDeTriaje criterioDeTriaje) {
        this.criterioDeTriaje = criterioDeTriaje;
    }

    public List<IAlerta> getHistorialAlertas() {
        return historialAlertas;
    }

    public String getLegajo() {
        return legajo;
    }

    

}
