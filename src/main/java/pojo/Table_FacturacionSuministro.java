/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "Table_FacturacionSuministro.getFacturacionSuministro",
        query = "select * from sp_ofin_ws_listar_facturacion_suministro(?);",
        resultSetMapping = "mappingTable_FacturacionSuministro")
@SqlResultSetMapping(name = "mappingTable_FacturacionSuministro", entities = {
	    @EntityResult(entityClass = Table_FacturacionSuministro.class, fields = {
	        @FieldResult(name = "codigoRecibo", column = "v_codigo_recibo"),
                @FieldResult(name = "fechaEmision", column = "v_fecha_emision"),
                @FieldResult(name = "fechaVencimiento", column = "v_fecha_vencimiento"),
                @FieldResult(name = "fechaPago", column = "v_fecha_pago"),
                @FieldResult(name = "totalPendiente", column = "v_total_pendiente"),
                @FieldResult(name = "volumenAguaFacturado", column = "v_volumen_agua_facturado"),
                @FieldResult(name = "volumenDesagueFacturado", column = "v_volumen_desague_facturado"),
                @FieldResult(name = "estadoRecibo", column = "v_estado_recibo"),
	        @FieldResult(name = "mesesAtrasados", column = "v_meses_atrasados")
            }) })
public class Table_FacturacionSuministro implements Serializable{
    @Id
    private String codigoRecibo;
    private String fechaEmision;
    private String fechaVencimiento;
    private String fechaPago;
    private BigDecimal totalPendiente;
    private int volumenAguaFacturado;
    private int volumenDesagueFacturado;
    private String estadoRecibo;
    private int mesesAtrasados;

    public Table_FacturacionSuministro() {
    }

    public String getCodigoRecibo() {
        return codigoRecibo;
    }

    public void setCodigoRecibo(String codigoRecibo) {
        this.codigoRecibo = codigoRecibo;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public BigDecimal getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(BigDecimal totalPendiente) {
        this.totalPendiente = totalPendiente;
    }

    public int getVolumenAguaFacturado() {
        return volumenAguaFacturado;
    }

    public void setVolumenAguaFacturado(int volumenAguaFacturado) {
        this.volumenAguaFacturado = volumenAguaFacturado;
    }

    public int getVolumenDesagueFacturado() {
        return volumenDesagueFacturado;
    }

    public void setVolumenDesagueFacturado(int volumenDesagueFacturado) {
        this.volumenDesagueFacturado = volumenDesagueFacturado;
    }
    
    public String getEstadoRecibo() {
        return estadoRecibo;
    }

    public void setEstadoRecibo(String estadoRecibo) {
        this.estadoRecibo = estadoRecibo;
    }

    public int getMesesAtrasados() {
        return mesesAtrasados;
    }

    public void setMesesAtrasados(int mesesAtrasados) {
        this.mesesAtrasados = mesesAtrasados;
    }
    
}
