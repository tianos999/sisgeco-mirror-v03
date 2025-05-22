/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TO_TableBeanBinding_SumiUsuario implements Serializable {

    private Integer numAuto;
    private Integer idProvi;
    private Integer idDistri;
    private String idTipoResponsable;
    private Boolean habilitado;
    private String fechaAlta;
    private String fechaBaja;
    private Long numIncrip;
    private String numDocu;
    private String nombreRes;
    private String dirResp;
    private String email;
    private String telefono;
    private String tipoDocu;
    private String idCliente;
    private String descTipoResponsable = "";
    private String descTipoDocumento = "";
    boolean recibo = false;
    private Integer idZona = 0;
    private Integer idVia = 0;
    private Integer idLote = 0;
    private Integer idSubLote = 0;
    private String manzana = "";
    private Long idPredio;

    public TO_TableBeanBinding_SumiUsuario() {
    }

    public TO_TableBeanBinding_SumiUsuario(Integer numAuto, Integer idProvi, Integer idDistri, String idTipoResponsable, Boolean habilitado, String fechaAlta, String fechaBaja, Long numIncrip, String numDocu, String nombreRes, String dirResp, String email, String telefono, String tipoDocu, String idCliente) {
        this.numAuto = numAuto;
        this.idProvi = idProvi;
        this.idDistri = idDistri;
        this.idTipoResponsable = idTipoResponsable;
        this.habilitado = habilitado;
        this.fechaAlta = fechaAlta;
        this.fechaBaja = fechaBaja;
        this.numIncrip = numIncrip;
        this.numDocu = numDocu;
        this.nombreRes = nombreRes;
        this.dirResp = dirResp;
        this.email = email;
        this.telefono = telefono;
        this.tipoDocu = tipoDocu;
        this.idCliente = idCliente;
    }

    public String getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(String fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public String getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(String fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

    public Integer getIdDistri() {
        return idDistri;
    }

    public void setIdDistri(Integer idDistri) {
        this.idDistri = idDistri;
    }

    public Integer getIdProvi() {
        return idProvi;
    }

    public void setIdProvi(Integer idProvi) {
        this.idProvi = idProvi;
    }

    public String getIdTipoResponsable() {
        return idTipoResponsable;
    }

    public void setIdTipoResponsable(String idTipoResponsable) {
        this.idTipoResponsable = idTipoResponsable;
    }

    public Integer getNumAuto() {
        return numAuto;
    }

    public void setNumAuto(Integer numAuto) {
        this.numAuto = numAuto;
    }

    public Long getNumIncrip() {
        return numIncrip;
    }

    public void setNumIncrip(java.math.BigInteger numIncrip) {
        this.numIncrip = Long.parseLong(numIncrip.toString());
    }

    public String getNumDocu() {
        return numDocu;
    }

    public void setNumDocu(String numDocu) {
        this.numDocu = numDocu;
    }

    public String getDirResp() {
        return dirResp;
    }

    public void setDirResp(String dirResp) {
        this.dirResp = helperWeb.HelperCadenas.convierteComillasQuotHtml(dirResp);
    }

    public String getNombreRes() {
        return nombreRes;
    }

    public void setNombreRes(String nombreRes) {
        this.nombreRes = nombreRes;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTipoDocu() {
        return tipoDocu;
    }

    public void setTipoDocu(String tipoDocu) {
        this.tipoDocu = tipoDocu;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getDescTipoResponsable() {
        return descTipoResponsable;
    }

    public void setDescTipoResponsable(String descTipoResponsable) {
        this.descTipoResponsable = descTipoResponsable;
    }

    public String getDescTipoDocumento() {
        return descTipoDocumento;
    }

    public void setDescTipoDocumento(String descTipoDocumento) {
        this.descTipoDocumento = descTipoDocumento;
    }

    public boolean isRecibo() {
        return recibo;
    }

    public void setRecibo(boolean recibo) {
        this.recibo = recibo;
    }

    public Integer getIdLote() {
        return idLote;
    }

    public void setIdLote(Integer idLote) {
        this.idLote = idLote;
    }

    public Integer getIdSubLote() {
        return idSubLote;
    }

    public void setIdSubLote(Integer idSubLote) {
        this.idSubLote = idSubLote;
    }

    public Integer getIdVia() {
        return idVia;
    }

    public void setIdVia(Integer idVia) {
        this.idVia = idVia;
    }

    public Integer getIdZona() {
        return idZona;
    }

    public void setIdZona(Integer idZona) {
        this.idZona = idZona;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public Long getIdPredio() {
        return idPredio;
    }

    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }
}
