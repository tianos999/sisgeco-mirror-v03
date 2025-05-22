/*
 * To change this template, choose Tools | Templates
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
 * @author USUARIO
 * UPD reemplazo fechaTareaRealizada x fechaRegistro
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_RecuperosPendientes.getRecuperosPendientes",
    query = "select * from sp_mac_recuperos_pendientes(?,?)",
    resultSetMapping = "mappingRecuperosPendientes")
})
@SqlResultSetMapping(name = "mappingRecuperosPendientes", entities = {
    @EntityResult(entityClass = TableBeanBinding_RecuperosPendientes.class, fields = {
        @FieldResult(name = "idCorrCompraVales", column = "id_corr_compra_vales"),
        @FieldResult(name = "numSolicitud", column = "num_solicitud"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "cantidadM3", column = "cantidad_m3"),
        @FieldResult(name = "precioM3", column = "precio_m3"),
        @FieldResult(name = "idConcepto", column = "id_concepto"),
        @FieldResult(name = "descConcepto", column = "desc_concepto"),
        @FieldResult(name = "idProvincia", column = "id_provincia"),
        @FieldResult(name = "descProvincia", column = "desc_provincia"),
        @FieldResult(name = "idDistrito", column = "id_distrito"),
        @FieldResult(name = "descDistrito", column = "desc_distrito")
    })})
public class TableBeanBinding_RecuperosPendientes implements Serializable {

    @Id
    private long idCorrCompraVales;
    private long numSolicitud;
    private long numInscripcion;
    private BigDecimal cantidadM3;
    private BigDecimal precioM3;
    private int idConcepto;
    private String descConcepto;
    private int idProvincia;
    private String descProvincia;
    private int idDistrito;
    private String descDistrito;

    public TableBeanBinding_RecuperosPendientes() {
    }

    public BigDecimal getCantidadM3() {
        return cantidadM3;
    }

    public void setCantidadM3(BigDecimal cantidadM3) {
        this.cantidadM3 = cantidadM3;
    }

    public String getDescConcepto() {
        return descConcepto;
    }

    public void setDescConcepto(String descConcepto) {
        this.descConcepto = descConcepto;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public int getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(int idConcepto) {
        this.idConcepto = idConcepto;
    }

    public long getIdCorrCompraVales() {
        return idCorrCompraVales;
    }

    public void setIdCorrCompraVales(long idCorrCompraVales) {
        this.idCorrCompraVales = idCorrCompraVales;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public BigDecimal getPrecioM3() {
        return precioM3;
    }

    public void setPrecioM3(BigDecimal precioM3) {
        this.precioM3 = precioM3;
    }
}