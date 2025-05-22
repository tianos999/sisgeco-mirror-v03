/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.recurso;

import comercial.entity.TbClienteDireccion;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbUnidadUso;
import comercial.entity.TbUnidadUsoCliente;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class ObjetoRSUF {

    private TbConexionAgua tbConexionAgua;
    private TbConexionDesague tbConexionDesague;
    private boolean solicitudServ;
    private Integer numContrato;
    private List<TbUnidadUsoCliente> unidadUsoClientes;
    private List<TbUnidadUso> unidadUsos;
    private int opDireccionReparto;
    private TbClienteDireccion tbClienteDireccion;

    public ObjetoRSUF() {
    }

    public Integer getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(Integer numContrato) {
        this.numContrato = numContrato;
    }

    public boolean isSolicitudServ() {
        return solicitudServ;
    }

    public void setSolicitudServ(boolean solicitudServ) {
        this.solicitudServ = solicitudServ;
    }

    public TbConexionAgua getTbConexionAgua() {
        return tbConexionAgua;
    }

    public void setTbConexionAgua(TbConexionAgua tbConexionAgua) {
        this.tbConexionAgua = tbConexionAgua;
    }

    public TbConexionDesague getTbConexionDesague() {
        return tbConexionDesague;
    }

    public void setTbConexionDesague(TbConexionDesague tbConexionDesague) {
        this.tbConexionDesague = tbConexionDesague;
    }

    public List<TbUnidadUsoCliente> getUnidadUsoClientes() {
        return unidadUsoClientes;
    }

    public void setUnidadUsoClientes(List<TbUnidadUsoCliente> unidadUsoClientes) {
        this.unidadUsoClientes = unidadUsoClientes;
    }

    public int getOpDireccionReparto() {
        return opDireccionReparto;
    }

    public void setOpDireccionReparto(int opDireccionReparto) {
        this.opDireccionReparto = opDireccionReparto;
    }

    public TbClienteDireccion getTbClienteDireccion() {
        return tbClienteDireccion;
    }

    public void setTbClienteDireccion(TbClienteDireccion tbClienteDireccion) {
        this.tbClienteDireccion = tbClienteDireccion;
    }

    public List<TbUnidadUso> getUnidadUsos() {
        return unidadUsos;
    }

    public void setUnidadUsos(List<TbUnidadUso> unidadUsos) {
        this.unidadUsos = unidadUsos;
    }
}
