/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import otass.entity.TbProyectoOtassPadronDetalle;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_padron_detalle_visita_datos_catastrales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDatosCatastrales.findAll", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDatosCatastrales t"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDatosCatastrales.findByIdPadronDetalleVisitaDatosCatastrales", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDatosCatastrales t WHERE t.idPadronDetalleVisitaDatosCatastrales = :idPadronDetalleVisitaDatosCatastrales"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDatosCatastrales.findByNumInscripcion", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDatosCatastrales t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDatosCatastrales.findByIdProvincia", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDatosCatastrales t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDatosCatastrales.findByIdDistrito", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDatosCatastrales t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDatosCatastrales.findByIdSector", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDatosCatastrales t WHERE t.idSector = :idSector"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDatosCatastrales.findByIdManzana", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDatosCatastrales t WHERE t.idManzana = :idManzana"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDatosCatastrales.findByLote", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDatosCatastrales t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDatosCatastrales.findBySublote", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDatosCatastrales t WHERE t.sublote = :sublote")})
public class TbProyectoOtassPadronDetalleVisitaDatosCatastrales implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_padron_detalle_visita_datos_catastrales")
    private Long idPadronDetalleVisitaDatosCatastrales;    
    @Column(name = "num_inscripcion")
    private BigInteger numInscripcion;
    @Column(name = "id_provincia")
    private Short idProvincia;
    @Column(name = "id_distrito")
    private Short idDistrito;
    @Column(name = "id_sector")
    private Short idSector;
    @Column(name = "id_manzana")
    private Short idManzana;
    @Column(name = "lote")
    private Short lote;
    @Column(name = "sublote")
    private Short sublote;
    @JoinColumn(name = "id_proyecto_otass_zonal", referencedColumnName = "id_proyecto_otass_zonal")
    @ManyToOne(optional = false)
    private TbProyectoOtassZonal tbProyectoOtassZonal;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false)
    private TbProyectoOtass tbProyectoOtass;
    @JoinColumn(name = "id_padron_detalle_visita", referencedColumnName = "id_padron_detalle_visita")
    @OneToOne(optional = false)
    private TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita;

    public TbProyectoOtassPadronDetalleVisitaDatosCatastrales() {
    }

    public TbProyectoOtassPadronDetalleVisitaDatosCatastrales(Long idPadronDetalleVisitaDatosCatastrales) {
        this.idPadronDetalleVisitaDatosCatastrales = idPadronDetalleVisitaDatosCatastrales;
    }

    public Long getIdPadronDetalleVisitaDatosCatastrales() {
        return idPadronDetalleVisitaDatosCatastrales;
    }

    public void setIdPadronDetalleVisitaDatosCatastrales(Long idPadronDetalleVisitaDatosCatastrales) {
        this.idPadronDetalleVisitaDatosCatastrales = idPadronDetalleVisitaDatosCatastrales;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Short getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Short idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Short getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Short idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Short getIdSector() {
        return idSector;
    }

    public void setIdSector(Short idSector) {
        this.idSector = idSector;
    }

    public Short getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(Short idManzana) {
        this.idManzana = idManzana;
    }

    public Short getLote() {
        return lote;
    }

    public void setLote(Short lote) {
        this.lote = lote;
    }

    public Short getSublote() {
        return sublote;
    }

    public void setSublote(Short sublote) {
        this.sublote = sublote;
    }

    public TbProyectoOtassZonal getTbProyectoOtassZonal() {
        return tbProyectoOtassZonal;
    }

    public void setTbProyectoOtassZonal(TbProyectoOtassZonal tbProyectoOtassZonal) {
        this.tbProyectoOtassZonal = tbProyectoOtassZonal;
    }

    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }

    public TbProyectoOtassPadronDetalleVisita getTbProyectoOtassPadronDetalleVisita() {
        return tbProyectoOtassPadronDetalleVisita;
    }

    public void setTbProyectoOtassPadronDetalleVisita(TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita) {
        this.tbProyectoOtassPadronDetalleVisita = tbProyectoOtassPadronDetalleVisita;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPadronDetalleVisitaDatosCatastrales != null ? idPadronDetalleVisitaDatosCatastrales.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPadronDetalleVisitaDatosCatastrales)) {
            return false;
        }
        TbProyectoOtassPadronDetalleVisitaDatosCatastrales other = (TbProyectoOtassPadronDetalleVisitaDatosCatastrales) object;
        if ((this.idPadronDetalleVisitaDatosCatastrales == null && other.idPadronDetalleVisitaDatosCatastrales != null) || (this.idPadronDetalleVisitaDatosCatastrales != null && !this.idPadronDetalleVisitaDatosCatastrales.equals(other.idPadronDetalleVisitaDatosCatastrales))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbProyectoOtassPadronDetalleVisitaDatosCatastrales[ idPadronDetalleVisitaDatosCatastrales=" + idPadronDetalleVisitaDatosCatastrales + " ]";
    }
    
}
