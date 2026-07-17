package ar.edu.unahur.obj2.operaciones;

public class DefensaHibrida implements ICriterioDeTriaje {

    private ICriterioDeTriaje criterioCritico;
    private ICriterioDeTriaje criterioInfraestructura;

    public DefensaHibrida(ICriterioDeTriaje criterioCritico,
            ICriterioDeTriaje criterioInfraestructura) {
        this.criterioCritico = criterioCritico;
        this.criterioInfraestructura = criterioInfraestructura;
    }

    @Override
    public Boolean acepta(IAlerta alerta) {
        return criterioCritico.acepta(alerta)
                || criterioInfraestructura.acepta(alerta);
    }

}
