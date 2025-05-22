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
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author Administrador
 */

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada.getNotasPago",
    query = "select * from sp_rec_notas_pago_busquedaavanzada(?,?,?,?,?,?,?,?);", resultSetMapping = "mappingNotaPagoBusquedaAvanzada")
})
@SqlResultSetMapping(name = "mappingNotaPagoBusquedaAvanzada", entities = {
    @EntityResult(entityClass = rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada.class, fields = {
        @FieldResult(name = "idCorrNotPag", column = "id_corr_notpag"),
        @FieldResult(name = "codigoNota", column = "codigo_nota"),//todo concatenado
        @FieldResult(name = "notaSerie", column = "nota_serie"),
        @FieldResult(name = "notaCodigo", column = "nota_codigo"),
        @FieldResult(name = "notaVerificacion", column = "nota_verificacion"),
        @FieldResult(name = "nombreCompleto", column = "nombre_completo"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "totalNota", column = "total_nota"),
        @FieldResult(name = "fechaVencimiento", column = "fecha_vencimiento")
    })})

public class rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada implements Serializable{
    
    @Id
    private Long idCorrNotPag;
    private String codigoNota;
    private String notaSerie;
    private String notaCodigo;
    private String notaVerificacion;
    private String nombreCompleto;
    private String direccion;    
    private Double totalNota; 
    private String fechaVencimiento;

    public rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada() {
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCodigoNota() {
        return codigoNota;
    }

    public void setCodigoNota(String codigoNota) {
        this.codigoNota = codigoNota;
    }

    public Long getIdCorrNotPag() {
        return idCorrNotPag;
    }

    public void setIdCorrNotPag(Long idCorrNotPag) {
        this.idCorrNotPag = idCorrNotPag;
    }

    public String getNotaCodigo() {
        return notaCodigo;
    }

    public void setNotaCodigo(String notaCodigo) {
        this.notaCodigo = notaCodigo;
    }

    public String getNotaSerie() {
        return notaSerie;
    }

    public void setNotaSerie(String notaSerie) {
        this.notaSerie = notaSerie;
    }

    public String getNotaVerificacion() {
        return notaVerificacion;
    }

    public void setNotaVerificacion(String notaVerificacion) {
        this.notaVerificacion = notaVerificacion;
    }

    public Double getTotalNota() {
        return totalNota;
    }

    public void setTotalNota(Double totalNota) {
        this.totalNota = totalNota;
    }

    @Override
    public String toString() {
        return "rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada{" + "idCorrNotPag=" + idCorrNotPag + ", codigoNota=" + codigoNota + ", notaSerie=" + notaSerie + ", notaCodigo=" + notaCodigo + ", notaVerificacion=" + notaVerificacion + ", nombreCompleto=" + nombreCompleto + ", direccion=" + direccion + ", totalNota=" + totalNota + ", fechaVencimiento=" + fechaVencimiento + '}';
    }
    
}
