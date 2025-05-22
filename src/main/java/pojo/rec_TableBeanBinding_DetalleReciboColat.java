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
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "rec_TableBeanBinding_DetalleReciboColat.getdetalleReciboColat",
        query = "select * from sp_rec_detalle_recibo(?,?,?) ",
        resultSetMapping = "mappingdatosDetalleRec")
@SqlResultSetMapping(name = "mappingdatosDetalleRec", entities = {
	    @EntityResult(entityClass = rec_TableBeanBinding_DetalleReciboColat.class, fields = {
	        @FieldResult(name = "num_servicio", column = "num_servicio"),
                @FieldResult(name = "descripcion", column = "descripcion"),
                @FieldResult(name = "total", column = "total")
            }) })
public class rec_TableBeanBinding_DetalleReciboColat implements Serializable {

   @Id
   int num_servicio ;
   String descripcion;
   BigDecimal total;

    public rec_TableBeanBinding_DetalleReciboColat() {
    }

    public rec_TableBeanBinding_DetalleReciboColat(int num_servicio, String descripcion, BigDecimal total) {
        this.num_servicio = num_servicio;
        this.descripcion = descripcion;
        this.total = total;
    }

    

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getNum_servicio() {
        return num_servicio;
    }

    public void setNum_servicio(int num_servicio) {
        this.num_servicio = num_servicio;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

   
    

}
