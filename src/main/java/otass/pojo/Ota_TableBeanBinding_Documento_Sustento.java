/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author Pk
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Documento_Sustento.sp_ota_documentos_sustento", query = "select * from sp_ota_documentos_sustento()", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getDocumentoSustento"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Documento_Sustento.sp_ota_documento_sustento", query = "select * from sp_ota_documento_sustento(?)", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getDocumentoSustento"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Documento_Sustento.sp_ota_documento_sustento_datos_ultimo_documento_origen", query = "select * from sp_ota_documento_sustento_datos_ultimo_documento_origen(?,?)", resultSetMapping = "Ota_TableBeanBinding_Proyecto_getDocumentoSustento")
})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_Proyecto_getDocumentoSustento", entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Documento_Sustento.class)})

public class Ota_TableBeanBinding_Documento_Sustento implements Serializable {

    @Id
    private Long idDocumentoSustento;
    private String idDocumentoSustentoAux;
    private Integer idTipoDocumentoSustentoT;
    private String desTipoDocumentoSustentoT;
    private String codigoDocumentoSustento;
    private String fechaDocumentoSustento;
    private Integer idTipoDocumentoOrigenT;
    private String desTipoDocumentoOrigenT;
    private String codigoDocumentoOrigen;
    private String fechaDocumentoOrigen;
    private String numDocumentoIdentidad;
    private String nombreRazonSocial;
    private String desTipoPersonalT;        
    private String nombreProyectoOtass;
    private String monto;
    private String descripcion;
    private String url;
    private String fechaRegistro;
    private String idMetaDetalle;

    public Ota_TableBeanBinding_Documento_Sustento() {
    }

    public Long getIdDocumentoSustento() {
        return idDocumentoSustento;
    }

    public void setIdDocumentoSustento(Long idDocumentoSustento) {
        this.idDocumentoSustento = idDocumentoSustento;
    }

    public String getIdDocumentoSustentoAux() {
        return idDocumentoSustentoAux;
    }

    public void setIdDocumentoSustentoAux(String idDocumentoSustentoAux) {
        this.idDocumentoSustentoAux = idDocumentoSustentoAux;
    }

    public Integer getIdTipoDocumentoSustentoT() {
        return idTipoDocumentoSustentoT;
    }

    public void setIdTipoDocumentoSustentoT(Integer idTipoDocumentoSustentoT) {
        this.idTipoDocumentoSustentoT = idTipoDocumentoSustentoT;
    }

    public String getCodigoDocumentoSustento() {
        return codigoDocumentoSustento;
    }

    public void setCodigoDocumentoSustento(String codigoDocumentoSustento) {
        this.codigoDocumentoSustento = codigoDocumentoSustento;
    }

    public String getFechaDocumentoSustento() {
        return fechaDocumentoSustento;
    }

    public void setFechaDocumentoSustento(String fechaDocumentoSustento) {
        this.fechaDocumentoSustento = fechaDocumentoSustento;
    }
    
    public Integer getIdTipoDocumentoOrigenT() {
        return idTipoDocumentoOrigenT;
    }

    public void setIdTipoDocumentoOrigenT(Integer idTipoDocumentoOrigenT) {
        this.idTipoDocumentoOrigenT = idTipoDocumentoOrigenT;
    }

    public String getCodigoDocumentoOrigen() {
        return codigoDocumentoOrigen;
    }

    public void setCodigoDocumentoOrigen(String codigoDocumentoOrigen) {
        this.codigoDocumentoOrigen = codigoDocumentoOrigen;
    }

    public String getFechaDocumentoOrigen() {
        return fechaDocumentoOrigen;
    }

    public void setFechaDocumentoOrigen(String fechaDocumentoOrigen) {
        this.fechaDocumentoOrigen = fechaDocumentoOrigen;
    }
    
    public String getDesTipoDocumentoSustentoT() {
        return desTipoDocumentoSustentoT;
    }

    public void setDesTipoDocumentoSustentoT(String desTipoDocumentoSustentoT) {
        this.desTipoDocumentoSustentoT = desTipoDocumentoSustentoT;
    }

    public String getDesTipoDocumentoOrigenT() {
        return desTipoDocumentoOrigenT;
    }

    public void setDesTipoDocumentoOrigenT(String desTipoDocumentoOrigenT) {
        this.desTipoDocumentoOrigenT = desTipoDocumentoOrigenT;
    }
    
    public String getNumDocumentoIdentidad() {
        return numDocumentoIdentidad;
    }

    public void setNumDocumentoIdentidad(String numDocumentoIdentidad) {
        this.numDocumentoIdentidad = numDocumentoIdentidad;
    }

    public String getNombreRazonSocial() {
        return nombreRazonSocial;
    }

    public void setNombreRazonSocial(String nombreRazonSocial) {
        this.nombreRazonSocial = nombreRazonSocial;
    }

    public String getDesTipoPersonalT() {
        return desTipoPersonalT;
    }

    public void setDesTipoPersonalT(String desTipoPersonalT) {
        this.desTipoPersonalT = desTipoPersonalT;
    }
    
    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }
    
    public String getMonto() {
        return monto;
    }

    public void setMonto(String monto) {
        this.monto = monto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void seDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public String getIdMetaDetalle() {
        return idMetaDetalle;
    }

    public void setIdMetaDetalle(String idMetaDetalle) {
        this.idMetaDetalle = idMetaDetalle;
    }

}