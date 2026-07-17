package ar.edu.unahur.obj2.operaciones;

public class Geolocalizacion extends Enriquecimiento{

    public Geolocalizacion(IAlerta alerta) {
        super(alerta);
    }

    @Override
    public Integer severidadTotal() {
        return alerta.severidadTotal() + 5;
    }

    

}
