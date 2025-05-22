/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "TableBeanBinding_DetalleClienteMedidor.getHistoClieMedidor",
query = "select * from sp_cmed_gethistoricoclientemedidor( ?);",
resultSetMapping = "mapping11")
@SqlResultSetMapping(name = "mapping11", entities = {
    @EntityResult(entityClass = TableBeanBinding_DetalleClienteMedidor.class, fields = {
        @FieldResult(name = "numDetalle", column = "numdetalle"),
        @FieldResult(name = "idMedidor", column = "idmedidor"),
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
public class TableBeanBinding_DetalleClienteMedidor implements Serializable {

    public TableBeanBinding_DetalleClienteMedidor() {
    }

    public TableBeanBinding_DetalleClienteMedidor(Integer numDetalle, String idMedidor, String fechaInstalacion, Integer lecturaInicial, String idMotivoT, String idTipoMovT, Boolean flagDefinitivo, String usuario, String fechaProceso, String rutaLectura) {
        this.numDetalle = numDetalle;
        this.idMedidor = idMedidor;
        this.fechaInstalacion = fechaInstalacion;
        this.lecturaInicial = lecturaInicial;
        this.idMotivoT = idMotivoT;
        this.idTipoMovT = idTipoMovT;
        this.flagDefinitivo = flagDefinitivo;
        this.usuario = usuario;
        this.fechaProceso = fechaProceso;
        this.rutaLectura = rutaLectura;
    }

    public String getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(String fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public String getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(String fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public Boolean getFlagDefinitivo() {
        return flagDefinitivo;
    }

    public void setFlagDefinitivo(Boolean flagDefinitivo) {
        this.flagDefinitivo = flagDefinitivo;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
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

    public Integer getLecturaInicial() {
        return lecturaInicial;
    }

    public void setLecturaInicial(Integer lecturaInicial) {
        this.lecturaInicial = lecturaInicial;
    }

    public Integer getNumDetalle() {
        return numDetalle;
    }

    public void setNumDetalle(Integer numDetalle) {
        this.numDetalle = numDetalle;
    }

    public String getRutaLectura() {
        return rutaLectura;
    }

    public void setRutaLectura(String rutaLectura) {
        this.rutaLectura = rutaLectura;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getId_tipo_movimiento() {
        return id_tipo_movimiento;
    }

    public void setId_tipo_movimiento(String id_tipo_movimiento) {
        this.id_tipo_movimiento = id_tipo_movimiento;
    }
    @Id
    @GeneratedValue
    private Integer numDetalle;
    private String idMedidor;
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
