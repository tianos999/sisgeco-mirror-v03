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
import javax.persistence.Transient;

/**
 *
 * @author USUARIO UPD reemplazo fechaTareaRealizada x fechaRegistro
 */
@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_SolicitudesPendientes.getSolicitudesPendientes",
        query = "select * from sp_ca_buscarsolicitudespendientes_by_p_d_fi_ff(?,?,?,?,?,?)",
        resultSetMapping = "mappingSolicPendientes")
@SqlResultSetMapping(name = "mappingSolicPendientes", entities = {
    @EntityResult(entityClass = ca_TableBeanBinding_SolicitudesPendientes.class, fields = {
        @FieldResult(name = "idareainicial", column = "idareainicial"),
        @FieldResult(name = "numSeguimiento", column = "numSeguimiento"),
        @FieldResult(name = "numSolicitud", column = "numSolicitud"),
        @FieldResult(name = "fechaTareaRealizada", column = "fechaTareaRealizada"),
        @FieldResult(name = "fechaRegistro", column = "fechaRegistro"),
        @FieldResult(name = "idAreaActualT", column = "idAreaActualT"),
        @FieldResult(name = "tareaAreaActual", column = "tareaAreaActual"),
        @FieldResult(name = "idAreaSiguienteT", column = "idAreaSiguienteT"),
        @FieldResult(name = "tareaAreaSiguiente", column = "tareaAreaSiguiente"),
        @FieldResult(name = "fechaSeguimiento", column = "fechaSeguimiento"),
        @FieldResult(name = "idUsuario", column = "idUsuario"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "tipo_documento", column = "tipo_documento"),
        @FieldResult(name = "codigo", column = "codigo"),
        @FieldResult(name = "tiempoAtencion", column = "tiempoAtencion"),
        @FieldResult(name = "serviciosSolicitados", column = "servicios_solicitados"),
        @FieldResult(name = "descEstadoDocumento", column = "desc_estado_documento")
    })})
public class ca_TableBeanBinding_SolicitudesPendientes implements Serializable {

    @Id
    private int numSeguimiento;
    private long numSolicitud;
    private String idareainicial;
    private String fechaRegistro;
    private String fechaTareaRealizada;
    private String idAreaActualT;
    private String tareaAreaActual;
    private String idAreaSiguienteT;
    @Transient
    private String idAreaSiguienteTDesc;
    @Transient
    private String idAreaActualTDesc;
    private String tareaAreaSiguiente;
    private String fechaSeguimiento;
    private String idUsuario;
    private Long numInscripcion;
    private String tipo_documento;
    private String codigo;
    private int tiempoAtencion;
    @Transient
    private int tiempoAtencionCola;
    @Transient
    private int tiempoAtencionCritico;
    @Transient
    private int estadoTiempoAtencion;//1:normal, 2:por acabar, 3:acabado
    @Transient
    private String fechaVencimientoSolicitud;
    private String serviciosSolicitados;
    private String descEstadoDocumento;

    public ca_TableBeanBinding_SolicitudesPendientes() {
    }

    public ca_TableBeanBinding_SolicitudesPendientes(int numSeguimiento, long numSolicitud, String fechaRegistro, String fechaTareaRealizada, String idAreaActualT, String tareaAreaActual, String idAreaSiguienteT, String tareaAreaSiguiente, String fechaSeguimiento, String idUsuario, Long num_inscripcion, String tipo_documento, String codigo, int tiempoAtencion, String serviciosSolicitados,String descEstadoDocumento) {
        this.numSeguimiento = numSeguimiento;
        this.numSolicitud = numSolicitud;
        this.fechaRegistro = fechaRegistro;
        this.fechaTareaRealizada = fechaTareaRealizada;
        this.idAreaActualT = idAreaActualT;
        this.tareaAreaActual = tareaAreaActual;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.tareaAreaSiguiente = tareaAreaSiguiente;
        this.fechaSeguimiento = fechaSeguimiento;
        this.idUsuario = idUsuario;
        this.numInscripcion = num_inscripcion;
        this.tipo_documento = tipo_documento;
        this.codigo = codigo;
        this.tiempoAtencion = tiempoAtencion;
        this.serviciosSolicitados = serviciosSolicitados;
        this.descEstadoDocumento = descEstadoDocumento;
    }

