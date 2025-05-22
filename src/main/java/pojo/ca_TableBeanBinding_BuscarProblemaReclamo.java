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
import javax.persistence.Transient;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
    @NamedNativeQuery(name = "ca_TableBeanBinding_BuscarProblemaReclamo.getdatosProblemaReclamo",
        query = "select * from sp_mac_obtener_problema_reclamo(?,?) ",
        resultSetMapping = "mappingdatosProblemaReclamo")
    @SqlResultSetMapping(name = "mappingdatosProblemaReclamo", entities = {
        @EntityResult(entityClass = ca_TableBeanBinding_BuscarProblemaReclamo.class, fields = {
        @FieldResult(name = "idCorrProblemaReclamo", column = "id_corr_problema_reclamo"),
        @FieldResult(name = "idEstadoProblemaReclamo", column = "id_estado_pr"),
        @FieldResult(name = "descEstadoProblemaReclamo", column = "desc_estado_pr"),
        @FieldResult(name = "numInscripcion", column = "suministro"),
        @FieldResult(name = "fechaProblemaReclamo", column = "fecha_problema_reclamo"),
        @FieldResult(name = "apellidoPaterno", column = "apellido_paterno"),
        @FieldResult(name = "apellidoMaterno", column = "apellido_materno"),
        @FieldResult(name = "nombreCliente", column = "nombre"),
        @FieldResult(name = "emailCliente", column = "email_cliente"),
        @FieldResult(name = "celularCliente", column = "celular_cliente"),
        @FieldResult(name = "idTipoCliente", column = "tipo_documento"),
        @FieldResult(name = "descTipoCliente", column = "desc_tipo_docu"),
        @FieldResult(name = "numDocumento", column = "num_documento"),
        @FieldResult(name = "idCorrTipoReclamoProblema", column = "id_tipo_problema_reclamo"),
        @FieldResult(name = "descTipoProblemaReclamo", column = "descripcion_tipo_problema_reclamo"),
        @FieldResult(name = "fundamentoProblemaReclamo", column = "fundamento_problema_reclamo"),
        @FieldResult(name = "idCorrQueja", column = "num_queja"),
        @FieldResult(name = "estadoQueja", column = "estado_queja"),
        @FieldResult(name = "fechaRegistroQueja", column = "fecha_registro_queja"),
        @FieldResult(name = "usuarioRegistroQueja", column = "usuario_registro_queja"), 
        @FieldResult(name = "idCorrEnvioResolucionSunass", column = "id_envio_resolucion_sunass"),
        @FieldResult(name = "numeroResolucionSunnas", column = "numero_resolucion_sunnas"),
        @FieldResult(name = "fechaRegistroResolucionSunass", column = "fecha_registro_envio_resolucion"),
        @FieldResult(name = "usuarioRegistroResolucionSunass", column = "usuario_registro_envio_resolucion"),
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "idProvinciaSuministro", column = "id_provincia_s"),
        @FieldResult(name = "descProvinciaSuministro", column = "desc_provincia_s"),
        @FieldResult(name = "idDistritoSuministro", column = "id_distrito_s"),
        @FieldResult(name = "descDistritoSuministro", column = "desc_distrito_s"),
        @FieldResult(name = "numZonaSuministro", column = "num_zona_s"),
        @FieldResult(name = "tipoZonaSuministro", column = "tipo_zona_s"),
        @FieldResult(name = "descZonaSuministro", column = "descripcion_zona_s"),
        @FieldResult(name = "numViaSuministro", column = "num_via_s"),
        @FieldResult(name = "tipoViaSuministro", column = "tipo_via_s"),
        @FieldResult(name = "descViaSuministro", column = "descripcion_via_s"),
        @FieldResult(name = "manzanaSuministro", column = "manzana_s"),
        @FieldResult(name = "loteSuministro", column = "lote_s"),
        @FieldResult(name = "numeroSuministro", column = "numero_s"),
        @FieldResult(name = "direccionSuministro", column = "direccion_s"),
        @FieldResult(name = "flagFinalizado", column = "flag_finalizado")
    })})

public class ca_TableBeanBinding_BuscarProblemaReclamo implements Serializable {

