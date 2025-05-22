/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.util.List;
import pojo.DetalleServConc;

/**
 *
 * @author jacostap
 */
public class TO_ReciboFacturacionParaSolicitudAplicacion implements Comparable<TO_ReciboFacturacionParaSolicitudAplicacion>{
    private long idCorrRecFac;
    private BigDecimal montoOriginal;
    private BigDecimal nuevoMonto;
    private BigDecimal montoNota;
    private Integer idTipoNotaGeneradaT;
    private int nuevoVolumen;
    private int mesFacturacion;
    private int anioFacturacion;
    private List<DetalleServConc> listaDetalleConceptos;

    public TO_ReciboFacturacionParaSolicitudAplicacion() {
    }
    public long getIdCorrRecFac() {
        return idCorrRecFac;
    }

    public void setIdCorrRecFac(long idCorrRecFac) {
        this.idCorrRecFac = idCorrRecFac;
    }

    public BigDecimal getMontoOriginal() {
        return montoOriginal;
    }

    public void setMontoOriginal(BigDecimal montoOriginal) {
        this.montoOriginal = montoOriginal;
    }

    public BigDecimal getNuevoMonto() {
        return nuevoMonto;
    }

    public void setNuevoMonto(BigDecimal nuevoMonto) {
        this.nuevoMonto = nuevoMonto;
    }

    public BigDecimal getMontoNota() {
        return montoNota;
    }

    public void setMontoNota(BigDecimal montoNota) {
        this.montoNota = montoNota;
    }

    public Integer getIdTipoNotaGeneradaT() {
        return idTipoNotaGeneradaT;
    }

    public void setIdTipoNotaGeneradaT(Integer idTipoNotaGeneradaT) {
        this.idTipoNotaGeneradaT = idTipoNotaGeneradaT;
    }

    public int getNuevoVolumen() {
        return nuevoVolumen;
    }

    public void setNuevoVolumen(int nuevoVolumen) {
        this.nuevoVolumen = nuevoVolumen;
    }

    public int getMesFacturacion() {
        return mesFacturacion;
    }

    public void setMesFacturacion(int mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
    }

    public int getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(int anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public List<DetalleServConc> getListaDetalleConceptos() {
        return listaDetalleConceptos;
    }

    public void setListaDetalleConceptos(List<DetalleServConc> listaDetalleConceptos) {
        this.listaDetalleConceptos = listaDetalleConceptos;
    }
    
    @Override
    public int compareTo(TO_ReciboFacturacionParaSolicitudAplicacion o) {
        return (int) (this.idCorrRecFac - o.getIdCorrRecFac());
    }
}
