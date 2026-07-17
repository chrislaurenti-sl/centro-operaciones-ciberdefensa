package ar.edu.unahur.obj2.operaciones;

public abstract class Enriquecimiento implements IAlerta{

    protected IAlerta alerta;

    public Enriquecimiento(IAlerta alerta) {
        this.alerta = alerta;
    }

    @Override
    public String getIpOrigen() {
        return alerta.getIpOrigen();
    }

    @Override
    public Integer getSeveridadBase() {
        return alerta.getSeveridadBase();
    }

}