    public void setFechaSeguimiento(String fechaSeguimiento) {
        this.fechaSeguimiento = fechaSeguimiento;
    }

    public String getFechaSeguimiento() {
        return fechaSeguimiento;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public String getIdareainicial() {
        return idareainicial;
    }

    public void setIdAreaActualT(String idAreaActualT) {
        this.idAreaActualT = idAreaActualT;
    }

    public String getIdAreaActualT() {
        return idAreaActualT;
    }

    public String getIdAreaSiguienteT() {
        return idAreaSiguienteT;
    }

    public void setIdAreaSiguienteT(String idAreaSiguienteT) {
        this.idAreaSiguienteT = idAreaSiguienteT;
    }

    public void setIdareainicial(String idareainicial) {
        this.idareainicial = idareainicial;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getNumSeguimiento() {
        return numSeguimiento;
    }

    public void setNumSeguimiento(int numSeguimiento) {
        this.numSeguimiento = numSeguimiento;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getTareaAreaActual() {
        return tareaAreaActual;
    }

    public void setTareaAreaActual(String tareaAreaActual) {
        this.tareaAreaActual = tareaAreaActual;
    }

    public String getTareaAreaSiguiente() {
        return tareaAreaSiguiente;
    }

    public void setTareaAreaSiguiente(String tareaAreaSiguiente) {
        this.tareaAreaSiguiente = tareaAreaSiguiente;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getTipo_documento() {
        return tipo_documento;
    }

    public void setTipo_documento(String tipo_documento) {
        this.tipo_documento = tipo_documento;
    }

    public void setIdAreaActualTDesc(String idAreaActualTDesc) {
        this.idAreaActualTDesc = idAreaActualTDesc;
    }

    public void setIdAreaSiguienteTDesc(String idAreaSiguienteTDesc) {
        this.idAreaSiguienteTDesc = idAreaSiguienteTDesc;
    }

    public String getIdAreaActualTDesc() {
        return idAreaActualTDesc;
    }

    public String getIdAreaSiguienteTDesc() {
        return idAreaSiguienteTDesc;
    }

    public int getTiempoAtencion() {
        return tiempoAtencion;
    }

    public void setTiempoAtencion(int tiempoAtencion) {
        this.tiempoAtencion = tiempoAtencion;
    }

    public int getTiempoAtencionCola() {
        return tiempoAtencionCola;
    }

    public void setTiempoAtencionCola(int tiempoAtencionCola) {
        this.tiempoAtencionCola = tiempoAtencionCola;
    }

    public int getTiempoAtencionCritico() {
        return tiempoAtencionCritico;
    }

    public void setTiempoAtencionCritico(int tiempoAtencionCritico) {
        this.tiempoAtencionCritico = tiempoAtencionCritico;
    }

    public String getFechaTareaRealizada() {
        return fechaTareaRealizada;
    }

    public void setFechaTareaRealizada(String fechaTareaRealizada) {
        this.fechaTareaRealizada = fechaTareaRealizada;
    }

    public int getEstadoTiempoAtencion() {
        return estadoTiempoAtencion;
    }

    public void setEstadoTiempoAtencion(int estadoTiempoAtencion) {
        this.estadoTiempoAtencion = estadoTiempoAtencion;
    }

    public String getFechaVencimientoSolicitud() {
        return fechaVencimientoSolicitud;
    }

    public void setFechaVencimientoSolicitud(String fechaVencimientoSolicitud) {
        this.fechaVencimientoSolicitud = fechaVencimientoSolicitud;
    }

    public String getServiciosSolicitados() {
        return serviciosSolicitados;
    }

    public void setServiciosSolicitados(String serviciosSolicitados) {
        this.serviciosSolicitados = serviciosSolicitados;
    }

    public String getDescEstadoDocumento() {
        return descEstadoDocumento;
    }

    public void setDescEstadoDocumento(String descEstadoDocumento) {
        this.descEstadoDocumento = descEstadoDocumento;
    }

}
