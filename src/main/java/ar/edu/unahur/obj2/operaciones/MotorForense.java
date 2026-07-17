package ar.edu.unahur.obj2.operaciones;

import java.util.List;

public class MotorForense extends MotorSIEM {

    public MotorForense(List<IAlerta> alertasPendientes) {
        super(alertasPendientes);
    }

    @Override
    protected IAlerta enriquecer(IAlerta alerta) {
        return new HistorialForense(
                new Geolocalizacion(alerta));
    }

}
