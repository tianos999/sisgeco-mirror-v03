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
    @NamedNativeQuery(name = "rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada.getRecibosColaterales",
    query = "select * from sp_rec_recibos_colateral_busquedaavanzada(?,?,?,?,?,?,?,?);", resultSetMapping = "mappingReciboColateralBusquedaAvanzada")
})
@SqlResultSetMapping(name = "mappingReciboColateralBusquedaAvanzada", entities = {
    @EntityResult(entityClass = rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada.class, fields = {
        @FieldResult(name = "idCorrRecCol", column = "id_corr_reccol"),
        @FieldResult(name = "codigoRecibo", column = "codigo_recibo"),//todo concatenado
        @FieldResult(name = "reccolSerie", column = "reccol_serie"),
        @FieldResult(name = "reccolCodigo", column = "reccol_codigo"),
        @FieldResult(name = "reccolVerificacion", column = "reccol_verificacion"),
        @FieldResult(name = "nombreCompleto", column = "nombre_completo"),
        @FieldResult(name = "direccion", column = "direccion"),
        @FieldResult(name = "totalPendiente", column = "total_pendiente"),
        @FieldResult(name = "fechaVencimiento", column = "fecha_vencimiento")
    })})

public class rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada implements Serializable{
    
    @Id
    private Long idCorrRecCol;
    private String codigoRecibo;
    private String reccolSerie;
    private String reccolCodigo;
    private String reccolVerificacion;
    private String nombreCompleto;
    private String direccion;    
    private Double totalPendiente; 
    private String fechaVencimiento;

    public rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada() {
    }
    
    public String getCodigoRecibo() {
        return codigoRecibo;
    }

    public void setCodigoRecibo(String codigoRecibo) {
        this.codigoRecibo = codigoRecibo;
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

    public Long getIdCorrRecCol() {
        return idCorrRecCol;
    }

    public void setIdCorrRecCol(Long idCorrRecCol) {
        this.idCorrRecCol = idCorrRecCol;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getReccolCodigo() {
        return reccolCodigo;
    }

    public void setReccolCodigo(String reccolCodigo) {
        this.reccolCodigo = reccolCodigo;
    }

    public String getReccolSerie() {
        return reccolSerie;
    }

    public void setReccolSerie(String reccolSerie) {
        this.reccolSerie = reccolSerie;
    }

    public String getReccolVerificacion() {
        return reccolVerificacion;
    }

    public void setReccolVerificacion(String reccolVerificacion) {
        this.reccolVerificacion = reccolVerificacion;
    }

    public Double getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(Double totalPendiente) {
        this.totalPendiente = totalPendiente;
    }

    public rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada(Long idCorrRecCol, String codigoRecibo, String reccolSerie, String reccolCodigo, String reccolVerificacion, String nombreCompleto, String direccion, Double totalPendiente, String fechaVencimiento) {
        this.idCorrRecCol = idCorrRecCol;
        this.codigoRecibo = codigoRecibo;
        this.reccolSerie = reccolSerie;
        this.reccolCodigo = reccolCodigo;
        this.reccolVerificacion = reccolVerificacion;
        this.nombreCompleto = nombreCompleto;
        this.direccion = direccion;
        this.totalPendiente = totalPendiente;
        this.fechaVencimiento = fechaVencimiento;
    }
    
    
    
}
