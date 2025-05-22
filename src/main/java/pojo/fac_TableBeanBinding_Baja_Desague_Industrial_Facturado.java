/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author jacostap
 */

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Desague_Industrial_Facturado.bajarDesagueIndustrialFacturado",
    query = "select * from a_cmop_baja_desague_industrial_facturado_sector(?,?,?,?,?,?);",
    resultSetMapping = "mappingBajaDesagueIndustrialFacturado"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Desague_Industrial_Facturado.bajarDesagueIndustrialFacturadoPeriodoSuministro",
    query = "select * from a_cmop_baja_desague_industrial_facturado_suministros(?,?,?);",
    resultSetMapping = "mappingBajaDesagueIndustrialFacturado")
})
@SqlResultSetMapping(name = "mappingBajaDesagueIndustrialFacturado", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Desague_Industrial_Facturado.class, fields = {
        @FieldResult(name = "idCorrDesagueIndustrialFacturado", column = "id_corr_desague_industrial_facturado"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "vmaDqo", column = "vma_dqo"),
        @FieldResult(name = "inspeccionDqo", column = "inspeccion_dqo"),
        @FieldResult(name = "vmaDbo", column = "vma_dbo"),
        @FieldResult(name = "inspeccionDbo", column = "inspeccion_dbo"),
        @FieldResult(name = "vmaSst", column = "vma_sst"),
        @FieldResult(name = "inspeccionSst", column = "inspeccion_sst"),
        @FieldResult(name = "vmaAyg", column = "vma_ayg"),
        @FieldResult(name = "inspeccionAyg", column = "inspeccion_ayg"),
        @FieldResult(name = "factorAjusteDqo", column = "factor_ajuste_dqo"),
        @FieldResult(name = "factorAjusteDbo", column = "factor_ajuste_dbo"),
        @FieldResult(name = "factorAjusteSst", column = "factor_ajuste_sst"),
        @FieldResult(name = "factorAjusteAyg", column = "factor_ajuste_ayg"),
        @FieldResult(name = "factorAjusteCalculadoResultante", column = "factor_ajuste_calculado_resultante"),
        @FieldResult(name = "importeDesagueFacturado", column = "importe_desague_facturado"),
        @FieldResult(name = "importeDesagueAdicional", column = "importe_desague_adicional"),
        @FieldResult(name = "fechaFacturacion", column = "fecha_facturacion"),
        @FieldResult(name = "idCorrRecfac", column = "id_corr_recfac"),
        @FieldResult(name = "mesFacturacion", column = "mes_facturacion"),
        @FieldResult(name = "anioFacturacion", column = "anio_facturacion"),
        @FieldResult(name = "idCorrDesagueIndustrialInspeccion", column = "id_corr_desague_industrial_inspeccion")
    })})
public class fac_TableBeanBinding_Baja_Desague_Industrial_Facturado implements Serializable{
    private static final long serialVersionUID = 1L;
    
