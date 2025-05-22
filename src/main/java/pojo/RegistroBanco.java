/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;

/**
 * Bean: Detalle de los archivos de banco
 *
 * @author cpulachev8
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "RegistroBanco.getRegistrosBanco",
            query = "select * from tb_registros_banco order by num_inscripcion",
            resultSetMapping = "mappingRegistroBanco"),
    @NamedNativeQuery(name = "RegistroBanco.getRegistrosBancoPaginado",
            query = "select * from tb_registros_banco order by num_inscripcion offset ? limit ?",
            resultSetMapping = "mappingRegistroBanco")
})
@SqlResultSetMapping(name = "mappingRegistroBanco", entities = {
    @EntityResult(entityClass = RegistroBanco.class, fields = {
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "totalDeuda", column = "total_deuda"),
        @FieldResult(name = "reciboSerie", column = "recibo_serie"),
        @FieldResult(name = "reciboNumero", column = "recibo_numero"),
        /*@FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "idSector", column = "id_sector"),
        @FieldResult(name = "idManzana", column = "id_manzana"),
        @FieldResult(name = "lote", column = "lote"),
        @FieldResult(name = "subLote", column = "sub_lote"),*/
        @FieldResult(name = "fechaEmision", column = "fecha_emision"),
        @FieldResult(name = "fechaVencimiento", column = "fecha_vencimiento"),
        @FieldResult(name = "nombreCompletoCliente", column = "nombre_cliente")
    })})
public class RegistroBanco implements Serializable {

    @Id
    private Long numInscripcion;
    private BigDecimal totalDeuda;
    private String reciboSerie;
    private String reciboNumero;
//    private Integer idProvincia;
//    private Integer idDistrito;
//    private Integer idSector;
//    private Integer idManzana;
//    private Integer lote;
//    private Integer subLote;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date fechaEmision;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date fechaVencimiento;
    private String nombreCompletoCliente;

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getTotalDeuda() {
        return totalDeuda;
    }

    public void setTotalDeuda(BigDecimal totalDeuda) {
        this.totalDeuda = totalDeuda;
    }

    public String getReciboSerie() {
        return reciboSerie;
    }

    public void setReciboSerie(String reciboSerie) {
        this.reciboSerie = reciboSerie;
    }

    public String getReciboNumero() {
        return reciboNumero;
    }

    public void setReciboNumero(String reciboNumero) {
        this.reciboNumero = reciboNumero;
    }

//    public Integer getIdProvincia() {
//        return idProvincia;
//    }
//
//    public void setIdProvincia(Integer idProvincia) {
//        this.idProvincia = idProvincia;
//    }
//
//    public Integer getIdDistrito() {
//        return idDistrito;
//    }
//
//    public void setIdDistrito(Integer idDistrito) {
//        this.idDistrito = idDistrito;
//    }
//
//    public Integer getIdSector() {
//        return idSector;
//    }
//
//    public void setIdSector(Integer idSector) {
//        this.idSector = idSector;
//    }
//
//    public Integer getIdManzana() {
//        return idManzana;
//    }
//
//    public void setIdManzana(Integer idManzana) {
//        this.idManzana = idManzana;
//    }
//
//    public Integer getLote() {
//        return lote;
//    }
//
//    public void setLote(Integer lote) {
//        this.lote = lote;
//    }
//
//    public Integer getSubLote() {
//        return subLote;
//    }
//
//    public void setSubLote(Integer subLote) {
//        this.subLote = subLote;
//    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }
}
