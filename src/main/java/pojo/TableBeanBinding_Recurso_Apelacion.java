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
 * @author test
 */

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name="TableBeanBinding_Recurso_Apelacion.getRecursoApelacionPorNumApelacion",
    query="select * from sp_mac_recurso_apelacion(?)",
    resultSetMapping = "mappingRecursoApelacion")
})
@SqlResultSetMapping(name = "mappingRecursoApelacion", entities = {
    @EntityResult(entityClass = TableBeanBinding_Recurso_Apelacion.class, fields = {
        @FieldResult(name = "numApelacion", column = "num_apelacion"),
        @FieldResult(name = "numReclamo", column = "num_reclamo"),
        @FieldResult(name = "numReclamoResolucion", column = "num_reclamo_resolucion"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "fechaNotificacion", column = "fecha_notificacion"),
        @FieldResult(name = "idTipoReclamoProblema", column = "id_tipo_reclamo_problema"),
        @FieldResult(name = "desTipoReclamoProblema", column = "des_tipo_reclamo_problema"),
        @FieldResult(name = "desEstadoReclamo", column = "des_estado_reclamo"),
        @FieldResult(name = "fundamento", column = "id_provincia"),
        @FieldResult(name = "fechaMaximaNotificacionResolucion", column = "fecha_maxima_notificacion_resolucion"),
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "idCliente", column = "id_cliente"),
        @FieldResult(name = "nombreCompletoCliente", column = "nombre_completo_cliente"),
        @FieldResult(name = "fechaRecursoApelacion", column = "fecha_recurso_apelacion"),
        @FieldResult(name = "horaRecursoApelacion", column = "hora_recurso_apelacion"),
        @FieldResult(name = "idEstadoApelacionT", column = "id_estado_apelacion_t"),
        @FieldResult(name = "desEstadoApelacionT", column = "des_estado_apelacion_t"),
        @FieldResult(name = "flagSolicitudDePuroDerecho", column = "flag_solicitud_de_puro_derecho"),
        @FieldResult(name = "flagEsExtemporaneo", column = "flag_es_extemporaneo"),
        @FieldResult(name = "flagTieneActaExtrajudicial", column = "flag_tiene_acta_extrajudicial"),
        @FieldResult(name = "nombreJPAC", column = "nombre_jpac"),//POR AHORA UN DATO ESTATICO
        @FieldResult(name = "titularRepresentante", column = "titular_representante")
    })})

public class TableBeanBinding_Recurso_Apelacion {

    @Id
    @GeneratedValue
    private long numApelacion;
    private long numReclamo;
    private long numReclamoResolucion;
    private long numInscripcion;
    private String fechaNotificacion;
    private int idTipoReclamoProblema;
    private String desTipoReclamoProblema;    
    private String desEstadoReclamo;    
    private String fundamento;
    private String fechaMaximaNotificacionResolucion;    
    private int idProvincia;
    private int idDistrito;
    private String idCliente;
    private String nombreCompletoCliente;
    private String fechaRecursoApelacion;
    private String horaRecursoApelacion;
    private int idEstadoApelacionT;
    private String desEstadoApelacionT;
    private Boolean flagSolicitudDePuroDerecho;
    private Boolean flagEsExtemporaneo;
    private Boolean flagTieneActaExtrajudicial;     
    private String nombreJPAC;//JEFE DEL PROCESO OPERACIONAL DE ATENCION AL CLIENTE
    private String titularRepresentante;

    public TableBeanBinding_Recurso_Apelacion(){
        
    }
    
    public String getDesEstadoApelacionT() {
        return desEstadoApelacionT;
    }

    public void setDesEstadoApelacionT(String desEstadoApelacionT) {
        this.desEstadoApelacionT = desEstadoApelacionT;
    }

    public String getDesTipoReclamoProblema() {
        return desTipoReclamoProblema;
    }

    public void setDesTipoReclamoProblema(String desTipoReclamoProblema) {
        this.desTipoReclamoProblema = desTipoReclamoProblema;
    }

    public String getDesEstadoReclamo() {
        return desEstadoReclamo;
    }

    public void setDesEstadoReclamo(String desEstadoReclamo) {
        this.desEstadoReclamo = desEstadoReclamo;
    }
    
    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getFechaMaximaNotificacionResolucion() {
        return fechaMaximaNotificacionResolucion;
    }

    public void setFechaMaximaNotificacionResolucion(String fechaMaximaNotificacionResolucion) {
        this.fechaMaximaNotificacionResolucion = fechaMaximaNotificacionResolucion;
    }

    public String getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(String fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public String getFechaRecursoApelacion() {
        return fechaRecursoApelacion;
    }

    public void setFechaRecursoApelacion(String fechaRecursoApelacion) {
        this.fechaRecursoApelacion = fechaRecursoApelacion;
    }

    public Boolean getFlagEsExtemporaneo() {
        return flagEsExtemporaneo;
    }

    public void setFlagEsExtemporaneo(Boolean flagEsExtemporaneo) {
        this.flagEsExtemporaneo = flagEsExtemporaneo;
    }

    public Boolean getFlagSolicitudDePuroDerecho() {
        return flagSolicitudDePuroDerecho;
    }

    public void setFlagSolicitudDePuroDerecho(Boolean flagSolicitudDePuroDerecho) {
        this.flagSolicitudDePuroDerecho = flagSolicitudDePuroDerecho;
    }

    public Boolean getFlagTieneActaExtrajudicial() {
        return flagTieneActaExtrajudicial;
    }

    public void setFlagTieneActaExtrajudicial(Boolean flagTieneActaExtrajudicial) {
        this.flagTieneActaExtrajudicial = flagTieneActaExtrajudicial;
    }

    public String getFundamento() {
        return fundamento;
    }

    public void setFundamento(String fundamento) {
        this.fundamento = fundamento;
    }

    public String getHoraRecursoApelacion() {
        return horaRecursoApelacion;
    }

    public void setHoraRecursoApelacion(String horaRecursoApelacion) {
        this.horaRecursoApelacion = horaRecursoApelacion;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdEstadoApelacionT() {
        return idEstadoApelacionT;
    }

    public void setIdEstadoApelacionT(int idEstadoApelacionT) {
        this.idEstadoApelacionT = idEstadoApelacionT;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdTipoReclamoProblema() {
        return idTipoReclamoProblema;
    }

    public void setIdTipoReclamoProblema(int idTipoReclamoProblema) {
        this.idTipoReclamoProblema = idTipoReclamoProblema;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public long getNumApelacion() {
        return numApelacion;
    }

    public void setNumApelacion(long numApelacion) {
        this.numApelacion = numApelacion;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public long getNumReclamoResolucion() {
        return numReclamoResolucion;
    }

    public void setNumReclamoResolucion(long numReclamoResolucion) {
        this.numReclamoResolucion = numReclamoResolucion;
    }

    public String getNombreJPAC() {
        return nombreJPAC;
    }

    public void setNombreJPAC(String nombreJPAC) {
        this.nombreJPAC = nombreJPAC;
    }

    public String getTitularRepresentante() {
        return titularRepresentante;
    }

    public void setTitularRepresentante(String titularRepresentante) {
        this.titularRepresentante = titularRepresentante;
    }
    
}
