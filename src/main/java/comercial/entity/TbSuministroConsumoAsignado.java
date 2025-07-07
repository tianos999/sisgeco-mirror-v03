/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_suministro_consumo_asignado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministroConsumoAsignado.findAll", query = "SELECT t FROM TbSuministroConsumoAsignado t"),
    @NamedQuery(name = "TbSuministroConsumoAsignado.findByNumConsumoAsignado", query = "SELECT t FROM TbSuministroConsumoAsignado t WHERE t.numConsumoAsignado = :numConsumoAsignado"),
    @NamedQuery(name = "TbSuministroConsumoAsignado.findByConsumo", query = "SELECT t FROM TbSuministroConsumoAsignado t WHERE t.consumo = :consumo"),
    @NamedQuery(name = "TbSuministroConsumoAsignado.findByFechaAlta", query = "SELECT t FROM TbSuministroConsumoAsignado t WHERE t.fechaAlta = :fechaAlta"),
    @NamedQuery(name = "TbSuministroConsumoAsignado.findByFechaBaja", query = "SELECT t FROM TbSuministroConsumoAsignado t WHERE t.fechaBaja = :fechaBaja"),
    @NamedQuery(name = "TbSuministroConsumoAsignado.findByFlagVigente", query = "SELECT t FROM TbSuministroConsumoAsignado t WHERE t.flagVigente = :flagVigente")})
public class TbSuministroConsumoAsignado implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_consumo_asignado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSuministroConsumoAsignado")
    @SequenceGenerator(name="myGeneradorTbSuministroConsumoAsignado", sequenceName="se_corr_consumo_asignado",allocationSize=1)
    private Long numConsumoAsignado;
    @Basic(optional = false)
    @Column(name = "consumo")
    private int consumo;
    @Basic(optional = false)
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.DATE)
    private Date fechaAlta;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.DATE)
    private Date fechaBaja;
    @Basic(optional = false)
    @Column(name = "flag_vigente")
    private boolean flagVigente;
//    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
//    @ManyToOne(fetch= FetchType.LAZY,optional = false)
//    private TbSuministro tbSuministro;
//    @OneToMany(mappedBy = "tbSuministroConsumoAsignado")
//    private Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection;

    public TbSuministroConsumoAsignado() {
    }

    public TbSuministroConsumoAsignado(Long numConsumoAsignado) {
        this.numConsumoAsignado = numConsumoAsignado;
    }

    public TbSuministroConsumoAsignado(Long numConsumoAsignado, int consumo, Date fechaAlta, boolean flagVigente) {
        this.numConsumoAsignado = numConsumoAsignado;
        this.consumo = consumo;
        this.fechaAlta = fechaAlta;
        this.flagVigente = flagVigente;
    }

    public Long getNumConsumoAsignado() {
        return numConsumoAsignado;
    }

    public void setNumConsumoAsignado(Long numConsumoAsignado) {
        this.numConsumoAsignado = numConsumoAsignado;
    }

    public int getConsumo() {
        return consumo;
    }

    public void setConsumo(int consumo) {
        this.consumo = consumo;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public boolean getFlagVigente() {
        return flagVigente;
    }

    public void setFlagVigente(boolean flagVigente) {
        this.flagVigente = flagVigente;
    }

//    public TbSuministro getTbSuministro() {
//        return tbSuministro;
//    }
//
//    public void setTbSuministro(TbSuministro tbSuministro) {
//        this.tbSuministro = tbSuministro;
//    }
//
//    @XmlTransient
//    public Collection<TbHistoricoConsumos> getTbHistoricoConsumosCollection() {
//        return tbHistoricoConsumosCollection;
//    }
//
//    public void setTbHistoricoConsumosCollection(Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection) {
//        this.tbHistoricoConsumosCollection = tbHistoricoConsumosCollection;
//    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numConsumoAsignado != null ? numConsumoAsignado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministroConsumoAsignado)) {
            return false;
        }
        TbSuministroConsumoAsignado other = (TbSuministroConsumoAsignado) object;
        if ((this.numConsumoAsignado == null && other.numConsumoAsignado != null) || (this.numConsumoAsignado != null && !this.numConsumoAsignado.equals(other.numConsumoAsignado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSuministroConsumoAsignado[ numConsumoAsignado=" + numConsumoAsignado + " ]";
    }
    
}
