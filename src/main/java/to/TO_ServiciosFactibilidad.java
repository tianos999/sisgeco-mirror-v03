/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbServicio;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author JACOSTA
 */
public class TO_ServiciosFactibilidad implements Serializable {

    private List<TbServicio> listaServiciosAgua;
    private List<TbServicio> listaServiciosDesague;

    public TO_ServiciosFactibilidad() {
    }

    public List<TbServicio> getListaServiciosAgua() {
        return listaServiciosAgua;
    }

    public void setListaServiciosAgua(List<TbServicio> listaServiciosAgua) {
        this.listaServiciosAgua = listaServiciosAgua;
    }

    public List<TbServicio> getListaServiciosDesague() {
        return listaServiciosDesague;
    }

    public void setListaServiciosDesague(List<TbServicio> listaServiciosDesague) {
        this.listaServiciosDesague = listaServiciosDesague;
    }
}
