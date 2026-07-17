package ar.edu.unahur.obj2.operaciones;

public class Sandbox extends Enriquecimiento {

    public Sandbox(IAlerta alerta) {
        super(alerta);
    }

    @Override
    public Integer severidadTotal() {
        if (alerta.getIpOrigen().equals("127.0.0.1")) {
            throw new EnriquecimientoIncompatibleException(
                    "No se puede aplicar Sandbox a localhost");
        }
        
        return alerta.severidadTotal() + 35;
    }

}