    @Id
    private Long idCorrProblemaReclamo;
    private String idEstadoProblemaReclamo;
    private String descEstadoProblemaReclamo;
    private Long numInscripcion;
    private String fechaProblemaReclamo;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreCliente;
    private String emailCliente;
    private String celularCliente;
    private Short idTipoCliente;
    private String descTipoCliente;
    private String numDocumento;
    private Integer idCorrTipoReclamoProblema;
    private String descTipoProblemaReclamo;
    private String fundamentoProblemaReclamo;
    private Long idCorrQueja;
    private String estadoQueja;
    private String fechaRegistroQueja;
    private String usuarioRegistroQueja;  
    private Long idCorrEnvioResolucionSunass;
    private String numeroResolucionSunnas;
    private String fechaRegistroResolucionSunass;
    private String usuarioRegistroResolucionSunass;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer idProvinciaSuministro;
    private String descProvinciaSuministro;
    private Integer idDistritoSuministro;
    private String descDistritoSuministro;
    private Integer numZonaSuministro;
    private String tipoZonaSuministro;
    private String descZonaSuministro;
    private Integer numViaSuministro;
    private String tipoViaSuministro;
    private String descViaSuministro;
    private String manzanaSuministro;
    private String loteSuministro;
    private String numeroSuministro;
    private String direccionSuministro;
    private Boolean flagFinalizado;
    @Transient
    private String mensaje;

    public ca_TableBeanBinding_BuscarProblemaReclamo() {
    }

    public Long getIdCorrProblemaReclamo() {
        return idCorrProblemaReclamo;
    }

    public void setIdCorrProblemaReclamo(Long idCorrProblemaReclamo) {
        this.idCorrProblemaReclamo = idCorrProblemaReclamo;
    }

    public String getIdEstadoProblemaReclamo() {
        return idEstadoProblemaReclamo;
    }

    public void setIdEstadoProblemaReclamo(String idEstadoProblemaReclamo) {
        this.idEstadoProblemaReclamo = idEstadoProblemaReclamo;
    }

    public String getDescEstadoProblemaReclamo() {
        return descEstadoProblemaReclamo;
    }

    public void setDescEstadoProblemaReclamo(String descEstadoProblemaReclamo) {
        this.descEstadoProblemaReclamo = descEstadoProblemaReclamo;
    }
    
    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getFechaProblemaReclamo() {
        return fechaProblemaReclamo;
    }

    public void setFechaProblemaReclamo(String fechaProblemaReclamo) {
        this.fechaProblemaReclamo = fechaProblemaReclamo;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String CelularCliente) {
        this.celularCliente = CelularCliente;
    }

    public Short getIdTipoCliente() {
        return idTipoCliente;
    }

    public void setIdTipoCliente(Short idTipoCliente) {
        this.idTipoCliente = idTipoCliente;
    }

    public String getDescTipoCliente() {
        return descTipoCliente;
    }

    public void setDescTipoCliente(String descTipoCliente) {
        this.descTipoCliente = descTipoCliente;
    }

    public String getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(String numDocumento) {
        this.numDocumento = numDocumento;
    }

    public Integer getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(Integer idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }
    
    public String getDescTipoProblemaReclamo() {
        return descTipoProblemaReclamo;
    }

    public void setDescTipoProblemaReclamo(String descTipoProblemaReclamo) {
        this.descTipoProblemaReclamo = descTipoProblemaReclamo;
    }

    public String getFundamentoProblemaReclamo() {
        return fundamentoProblemaReclamo;
    }

    public void setFundamentoProblemaReclamo(String fundamentoProblemaReclamo) {
        this.fundamentoProblemaReclamo = fundamentoProblemaReclamo;
    }

    public Long getIdCorrQueja() {
        return idCorrQueja;
    }

    public void setIdCorrQueja(Long idCorrQueja) {
        this.idCorrQueja = idCorrQueja;
    }

    public String getEstadoQueja() {
        return estadoQueja;
    }

    public void setEstadoQueja(String estadoQueja) {
        this.estadoQueja = estadoQueja;
    }

    public String getFechaRegistroQueja() {
        return fechaRegistroQueja;
    }

    public void setFechaRegistroQueja(String fechaRegistroQueja) {
        this.fechaRegistroQueja = fechaRegistroQueja;
    }

    public String getUsuarioRegistroQueja() {
        return usuarioRegistroQueja;
    }

    public void setUsuarioRegistroQueja(String usuarioRegistroQueja) {
        this.usuarioRegistroQueja = usuarioRegistroQueja;
    }

