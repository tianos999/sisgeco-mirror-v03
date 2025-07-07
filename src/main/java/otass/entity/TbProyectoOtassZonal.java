/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_zonal")
@XmlRootElement
@NamedQueries({ @NamedQuery(name = "TbProyectoOtassZonal.findAll", query = "SELECT t FROM TbProyectoOtassZonal t"),
		@NamedQuery(name = "TbProyectoOtassZonal.findByIdProyectoOtassZonal", query = "SELECT t FROM TbProyectoOtassZonal t WHERE t.idProyectoOtassZonal = :idProyectoOtassZonal"),
		@NamedQuery(name = "TbProyectoOtassZonal.findByIdProvincia", query = "SELECT t FROM TbProyectoOtassZonal t WHERE t.idProvincia = :idProvincia"),
		@NamedQuery(name = "TbProyectoOtassZonal.findByIdDistrito", query = "SELECT t FROM TbProyectoOtassZonal t WHERE t.idDistrito = :idDistrito"),
		@NamedQuery(name = "TbProyectoOtassZonal.findByIdUsuarioRegistro", query = "SELECT t FROM TbProyectoOtassZonal t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
		@NamedQuery(name = "TbProyectoOtassZonal.findByFechaRegistro", query = "SELECT t FROM TbProyectoOtassZonal t WHERE t.fechaRegistro = :fechaRegistro") })
public class TbProyectoOtassZonal implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@Column(name = "id_proyecto_otass_zonal")
	private Long idProyectoOtassZonal;
	@Basic(optional = false)
	@Column(name = "id_provincia")
	private int idProvincia;
	@Basic(optional = false)
	@Column(name = "des_provincia")
	private String desProvincia;
	@Basic(optional = false)
	@Column(name = "id_distrito")
	private int idDistrito;
	@Basic(optional = false)
	@Column(name = "des_distrito")
	private String desDistrito;
	@Basic(optional = false)
	@Column(name = "id_usuario_registro")
	private String idUsuarioRegistro;
	@Basic(optional = false)
	@Column(name = "fecha_registro")
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaRegistro;
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassZonal")
	private Collection<TbProyectoOtassPadronDetalle> tbProyectoOtassPadronDetalleCollection;
//    @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia")
//    @ManyToOne(optional = false)
//    private TbProvincia tbProvincia;
//    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
//    @ManyToOne(optional = false)
//    private TbProyectoOtassActividad tbProyectoOtassActividad;
	@JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
	@ManyToOne(optional = false)
	private TbProyectoOtass tbProyectoOtass;
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassZonal")
	private Collection<TbProyectoOtassPersonal> tbProyectoOtassPersonalCollection;
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassZonal")
	private Collection<TbProyectoOtassPadron> tbProyectoOtassPadronCollection;
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassZonal")
	private Collection<TbProyectoOtassPadronBase> tbProyectoOtassPadronBaseCollection;
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassZonal")
	private Collection<TbProyectoOtassPadronDetalleVisita> tbProyectoOtassPadronDetalleVisitaCollection;

	public TbProyectoOtassZonal() {
	}

	public TbProyectoOtassZonal(Long idProyectoOtassZonal) {
		this.idProyectoOtassZonal = idProyectoOtassZonal;
	}

	public Long getIdProyectoOtassZonal() {
		return idProyectoOtassZonal;
	}

	public void setIdProyectoOtassZonal(Long idProyectoOtassZonal) {
		this.idProyectoOtassZonal = idProyectoOtassZonal;
	}

	public int getIdProvincia() {
		return idProvincia;
	}

	public void setIdProvincia(int idProvincia) {
		this.idProvincia = idProvincia;
	}

	public int getIdDistrito() {
		return idDistrito;
	}

	public void setIdDistrito(int idDistrito) {
		this.idDistrito = idDistrito;
	}

	public String getDesProvincia() {
		return desProvincia;
	}

	public void setDesProvincia(String desProvincia) {
		this.desProvincia = desProvincia;
	}

	public String getDesDistrito() {
		return desDistrito;
	}

	public void setDesDistrito(String desDistrito) {
		this.desDistrito = desDistrito;
	}

	public String getIdUsuarioRegistro() {
		return idUsuarioRegistro;
	}

	public void setIdUsuarioRegistro(String idUsuarioRegistro) {
		this.idUsuarioRegistro = idUsuarioRegistro;
	}

	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	@XmlTransient
	public Collection<TbProyectoOtassPadronDetalle> getTbProyectoOtassPadronDetalleCollection() {
		return tbProyectoOtassPadronDetalleCollection;
	}

	public void setTbProyectoOtassPadronDetalleCollection(
			Collection<TbProyectoOtassPadronDetalle> tbProyectoOtassPadronDetalleCollection) {
		this.tbProyectoOtassPadronDetalleCollection = tbProyectoOtassPadronDetalleCollection;
	}

//    public TbProvincia getTbProvincia() {
//        return tbProvincia;
//    }
//
//    public void setTbProvincia(TbProvincia tbProvincia) {
//        this.tbProvincia = tbProvincia;
//    }
//    
//    public TbProyectoOtassActividad getTbProyectoOtassActividad() {
//        return tbProyectoOtassActividad;
//    }
//
//    public void setTbProyectoOtassActividad(TbProyectoOtassActividad tbProyectoOtassActividad) {
//        this.tbProyectoOtassActividad = tbProyectoOtassActividad;
//    }    

	public TbProyectoOtass getTbProyectoOtass() {
		return tbProyectoOtass;
	}

	public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
		this.tbProyectoOtass = tbProyectoOtass;
	}

	@XmlTransient
	public Collection<TbProyectoOtassPersonal> getTbProyectoOtassPersonalCollection() {
		return tbProyectoOtassPersonalCollection;
	}

	public void setTbProyectoOtassPersonalCollection(
			Collection<TbProyectoOtassPersonal> tbProyectoOtassPersonalCollection) {
		this.tbProyectoOtassPersonalCollection = tbProyectoOtassPersonalCollection;
	}

	@XmlTransient
	public Collection<TbProyectoOtassPadron> getTbProyectoOtassPadronCollection() {
		return tbProyectoOtassPadronCollection;
	}

	public void setTbProyectoOtassPadronCollection(Collection<TbProyectoOtassPadron> tbProyectoOtassPadronCollection) {
		this.tbProyectoOtassPadronCollection = tbProyectoOtassPadronCollection;
	}

	@XmlTransient
	public Collection<TbProyectoOtassPadronBase> getTbProyectoOtassPadronBaseCollection() {
		return tbProyectoOtassPadronBaseCollection;
	}

	public void setTbProyectoOtassPadronBaseCollection(
			Collection<TbProyectoOtassPadronBase> tbProyectoOtassPadronBaseCollection) {
		this.tbProyectoOtassPadronBaseCollection = tbProyectoOtassPadronBaseCollection;
	}

	@XmlTransient
	public Collection<TbProyectoOtassPadronDetalleVisita> getTbProyectoOtassPadronDetalleVisitaCollection() {
		return tbProyectoOtassPadronDetalleVisitaCollection;
	}

	public void setTbProyectoOtassPadronDetalleVisitaCollection(
			Collection<TbProyectoOtassPadronDetalleVisita> tbProyectoOtassPadronDetalleVisitaCollection) {
		this.tbProyectoOtassPadronDetalleVisitaCollection = tbProyectoOtassPadronDetalleVisitaCollection;
	}

	@Override
	public int hashCode() {
		int hash = 0;
		hash += (idProyectoOtassZonal != null ? idProyectoOtassZonal.hashCode() : 0);
		return hash;
	}

	@Override
	public boolean equals(Object object) {
		// TODO: Warning - this method won't work in the case the id fields are not set
		if (!(object instanceof TbProyectoOtassZonal)) {
			return false;
		}
		TbProyectoOtassZonal other = (TbProyectoOtassZonal) object;
		if ((this.idProyectoOtassZonal == null && other.idProyectoOtassZonal != null)
				|| (this.idProyectoOtassZonal != null
						&& !this.idProyectoOtassZonal.equals(other.idProyectoOtassZonal))) {
			return false;
		}
		return true;
	}

	@Override
	public String toString() {
		return "TbProyectoOtassZonal{" + "idProyectoOtassZonal=" + idProyectoOtassZonal + ", idProvincia=" + idProvincia
				+ ", desProvincia=" + desProvincia + ", idDistrito=" + idDistrito + ", desDistrito=" + desDistrito
				+ ", idUsuarioRegistro=" + idUsuarioRegistro + ", fechaRegistro=" + fechaRegistro + '}';
	}
}
