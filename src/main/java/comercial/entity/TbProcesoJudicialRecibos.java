/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;


@Entity
@Table(name = "tb_proceso_judicial_recibos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProcesoJudicialRecibos.findAll", query = "SELECT t FROM TbProcesoJudicialRecibos t"),
    @NamedQuery(name = "TbProcesoJudicialRecibos.findBySeCorrProcesoJudicialRecibos", query = "SELECT t FROM TbProcesoJudicialRecibos t WHERE t.seCorrProcesoJudicialRecibos = :seCorrProcesoJudicialRecibos"),
    @NamedQuery(name = "TbProcesoJudicialRecibos.findByReciboAnio", query = "SELECT t FROM TbProcesoJudicialRecibos t WHERE t.reciboAnio = :reciboAnio"),
    @NamedQuery(name = "TbProcesoJudicialRecibos.findByReciboMes", query = "SELECT t FROM TbProcesoJudicialRecibos t WHERE t.reciboMes = :reciboMes"),
    @NamedQuery(name = "TbProcesoJudicialRecibos.findByReccolSerie", query = "SELECT t FROM TbProcesoJudicialRecibos t WHERE t.reccolSerie = :reccolSerie"),
    @NamedQuery(name = "TbProcesoJudicialRecibos.findByReccolCodigo", query = "SELECT t FROM TbProcesoJudicialRecibos t WHERE t.reccolCodigo = :reccolCodigo"),
    @NamedQuery(name = "TbProcesoJudicialRecibos.findByReccolVerificacion", query = "SELECT t FROM TbProcesoJudicialRecibos t WHERE t.reccolVerificacion = :reccolVerificacion")})
public class TbProcesoJudicialRecibos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "se_corr_proceso_judicial_recibos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbProcesoJudicial")
    @SequenceGenerator(name = "myGeneradorTbProcesoJudicial", sequenceName = "tb_proceso_judicial_recibos_se_corr_proceso_judicial_recibo_seq", allocationSize = 1)
    private Long seCorrProcesoJudicialRecibos;
    @Basic(optional = false)
    @NotNull
    @Column(name = "recibo_anio")
    private long reciboAnio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "recibo_mes")
    private long reciboMes;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4)
    @Column(name = "reccol_serie")
    private String reccolSerie;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "reccol_codigo")
    private String reccolCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "reccol_verificacion")
    private String reccolVerificacion;    
    @Size(min = 1, max = 3)
    @Column(name = "nota_serie")
    private String notaSerie;    
    @Size(min = 1, max = 8)
    @Column(name = "nota_codigo")
    private String notaCodigo;    
    @Size(min = 1, max = 2)
    @Column(name = "nota_verificacion")
    private String notaVerificacion;
    @Basic(optional = false)
    @Column(name = "flag_refacturado")
    private boolean flagRefacturado;
    @JoinColumn(name = "se_corr_proceso_judicial", referencedColumnName = "se_corr_proceso_judicial")
    @ManyToOne(optional = false)
    private TbProcesoJudicial tbProcesoJudicial;

    public TbProcesoJudicialRecibos() {
    }

    public TbProcesoJudicialRecibos(Long seCorrProcesoJudicialRecibos) {
        this.seCorrProcesoJudicialRecibos = seCorrProcesoJudicialRecibos;
    }

    public TbProcesoJudicialRecibos(Long seCorrProcesoJudicialRecibos, long reciboAnio, long reciboMes, String reccolSerie, String reccolCodigo, String reccolVerificacion) {
        this.seCorrProcesoJudicialRecibos = seCorrProcesoJudicialRecibos;
        this.reciboAnio = reciboAnio;
        this.reciboMes = reciboMes;
        this.reccolSerie = reccolSerie;
        this.reccolCodigo = reccolCodigo;
        this.reccolVerificacion = reccolVerificacion;
    }

    public boolean isFlagRefacturado() {
        return flagRefacturado;
    }

    public void setFlagRefacturado(boolean flagRefacturado) {
        this.flagRefacturado = flagRefacturado;
    }

    public String getNotaVerificacion() {
        return notaVerificacion;
    }

    public void setNotaVerificacion(String notaVerificacion) {
        this.notaVerificacion = notaVerificacion;
    }

    public String getNotaCodigo() {
        return notaCodigo;
    }

    public void setNotaCodigo(String notaCodigo) {
        this.notaCodigo = notaCodigo;
    }

    public String getNotaSerie() {
        return notaSerie;
    }

    public void setNotaSerie(String notaSerie) {
        this.notaSerie = notaSerie;
    }

    public Long getSeCorrProcesoJudicialRecibos() {
        return seCorrProcesoJudicialRecibos;
    }

    public void setSeCorrProcesoJudicialRecibos(Long seCorrProcesoJudicialRecibos) {
        this.seCorrProcesoJudicialRecibos = seCorrProcesoJudicialRecibos;
    }

    public long getReciboAnio() {
        return reciboAnio;
    }

    public void setReciboAnio(long reciboAnio) {
        this.reciboAnio = reciboAnio;
    }

    public long getReciboMes() {
        return reciboMes;
    }

    public void setReciboMes(long reciboMes) {
        this.reciboMes = reciboMes;
    }

    public String getReccolSerie() {
        return reccolSerie;
    }

    public void setReccolSerie(String reccolSerie) {
        this.reccolSerie = reccolSerie;
    }

    public String getReccolCodigo() {
        return reccolCodigo;
    }

    public void setReccolCodigo(String reccolCodigo) {
        this.reccolCodigo = reccolCodigo;
    }

    public String getReccolVerificacion() {
        return reccolVerificacion;
    }

    public void setReccolVerificacion(String reccolVerificacion) {
        this.reccolVerificacion = reccolVerificacion;
    }

    public TbProcesoJudicial getTbProcesoJudicial() {
        return tbProcesoJudicial;
    }

    public void setTbProcesoJudicial(TbProcesoJudicial tbProcesoJudicial) {
        this.tbProcesoJudicial = tbProcesoJudicial;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (seCorrProcesoJudicialRecibos != null ? seCorrProcesoJudicialRecibos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProcesoJudicialRecibos)) {
            return false;
        }
        TbProcesoJudicialRecibos other = (TbProcesoJudicialRecibos) object;
        if ((this.seCorrProcesoJudicialRecibos == null && other.seCorrProcesoJudicialRecibos != null) || (this.seCorrProcesoJudicialRecibos != null && !this.seCorrProcesoJudicialRecibos.equals(other.seCorrProcesoJudicialRecibos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "de.TbProcesoJudicialRecibos[ seCorrProcesoJudicialRecibos=" + seCorrProcesoJudicialRecibos + " ]";
    }
}
