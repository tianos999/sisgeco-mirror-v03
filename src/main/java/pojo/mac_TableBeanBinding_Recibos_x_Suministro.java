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
@NamedNativeQuery(name = "mac_TableBeanBinding_Recibos_x_Suministro.getRecibosSumin",
query = "select * from sp_mac_lista_recibos_suministro(?,?,?)",
resultSetMapping = "mappingMac_RecibosSumin")
@SqlResultSetMapping(name = "mappingMac_RecibosSumin", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_Recibos_x_Suministro.class, fields = {
        @FieldResult(name = "id_corr_recfac", column = "id_corr_recfac"),
        @FieldResult(name = "reccol_serie", column = "reccol_serie"),
        @FieldResult(name = "reccol_codigo", column = "reccol_codigo"),
        @FieldResult(name = "reccol_verificacion", column = "reccol_verificacion"),
        @FieldResult(name = "vencimiento", column = "vencimiento"),
        @FieldResult(name = "cancelado", column = "cancelado"),
        @FieldResult(name = "total", column = "total"),
        @FieldResult(name = "estado", column = "estado"),
        @FieldResult(name = "cod_nota", column = "v_cod_nota"),
        @FieldResult(name = "totalPendiente", column = "total_pendiente"),
        @FieldResult(name = "volumenFacturado", column = "v_volumen_facturado"),
        @FieldResult(name = "tipoConsumo", column = "v_tipo_consumo"),
        @FieldResult(name = "lecturaAnterior", column = "v_lectura_anterior"),
        @FieldResult(name = "lecturaActual", column = "v_lectura_actual")
    })})
public class mac_TableBeanBinding_Recibos_x_Suministro implements Serializable {

    // 
    @Id
    private Long id_corr_recfac;
    private String reccol_serie;
    private String reccol_codigo;
    private String reccol_verificacion;
    private String vencimiento;
    private String cancelado;
    private String estado;
    private BigDecimal total;
    private String cod_nota;
    private BigDecimal totalPendiente;
    private int volumenFacturado ;
    private String tipoConsumo ;
    private String lecturaAnterior ;
    private String lecturaActual;
    
    public mac_TableBeanBinding_Recibos_x_Suministro() {
    }

    public mac_TableBeanBinding_Recibos_x_Suministro(Long id_corr_recfac, String reccol_serie, String reccol_codigo, String reccol_verificacion, String vencimiento, String cancelado, BigDecimal total, String estado) {
        this.id_corr_recfac = id_corr_recfac;
        this.reccol_serie = reccol_serie;
        this.reccol_codigo = reccol_codigo;
        this.reccol_verificacion = reccol_verificacion;
        this.vencimiento = vencimiento;
        this.cancelado = cancelado;
        this.total = total;
        this.estado = estado;
    }

    public String getReccol_verificacion() {
        return reccol_verificacion;
    }

    public void setReccol_verificacion(String reccol_verificacion) {
        this.reccol_verificacion = reccol_verificacion;
    }

    public String getCancelado() {
        return cancelado;
    }

    public void setCancelado(String cancelado) {
        this.cancelado = cancelado;
    }

    public Long getId_corr_recfac() {
        return id_corr_recfac;
    }

    public void setId_corr_recfac(Long id_corr_recfac) {
        this.id_corr_recfac = id_corr_recfac;
    }

    public String getReccol_codigo() {
        return reccol_codigo;
    }

    public void setReccol_codigo(String reccol_codigo) {
        this.reccol_codigo = reccol_codigo;
    }

    public String getReccol_serie() {
        return reccol_serie;
    }

    public void setReccol_serie(String reccol_serie) {
        this.reccol_serie = reccol_serie;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getVencimiento() {
        return vencimiento;
    }

    public void setVencimiento(String vencimiento) {
        this.vencimiento = vencimiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCod_nota() {
        return cod_nota;
    }

    public void setCod_nota(String cod_nota) {
        this.cod_nota = cod_nota;
    }

    public BigDecimal getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(BigDecimal totalPendiente) {
        this.totalPendiente = totalPendiente;
    }

    public int getVolumenFacturado() {
        return volumenFacturado;
    }
    
    public void setVolumenFacturado(int volumenFacturado){
        this.volumenFacturado = volumenFacturado;
    }

    public String getTipoConsumo() {
        return tipoConsumo;
    }

    public void setTipoConsumo(String tipoConsumo) {
        this.tipoConsumo = tipoConsumo;
    }

    public String getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(String lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public String getLecturaActual() {
        return lecturaActual;
    }

    public void setLecturaActual(String lecturaActual) {
        this.lecturaActual = lecturaActual;
    }
    
    
    
}
