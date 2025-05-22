/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author cesar
 */
public class TO_TbReclamoInspeccionInternaInstalaciones implements Serializable {

    private Long idCorrReclamoInspeccionInternaInstalaciones;
    private String idTipoInstalacionT;
    private int cantidad;
    private String idTipoEstadoInstalacionT;
    private Long idCorrReclamoInspeccionInterna;

    public TO_TbReclamoInspeccionInternaInstalaciones() {
    }

    public TO_TbReclamoInspeccionInternaInstalaciones(Long idCorrReclamoInspeccionInternaInstalaciones, String idTipoInstalacionT, int cantidad, String idTipoEstadoInstalacionT, Long idCorrReclamoInspeccionInterna) {
        this.idCorrReclamoInspeccionInternaInstalaciones = idCorrReclamoInspeccionInternaInstalaciones;
        this.idTipoInstalacionT = idTipoInstalacionT;
        this.cantidad = cantidad;
        this.idTipoEstadoInstalacionT = idTipoEstadoInstalacionT;
        this.idCorrReclamoInspeccionInterna = idCorrReclamoInspeccionInterna;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Long getIdCorrReclamoInspeccionInterna() {
        return idCorrReclamoInspeccionInterna;
    }

    public void setIdCorrReclamoInspeccionInterna(Long idCorrReclamoInspeccionInterna) {
        this.idCorrReclamoInspeccionInterna = idCorrReclamoInspeccionInterna;
    }

    public Long getIdCorrReclamoInspeccionInternaInstalaciones() {
        return idCorrReclamoInspeccionInternaInstalaciones;
    }

    public void setIdCorrReclamoInspeccionInternaInstalaciones(Long idCorrReclamoInspeccionInternaInstalaciones) {
        this.idCorrReclamoInspeccionInternaInstalaciones = idCorrReclamoInspeccionInternaInstalaciones;
    }

    public String getIdTipoEstadoInstalacionT() {
        return idTipoEstadoInstalacionT;
    }

    public void setIdTipoEstadoInstalacionT(String idTipoEstadoInstalacionT) {
        this.idTipoEstadoInstalacionT = idTipoEstadoInstalacionT;
    }

    public String getIdTipoInstalacionT() {
        return idTipoInstalacionT;
    }

    public void setIdTipoInstalacionT(String idTipoInstalacionT) {
        this.idTipoInstalacionT = idTipoInstalacionT;
    }

    @Override
    public String toString() {
        return "TO_TbReclamoInspeccionInternaInstalaciones{" + "idCorrReclamoInspeccionInternaInstalaciones=" + idCorrReclamoInspeccionInternaInstalaciones + ", idTipoInstalacionT=" + idTipoInstalacionT + ", cantidad=" + cantidad + ", idTipoEstadoInstalacionT=" + idTipoEstadoInstalacionT + ", idCorrReclamoInspeccionInterna=" + idCorrReclamoInspeccionInterna + '}';
    }
    
}
