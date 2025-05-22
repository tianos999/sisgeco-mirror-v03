/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author USUARIO
 */
public class SolicitudRecuperoConsumoIndebido implements Serializable {

    private long idCategoria;
    private BigDecimal importe;
    private BigDecimal volumen;
    private String idMotivoRecuperoT;
    private Long numSolicitud;
    private String idModalidadPagoT;
    private Integer cantidadMeses;

    public SolicitudRecuperoConsumoIndebido() {
    }

    public long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public BigDecimal getVolumen() {
        return volumen;
    }

    public void setVolumen(BigDecimal volumen) {
        this.volumen = volumen;
    }

    public String getIdMotivoRecuperoT() {
        return idMotivoRecuperoT;
    }

    public void setIdMotivoRecuperoT(String idMotivoRecuperoT) {
        this.idMotivoRecuperoT = idMotivoRecuperoT;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getIdModalidadPagoT() {
        return idModalidadPagoT;
    }

    public void setIdModalidadPagoT(String idModalidadPagoT) {
        this.idModalidadPagoT = idModalidadPagoT;
    }

    public Integer getCantidadMeses() {
        return cantidadMeses;
    }

    public void setCantidadMeses(Integer cantidadMeses) {
        this.cantidadMeses = cantidadMeses;
    }
    
}
