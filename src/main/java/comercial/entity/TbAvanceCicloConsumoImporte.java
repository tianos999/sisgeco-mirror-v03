/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author kelly
 */
@Entity
@Table(name = "tb_avance_ciclo_consumo_importe")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findAll", query = "SELECT t FROM TbAvanceCicloConsumoImporte t"),
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findByPeriodoAnio", query = "SELECT t FROM TbAvanceCicloConsumoImporte t WHERE t.tbAvanceCicloConsumoImportePK.periodoAnio = :periodoAnio"),
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findByPeriodoMes", query = "SELECT t FROM TbAvanceCicloConsumoImporte t WHERE t.tbAvanceCicloConsumoImportePK.periodoMes = :periodoMes"),
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findByIdProvincia", query = "SELECT t FROM TbAvanceCicloConsumoImporte t WHERE t.tbAvanceCicloConsumoImportePK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findByIdDistrito", query = "SELECT t FROM TbAvanceCicloConsumoImporte t WHERE t.tbAvanceCicloConsumoImportePK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findByIdCiclo", query = "SELECT t FROM TbAvanceCicloConsumoImporte t WHERE t.tbAvanceCicloConsumoImportePK.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findByAvance", query = "SELECT t FROM TbAvanceCicloConsumoImporte t WHERE t.avance = :avance"),
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findByTotal", query = "SELECT t FROM TbAvanceCicloConsumoImporte t WHERE t.total = :total"),
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findByHoraInicio", query = "SELECT t FROM TbAvanceCicloConsumoImporte t WHERE t.horaInicio = :horaInicio"),
    @NamedQuery(name = "TbAvanceCicloConsumoImporte.findByHoraFin", query = "SELECT t FROM TbAvanceCicloConsumoImporte t WHERE t.horaFin = :horaFin")})
public class TbAvanceCicloConsumoImporte implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbAvanceCicloConsumoImportePK tbAvanceCicloConsumoImportePK;
    @Basic(optional = false)
    @NotNull
    @Column(name = "avance")
    private int avance;
    @Basic(optional = false)
    @NotNull
    @Column(name = "total")
    private int total;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date horaInicio;
    @Column(name = "hora_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date horaFin;

    public TbAvanceCicloConsumoImporte() {
    }

    public TbAvanceCicloConsumoImporte(TbAvanceCicloConsumoImportePK tbAvanceCicloConsumoImportePK) {
        this.tbAvanceCicloConsumoImportePK = tbAvanceCicloConsumoImportePK;
    }

    public TbAvanceCicloConsumoImporte(TbAvanceCicloConsumoImportePK tbAvanceCicloConsumoImportePK, int avance, int total, Date horaInicio) {
        this.tbAvanceCicloConsumoImportePK = tbAvanceCicloConsumoImportePK;
        this.avance = avance;
        this.total = total;
        this.horaInicio = horaInicio;
    }

    public TbAvanceCicloConsumoImporte(long periodoAnio, long periodoMes, int idProvincia, int idDistrito, int idCiclo) {
        this.tbAvanceCicloConsumoImportePK = new TbAvanceCicloConsumoImportePK(periodoAnio, periodoMes, idProvincia, idDistrito, idCiclo);
    }

    public TbAvanceCicloConsumoImportePK getTbAvanceCicloConsumoImportePK() {
        return tbAvanceCicloConsumoImportePK;
    }

    public void setTbAvanceCicloConsumoImportePK(TbAvanceCicloConsumoImportePK tbAvanceCicloConsumoImportePK) {
        this.tbAvanceCicloConsumoImportePK = tbAvanceCicloConsumoImportePK;
    }

    public int getAvance() {
        return avance;
    }

    public void setAvance(int avance) {
        this.avance = avance;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbAvanceCicloConsumoImportePK != null ? tbAvanceCicloConsumoImportePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAvanceCicloConsumoImporte)) {
            return false;
        }
        TbAvanceCicloConsumoImporte other = (TbAvanceCicloConsumoImporte) object;
        if ((this.tbAvanceCicloConsumoImportePK == null && other.tbAvanceCicloConsumoImportePK != null) || (this.tbAvanceCicloConsumoImportePK != null && !this.tbAvanceCicloConsumoImportePK.equals(other.tbAvanceCicloConsumoImportePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAvanceCicloConsumoImporte[ tbAvanceCicloConsumoImportePK=" + tbAvanceCicloConsumoImportePK + " ]";
    }
    
}
