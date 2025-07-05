/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_periodo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPeriodo.findAll", query = "SELECT t FROM TbPeriodo t"),
    @NamedQuery(name = "TbPeriodo.findByIdPeriodoAnioMes", query = "SELECT t FROM TbPeriodo t WHERE t.tbPeriodoPK.idPeriodoAnio = :idPeriodoAnio and  t.tbPeriodoPK.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbPeriodo.findByIdPeriodoAnio", query = "SELECT t FROM TbPeriodo t WHERE t.tbPeriodoPK.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbPeriodo.findByIdPeriodoMes", query = "SELECT t FROM TbPeriodo t WHERE t.tbPeriodoPK.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbPeriodo.findByFlagCerrado", query = "SELECT t FROM TbPeriodo t WHERE t.flagCerrado = :flagCerrado"),
    @NamedQuery(name = "TbPeriodo.findByMesAnioFlagCerrado", query = "SELECT t FROM TbPeriodo t WHERE t.tbPeriodoPK.idPeriodoMes = :idPeriodoMes and t.tbPeriodoPK.idPeriodoAnio = :idPeriodoAnio and t.flagCerrado = :flagCerrado")
})
public class TbPeriodo implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbPeriodoPK tbPeriodoPK;
    @Basic(optional = false)
    @Column(name = "flag_cerrado")
    private boolean flagCerrado;
    @Basic(optional = false)
    @Column(name = "facturar_interes")
    private boolean facturarInteres;
    @Basic(optional = false)
    @Column(name = "tasa_interes")
    private BigDecimal tasaInteres;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPeriodo", fetch = FetchType.LAZY)
    private Collection<TbCicloMedicion> tbCicloMedicionCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPeriodo", fetch = FetchType.LAZY)
    private Collection<TbHistoricoFacturacionesXConsumo> tbHistoricoFacturacionesXConsumoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPeriodo", fetch = FetchType.LAZY)
    private Collection<TbHistoricoLecturas> tbHistoricoLecturasCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPeriodo", fetch = FetchType.LAZY)
    private Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection;

    public TbPeriodo() {
    }

    public TbPeriodo(TbPeriodoPK tbPeriodoPK) {
        this.tbPeriodoPK = tbPeriodoPK;
    }

    public TbPeriodo(TbPeriodoPK tbPeriodoPK, boolean flagCerrado) {
        this.tbPeriodoPK = tbPeriodoPK;
        this.flagCerrado = flagCerrado;
    }

    public TbPeriodo(int idPeriodoAnio, int idPeriodoMes) {
        this.tbPeriodoPK = new TbPeriodoPK(idPeriodoAnio, idPeriodoMes);
    }

    public TbPeriodoPK getTbPeriodoPK() {
        return tbPeriodoPK;
    }

    public void setTbPeriodoPK(TbPeriodoPK tbPeriodoPK) {
        this.tbPeriodoPK = tbPeriodoPK;
    }

    public boolean getFlagCerrado() {
        return flagCerrado;
    }

    public void setFlagCerrado(boolean flagCerrado) {
        this.flagCerrado = flagCerrado;
    }
    
    public boolean getFacturarInteres() {
        return facturarInteres;
    }

    public void setFacturarInteres(boolean facturarInteres) {
        this.facturarInteres = facturarInteres;
    }

    public BigDecimal getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(BigDecimal tasaInteres) {
        this.tasaInteres = tasaInteres;
    }
    
    @XmlTransient
    public Collection<TbCicloMedicion> getTbCicloMedicionCollection() {
        return tbCicloMedicionCollection;
    }

    public void setTbCicloMedicionCollection(Collection<TbCicloMedicion> tbCicloMedicionCollection) {
        this.tbCicloMedicionCollection = tbCicloMedicionCollection;
    }

    @XmlTransient
    public Collection<TbHistoricoFacturacionesXConsumo> getTbHistoricoFacturacionesXConsumoCollection() {
        return tbHistoricoFacturacionesXConsumoCollection;
    }

    public void setTbHistoricoFacturacionesXConsumoCollection(Collection<TbHistoricoFacturacionesXConsumo> tbHistoricoFacturacionesXConsumoCollection) {
        this.tbHistoricoFacturacionesXConsumoCollection = tbHistoricoFacturacionesXConsumoCollection;
    }

    @XmlTransient
    public Collection<TbHistoricoLecturas> getTbHistoricoLecturasCollection() {
        return tbHistoricoLecturasCollection;
    }

    public void setTbHistoricoLecturasCollection(Collection<TbHistoricoLecturas> tbHistoricoLecturasCollection) {
        this.tbHistoricoLecturasCollection = tbHistoricoLecturasCollection;
    }

    @XmlTransient
    public Collection<TbHistoricoConsumos> getTbHistoricoConsumosCollection() {
        return tbHistoricoConsumosCollection;
    }

    public void setTbHistoricoConsumosCollection(Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection) {
        this.tbHistoricoConsumosCollection = tbHistoricoConsumosCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbPeriodoPK != null ? tbPeriodoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPeriodo)) {
            return false;
        }
        TbPeriodo other = (TbPeriodo) object;
        if ((this.tbPeriodoPK == null && other.tbPeriodoPK != null) || (this.tbPeriodoPK != null && !this.tbPeriodoPK.equals(other.tbPeriodoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPeriodo[ tbPeriodoPK=" + tbPeriodoPK + " ]";
    }
    
}
