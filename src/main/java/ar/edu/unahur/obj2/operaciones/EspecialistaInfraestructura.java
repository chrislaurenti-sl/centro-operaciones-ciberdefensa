package ar.edu.unahur.obj2.operaciones;

import java.util.List;

public class EspecialistaInfraestructura implements ICriterioDeTriaje{

    private List<String> ipsCriticas;

    public EspecialistaInfraestructura(List<String> ipsCriticas) {
        this.ipsCriticas = ipsCriticas;
    }

    @Override
    public Boolean acepta(IAlerta alerta) {
        return ipsCriticas.contains(alerta.getIpOrigen());
    }

}
