package ar.edu.unahur.obj2.operaciones;

public class HistorialForense extends Enriquecimiento{

    public HistorialForense(IAlerta alerta) {
        super(alerta);
    }

    @Override
    public Integer severidadTotal() {
        return alerta.severidadTotal() + 15;
    }

}
