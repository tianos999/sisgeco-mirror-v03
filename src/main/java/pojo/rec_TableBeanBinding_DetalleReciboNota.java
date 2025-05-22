/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author pk
 */
import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "rec_TableBeanBinding_DetalleReciboNota.getdetalleReciboNota",
query = "select * from sp_rec_detalle_recibo_nota(?) ",
resultSetMapping = "mappingdatosDetalleNota")
@SqlResultSetMapping(name = "mappingdatosDetalleNota", entities = {
    @EntityResult(entityClass = rec_TableBeanBinding_DetalleReciboNota.class, fields = {
        @FieldResult(name = "id_corr_detalle", column = "id_corr_nota_detalle_cargos"),
        @FieldResult(name = "id_concepto", column = "id_concepto"),
        @FieldResult(name = "concepto_cargo", column = "concepto_cargo"),
        @FieldResult(name = "monto_cargado", column = "monto_cargado")
    })})
public class rec_TableBeanBinding_DetalleReciboNota implements Serializable {

    @Id
    private Long id_corr_detalle;
    private Long id_concepto;
    private String concepto_cargo;
    private BigDecimal monto_cargado;

    public rec_TableBeanBinding_DetalleReciboNota() {
    }

    public rec_TableBeanBinding_DetalleReciboNota(Long id_corr_detalle, Long id_concepto, String concepto_cargo, BigDecimal monto_cargado) {
        this.id_corr_detalle = id_corr_detalle;
        this.id_concepto = id_concepto;
        this.concepto_cargo = concepto_cargo;
        this.monto_cargado = monto_cargado;
    }

    public String getConcepto_cargo() {
        return concepto_cargo;
    }

    public void setConcepto_cargo(String concepto_cargo) {
        this.concepto_cargo = concepto_cargo;
    }

    public Long getId_concepto() {
        return id_concepto;
    }

    public void setId_concepto(Long id_concepto) {
        this.id_concepto = id_concepto;
    }

    public BigDecimal getMonto_cargado() {
        return monto_cargado;
    }

    public void setMonto_cargado(BigDecimal monto_cargado) {
        this.monto_cargado = monto_cargado;
    }

    public Long getId_corr_detalle() {
        return id_corr_detalle;
    }

    public void setId_corr_detalle(Long id_corr_detalle) {
        this.id_corr_detalle = id_corr_detalle;
    }
}