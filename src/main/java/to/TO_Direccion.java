/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbClienteDireccion;
import java.io.Serializable;
import pojo.TableBeanBinding_ClienteDireccion;
import pojo.TableBeanBinding_SuministroDireccion;

/**
 *
 * @author Propietario
 */
public class TO_Direccion implements Serializable {

    private Long numPredio;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer numZona;
    private Integer numVia;
    private Integer idZona;
    private Integer idVia;
    private String numero;
    private String lote;
    private Integer piso;
    private String manzana;
    private String referencia;
    private String tipoVia;
    private String descVia;
    private String tipoZona;
    private String descZona;
    private String descProvincia;
    private String descDistrito;
    private String direccionCompleta;
    private String departamento;

    public TO_Direccion() {
    }

    public TO_Direccion(TableBeanBinding_ClienteDireccion tbbcd) {
        this.idProvincia = tbbcd.getIdProvincia();
        this.descProvincia = tbbcd.getDescripcionProvincia();
        this.idDistrito = tbbcd.getIdDistrito();
        this.descDistrito = tbbcd.getDescripcionDistrito();
        this.numVia = tbbcd.getNumVia();
        this.tipoVia = tbbcd.getIdTipoViaT();
        this.descVia = tbbcd.getDescripcionVia();
        this.numZona = tbbcd.getNumZona();
        this.tipoZona = tbbcd.getIdTipoZonaT();
        this.descZona = tbbcd.getDescripcionZona();
        this.manzana = tbbcd.getManzana();
        this.lote = tbbcd.getLote();
        this.numero = tbbcd.getNroMunicipal();
        this.departamento = tbbcd.getNroDepartamento();
        this.referencia = tbbcd.getReferencia();
        this.direccionCompleta = tbbcd.getDireccion();
    }

    public TO_Direccion(TbClienteDireccion tbClienteDireccion) {
        this.idProvincia = tbClienteDireccion.getIdProvincia();
        this.idDistrito = tbClienteDireccion.getIdDistrito();
        this.numZona = tbClienteDireccion.getNumZona();
        this.numVia = tbClienteDireccion.getNumVia();
        this.numero = tbClienteDireccion.getNroMunicipal();
        this.lote = tbClienteDireccion.getLote();
        this.manzana = tbClienteDireccion.getManzana();
        this.referencia = tbClienteDireccion.getReferencia();
        this.direccionCompleta = tbClienteDireccion.getDireccion();
    }

    public TO_Direccion(Long numPredio, Integer idProvincia, Integer idDistrito, Integer numZona, Integer numVia, Integer idZona, Integer idVia, String numero, String lote, Integer piso, String manzana, String referencia) {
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

    public TO_Direccion(TableBeanBinding_SuministroDireccion tbbcd) {
        this.idProvincia = tbbcd.getIdProvincia();
        this.descProvincia = tbbcd.getDescripcionProvincia();
        this.idDistrito = tbbcd.getIdDistrito();
        this.descDistrito = tbbcd.getDescripcionDistrito();
        this.numVia = tbbcd.getNumVia();
        this.tipoVia = tbbcd.getIdTipoViaT();
        this.descVia = tbbcd.getDescripcionVia();
        this.numZona = tbbcd.getNumZona();
        this.tipoZona = tbbcd.getIdTipoZonaT();
        this.descZona = tbbcd.getDescripcionZona();
        this.manzana = tbbcd.getManzana();
        this.lote = tbbcd.getLote();
        this.numero = tbbcd.getNroMunicipal();
        this.departamento = tbbcd.getNroDepartamento();
        this.referencia = tbbcd.getReferencia();
        this.direccionCompleta = tbbcd.getDireccion();
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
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

    @Override
    public String toString() {
        return "TO_Direccion{" + "numPredio=" + numPredio + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", numZona=" + numZona + ", numVia=" + numVia + ", idZona=" + idZona + ", idVia=" + idVia + ", numero=" + numero + ", lote=" + lote + ", piso=" + piso + ", manzana=" + manzana + ", referencia=" + referencia + ", tipoVia=" + tipoVia + ", descVia=" + descVia + ", tipoZona=" + tipoZona + ", descZona=" + descZona + ", descProvincia=" + descProvincia + ", descDistrito=" + descDistrito + ", direccionCompleta=" + direccionCompleta + ", departamento=" + departamento + '}';
    }    
}
