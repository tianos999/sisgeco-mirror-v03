/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author martin
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos.bajarCargos",
    query = "select * from a_cmop_baja_recibos_cargos_sector(?,?,?,?,?,?) offset ? limit ?;",
    resultSetMapping = "mapping_ReciboFacturacionRecibos"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos.bajarCargosDirecto",
    query = "select * from a_cmop_baja_recibos_cargos_sector(?,?,?,?,?,?);",
    resultSetMapping = "mapping_ReciboFacturacionRecibos"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos.bajarCargosPeriodoSuministro",
    query = "select * from a_cmop_baja_recibos_cargos_periodo_suministros(?,?,?) offset ? limit ?;",
    resultSetMapping = "mapping_ReciboFacturacionRecibos"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos.bajarCargosPeriodoSuministroEspecial",
    query = "select * from a_cmop_baja_recibos_cargos_especial_suministros(?,?,?) offset ? limit ?;",
    resultSetMapping = "mapping_ReciboFacturacionRecibos")
})
@SqlResultSetMapping(name = "mapping_ReciboFacturacionRecibos", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos.class, fields = {
        @FieldResult( name = "idCorrReciboFacturacionCargos", column = "id_corr_recibo_facturacion_cargos"),
        @FieldResult( name = "idCorrRecfac", column = "id_corr_recfac"),
        @FieldResult( name = "conceptoCargo", column = "concepto_cargo"),
        @FieldResult( name = "montoCargado", column = "monto_cargado"),
        @FieldResult( name = "imponible", column = "imponible"),
        @FieldResult( name = "numCuota", column = "num_cuota"),
        @FieldResult( name = "totalCuotas", column = "total_cuotas"),
        @FieldResult( name = "idConcepto", column = "id_concepto"),
        @FieldResult( name = "idCorrConvenios", column = "id_corr_convenios")})})

public class fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "id_corr_recibo_facturacion_cargos")
    private BigInteger idCorrReciboFacturacionCargos;
    @Column(name = "id_corr_recfac")
    private BigInteger idCorrRecfac;
    @Column(name = "concepto_cargo")
    private String conceptoCargo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto_cargado")
    private BigDecimal montoCargado;
    @Column(name = "imponible")
    private Boolean imponible;
    @Column(name = "num_cuota")
    private Integer numCuota;
    @Column(name = "total_cuotas")
    private Integer totalCuotas;
    @Column(name = "id_concepto")
    private BigInteger idConcepto;
    @Column(name = "id_corr_convenios")
    private BigInteger idCorrConvenios;

    public fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos() {
    }

    public BigInteger getIdCorrReciboFacturacionCargos() {
        return idCorrReciboFacturacionCargos;
    }

    public void setIdCorrReciboFacturacionCargos(BigInteger idCorrReciboFacturacionCargos) {
        this.idCorrReciboFacturacionCargos = idCorrReciboFacturacionCargos;
    }

    public BigInteger getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(BigInteger idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public String getConceptoCargo() {
        return conceptoCargo;
    }

    public void setConceptoCargo(String conceptoCargo) {
        this.conceptoCargo = conceptoCargo;
    }

    public BigDecimal getMontoCargado() {
        return montoCargado;
    }

    public void setMontoCargado(BigDecimal montoCargado) {
        this.montoCargado = montoCargado;
    }

    public Boolean getImponible() {
        return imponible;
    }

    public void setImponible(Boolean imponible) {
        this.imponible = imponible;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }

    public Integer getTotalCuotas() {
        return totalCuotas;
    }

    public void setTotalCuotas(Integer totalCuotas) {
        this.totalCuotas = totalCuotas;
    }

    public BigInteger getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(BigInteger idConcepto) {
        this.idConcepto = idConcepto;
    }

    public BigInteger getIdCorrConvenios() {
        return idCorrConvenios;
    }

    public void setIdCorrConvenios(BigInteger idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
    }
}
