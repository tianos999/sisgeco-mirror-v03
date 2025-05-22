/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.recurso;

import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbTipoClasificacionAccionArea;
import java.util.List;

/**
 *
 * @author JACOSTA
 */
public class ObjetoRegistrarAccion {

    public ObjetoRegistrarAccion() {
    }

    public TbAccion getTbAccion() {
        return tbAccion;
    }

    public void setTbAccion(TbAccion tbAccion) {
        this.tbAccion = tbAccion;
    }

    public TbAccionCliente getTbAccionCliente() {
        return tbAccionCliente;
    }

    public void setTbAccionCliente(TbAccionCliente tbAccionCliente) {
        this.tbAccionCliente = tbAccionCliente;
    }

    public TbTipoClasificacionAccionArea getTbTipoClasificacionAccionArea() {
        return tbTipoClasificacionAccionArea;
    }

    public void setTbTipoClasificacionAccionArea(TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) {
        this.tbTipoClasificacionAccionArea = tbTipoClasificacionAccionArea;
    }

    public List<TbAccionCliente> getListaAccionCliente() {
        return listaAccionCliente;
    }

    public void setListaAccionCliente(List<TbAccionCliente> listaAccionCliente) {
        this.listaAccionCliente = listaAccionCliente;
    }
    
    private TbAccion tbAccion;
    private TbAccionCliente tbAccionCliente;
    private TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea;
    private List<TbAccionCliente> listaAccionCliente;
}
