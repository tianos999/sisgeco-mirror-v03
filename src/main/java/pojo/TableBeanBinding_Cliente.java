/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author pablojesus
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_Cliente.getCliente",
query = "select * from sp_ca_getcliente (?, ?) ;",
resultSetMapping = "mappingCliente")
@SqlResultSetMapping(name = "mappingCliente", entities = {
    @EntityResult(entityClass = TableBeanBinding_Cliente.class, fields = {
        @FieldResult(name = "idCliente", column = "id_cliente"),
        @FieldResult(name = "idTipoDocumentoT", column = "id_tipo_documento_t"),
        @FieldResult(name = "idBanco", column = "id_banco"),
        @FieldResult(name = "idCta", column = "id_cta"),
        @FieldResult(name = "apellidoPaterno", column = "apellido_paterno"),
        @FieldResult(name = "apellidoMaterno", column = "apellido_materno"),
        @FieldResult(name = "nombreCliente", column = "nombre_cliente"),
        @FieldResult(name = "emailCliente", column = "email_cliente"),
        @FieldResult(name = "telefonoCliente", column = "telefono_cliente"),
        @FieldResult(name = "celularCliente", column = "celular_cliente"),
        @FieldResult(name = "flagDescuentoPlanilla", column = "flag_descuento_planilla"),
        @FieldResult(name = "recibirEnCorreo", column = "recibir_en_correo"),
        @FieldResult(name = "idDireccionCliente", column = "id_direccion_cliente"),
        @FieldResult(name = "observacion", column = "observacion")
    })})
public class TableBeanBinding_Cliente implements Serializable {

    @Id
    private String idCliente;
    private String idTipoDocumentoT;
    private Integer idBanco;
    private Integer idCta;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreCliente;
    private String emailCliente;
    private String telefonoCliente;
    private String celularCliente;
    private boolean flagDescuentoPlanilla;
    private boolean recibirEnCorreo;
    private Long idDireccionCliente;
    private String observacion;

    public TableBeanBinding_Cliente() {
    }

    public TableBeanBinding_Cliente(String idCliente, String idTipoDocumentoT, Integer idBanco, Integer idCta, String apellidoPaterno, String apellidoMaterno, String nombreCliente, String emailCliente, String telefonoCliente, String celularCliente, boolean flagDescuentoPlanilla, boolean recibirEnCorreo, Long idDireccionCliente, String observacion) {
        this.idCliente = idCliente;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idBanco = idBanco;
        this.idCta = idCta;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.nombreCliente = nombreCliente;
        this.emailCliente = emailCliente;
        this.telefonoCliente = telefonoCliente;
        this.celularCliente = celularCliente;
        this.flagDescuentoPlanilla = flagDescuentoPlanilla;
        this.recibirEnCorreo = recibirEnCorreo;
        this.idDireccionCliente = idDireccionCliente;
        this.observacion = observacion;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String celularCliente) {
        this.celularCliente = celularCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public boolean isFlagDescuentoPlanilla() {
        return flagDescuentoPlanilla;
    }

    public void setFlagDescuentoPlanilla(boolean flagDescuentoPlanilla) {
        this.flagDescuentoPlanilla = flagDescuentoPlanilla;
    }

    public Integer getIdBanco() {
        return idBanco;
    }

    public void setIdBanco(Integer idBanco) {
        this.idBanco = idBanco;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public Integer getIdCta() {
        return idCta;
    }

    public void setIdCta(Integer idCta) {
        this.idCta = idCta;
    }

    public Long getIdDireccionCliente() {
        return idDireccionCliente;
    }

    public void setIdDireccionCliente(Long idDireccionCliente) {
        this.idDireccionCliente = idDireccionCliente;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public boolean isRecibirEnCorreo() {
        return recibirEnCorreo;
    }

    public void setRecibirEnCorreo(boolean recibirEnCorreo) {
        this.recibirEnCorreo = recibirEnCorreo;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public String getNombreCompleto() {        
        String aP = this.apellidoPaterno == null || this.apellidoPaterno.trim().isEmpty() ? "" : " " + this.apellidoPaterno.trim();
        String aM = this.apellidoMaterno == null || this.apellidoMaterno.trim().isEmpty() ? "" : " " + this.apellidoMaterno.trim();
        return this.nombreCliente + aP + aM;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }    
}
