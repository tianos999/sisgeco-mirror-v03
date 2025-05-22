/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
        @NamedNativeQuery(name = "ca_TableBeanBinding_BuscarDatosQuejaSunass.getdatosQuejaSunass",
                query = "select * from sp_mac_obtener_datos_queja_sunass(?) ",
                resultSetMapping = "mappingdatosQuejaSunass")
        @SqlResultSetMapping(name = "mappingdatosQuejaSunass", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_BuscarDatosQuejaSunass.class, fields = {
        @FieldResult(name = "numQueja", column = "num_queja"),
        @FieldResult(name = "idEstadoQueja",column="estado_queja"),
        @FieldResult(name = "numReclamoProblema", column = "num_reclamo_problema"),
        @FieldResult(name = "tipoDocumentoQueja", column = "tipo_documento_queja_t"),
        @FieldResult(name = "numInscripcion", column = "num_suministro"),
        @FieldResult(name = "descripcionRecPro", column = "descripcion_rec_pro"),
        @FieldResult(name = "argumento", column = "argumento_queja"),
        @FieldResult(name = "cliente", column = "cliente"),
        @FieldResult(name = "direccionCliente", column = "direccion_cliente"),
        @FieldResult(name = "fechaEnvioQuejaSunass", column = "fecha_envio_queja_sunass"),
        @FieldResult(name = "nombreUsuarioEnvioQuejaSunnas", column = "nombres_usuario_envio_queja_sunass"),
        @FieldResult(name = "numeroResolucionSunnas", column = "numero_resolucion_sunnas")
})})

public class ca_TableBeanBinding_BuscarDatosQuejaSunass implements Serializable {

    @Id
    private Long numQueja;
    private String idEstadoQueja;
    private Long numReclamoProblema;
    private Integer tipoDocumentoQueja;
    private Long numInscripcion;
    private String descripcionRecPro;
    private String argumento;
    private String cliente;
    private String direccionCliente;
    private String nombreUsuarioEnvioQuejaSunnas;
    private Date fechaEnvioQuejaSunass;
    private String numeroResolucionSunnas;

    public ca_TableBeanBinding_BuscarDatosQuejaSunass() {
    }

    public Long getNumQueja() {
        return numQueja;
    }

    public void setNumQueja(Long numQueja) {
        this.numQueja = numQueja;
    }

    public Long getNumReclamoProblema() {
        return numReclamoProblema;
    }

    public String getIdEstadoQueja() {
        return idEstadoQueja;
    }

    public void setIdEstadoQueja(String idEstadoQueja) {
        this.idEstadoQueja = idEstadoQueja;
    }

    public void setNumReclamoProblema(Long numReclamoProblema) {
        this.numReclamoProblema = numReclamoProblema;
    }

    public Integer getTipoDocumentoQueja() {
        return tipoDocumentoQueja;
    }

    public void setTipoDocumentoQueja(Integer tipoDocumentoQueja) {
        this.tipoDocumentoQueja = tipoDocumentoQueja;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDescripcionRecPro() {
        return descripcionRecPro;
    }

    public void setDescripcionRecPro(String descripcionRecPro) {
        this.descripcionRecPro = descripcionRecPro;
    }

    public String getArgumento() {
        return argumento;
    }

    public void setArgumento(String argumento) {
        this.argumento = argumento;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }

    public String getNombreUsuarioEnvioQuejaSunnas() {
        return nombreUsuarioEnvioQuejaSunnas;
    }

    public void setNombreUsuarioEnvioQuejaSunnas(String nombreUsuarioEnvioQuejaSunnas) {
        this.nombreUsuarioEnvioQuejaSunnas = nombreUsuarioEnvioQuejaSunnas;
    }

    public Date getFechaEnvioQuejaSunass() {
        return fechaEnvioQuejaSunass;
    }

    public void setFechaEnvioQuejaSunass(Date fechaEnvioQuejaSunass) {
        this.fechaEnvioQuejaSunass = fechaEnvioQuejaSunass;
    }

    public String getNumeroResolucionSunnas() {
        return numeroResolucionSunnas;
    }

    public void setNumeroResolucionSunnas(String numeroResolucionSunnas) {
        this.numeroResolucionSunnas = numeroResolucionSunnas;
    }  
}
