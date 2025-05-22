/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion.getRelacionComprobantesAnulacionRecaudacion",
        query = "select * from sp_rec_anular_recaudacion_por_ticket(?,?,?);",resultSetMapping = "mappingAnulacionRecaudacion"),
    @NamedNativeQuery(name = "TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion.getRelacionComprobantesAnulacionRecaudacionNoTRACE",
        query = "select * from sp_rec_anular_recaudacion_simple_desde_ticket(?,?,?);",resultSetMapping = "mappingAnulacionRecaudacion")
})
@SqlResultSetMapping(name = "mappingAnulacionRecaudacion", entities = {
    @EntityResult(entityClass = TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion.class, fields = {
        @FieldResult(name = "serieComprobante", column = "s_serie"),
        @FieldResult(name = "numeroComprobante", column = "codigo"),
        @FieldResult(name = "verificacionComprobante", column = "verificacion"),
        @FieldResult(name = "numInscripcion", column = "v_suministro"),
        @FieldResult(name = "comprobanteAnulado", column = "anulado"),
        @FieldResult(name = "tipoDocumento", column = "v_tipo_documento")
    })})
public class TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion implements Serializable{
    private String serieComprobante;
    @Id
    private String numeroComprobante;
    private String verificacionComprobante;
    private Long numInscripcion;
    private Boolean comprobanteAnulado;
    private String tipoDocumento;

    public TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion() {
    }

    public String getSerieComprobante() {
        return serieComprobante;
    }

    public void setSerieComprobante(String serieComprobante) {
        this.serieComprobante = serieComprobante;
    }

    public String getNumeroComprobante() {
        return numeroComprobante;
    }

    public void setNumeroComprobante(String numeroComprobante) {
        this.numeroComprobante = numeroComprobante;
    }

    public String getVerificacionComprobante() {
        return verificacionComprobante;
    }

    public void setVerificacionComprobante(String verificacionComprobante) {
        this.verificacionComprobante = verificacionComprobante;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Boolean getComprobanteAnulado() {
        return comprobanteAnulado;
    }

    public void setComprobanteAnulado(Boolean comprobanteAnulado) {
        this.comprobanteAnulado = comprobanteAnulado;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
}
