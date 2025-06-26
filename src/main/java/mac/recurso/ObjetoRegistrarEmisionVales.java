/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.recurso;

import java.io.Serializable;
import java.math.BigDecimal;

import to.TO_ValeGuiaRemision;

/**
 *
 * @author pjatoche
 */
public class ObjetoRegistrarEmisionVales implements Serializable {

    private long numCompraVale;
    private BigDecimal cantidadM3;
    private boolean valesIguales;
    private long idPozo;
    private Long numInscripcion;
    private String descPozo;
    private String idMedioDespacho;
    private String placaCisterna;
    private String idCorrValesGenerados; // servidor 
    private Integer numZonaDestino;
    private Integer numViaDestino;    
    private String referenciaDestino;
    private BigDecimal importeTotalVale;
    private int numDiasFechaVencimiento; 
    
    private TO_ValeGuiaRemision toValeGuiaRemision;
       
    public ObjetoRegistrarEmisionVales() {
    }

    public BigDecimal getCantidadM3() {
        return cantidadM3;
    }

    public void setCantidadM3(BigDecimal cantidadM3) {
        this.cantidadM3 = cantidadM3;
    }

    public String getIdMedioDespacho() {
        return idMedioDespacho;
    }

    public void setIdMedioDespacho(String idMedioDespacho) {
        this.idMedioDespacho = idMedioDespacho;
    }

    public long getIdPozo() {
        return idPozo;
    }

    public void setIdPozo(long idPozo) {
        this.idPozo = idPozo;
    }

    public long getNumCompraVale() {
        return numCompraVale;
    }

    public void setNumCompraVale(long numCompraVale) {
        this.numCompraVale = numCompraVale;
    }

    public String getPlacaCisterna() {
        return placaCisterna;
    }

    public void setPlacaCisterna(String placaCisterna) {
        this.placaCisterna = placaCisterna;
    }

    public boolean isValesIguales() {
        return valesIguales;
    }

    public void setValesIguales(boolean valesIguales) {
        this.valesIguales = valesIguales;
    }

    public String getDescPozo() {
        return descPozo;
    }

    public void setDescPozo(String descPozo) {
        this.descPozo = descPozo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdCorrValesGenerados() {
        return idCorrValesGenerados;
    }

    public void setIdCorrValesGenerados(String idCorrValesGenerados) {
        this.idCorrValesGenerados = idCorrValesGenerados;
    }

    public Integer getNumViaDestino() {
        return numViaDestino;
    }

    public void setNumViaDestino(Integer numViaDestino) {
        this.numViaDestino = numViaDestino;
    }

    public Integer getNumZonaDestino() {
        return numZonaDestino;
    }

    public void setNumZonaDestino(Integer numZonaDestino) {
        this.numZonaDestino = numZonaDestino;
    }

    public BigDecimal getImporteTotalVale() {
        return importeTotalVale;
    }

    public void setImporteTotalVale(BigDecimal importeTotalVale) {
        this.importeTotalVale = importeTotalVale;
    }

    public int getNumDiasFechaVencimiento() {
        return numDiasFechaVencimiento;
    }

    public void setNumDiasFechaVencimiento(int numDiasFechaVencimiento) {
        this.numDiasFechaVencimiento = numDiasFechaVencimiento;
    }

    public TO_ValeGuiaRemision getToValeGuiaRemision() {
        return toValeGuiaRemision;
    }

    public void setToValeGuiaRemision(TO_ValeGuiaRemision toValeGuiaRemision) {
        this.toValeGuiaRemision = toValeGuiaRemision;
    }

    public String getReferenciaDestino() {
        return referenciaDestino;
    }

    public void setReferenciaDestino(String referenciaDestino) {
        this.referenciaDestino = referenciaDestino;
    }
    
}
