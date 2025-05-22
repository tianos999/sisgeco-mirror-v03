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
 * @author JACOSTA
 */
@Entity
@NamedNativeQuery(name = "rec_TableBeanBinding_DetalleRecibo_Suministro.getDetalleRecibo",
query = "select * from sp_rec_buscar_detalle_recibo(?)",
resultSetMapping = "mapping82")
@SqlResultSetMapping(name = "mapping82", entities = {
    @EntityResult(entityClass = rec_TableBeanBinding_DetalleRecibo_Suministro.class, fields = {
        @FieldResult(name = "cod_cargo", column = "cod_cargo"),
        @FieldResult(name = "concepto", column = "concepto"),
        @FieldResult(name = "imponi", column = "imponi"),
        @FieldResult(name = "monto", column = "monto")
    })})
public class rec_TableBeanBinding_DetalleRecibo_Suministro implements Serializable {

    @Id
    Long cod_cargo;
    String concepto;
    Boolean imponi;
    Double monto;

    public rec_TableBeanBinding_DetalleRecibo_Suministro() {
    }

    public rec_TableBeanBinding_DetalleRecibo_Suministro(Long cod_cargo, String concepto, Boolean imponi, Double monto) {
        this.cod_cargo = cod_cargo;
        this.concepto = concepto;
        this.imponi = imponi;
        this.monto = monto;
    }

    public Long getCod_cargo() {
        return cod_cargo;
    }

    public void setCod_cargo(Long cod_cargo) {
        this.cod_cargo = cod_cargo;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public Boolean getImponi() {
        return imponi;
    }

    public void setImponi(Boolean imponi) {
        this.imponi = imponi;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }
}
