/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import helper.Fecha;
import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;
import javax.persistence.Transient;

/**
 *
 * @author USUARIO
 */
@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_Documento_Esc.getDocumentoEsc",
query = "select * from sp_ca_obtener_documento(?,?)",
resultSetMapping = "mappingCatastro_doc_esc")
@SqlResultSetMapping(name = "mappingCatastro_doc_esc", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_Documento_Esc.class, fields = {
        @FieldResult(name = "numDocumento", column = "num_documento"),
        @FieldResult(name = "fechaSubida", column = "fecha_subida"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "idTipoDocumento", column = "id_tipo_documento"),
        @FieldResult(name = "tipoDocumento", column = "tipo_documento"),
        @FieldResult(name = "idOperador", column = "id_operador")
    })})
public class ca_TableBeanBinding_Documento_Esc implements Serializable {

    @Id
    private Integer numDocumento;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date fechaSubida;
    private String direccion;
    private String idTipoDocumento;
    private String tipoDocumento;
    private String idOperador;
    @Transient
    private String fecha;

    public ca_TableBeanBinding_Documento_Esc() {
    }

    public ca_TableBeanBinding_Documento_Esc(Integer numDocumento, Date fechaSubida, String direccion, String idTipoDocumento, String tipoDocumento, String idOperador) {
        this.numDocumento = numDocumento;
        this.fechaSubida = fechaSubida;
        this.direccion = direccion;
        this.idTipoDocumento = idTipoDocumento;
        this.tipoDocumento = tipoDocumento;
        this.idOperador = idOperador;
    }

    public String getFecha() {
        fecha = null;
        if (this.fechaSubida != null) {
            fecha = new Fecha(fechaSubida).getFecha();
        }
        return fecha;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Date getFechaSubida() {
        return fechaSubida;
    }

    public void setFechaSubida(Date fechaSubida) {
        this.fechaSubida = fechaSubida;
    }

    public String getIdOperador() {
        return idOperador;
    }

    public void setIdOperador(String idOperador) {
        this.idOperador = idOperador;
    }

    public String getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(String idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public Integer getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(Integer numDocumento) {
        this.numDocumento = numDocumento;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
}
