package ar.edu.unahur.obj2.operaciones;

/**
 * Alerta
 */

public class Alerta implements IAlerta {

    private String codigo;
    private String ipOrigen;
    private Integer severidadBase;
    private Integer tiempoDeteccion;

    public Alerta(String codigo, String ipOrigen, Integer severidadBase, Integer tiempoDeteccion) {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new AlertaInvalidaException("El Codigo ingresado es INVALIDO");
        }

        if (ipOrigen == null || ipOrigen.trim().isEmpty()) {
            throw new AlertaInvalidaException("La IP ingresada es INVALIDA");
        }

        if (severidadBase < 0) {
            throw new AlertaInvalidaException("La Severidad es INVALIDA");
        }
        this.codigo = codigo;
        this.ipOrigen = ipOrigen;
        this.severidadBase = severidadBase;
        this.tiempoDeteccion = tiempoDeteccion;
    }

    @Override
    public Integer severidadTotal() {
        return severidadBase;
    }

    @Override
    public Integer getSeveridadBase() {
        return severidadBase;
    }

    @Override
    public String getIpOrigen() {
        return ipOrigen;
    }

    public Boolean esCritica() {
        return severidadBase > 90;
    }

}
