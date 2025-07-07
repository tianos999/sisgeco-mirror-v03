/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_historico_promedio_suministro")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoPromedioSuministro.findAll", query = "SELECT t FROM TbHistoricoPromedioSuministro t"),
    @NamedQuery(name = "TbHistoricoPromedioSuministro.findByIdCorrHistoricoPromedioSuministro", query = "SELECT t FROM TbHistoricoPromedioSuministro t WHERE t.idCorrHistoricoPromedioSuministro = :idCorrHistoricoPromedioSuministro"),
    @NamedQuery(name = "TbHistoricoPromedioSuministro.findByNumInscripcion", query = "SELECT t FROM TbHistoricoPromedioSuministro t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbHistoricoPromedioSuministro.findByIdPeriodoAnio", query = "SELECT t FROM TbHistoricoPromedioSuministro t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbHistoricoPromedioSuministro.findByIdPeriodoMes", query = "SELECT t FROM TbHistoricoPromedioSuministro t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbHistoricoPromedioSuministro.findUltimoHistoricoByNumInscripcionAndConsumoPromedio", query = "SELECT t FROM TbHistoricoPromedioSuministro t WHERE t.numInscripcion = :numInscripcion AND t.consumoPromedio = :consumoPromedio ORDER BY t.idCorrHistoricoPromedioSuministro DESC"),
    @NamedQuery(name = "TbHistoricoPromedioSuministro.findByConsumoPromedio", query = "SELECT t FROM TbHistoricoPromedioSuministro t WHERE t.consumoPromedio = :consumoPromedio")})
public class TbHistoricoPromedioSuministro implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_historico_promedio_suministro")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbHistoricoPromedioSuministro")
    @SequenceGenerator(name="myGeneradorTbHistoricoPromedioSuministro", sequenceName="tb_historico_promedio_suminis_id_corr_historico_promedio_su_seq",allocationSize=1)
    private Long idCorrHistoricoPromedioSuministro;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "consumo_promedio")
    private int consumoPromedio;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbHistoricoPromedioSuministro")
    private Collection<TbHistoricoPromedioSuministroDetalle> tbHistoricoPromedioSuministroDetalleCollection;

    public TbHistoricoPromedioSuministro() {
    }

    public TbHistoricoPromedioSuministro(Long idCorrHistoricoPromedioSuministro) {
        this.idCorrHistoricoPromedioSuministro = idCorrHistoricoPromedioSuministro;
    }

    public TbHistoricoPromedioSuministro(Long idCorrHistoricoPromedioSuministro, long numInscripcion, int idPeriodoAnio, int idPeriodoMes, int consumoPromedio) {
        this.idCorrHistoricoPromedioSuministro = idCorrHistoricoPromedioSuministro;
        this.numInscripcion = numInscripcion;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.consumoPromedio = consumoPromedio;
    }

    public Long getIdCorrHistoricoPromedioSuministro() {
        return idCorrHistoricoPromedioSuministro;
    }

    public void setIdCorrHistoricoPromedioSuministro(Long idCorrHistoricoPromedioSuministro) {
        this.idCorrHistoricoPromedioSuministro = idCorrHistoricoPromedioSuministro;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public int getConsumoPromedio() {
        return consumoPromedio;
    }

    public void setConsumoPromedio(int consumoPromedio) {
        this.consumoPromedio = consumoPromedio;
    }

    @XmlTransient
    public Collection<TbHistoricoPromedioSuministroDetalle> getTbHistoricoPromedioSuministroDetalleCollection() {
        return tbHistoricoPromedioSuministroDetalleCollection;
    }

    public void setTbHistoricoPromedioSuministroDetalleCollection(Collection<TbHistoricoPromedioSuministroDetalle> tbHistoricoPromedioSuministroDetalleCollection) {
        this.tbHistoricoPromedioSuministroDetalleCollection = tbHistoricoPromedioSuministroDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrHistoricoPromedioSuministro != null ? idCorrHistoricoPromedioSuministro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoPromedioSuministro)) {
            return false;
        }
        TbHistoricoPromedioSuministro other = (TbHistoricoPromedioSuministro) object;
        if ((this.idCorrHistoricoPromedioSuministro == null && other.idCorrHistoricoPromedioSuministro != null) || (this.idCorrHistoricoPromedioSuministro != null && !this.idCorrHistoricoPromedioSuministro.equals(other.idCorrHistoricoPromedioSuministro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbHistoricoPromedioSuministro[ idCorrHistoricoPromedioSuministro=" + idCorrHistoricoPromedioSuministro + " ]";
    }
    
}
