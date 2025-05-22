/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author jacos
 */
public class TO_DetalleFichaEcoeficiencia implements Serializable {
   
    private Long idCorrFichaEcoeficienciaDetalle;
    private String idIndicadorT;
    private BigDecimal costoTotal;
    private BigDecimal costo;
    private String flujoEcoeficiencia;
    private Boolean cumplimiento;
    private MultipartFile multiPartFile;
    private Boolean flagModificoArchivo;
    private String rutaArchivo;

    public TO_DetalleFichaEcoeficiencia() {
    }

    public Long getIdCorrFichaEcoeficienciaDetalle() {
        return idCorrFichaEcoeficienciaDetalle;
    }

    public void setIdCorrFichaEcoeficienciaDetalle(Long idCorrFichaEcoeficienciaDetalle) {
        this.idCorrFichaEcoeficienciaDetalle = idCorrFichaEcoeficienciaDetalle;
    }

    public String getIdIndicadorT() {
        return idIndicadorT;
    }

    public void setIdIndicadorT(String idIndicadorT) {
        this.idIndicadorT = idIndicadorT;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public String getFlujoEcoeficiencia() {
        return flujoEcoeficiencia;
    }

    public void setFlujoEcoeficiencia(String flujoEcoeficiencia) {
        this.flujoEcoeficiencia = flujoEcoeficiencia;
    }

    public Boolean getCumplimiento() {
        return cumplimiento;
    }

    public void setCumplimiento(Boolean cumplimiento) {
        this.cumplimiento = cumplimiento;
    }

    public MultipartFile getMultiPartFile() {
        return multiPartFile;
    }

    public void setMultiPartFile(MultipartFile multiPartFile) {
        this.multiPartFile = multiPartFile;
    }

    public Boolean getFlagModificoArchivo() {
        return flagModificoArchivo;
    }

    public void setFlagModificoArchivo(Boolean flagModificoArchivo) {
        this.flagModificoArchivo = flagModificoArchivo;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }
    
    
}
