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
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_DetalleMedidorCliente.getHistoMedidorCliente",
query = "select * from sp_cmed_gethistoricomedidorcliente( ?);",
resultSetMapping = "mappingTableBeanBinding_DetalleMedidorCliente")
@SqlResultSetMapping(name = "mappingTableBeanBinding_DetalleMedidorCliente", entities = {
    @EntityResult(entityClass = TableBeanBinding_DetalleMedidorCliente.class, fields = {
        @FieldResult(name = "numDetalle", column = "numdetalle"),
        @FieldResult(name = "numIscripcion", column = "v_num_inscripcion"),
        @FieldResult(name = "fechaInstalacion", column = "fechainstall"),
        @FieldResult(name = "lecturaInicial", column = "lect_inicial"),
        @FieldResult(name = "idMotivoT", column = "id_motivo"),
        @FieldResult(name = "idTipoMovT", column = "id_tipo_motivo"),
        @FieldResult(name = "flagDefinitivo", column = "flag_def"),
        @FieldResult(name = "usuario", column = "usuario_m"),
        @FieldResult(name = "fechaProceso", column = "fech_proceso"),
        @FieldResult(name = "rutaLectura", column = "ruta"),
        @FieldResult(name = "id_tipo_movimiento", column = "id_tipo_movimiento")
    })})
public class TableBeanBinding_DetalleMedidorCliente implements Serializable{

    public TableBeanBinding_DetalleMedidorCliente() {
    }

    public Integer getNumDetalle() {
        return numDetalle;
    }

    public void setNumDetalle(Integer numDetalle) {
        this.numDetalle = numDetalle;
    }

    public Long getNumIscripcion() {
        return numIscripcion;
    }

    public void setNumIscripcion(Long numIscripcion) {
        this.numIscripcion = numIscripcion;
    }

    public String getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(String fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public Integer getLecturaInicial() {
        return lecturaInicial;
    }

    public void setLecturaInicial(Integer lecturaInicial) {
        this.lecturaInicial = lecturaInicial;
    }

    public String getIdMotivoT() {
        return idMotivoT;
    }

    public void setIdMotivoT(String idMotivoT) {
        this.idMotivoT = idMotivoT;
    }

    public String getIdTipoMovT() {
        return idTipoMovT;
    }

    public void setIdTipoMovT(String idTipoMovT) {
        this.idTipoMovT = idTipoMovT;
    }

    public Boolean getFlagDefinitivo() {
        return flagDefinitivo;
    }

    public void setFlagDefinitivo(Boolean flagDefinitivo) {
        this.flagDefinitivo = flagDefinitivo;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(String fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public String getRutaLectura() {
        return rutaLectura;
    }

    public void setRutaLectura(String rutaLectura) {
        this.rutaLectura = rutaLectura;
    }

    public String getId_tipo_movimiento() {
        return id_tipo_movimiento;
    }

    public void setId_tipo_movimiento(String id_tipo_movimiento) {
        this.id_tipo_movimiento = id_tipo_movimiento;
    }
    
    @Id
    private Integer numDetalle;
    private Long numIscripcion;
    private String fechaInstalacion;
    private Integer lecturaInicial;
    private String idMotivoT;
    private String idTipoMovT;
    private Boolean flagDefinitivo;
    private String usuario;
    private String fechaProceso;
    private String rutaLectura;
    private String id_tipo_movimiento;
}
