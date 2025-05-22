/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.recurso;

import to.TO_Accion;
import to.TO_ClienteAccion;
import to.TO_TipoClasificacionAccionArea;

/**
 *
 * @author JACOSTA
 */
public class ObjetoAccionNoRegistrada {

    public ObjetoAccionNoRegistrada() {
    }

    public TO_Accion getToAccion() {
        return toAccion;
    }

    public void setToAccion(TO_Accion toAccion) {
        this.toAccion = toAccion;
    }

    public TO_ClienteAccion getToClienteAccion() {
        return toClienteAccion;
    }

    public void setToClienteAccion(TO_ClienteAccion toClienteAccion) {
        this.toClienteAccion = toClienteAccion;
    }

    public TO_TipoClasificacionAccionArea getToTipoClasificacionAccionArea() {
        return toTipoClasificacionAccionArea;
    }

    public void setToTipoClasificacionAccionArea(TO_TipoClasificacionAccionArea toTipoClasificacionAccionArea) {
        this.toTipoClasificacionAccionArea = toTipoClasificacionAccionArea;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
    private TO_Accion toAccion;
    private TO_ClienteAccion toClienteAccion;
    private TO_TipoClasificacionAccionArea toTipoClasificacionAccionArea;
    private String mensaje;
}
