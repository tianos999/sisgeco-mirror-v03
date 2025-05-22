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
public class TO_PredioDireccion implements Serializable {

    private Long numPredio;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer numZona;
    private Integer numVia;
    private Integer idZona;
    private Integer idVia;
    private String manzana;
    private String lote;
    private String numeroMunicipal;
    private String block;
    private Integer piso;
    private String numero; 
    private String referencia;
    private String tipoVia;
    private String descVia;
    private String tipoZona;
    private String descZona;
    private String descProvincia;
    private String descDistrito;
    private String direccionCompleta;
    private String numDepartamento;

    public TO_PredioDireccion() {
    }

    public TO_PredioDireccion(Long numPredio, Integer idProvincia, Integer idDistrito, Integer numZona, Integer numVia, Integer idZona, Integer idVia, String numero, String lote, Integer piso, String manzana, String referencia) {
        this.numPredio = numPredio;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.numZona = numZona;
        this.numVia = numVia;
        this.idZona = idZona;
        this.idVia = idVia;
        this.numero = numero;
        this.lote = lote;
        this.piso = piso;
        this.manzana = manzana;
        this.referencia = referencia;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescVia() {
        return descVia;
    }

    public void setDescVia(String descVia) {
        this.descVia = descVia;
    }

    public String getDescZona() {
        return descZona;
    }

    public void setDescZona(String descZona) {
        this.descZona = descZona;
    }

    public String getTipoVia() {
        return tipoVia;
    }

    public void setTipoVia(String tipoVia) {
        this.tipoVia = tipoVia;
    }

    public String getTipoZona() {
        return tipoZona;
    }

    public void setTipoZona(String tipoZona) {
        this.tipoZona = tipoZona;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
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

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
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

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Integer getPiso() {
        return piso;
    }

    public void setPiso(Integer piso) {
        this.piso = piso;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getNumeroMunicipal() {
        return numeroMunicipal;
    }

    public void setNumeroMunicipal(String numeroMunicipal) {
        this.numeroMunicipal = numeroMunicipal;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public String getNumDepartamento() {
        return numDepartamento;
    }

    public void setNumDepartamento(String numDepartamento) {
        this.numDepartamento = numDepartamento;
    }
    
}
