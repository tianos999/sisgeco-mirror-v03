/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbSolicitudDatosComplementarios;

/**
 *
 * @author christian
 */
public class TO_SolicitudAnteriorDatosComplementarios extends TO_SolicitudServicioDatosComplementarios{

        private String idTipoEdificacion;
        private Boolean predioFormal;
        private Boolean predioInscritoSunarp;

    public TO_SolicitudAnteriorDatosComplementarios(TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios) {
        super(tbSolicitudDatosComplementarios);
        this.idTipoEdificacion = tbSolicitudDatosComplementarios.getIdTipoEdificacionT();
        this.predioFormal = tbSolicitudDatosComplementarios.getPredioFormal();
        this.predioInscritoSunarp = tbSolicitudDatosComplementarios.getPredioInscritoSunarp();
    }

    public String getIdTipoEdificacion() {
        return idTipoEdificacion;
    }

    public void setIdTipoEdificacion(String idTipoEdificacion) {
        this.idTipoEdificacion = idTipoEdificacion;
    }

    public Boolean getPredioFormal() {
        return predioFormal;
    }

    public void setPredioFormal(Boolean predioFormal) {
        this.predioFormal = predioFormal;
    }

    public Boolean getPredio_inscrito_sunarp() {
        return predioInscritoSunarp;
    }

    public void setPredio_inscrito_sunarp(Boolean predioInscritoSunarp) {
        this.predioInscritoSunarp = predioInscritoSunarp;
    }        
        
}
