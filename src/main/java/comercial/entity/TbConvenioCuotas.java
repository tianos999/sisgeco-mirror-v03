/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_convenio_cuotas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConvenioCuotas.findAll", query = "SELECT t FROM TbConvenioCuotas t"),
    @NamedQuery(name = "TbConvenioCuotas.findByIdCorrConvenios", query = "SELECT t FROM TbConvenioCuotas t WHERE t.tbConvenioCuotasPK.idCorrConvenios = :idCorrConvenios"),
    @NamedQuery(name = "TbConvenioCuotas.findByNumCuota", query = "SELECT t FROM TbConvenioCuotas t WHERE t.tbConvenioCuotasPK.numCuota = :numCuota"),
    @NamedQuery(name = "TbConvenioCuotas.findByMonto", query = "SELECT t FROM TbConvenioCuotas t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbConvenioCuotas.findByIdEstadoCuotaT", query = "SELECT t FROM TbConvenioCuotas t WHERE t.idEstadoCuotaT = :idEstadoCuotaT"),
    @NamedQuery(name = "TbConvenioCuotas.findByAnio", query = "SELECT t FROM TbConvenioCuotas t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbConvenioCuotas.findByMes", query = "SELECT t FROM TbConvenioCuotas t WHERE t.mes = :mes"),
    @NamedQuery(name = "TbConvenioCuotas.findByFlagCuotaInicial", query = "SELECT t FROM TbConvenioCuotas t WHERE t.flagCuotaInicial = :flagCuotaInicial"),
    @NamedQuery(name = "TbConvenioCuotas.findByConvenioCuotaPorIdNumCuota", query = "SELECT t FROM TbConvenioCuotas t WHERE t.tbConvenioCuotasPK.idCorrConvenios = :idCorrConvenios AND t.tbConvenioCuotasPK.numCuota = :numCuota"),
    @NamedQuery(name = "TbConvenioCuotas.findByConvenioCuotaPorIdCorrConveniosIdEstadoCuotaT", query = "SELECT t FROM TbConvenioCuotas t WHERE t.tbConvenioCuotasPK.idCorrConvenios = :idCorrConvenios AND t.idEstadoCuotaT = :idEstadoCuotaT ORDER BY t.tbConvenioCuotasPK.numCuota")})
public class TbConvenioCuotas implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbConvenioCuotasPK tbConvenioCuotasPK;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto")
    private BigDecimal monto;
    @Column(name = "comision_encargatura")
    private BigDecimal comisionEncargatura;
    @Basic(optional = false)
    @Column(name = "id_estado_cuota_t")
    private String idEstadoCuotaT;
    @Basic(optional = false)
    @Column(name = "anio")
    private int anio;
    @Basic(optional = false)
    @Column(name = "mes")
    private int mes;
    @Basic(optional = false)
    @Column(name = "flag_cuota_inicial")
    private boolean flagCuotaInicial;
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbConvenio tbConvenio;
    @Column(name = "id_concepto")
    private Long idConcepto;
    @Basic(optional = false)
    @Column(name = "interes")
    private BigDecimal interes;
    @Column(name = "mora_calculada")
    private BigDecimal moraCalculada;
    @Column(name = "mora_incluida")
    private BigDecimal moraIncluida;
    @Column(name = "fecha_pago_cuota")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaPagoCuota;

    public TbConvenioCuotas() {
    }

    public TbConvenioCuotas(TbConvenioCuotasPK tbConvenioCuotasPK) {
        this.tbConvenioCuotasPK = tbConvenioCuotasPK;
    }

    public BigDecimal getComisionEncargatura() {
        return comisionEncargatura;
    }

    public Long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(Long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public void setComisionEncargatura(BigDecimal comisionEncargatura) {
        this.comisionEncargatura = comisionEncargatura;
    }

    public TbConvenioCuotas(TbConvenioCuotasPK tbConvenioCuotasPK, BigDecimal monto, String idEstadoCuotaT, int anio, int mes, boolean flagCuotaInicial) {
        this.tbConvenioCuotasPK = tbConvenioCuotasPK;
        this.monto = monto;
        this.idEstadoCuotaT = idEstadoCuotaT;
        this.anio = anio;
        this.mes = mes;
        this.flagCuotaInicial = flagCuotaInicial;
    }

    public TbConvenioCuotas(long idCorrConvenios, int numCuota) {
        this.tbConvenioCuotasPK = new TbConvenioCuotasPK(idCorrConvenios, numCuota);
    }

    public TbConvenioCuotasPK getTbConvenioCuotasPK() {
        return tbConvenioCuotasPK;
    }

    public void setTbConvenioCuotasPK(TbConvenioCuotasPK tbConvenioCuotasPK) {
        this.tbConvenioCuotasPK = tbConvenioCuotasPK;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getIdEstadoCuotaT() {
        return idEstadoCuotaT;
    }

    public void setIdEstadoCuotaT(String idEstadoCuotaT) {
        this.idEstadoCuotaT = idEstadoCuotaT;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public BigDecimal getInteres() {
        return interes;
    }

    public void setInteres(BigDecimal interes) {
        this.interes = interes;
    }

    public boolean getFlagCuotaInicial() {
        return flagCuotaInicial;
    }

    public void setFlagCuotaInicial(boolean flagCuotaInicial) {
        this.flagCuotaInicial = flagCuotaInicial;
    }
    
    public BigDecimal getMoraCalculada() {
        return moraCalculada;
    }

    public void setMoraCalculada(BigDecimal moraCalculada) {
        this.moraCalculada = moraCalculada;
    }

    public BigDecimal getMoraIncluida() {
        return moraIncluida;
    }

    public void setMoraIncluida(BigDecimal moraIncluida) {
        this.moraIncluida = moraIncluida;
    }

    public Date getFechaPagoCuota() {
        return fechaPagoCuota;
    }

    public void setFechaPagoCuota(Date fechaPagoCuota) {
        this.fechaPagoCuota = fechaPagoCuota;
    }
    
    public TbConvenio getTbConvenio() {
        return tbConvenio;
    }

    public void setTbConvenio(TbConvenio tbConvenio) {
        this.tbConvenio = tbConvenio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbConvenioCuotasPK != null ? tbConvenioCuotasPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioCuotas)) {
            return false;
        }
        TbConvenioCuotas other = (TbConvenioCuotas) object;
        if ((this.tbConvenioCuotasPK == null && other.tbConvenioCuotasPK != null) || (this.tbConvenioCuotasPK != null && !this.tbConvenioCuotasPK.equals(other.tbConvenioCuotasPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbConvenioCuotas[ tbConvenioCuotasPK=" + tbConvenioCuotasPK + " ]";
    }
}
