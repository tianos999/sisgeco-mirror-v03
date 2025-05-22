/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.recurso;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author pjatoche
 */
public class InfoValeDespacho implements Serializable {

    private long idCorrVale;
    private long idCorrCompra;
    private String enumVale;
    private BigDecimal volumenDespacho;
    private long idPozo;
    private String descPozo;
    private String cisternaParticular;
    private String cisternaEPS;
    private String nombreCliente;
    private String zonal;
    private String codigoMedidor;
    private Integer volumenInicial;
    private Integer volumenFinal;
    private String fechaRegistroVale;
    private String fechaVencimientoVale;
    
    public InfoValeDespacho() {
    }

    public String getCisternaEPS() {
        return cisternaEPS;
    }

    public void setCisternaEPS(String cisternaEPS) {
        this.cisternaEPS = cisternaEPS;
    }

    public String getCisternaParticular() {
        return cisternaParticular;
    }

    public void setCisternaParticular(String cisternaParticular) {
        this.cisternaParticular = cisternaParticular;
    }

    public String getDescPozo() {
        return descPozo;
    }

    public void setDescPozo(String descPozo) {
        this.descPozo = descPozo;
    }

    public String getEnumVale() {
        return enumVale;
    }

    public void setEnumVale(String enumVale) {
        this.enumVale = enumVale;
    }

    public long getIdCorrVale() {
        return idCorrVale;
    }

    public void setIdCorrVale(long idCorrVale) {
        this.idCorrVale = idCorrVale;
    }

    public long getIdPozo() {
        return idPozo;
    }

    public void setIdPozo(long idPozo) {
        this.idPozo = idPozo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public BigDecimal getVolumenDespacho() {
        return volumenDespacho;
    }

    public void setVolumenDespacho(BigDecimal volumenDespacho) {
        this.volumenDespacho = volumenDespacho;
    }

    public long getIdCorrCompra() {
        return idCorrCompra;
    }

    public void setIdCorrCompra(long idCorrCompra) {
        this.idCorrCompra = idCorrCompra;
    }
    
    public void setZonal(String zonal){
        this.zonal = zonal;
    }
    
    public String getZonal(){
        return zonal;
    }

    public String getFechaRegistroVale() {
        return fechaRegistroVale;
    }

    public void setFechaRegistroVale(String fechaRegistroVale) {
        this.fechaRegistroVale = fechaRegistroVale;
    }

    /**
     * @return the codigoMedidor
     */
    public String getCodigoMedidor() {
        return codigoMedidor;
    }

    /**
     * @param codigoMedidor the codigoMedidor to set
     */
    public void setCodigoMedidor(String codigoMedidor) {
        this.codigoMedidor = codigoMedidor;
    }

    /**
     * @return the volumenInicial
     */
    public Integer getVolumenInicial() {
        return volumenInicial;
    }

    /**
     * @param volumenInicial the volumenInicial to set
     */
    public void setVolumenInicial(Integer volumenInicial) {
        this.volumenInicial = volumenInicial;
    }

    /**
     * @return the volumenFinal
     */
    public Integer getVolumenFinal() {
        return volumenFinal;
    }

    /**
     * @param volumenFinal the volumenFinal to set
     */
    public void setVolumenFinal(Integer volumenFinal) {
        this.volumenFinal = volumenFinal;
    }

    public String getFechaVencimientoVale() {
        return fechaVencimientoVale;
    }

    public void setFechaVencimientoVale(String fechaVencimientoVale) {
        this.fechaVencimientoVale = fechaVencimientoVale;
    }
    
}
