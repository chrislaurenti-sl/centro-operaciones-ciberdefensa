package ar.edu.unahur.obj2.operaciones;

public class EspecialistaAmenazasCriticas implements ICriterioDeTriaje {

    @Override
    public Boolean acepta(IAlerta alerta) {
        return alerta.getSeveridadBase() > 75;
    }

}
