/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_desague_industrial_facturado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findAll", query = "SELECT t FROM TbDesagueIndustrialFacturado t"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByIdCorrDesagueIndustrialFacturado", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.idCorrDesagueIndustrialFacturado = :idCorrDesagueIndustrialFacturado"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByNumInscripcion", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByVmaDqo", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.vmaDqo = :vmaDqo"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByInspeccionDqo", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.inspeccionDqo = :inspeccionDqo"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByVmaDbo", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.vmaDbo = :vmaDbo"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByInspeccionDbo", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.inspeccionDbo = :inspeccionDbo"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByVmaSst", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.vmaSst = :vmaSst"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByInspeccionSst", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.inspeccionSst = :inspeccionSst"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByVmaAyg", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.vmaAyg = :vmaAyg"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByInspeccionAyg", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.inspeccionAyg = :inspeccionAyg"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByFactorAjusteDqo", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.factorAjusteDqo = :factorAjusteDqo"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByFactorAjusteDbo", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.factorAjusteDbo = :factorAjusteDbo"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByFactorAjusteSst", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.factorAjusteSst = :factorAjusteSst"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByFactorAjusteAyg", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.factorAjusteAyg = :factorAjusteAyg"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByFactorAjusteCalculadoResultante", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.factorAjusteCalculadoResultante = :factorAjusteCalculadoResultante"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByImporteDesagueFacturado", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.importeDesagueFacturado = :importeDesagueFacturado"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByImporteDesagueAdicional", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.importeDesagueAdicional = :importeDesagueAdicional"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByFechaFacturacion", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.fechaFacturacion = :fechaFacturacion"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByDniUsuario", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.dniUsuario = :dniUsuario"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByIdCorrRecfac", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.idCorrRecfac = :idCorrRecfac"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByMesFacturacion", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.mesFacturacion = :mesFacturacion"),
    @NamedQuery(name = "TbDesagueIndustrialFacturado.findByAnioFacturacion", query = "SELECT t FROM TbDesagueIndustrialFacturado t WHERE t.anioFacturacion = :anioFacturacion")})