    @Id
    @Column(name = "id_corr_desague_industrial_facturado")
    private BigInteger idCorrDesagueIndustrialFacturado;
    @Column(name = "num_inscripcion")
    private BigInteger numInscripcion;
    @Column(name = "vma_dqo")
    private BigDecimal vmaDqo;
    @Column(name = "inspeccion_dqo")
    private BigDecimal inspeccionDqo;
    @Column(name = "vma_dbo")
    private BigDecimal vmaDbo;
    @Column(name = "inspeccion_dbo")
    private BigDecimal inspeccionDbo;
    @Column(name = "vma_sst")
    private BigDecimal vmaSst;
    @Column(name = "inspeccion_sst")
    private BigDecimal inspeccionSst;
    @Column(name = "vma_ayg")
    private BigDecimal vmaAyg;
    @Column(name = "inspeccion_ayg")
    private BigDecimal inspeccionAyg;
    @Column(name = "factor_ajuste_dqo")
    private BigDecimal factorAjusteDqo;
    @Column(name = "factor_ajuste_dbo")
    private BigDecimal factorAjusteDbo;
    @Column(name = "factor_ajuste_sst")
    private BigDecimal factorAjusteSst;
    @Column(name = "factor_ajuste_ayg")
    private BigDecimal factorAjusteAyg;
    @Column(name = "factor_ajuste_calculado_resultante")
    private BigDecimal factorAjusteCalculadoResultante;
    @Column(name = "importe_desague_facturado")
    private BigDecimal importeDesagueFacturado;
    @Column(name = "importe_desague_adicional")
    private BigDecimal importeDesagueAdicional;
    @Column(name = "fecha_facturacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFacturacion;
    @Column(name = "id_corr_recfac")
    private BigInteger idCorrRecfac;
    @Column(name = "anio_facturacion")
    private Integer anioFacturacion;
    @Column(name = "mes_facturacion")
    private Integer mesFacturacion;
    @Column(name = "id_corr_desague_industrial_inspeccion")
    private BigInteger idCorrDesagueIndustrialInspeccion;

    public fac_TableBeanBinding_Baja_Desague_Industrial_Facturado() {
    }

    public BigInteger getIdCorrDesagueIndustrialFacturado() {
        return idCorrDesagueIndustrialFacturado;
    }

    public void setIdCorrDesagueIndustrialFacturado(BigInteger idCorrDesagueIndustrialFacturado) {
        this.idCorrDesagueIndustrialFacturado = idCorrDesagueIndustrialFacturado;
    }
    
    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getVmaDqo() {
        return vmaDqo;
    }

    public void setVmaDqo(BigDecimal vmaDqo) {
        this.vmaDqo = vmaDqo;
    }

    public BigDecimal getInspeccionDqo() {
        return inspeccionDqo;
    }

    public void setInspeccionDqo(BigDecimal inspeccionDqo) {
        this.inspeccionDqo = inspeccionDqo;
    }

    public BigDecimal getVmaDbo() {
        return vmaDbo;
    }

    public void setVmaDbo(BigDecimal vmaDbo) {
        this.vmaDbo = vmaDbo;
    }

    public BigDecimal getInspeccionDbo() {
        return inspeccionDbo;
    }

    public void setInspeccionDbo(BigDecimal inspeccionDbo) {
        this.inspeccionDbo = inspeccionDbo;
    }

    public BigDecimal getVmaSst() {
        return vmaSst;
    }

    public void setVmaSst(BigDecimal vmaSst) {
        this.vmaSst = vmaSst;
    }

    public BigDecimal getInspeccionSst() {
        return inspeccionSst;
    }

    public void setInspeccionSst(BigDecimal inspeccionSst) {
        this.inspeccionSst = inspeccionSst;
    }

    public BigDecimal getVmaAyg() {
        return vmaAyg;
    }

    public void setVmaAyg(BigDecimal vmaAyg) {
        this.vmaAyg = vmaAyg;
    }

    public BigDecimal getInspeccionAyg() {
        return inspeccionAyg;
    }

    public void setInspeccionAyg(BigDecimal inspeccionAyg) {
        this.inspeccionAyg = inspeccionAyg;
    }

    public BigDecimal getFactorAjusteDqo() {
        return factorAjusteDqo;
    }

    public void setFactorAjusteDqo(BigDecimal factorAjusteDqo) {
        this.factorAjusteDqo = factorAjusteDqo;
    }

    public BigDecimal getFactorAjusteDbo() {
        return factorAjusteDbo;
    }

    public void setFactorAjusteDbo(BigDecimal factorAjusteDbo) {
        this.factorAjusteDbo = factorAjusteDbo;
    }

    public BigDecimal getFactorAjusteSst() {
        return factorAjusteSst;
    }

    public void setFactorAjusteSst(BigDecimal factorAjusteSst) {
        this.factorAjusteSst = factorAjusteSst;
    }

    public BigDecimal getFactorAjusteAyg() {
        return factorAjusteAyg;
    }

    public void setFactorAjusteAyg(BigDecimal factorAjusteAyg) {
        this.factorAjusteAyg = factorAjusteAyg;
    }

    public BigDecimal getFactorAjusteCalculadoResultante() {
        return factorAjusteCalculadoResultante;
    }

    public void setFactorAjusteCalculadoResultante(BigDecimal factorAjusteCalculadoResultante) {
        this.factorAjusteCalculadoResultante = factorAjusteCalculadoResultante;
    }

    public BigDecimal getImporteDesagueFacturado() {
        return importeDesagueFacturado;
    }

    public void setImporteDesagueFacturado(BigDecimal importeDesagueFacturado) {
        this.importeDesagueFacturado = importeDesagueFacturado;
    }

    public BigDecimal getImporteDesagueAdicional() {
        return importeDesagueAdicional;
    }

    public void setImporteDesagueAdicional(BigDecimal importeDesagueAdicional) {
        this.importeDesagueAdicional = importeDesagueAdicional;
    }

    public Date getFechaFacturacion() {
        return fechaFacturacion;
    }

    public void setFechaFacturacion(Date fechaFacturacion) {
        this.fechaFacturacion = fechaFacturacion;
    }

    public BigInteger getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(BigInteger idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public Integer getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(Integer anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public Integer getMesFacturacion() {
        return mesFacturacion;
    }

    public void setMesFacturacion(Integer mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
    }

    public BigInteger getIdCorrDesagueIndustrialInspeccion() {
        return idCorrDesagueIndustrialInspeccion;
    }

    public void setIdCorrDesagueIndustrialInspeccion(BigInteger idCorrDesagueIndustrialInspeccion) {
        this.idCorrDesagueIndustrialInspeccion = idCorrDesagueIndustrialInspeccion;
    }
    
    
}
