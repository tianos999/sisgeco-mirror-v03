/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package seguridad.servicios;

import java.util.List;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbMotivoBloqueo;

/**
 *
 * @author cmop
 */
public class servicioListas {

    private SeguridadDelegate gestionDelegate;
    private List<TbMotivoBloqueo> listamotivo;

    public SeguridadDelegate getGestionDelegate() {
        return gestionDelegate;
    }

    public void setGestionDelegate(SeguridadDelegate gestionDelegate) {
        this.gestionDelegate = gestionDelegate;
    }

    public servicioListas() {
    }
}
