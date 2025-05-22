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
@NamedNativeQuery(name = "rec_TableBeanBinding_DetalleLiquidacion.getdetalleReciboColat",
query = "select * from sp_rec_detalle_liquidacion_diaria_2(?,?,?) ",
resultSetMapping = "mappingdatoliqidacion")
@SqlResultSetMapping(name = "mappingdatoliqidacion", entities = {
    @EntityResult(entityClass = rec_TableBeanBinding_DetalleLiquidacion.class, fields = {
        @FieldResult(name = "codConcepto", column = "cod_concepto"),
        @FieldResult(name = "concepto", column = "concepto"),
        @FieldResult(name = "importe", column = "importe"),
        @FieldResult(name = "numCuenta", column = "num_cuenta"),
        @FieldResult(name = "debe", column = "debe"),
        @FieldResult(name = "haber", column = "haber"),
        @FieldResult(name = "diferencia", column = "diferencia"),
        @FieldResult(name = "montoTotal", column = "monto_total"),
        @FieldResult(name = "provincia", column = "provincia"),
        @FieldResult(name = "distrito", column = "distrito")
    })})
public class rec_TableBeanBinding_DetalleLiquidacion implements Serializable {

    @Id
    String codConcepto;
    String concepto;
    BigDecimal importe;
    String numCuenta;
    BigDecimal debe;
    BigDecimal haber;
    BigDecimal diferencia;
    BigDecimal montoTotal;
    String provincia;
    String distrito;

    public rec_TableBeanBinding_DetalleLiquidacion() {
    }

    public rec_TableBeanBinding_DetalleLiquidacion(String codConcepto, String concepto, BigDecimal importe, String numCuenta, BigDecimal debe, BigDecimal haber, BigDecimal diferencia, BigDecimal montoTotal, String provincia, String distrito) {
        this.codConcepto = codConcepto;
        this.concepto = concepto;
        this.importe = importe;
        this.numCuenta = numCuenta;
        this.debe = debe;
        this.haber = haber;
        this.diferencia = diferencia;
        this.montoTotal = montoTotal;
        this.provincia = provincia;
        this.distrito = distrito;
    }    

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }
   
    public BigDecimal getDebe() {
        return debe;
    }

    public void setDebe(BigDecimal debe) {
        this.debe = debe;
    }

    public BigDecimal getDiferencia() {
        return diferencia;
    }

    public void setDiferencia(BigDecimal diferencia) {
        this.diferencia = diferencia;
    }

    public BigDecimal getHaber() {
        return haber;
    }

    public void setHaber(BigDecimal haber) {
        this.haber = haber;
    }

    public String getCodConcepto() {
        return codConcepto;
    }

    public void setCodConcepto(String codConcepto) {
        this.codConcepto = codConcepto;
    }

    public String getNumCuenta() {
        return numCuenta;
    }

    public void setNumCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    @Override
    public String toString() {
        return "rec_TableBeanBinding_DetalleLiquidacion{" + "codConcepto=" + codConcepto + ", concepto=" + concepto + ", importe=" + importe + ", numCuenta=" + numCuenta + ", debe=" + debe + ", haber=" + haber + ", diferencia=" + diferencia + ", montoTotal=" + montoTotal + ", provincia=" + provincia + ", distrito=" + distrito + '}';
    }
    
}