public class TbDesagueIndustrialFacturado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_desague_industrial_facturado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbDesagueIndustrialFacturado")
    @SequenceGenerator(name="myGeneradorTbDesagueIndustrialFacturado", sequenceName="tb_desague_industrial_factura_id_corr_desague_industrial_fa_seq",allocationSize=1)
    private Long idCorrDesagueIndustrialFacturado;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "vma_dqo")
    private BigDecimal vmaDqo;
    @Basic(optional = false)
    @Column(name = "inspeccion_dqo")
    private BigDecimal inspeccionDqo;
    @Basic(optional = false)
    @Column(name = "vma_dbo")
    private BigDecimal vmaDbo;
    @Basic(optional = false)
    @Column(name = "inspeccion_dbo")
    private BigDecimal inspeccionDbo;
    @Basic(optional = false)
    @Column(name = "vma_sst")
    private BigDecimal vmaSst;
    @Basic(optional = false)
    @Column(name = "inspeccion_sst")
    private BigDecimal inspeccionSst;
    @Basic(optional = false)
    @Column(name = "vma_ayg")
    private BigDecimal vmaAyg;
    @Basic(optional = false)
    @Column(name = "inspeccion_ayg")
    private BigDecimal inspeccionAyg;
    @Basic(optional = false)
    @Column(name = "factor_ajuste_dqo")
    private BigDecimal factorAjusteDqo;
    @Basic(optional = false)
    @Column(name = "factor_ajuste_dbo")
    private BigDecimal factorAjusteDbo;
    @Basic(optional = false)
    @Column(name = "factor_ajuste_sst")
    private BigDecimal factorAjusteSst;
    @Basic(optional = false)
    @Column(name = "factor_ajuste_ayg")
    private BigDecimal factorAjusteAyg;
    @Basic(optional = false)
    @Column(name = "factor_ajuste_calculado_resultante")
    private BigDecimal factorAjusteCalculadoResultante;
    @Basic(optional = false)
    @Column(name = "importe_desague_facturado")
    private BigDecimal importeDesagueFacturado;
    @Basic(optional = false)
    @Column(name = "importe_desague_adicional")
    private BigDecimal importeDesagueAdicional;
    @Basic(optional = false)
    @Column(name = "fecha_facturacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFacturacion;
    @Basic(optional = false)
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @Basic(optional = false)
    @Column(name = "id_corr_recfac")
    private long idCorrRecfac;
    @Basic(optional = false)
    @Column(name = "mes_facturacion")
    private int mesFacturacion;
    @Basic(optional = false)
    @Column(name = "anio_facturacion")
    private int anioFacturacion;
    @JoinColumn(name = "id_corr_desague_industrial_inspeccion", referencedColumnName = "id_corr_desague_industrial_inspeccion")
    @ManyToOne(optional = false)
    private TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion;

    public TbDesagueIndustrialFacturado() {
    }

    public TbDesagueIndustrialFacturado(Long idCorrDesagueIndustrialFacturado) {
        this.idCorrDesagueIndustrialFacturado = idCorrDesagueIndustrialFacturado;
    }

    public TbDesagueIndustrialFacturado(Long idCorrDesagueIndustrialFacturado, long numInscripcion, BigDecimal vmaDqo, BigDecimal inspeccionDqo, BigDecimal vmaDbo, BigDecimal inspeccionDbo, BigDecimal vmaSst, BigDecimal inspeccionSst, BigDecimal vmaAyg, BigDecimal inspeccionAyg, BigDecimal factorAjusteDqo, BigDecimal factorAjusteDbo, BigDecimal factorAjusteSst, BigDecimal factorAjusteAyg, BigDecimal factorAjusteCalculadoResultante, BigDecimal importeDesagueFacturado, BigDecimal importeDesagueAdicional, Date fechaFacturacion, String dniUsuario, long idCorrRecfac, int mesFacturacion, int anioFacturacion) {
        this.idCorrDesagueIndustrialFacturado = idCorrDesagueIndustrialFacturado;
        this.numInscripcion = numInscripcion;
        this.vmaDqo = vmaDqo;
        this.inspeccionDqo = inspeccionDqo;
        this.vmaDbo = vmaDbo;
        this.inspeccionDbo = inspeccionDbo;
        this.vmaSst = vmaSst;
        this.inspeccionSst = inspeccionSst;
        this.vmaAyg = vmaAyg;
        this.inspeccionAyg = inspeccionAyg;
        this.factorAjusteDqo = factorAjusteDqo;
        this.factorAjusteDbo = factorAjusteDbo;
        this.factorAjusteSst = factorAjusteSst;
        this.factorAjusteAyg = factorAjusteAyg;
        this.factorAjusteCalculadoResultante = factorAjusteCalculadoResultante;
        this.importeDesagueFacturado = importeDesagueFacturado;
        this.importeDesagueAdicional = importeDesagueAdicional;
        this.fechaFacturacion = fechaFacturacion;
        this.dniUsuario = dniUsuario;
        this.idCorrRecfac = idCorrRecfac;
        this.mesFacturacion = mesFacturacion;
        this.anioFacturacion = anioFacturacion;
    }

    public Long getIdCorrDesagueIndustrialFacturado() {
        return idCorrDesagueIndustrialFacturado;
    }

    public void setIdCorrDesagueIndustrialFacturado(Long idCorrDesagueIndustrialFacturado) {
        this.idCorrDesagueIndustrialFacturado = idCorrDesagueIndustrialFacturado;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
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

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }

    public long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public int getMesFacturacion() {
        return mesFacturacion;
    }

    public void setMesFacturacion(int mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
    }

    public int getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(int anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public TbDesagueIndustrialInspeccion getTbDesagueIndustrialInspeccion() {
        return tbDesagueIndustrialInspeccion;
    }

    public void setTbDesagueIndustrialInspeccion(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion) {
        this.tbDesagueIndustrialInspeccion = tbDesagueIndustrialInspeccion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDesagueIndustrialFacturado != null ? idCorrDesagueIndustrialFacturado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDesagueIndustrialFacturado)) {
            return false;
        }
        TbDesagueIndustrialFacturado other = (TbDesagueIndustrialFacturado) object;
        if ((this.idCorrDesagueIndustrialFacturado == null && other.idCorrDesagueIndustrialFacturado != null) || (this.idCorrDesagueIndustrialFacturado != null && !this.idCorrDesagueIndustrialFacturado.equals(other.idCorrDesagueIndustrialFacturado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbDesagueIndustrialFacturado[ idCorrDesagueIndustrialFacturado=" + idCorrDesagueIndustrialFacturado + " ]";
    }
    
}
