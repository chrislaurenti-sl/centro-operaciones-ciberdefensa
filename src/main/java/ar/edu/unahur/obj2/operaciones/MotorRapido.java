package ar.edu.unahur.obj2.operaciones;

import java.util.List;

public class MotorRapido extends MotorSIEM {

    public MotorRapido(List<IAlerta> alertasPendientes) {
        super(alertasPendientes);
    }

    @Override
    protected IAlerta enriquecer(IAlerta alerta) {
        return alerta;
    }

}