    public Long getIdCorrEnvioResolucionSunass() {
        return idCorrEnvioResolucionSunass;
    }

    public void setIdCorrEnvioResolucionSunass(Long idCorrEnvioResolucionSunass) {
        this.idCorrEnvioResolucionSunass = idCorrEnvioResolucionSunass;
    }

    public String getNumeroResolucionSunnas() {
        return numeroResolucionSunnas;
    }

    public void setNumeroResolucionSunnas(String numeroResolucionSunnas) {
        this.numeroResolucionSunnas = numeroResolucionSunnas;
    }
    
    public String getFechaRegistroResolucionSunass() {
        return fechaRegistroResolucionSunass;
    }

    public void setFechaRegistroResolucionSunass(String fechaRegistroResolucionSunass) {
        this.fechaRegistroResolucionSunass = fechaRegistroResolucionSunass;
    }

    public String getUsuarioRegistroResolucionSunass() {
        return usuarioRegistroResolucionSunass;
    }

    public void setUsuarioRegistroResolucionSunass(String usuarioRegistroResolucionSunass) {
        this.usuarioRegistroResolucionSunass = usuarioRegistroResolucionSunass;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvinciaSuministro() {
        return idProvinciaSuministro;
    }

    public void setIdProvinciaSuministro(Integer idProvinciaSuministro) {
        this.idProvinciaSuministro = idProvinciaSuministro;
    }

    public String getDescProvinciaSuministro() {
        return descProvinciaSuministro;
    }

    public void setDescProvinciaSuministro(String descProvinciaSuministro) {
        this.descProvinciaSuministro = descProvinciaSuministro;
    }

    public Integer getIdDistritoSuministro() {
        return idDistritoSuministro;
    }

    public void setIdDistritoSuministro(Integer idDistritoSuministro) {
        this.idDistritoSuministro = idDistritoSuministro;
    }

    public String getDescDistritoSuministro() {
        return descDistritoSuministro;
    }

    public void setDescDistritoSuministro(String descDistritoSuministro) {
        this.descDistritoSuministro = descDistritoSuministro;
    }

    public Integer getNumZonaSuministro() {
        return numZonaSuministro;
    }

    public void setNumZonaSuministro(Integer numZonaSuministro) {
        this.numZonaSuministro = numZonaSuministro;
    }

    public String getTipoZonaSuministro() {
        return tipoZonaSuministro;
    }

    public void setTipoZonaSuministro(String tipoZonaSuministro) {
        this.tipoZonaSuministro = tipoZonaSuministro;
    }

    public String getDescZonaSuministro() {
        return descZonaSuministro;
    }

    public void setDescZonaSuministro(String descZonaSuministro) {
        this.descZonaSuministro = descZonaSuministro;
    }

    public Integer getNumViaSuministro() {
        return numViaSuministro;
    }

    public void setNumViaSuministro(Integer numViaSuministro) {
        this.numViaSuministro = numViaSuministro;
    }

    public String getTipoViaSuministro() {
        return tipoViaSuministro;
    }

    public void setTipoViaSuministro(String tipoViaSuministro) {
        this.tipoViaSuministro = tipoViaSuministro;
    }

    public String getDescViaSuministro() {
        return descViaSuministro;
    }

    public void setDescViaSuministro(String descViaSuministro) {
        this.descViaSuministro = descViaSuministro;
    }

    public String getManzanaSuministro() {
        return manzanaSuministro;
    }

    public void setManzanaSuministro(String manzanaSuministro) {
        this.manzanaSuministro = manzanaSuministro;
    }

    public String getLoteSuministro() {
        return loteSuministro;
    }

    public void setLoteSuministro(String loteSuministro) {
        this.loteSuministro = loteSuministro;
    }

    public String getNumeroSuministro() {
        return numeroSuministro;
    }

    public void setNumeroSuministro(String numeroSuministro) {
        this.numeroSuministro = numeroSuministro;
    }

    public String getDireccionSuministro() {
        return direccionSuministro;
    }

    public void setDireccionSuministro(String direccionSuministro) {
        this.direccionSuministro = direccionSuministro;
    }

    public Boolean getFlagFinalizado() {
        return flagFinalizado;
    }

    public void setFlagFinalizado(Boolean flagFinalizado) {
        this.flagFinalizado = flagFinalizado;
    }
    
    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }    

}
