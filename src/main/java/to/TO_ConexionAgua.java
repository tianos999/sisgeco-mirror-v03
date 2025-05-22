/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author jacosta
 */
public class TO_ConexionAgua implements Serializable {

    private Long numInscripcion;
    private String fechaAgua;
    private String idSituConAgua;
    private String idCaracteAgua;
    private String idMaterialConAgua;
    private String idDiametroRedAgua;
    private String longiConAgua;
    private String idMaterialCajaAgua;
    private String idUbiCajaAgua;
    private String idDiametroConAgua;
    private String idTipoAbasteAgua;
    private String idEntidadEjecutora;
    private Integer idSectorConAgua;
    private String idMarcoTapaT;
    private String idMaterialMarcoTapaT;
    private String idEstadoMarcoTapaT;
    private String idExistenFugasT;
    private String idNivelPresionT;
    private BigDecimal distanciaExtremoIzqCaja;
    private BigDecimal distanciaFronteraCaja;
    private String idSituacionCajaAguaT;
    private String idEstadoCajaAguaT;
    private Boolean flagCajaVisible;

    public TO_ConexionAgua() {
    }

    public TO_ConexionAgua(Long numInscripcion, String fechaAgua, String idSituConAgua, String idCaracteAgua, String idMaterialConAgua, String idDiametroRedAgua, String longiConAgua, String idMaterialCajaAgua, String idUbiCajaAgua, String idDiametroConAgua, String idTipoAbasteAgua, String idEntidadEjecutora, Integer idSectorConAgua) {
        this.numInscripcion = numInscripcion;
        this.fechaAgua = fechaAgua;
        this.idSituConAgua = idSituConAgua;
        this.idCaracteAgua = idCaracteAgua;
        this.idMaterialConAgua = idMaterialConAgua;
        this.idDiametroRedAgua = idDiametroRedAgua;
        this.longiConAgua = longiConAgua;
        this.idMaterialCajaAgua = idMaterialCajaAgua;
        this.idUbiCajaAgua = idUbiCajaAgua;
        this.idDiametroConAgua = idDiametroConAgua;
        this.idTipoAbasteAgua = idTipoAbasteAgua;
        this.idEntidadEjecutora = idEntidadEjecutora;
        this.idSectorConAgua = idSectorConAgua;
    }

    public Integer getIdSectorConAgua() {
        return idSectorConAgua;
    }

    public void setIdSectorConAgua(Integer idSectorConAgua) {
        this.idSectorConAgua = idSectorConAgua;
    }

    public String getFechaAgua() {
        return fechaAgua;
    }

    public void setFechaAgua(String fechaAgua) {
        this.fechaAgua = fechaAgua;
    }

    public String getIdCaracteAgua() {
        return idCaracteAgua;
    }

    public void setIdCaracteAgua(String idCaracteAgua) {
        this.idCaracteAgua = idCaracteAgua;
    }

    public String getIdDiametroConAgua() {
        return idDiametroConAgua;
    }

    public void setIdDiametroConAgua(String idDiametroConAgua) {
        this.idDiametroConAgua = idDiametroConAgua;
    }

    public String getIdDiametroRedAgua() {
        return idDiametroRedAgua;
    }

    public void setIdDiametroRedAgua(String idDiametroRedAgua) {
        this.idDiametroRedAgua = idDiametroRedAgua;
    }

    public String getIdEntidadEjecutora() {
        return idEntidadEjecutora;
    }

    public void setIdEntidadEjecutora(String idEntidadEjecutora) {
        this.idEntidadEjecutora = idEntidadEjecutora;
    }

    public String getIdMaterialCajaAgua() {
        return idMaterialCajaAgua;
    }

    public void setIdMaterialCajaAgua(String idMaterialCajaAgua) {
        this.idMaterialCajaAgua = idMaterialCajaAgua;
    }

    public String getIdMaterialConAgua() {
        return idMaterialConAgua;
    }

    public void setIdMaterialConAgua(String idMaterialConAgua) {
        this.idMaterialConAgua = idMaterialConAgua;
    }

    public String getIdSituConAgua() {
        return idSituConAgua;
    }

    public void setIdSituConAgua(String idSituConAgua) {
        this.idSituConAgua = idSituConAgua;
    }

    public String getIdTipoAbasteAgua() {
        return idTipoAbasteAgua;
    }

    public void setIdTipoAbasteAgua(String idTipoAbasteAgua) {
        this.idTipoAbasteAgua = idTipoAbasteAgua;
    }

    public String getIdUbiCajaAgua() {
        return idUbiCajaAgua;
    }

    public void setIdUbiCajaAgua(String idUbiCajaAgua) {
        this.idUbiCajaAgua = idUbiCajaAgua;
    }

    public String getLongiConAgua() {
        return longiConAgua;
    }

    public void setLongiConAgua(String longiConAgua) {
        this.longiConAgua = longiConAgua;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdMarcoTapaT() {
        return idMarcoTapaT;
    }

    public void setIdMarcoTapaT(String idMarcoTapaT) {
        this.idMarcoTapaT = idMarcoTapaT;
    }

    public String getIdMaterialMarcoTapaT() {
        return idMaterialMarcoTapaT;
    }

    public void setIdMaterialMarcoTapaT(String idMaterialMarcoTapaT) {
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
    }

    public String getIdEstadoMarcoTapaT() {
        return idEstadoMarcoTapaT;
    }

    public void setIdEstadoMarcoTapaT(String idEstadoMarcoTapaT) {
        this.idEstadoMarcoTapaT = idEstadoMarcoTapaT;
    }

    public String getIdExistenFugasT() {
        return idExistenFugasT;
    }

    public void setIdExistenFugasT(String idExistenFugasT) {
        this.idExistenFugasT = idExistenFugasT;
    }

    public String getIdNivelPresionT() {
        return idNivelPresionT;
    }

    public void setIdNivelPresionT(String idNivelPresionT) {
        this.idNivelPresionT = idNivelPresionT;
    }

    public BigDecimal getDistanciaExtremoIzqCaja() {
        return distanciaExtremoIzqCaja;
    }

    public void setDistanciaExtremoIzqCaja(BigDecimal distanciaExtremoIzqCaja) {
        this.distanciaExtremoIzqCaja = distanciaExtremoIzqCaja;
    }

    public BigDecimal getDistanciaFronteraCaja() {
        return distanciaFronteraCaja;
    }

    public void setDistanciaFronteraCaja(BigDecimal distanciaFronteraCaja) {
        this.distanciaFronteraCaja = distanciaFronteraCaja;
    }

    public String getIdSituacionCajaAguaT() {
        return idSituacionCajaAguaT;
    }

    public void setIdSituacionCajaAguaT(String idSituacionCajaAguaT) {
        this.idSituacionCajaAguaT = idSituacionCajaAguaT;
    }

    public String getIdEstadoCajaAguaT() {
        return idEstadoCajaAguaT;
    }

    public void setIdEstadoCajaAguaT(String idEstadoCajaAguaT) {
        this.idEstadoCajaAguaT = idEstadoCajaAguaT;
    }

    public Boolean getFlagCajaVisible() {
        return flagCajaVisible;
    }

    public void setFlagCajaVisible(Boolean flagCajaVisible) {
        this.flagCajaVisible = flagCajaVisible;
    }
    
}
