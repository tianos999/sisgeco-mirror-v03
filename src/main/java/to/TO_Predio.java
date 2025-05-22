/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Propietario
 */
public class TO_Predio implements Serializable {

    private Long idPredio;
    private Integer sectorComercial;
    private Integer idManzana;
    private Integer idLote;
    private Integer idSubLote;
    private Integer idProvi;
    private Integer idDistri;
    private String direccion;
    private String estadoPredio;
    private Integer numVia;
    private Integer numZona;
    private String codCatastral;
    private TO_PredioComplementario to_PredioComplementario;
    private TO_PredioDireccion to_PredioDireccion;
    private String nombreTitular;
    private String idTipoDocTitular;
    private String numDocTitular;
    private String apPaternoTitular;
    private String apMaternoTitular;
    private String nombreCompletoTitular;
    private String suministro;
    private String idTipoConstruccion;
    private Boolean flagConexionAgua;
    private Boolean flagConexionDesague;
    private String idOrigenCoaguaFisicaT;
    private String idOrigenCodesaFisicaT;
    private Long idCorrProyectoCoagua;
    private Long idCorrProyectoCodesa;
    private Long numSuministroElectrico;
    private String numFactibilidad;

    public TO_Predio() {
    }

    public TO_Predio(Long idPredio, Integer sectorComercial, Integer idManzana, Integer idLote, Integer idSubLote, Integer idProvi, Integer idDistri, String direccion, String estadoPredio, Integer numVia, Integer numZona) {
        this.idPredio = idPredio;
        this.sectorComercial = sectorComercial;
        this.idManzana = idManzana;
        this.idLote = idLote;
        this.idSubLote = idSubLote;
        this.idProvi = idProvi;
        this.idDistri = idDistri;
        this.direccion = direccion;
        this.estadoPredio = estadoPredio;
        this.numVia = numVia;
        this.numZona = numZona;
    }
    

    public String getIdTipoConstruccion() {
        return idTipoConstruccion;
    }

    public void setIdTipoConstruccion(String idTipoConstruccion) {
        this.idTipoConstruccion = idTipoConstruccion;
    }

    public String getSuministro() {
        return suministro;
    }

    public void setSuministro(String suministro) {
        this.suministro = suministro;
    }

    public String getNombreCompletoTitular() {
        return ((getNombreTitular()!=null)? getNombreTitular():"") + " " + ((getApPaternoTitular() != null) ? getApPaternoTitular() : "") + " " + ((getApMaternoTitular() != null) ? getApMaternoTitular() : "");
    }

    public void setNombreCompletoTitular(String nombreCompleto) {
        this.nombreCompletoTitular = nombreCompleto;
    }

    public String getApMaternoTitular() {
        return apMaternoTitular;
    }

    public void setApMaternoTitular(String apMaternoTitular) {
        this.apMaternoTitular = apMaternoTitular;
    }

    public String getApPaternoTitular() {
        return apPaternoTitular;
    }

    public void setApPaternoTitular(String apPaternoTitular) {
        this.apPaternoTitular = apPaternoTitular;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEstadoPredio() {
        return estadoPredio;
    }

    public void setEstadoPredio(String estadoPredio) {
        this.estadoPredio = estadoPredio;
    }

    public Integer getIdDistri() {
        return idDistri;
    }

    public void setIdDistri(Integer idDistri) {
        this.idDistri = idDistri;
    }

    public Integer getIdLote() {
        return idLote;
    }

    public void setIdLote(Integer idLote) {
        this.idLote = idLote;
    }

    public Integer getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(Integer idManzana) {
        this.idManzana = idManzana;
    }

    public Integer getIdProvi() {
        return idProvi;
    }

    public void setIdProvi(Integer idProvi) {
        this.idProvi = idProvi;
    }

    public Integer getIdSubLote() {
        return idSubLote;
    }

    public void setIdSubLote(Integer idSubLote) {
        this.idSubLote = idSubLote;
    }

    public Long getIdPredio() {
        return idPredio;
    }

    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }

    public Integer getSectorComercial() {
        return sectorComercial;
    }

    public void setSectorComercial(Integer sectorComercial) {
        this.sectorComercial = sectorComercial;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public TO_PredioDireccion getTo_PredioDireccion() {
        return to_PredioDireccion;
    }

    public void setTo_PredioDireccion(TO_PredioDireccion to_PredioDireccion) {
        this.to_PredioDireccion = to_PredioDireccion;
    }

    public TO_PredioComplementario getTo_PredioComplementario() {
        return to_PredioComplementario;
    }

    public void setTo_PredioComplementario(TO_PredioComplementario to_PredioComplementario) {
        this.to_PredioComplementario = to_PredioComplementario;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getIdTipoDocTitular() {
        return idTipoDocTitular;
    }

    public void setIdTipoDocTitular(String idTipoDocTitular) {
        this.idTipoDocTitular = idTipoDocTitular;
    }

    public String getNumDocTitular() {
        return numDocTitular;
    }

    public void setNumDocTitular(String numDocTitular) {
        this.numDocTitular = numDocTitular;
    }

    public Boolean getFlagConexionAgua() {
        return flagConexionAgua;
    }

    public void setFlagConexionAgua(Boolean flagConexionAgua) {
        this.flagConexionAgua = flagConexionAgua;
    }

    public Boolean getFlagConexionDesague() {
        return flagConexionDesague;
    }

    public void setFlagConexionDesague(Boolean flagConexionDesague) {
        this.flagConexionDesague = flagConexionDesague;
    }    

    public String getIdOrigenCoaguaFisicaT() {
        return idOrigenCoaguaFisicaT;
    }

    public void setIdOrigenCoaguaFisicaT(String idOrigenCoaguaFisicaT) {
        this.idOrigenCoaguaFisicaT = idOrigenCoaguaFisicaT;
    }

    public String getIdOrigenCodesaFisicaT() {
        return idOrigenCodesaFisicaT;
    }

    public void setIdOrigenCodesaFisicaT(String idOrigenCodesaFisicaT) {
        this.idOrigenCodesaFisicaT = idOrigenCodesaFisicaT;
    }

    public Long getIdCorrProyectoCoagua() {
        return idCorrProyectoCoagua;
    }

    public void setIdCorrProyectoCoagua(Long idCorrProyectoCoagua) {
        this.idCorrProyectoCoagua = idCorrProyectoCoagua;
    }

    public Long getIdCorrProyectoCodesa() {
        return idCorrProyectoCodesa;
    }

    public void setIdCorrProyectoCodesa(Long idCorrProyectoCodesa) {
        this.idCorrProyectoCodesa = idCorrProyectoCodesa;
    }

    public Long getNumSuministroElectrico() {
        return numSuministroElectrico;
    }

    public void setNumSuministroElectrico(Long numSuministroElectrico) {
        this.numSuministroElectrico = numSuministroElectrico;
    }

    public String getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(String numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }
}
