/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import otass.entity.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_suministros_toma_lectura_padron_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministrosTomaLecturaPadronDetalle.findAll", query = "SELECT t FROM TbSuministrosTomaLecturaPadronDetalle t"),
    @NamedQuery(name = "TbSuministrosTomaLecturaPadronDetalle.findByIdPadronDetalle", query = "SELECT t FROM TbSuministrosTomaLecturaPadronDetalle t WHERE t.idPadronDetalle = :idPadronDetalle"),
    @NamedQuery(name = "TbSuministrosTomaLecturaPadronDetalle.findByNumInscripcion", query = "SELECT t FROM TbSuministrosTomaLecturaPadronDetalle t WHERE t.numInscripcion = :numInscripcion")})
public class TbSuministrosTomaLecturaPadronDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_padron_detalle")
    private Long idPadronDetalle;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;        
    @Column(name = "id_persona_asignada")
    private String idPersonaAsignada;        
    @JoinColumn(name = "id_padron", referencedColumnName = "id_padron")
    @ManyToOne(optional = false)
    private TbSuministrosTomaLecturaPadron tbSuministrosTomaLecturaPadron;   
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministrosTomaLecturaPadronDetalle")
//    private Collection<TbSuministrosTomaLecturaPadronDetalleVisita> tbSuministrosTomaLecturaPadronDetalleVisitaCollection;

    public TbSuministrosTomaLecturaPadronDetalle() {
    }

    public TbSuministrosTomaLecturaPadronDetalle(Long idPadronDetalle) {
        this.idPadronDetalle = idPadronDetalle;
    }

    public Long getIdPadronDetalle() {
        return idPadronDetalle;
    }

    public void setIdPadronDetalle(Long idPadronDetalle) {
        this.idPadronDetalle = idPadronDetalle;
    }
    
    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdPersonaAsignada() {
        return idPersonaAsignada;
    }

    public void setIdPersonaAsignada(String idPersonaAsignada) {
        this.idPersonaAsignada = idPersonaAsignada;
    }
    
    public TbSuministrosTomaLecturaPadron getTbSuministrosTomaLecturaPadron() {
        return tbSuministrosTomaLecturaPadron;
    }

    public void setTbSuministrosTomaLecturaPadron(TbSuministrosTomaLecturaPadron tbSuministrosTomaLecturaPadron) {
        this.tbSuministrosTomaLecturaPadron = tbSuministrosTomaLecturaPadron;
    }
    
//    @XmlTransient
//    public Collection<TbSuministrosTomaLecturaPadronDetalleVisita> getTbSuministrosTomaLecturaPadronDetalleVisitaCollection() {
//        return tbProyectoOtassPadronDetalleVisitaCollection;
//    }
//
//    public void setTbSuministrosTomaLecturaPadronDetalleVisitaCollection(Collection<TbSuministrosTomaLecturaPadronDetalleVisita> tbProyectoOtassPadronDetalleVisitaCollection) {
//        this.tbProyectoOtassPadronDetalleVisitaCollection = tbProyectoOtassPadronDetalleVisitaCollection;
//    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPadronDetalle != null ? idPadronDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministrosTomaLecturaPadronDetalle)) {
            return false;
        }
        TbSuministrosTomaLecturaPadronDetalle other = (TbSuministrosTomaLecturaPadronDetalle) object;
        if ((this.idPadronDetalle == null && other.idPadronDetalle != null) || (this.idPadronDetalle != null && !this.idPadronDetalle.equals(other.idPadronDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbSuministrosTomaLecturaPadronDetalle{" + "idPadronDetalle=" + idPadronDetalle + ", numInscripcion=" + numInscripcion + ", idPersonaAsignada=" + idPersonaAsignada ;
    }
    
}
