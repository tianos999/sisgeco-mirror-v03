/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.recurso;

import comercial.entity.TbSolicitudDatosComplementarios;
import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class ObjetoDatoComplementario  implements Serializable{

    public ObjetoDatoComplementario() {
    
    }

    public TbSolicitudDatosComplementarios getPredio() {
        return predio;
    }

    public void setPredio(TbSolicitudDatosComplementarios predio) {
        this.predio = predio;
    }

    public TbSolicitudDatosComplementarios getRepresentante() {
        return representante;
    }

    public void setRepresentante(TbSolicitudDatosComplementarios representante) {
        this.representante = representante;
    }

    public TbSolicitudDatosComplementarios getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(TbSolicitudDatosComplementarios solicitante) {
        this.solicitante = solicitante;
    }
    
    //NECESARIOS
    private TbSolicitudDatosComplementarios solicitante;
    private TbSolicitudDatosComplementarios predio;
    //NO NECESARIO
    private TbSolicitudDatosComplementarios representante;    
}
