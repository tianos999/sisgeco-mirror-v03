/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado",
        query = "select * from sp_cas_getaccionesbycodtipoaccionsistemafecharegistronuminscri( ?,?,?,?,?,?);",resultSetMapping = "miMappingAccionByCodTipoAccionSistemaFechaRegistroNumInscripcion"),
     @NamedNativeQuery(name = "TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion",
        query = "select * from sp_cas_getaccionesbycodtipoaccionsistemafecharegistronuminscri (?,?,?,?);",resultSetMapping = "miMappingAccionByCodTipoAccionSistemaFechaRegistroNumInscripcion"),
     @NamedNativeQuery(name = "TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesForAnular",
        query = "select * from sp_cas_getAccionesByCodTipoAccionSistemaFechaRegistroForAnular (?,?,?,?);",resultSetMapping = "miMappingAccionByCodTipoAccionSistemaFechaRegistroNumInscripcion"),
     @NamedNativeQuery(name = "TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.getAccionesForAprobar",
        query = "select * from sp_cas_getAccionesByCodTipoAccionForAprobar (?,?);",resultSetMapping = "miMappingAccionByCodTipoAccionSistemaFechaRegistroNumInscripcion")
})
@SqlResultSetMapping(name = "miMappingAccionByCodTipoAccionSistemaFechaRegistroNumInscripcion", entities = {
	    @EntityResult(entityClass = TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion.class, fields = {
	        @FieldResult(name = "idAccion", column = "idaccion"),
	        @FieldResult(name = "numInscripcion", column = "numinscripcion"),
	        @FieldResult(name = "nombreCliente", column = "nombrecliente"),
                @FieldResult(name = "direccionCliente", column = "direccioncliente"),
                @FieldResult(name = "codTipoAccion", column = "codtipoaccion"),
                @FieldResult(name = "descTipoAccion", column = "desctipoaccion"),
                @FieldResult(name = "fechaRegistro", column = "fecharegistro"),
                @FieldResult(name = "fechaEnvio", column = "fechaenvio"),
                @FieldResult(name = "cantidad", column = "canti"),
                @FieldResult(name = "observacion", column = "observa"),
                @FieldResult(name = "aprobada", column = "flagaprobada"),
                @FieldResult(name = "iniciativaService", column = "flaginiservice"),
                @FieldResult(name = "pagada", column = "flagpagada"),
                @FieldResult(name = "logUser", column = "logusuario"),
                @FieldResult(name = "numProgCorte", column = "numprogcorte"),
                @FieldResult(name = "anulada", column = "flaganulada"),
                @FieldResult(name = "descSistema", column = "descsistema"),
                @FieldResult(name = "requiereSuministro", column = "req_suministro")
            }) })
public class TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion {
    
        @Id
    @GeneratedValue
    private Long idAccion;
    private Long numInscripcion;
    private String nombreCliente;
    private String direccionCliente;
    private int codTipoAccion;
    private String descTipoAccion;
    private String fechaRegistro;
    private String fechaEnvio;
    private int cantidad;
    private String observacion;
    private Boolean aprobada;
    private Boolean iniciativaService;
    private Boolean pagada;
    private String logUser;
    private Long numProgCorte;
    private Boolean anulada;
    private String descSistema;
    private Boolean requiereSuministro;

    public TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion() {
    }

    public Boolean getAnulada() {
        return anulada;
    }

    public void setAnulada(Boolean anulada) {
        this.anulada = anulada;
    }

    public Boolean getAprobada() {
        return aprobada;
    }

    public void setAprobada(Boolean aprobada) {
        this.aprobada = aprobada;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(int codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public String getDescSistema() {
        return descSistema;
    }

    public void setDescSistema(String descSistema) {
        this.descSistema = descSistema;
    }

    public String getDescTipoAccion() {
        return descTipoAccion;
    }

    public void setDescTipoAccion(String descTipoAccion) {
        this.descTipoAccion = descTipoAccion;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }

    public String getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(String fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    public Boolean getIniciativaService() {
        return iniciativaService;
    }

    public void setIniciativaService(Boolean iniciativaService) {
        this.iniciativaService = iniciativaService;
    }

    public String getLogUser() {
        return logUser;
    }

    public void setLogUser(String logUser) {
        this.logUser = logUser;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumProgCorte() {
        return numProgCorte;
    }

    public void setNumProgCorte(Long numProgCorte) {
        this.numProgCorte = numProgCorte;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getPagada() {
        return pagada;
    }

    public void setPagada(Boolean pagada) {
        this.pagada = pagada;
    }

    public Boolean getRequiereSuministro() {
        return requiereSuministro;
    }

    public void setRequiereSuministro(Boolean requiereSuministro) {
        this.requiereSuministro = requiereSuministro;
    }     
}

