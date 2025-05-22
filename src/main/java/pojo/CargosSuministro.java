/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author Matrix
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "CargosSuministro.getCargosSuministro",
            query = " select * from sp_mac_consultarcargossuministro(?,?,?,?);",
            resultSetMapping = "mappingCargosSuministro"),
    @NamedNativeQuery(name = "CargosSuministro.getCargoSuministroById",
            query = " select * from sp_mac_buscarcargosuministrobyid(?);",
            resultSetMapping = "mappingCargosSuministro")
})
@SqlResultSetMapping(name = "mappingCargosSuministro", entities = {
@EntityResult(entityClass = CargosSuministro.class, fields = {
    @FieldResult(name = "idCorrCargo", column = "id_corr_cargo"),
    @FieldResult(name = "idConcepto", column = "id_concepto"),
    @FieldResult(name = "descConcepto", column = "desc_concepto"),
    @FieldResult(name = "periodo", column = "periodo"),
    @FieldResult(name = "idEstadoCargoT", column = "id_estado_cargo_t"),
    @FieldResult(name = "estadoCargo", column = "estado_cargo"),
    @FieldResult(name = "monto", column = "monto"),
    @FieldResult(name = "idUsuarioRegistro", column = "id_usuario_registro"),
    @FieldResult(name = "usuarioRegistro", column = "usuario_registro"),
    @FieldResult(name = "fechaRegistro", column = "fecha_registro"),
    @FieldResult(name = "idUsuarioAnulacion", column = "id_usuario_anulacion"),
    @FieldResult(name = "usuarioAnulacion", column = "usuario_anulacion"),
    @FieldResult(name = "fechaAnulacion", column = "fecha_anulacion"),
    @FieldResult(name = "observacion", column = "observacion")
})})
public class CargosSuministro implements Serializable{
    
    @Id
    private Long idCorrCargo;
    private Long idConcepto;
    private String descConcepto;
    private String periodo;
    private String idEstadoCargoT;
    private String estadoCargo;
    private BigDecimal monto;
    private String idUsuarioRegistro;
    private String usuarioRegistro;
    private String fechaRegistro;
    private String idUsuarioAnulacion;
    private String usuarioAnulacion;
    private String fechaAnulacion;
    private String observacion;

    public Long getIdCorrCargo() {
        return idCorrCargo;
    }

    public void setIdCorrCargo(Long idCorrCargo) {
        this.idCorrCargo = idCorrCargo;
    }

    public Long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(Long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public String getDescConcepto() {
        return descConcepto;
    }

    public void setDescConcepto(String descConcepto) {
        this.descConcepto = descConcepto;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getIdEstadoCargoT() {
        return idEstadoCargoT;
    }

    public void setIdEstadoCargoT(String idEstadoCargoT) {
        this.idEstadoCargoT = idEstadoCargoT;
    }

    public String getEstadoCargo() {
        return estadoCargo;
    }

    public void setEstadoCargo(String estadoCargo) {
        this.estadoCargo = estadoCargo;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public String getUsuarioAnulacion() {
        return usuarioAnulacion;
    }

    public void setUsuarioAnulacion(String usuarioAnulacion) {
        this.usuarioAnulacion = usuarioAnulacion;
    }

    public String getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(String fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

}
