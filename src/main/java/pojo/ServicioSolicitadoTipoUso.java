/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;
import java.io.Serializable;
/**
 *
 * @author EPS GRAU - OFIN
 */
public class ServicioSolicitadoTipoUso implements Serializable {
    private Integer idTipoUso;
    private Integer cantidad;

    public ServicioSolicitadoTipoUso() {
    }
    
    public Integer getIdTipoUso() {
        return idTipoUso;
    }

    public void setIdTipoUso(Integer idTipoUso) {
        this.idTipoUso = idTipoUso;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "ServicioSolicitadoTipoUso{" + "idTipoUso=" + idTipoUso + ", cantidad=" + cantidad + '}';
    }
}
