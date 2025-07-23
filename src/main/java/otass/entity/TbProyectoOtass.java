package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass")
@XmlRootElement
@NamedQueries({ @NamedQuery(name = "TbProyectoOtass.findAll", query = "SELECT t FROM TbProyectoOtass t"),
	@NamedQuery(name = "TbProyectoOtass.findByIdProyectoOtass", query = "SELECT t FROM TbProyectoOtass t WHERE t.idProyectoOtass = :idProyectoOtass"),
	@NamedQuery(name = "TbProyectoOtass.findByNombreProyectoOtass", query = "SELECT t FROM TbProyectoOtass t WHERE t.nombreProyectoOtass = :nombreProyectoOtass"),
	@NamedQuery(name = "TbProyectoOtass.findByFechaInicio", query = "SELECT t FROM TbProyectoOtass t WHERE t.fechaInicio = :fechaInicio"),
	@NamedQuery(name = "TbProyectoOtass.findByFechaFin", query = "SELECT t FROM TbProyectoOtass t WHERE t.fechaFin = :fechaFin"),
	@NamedQuery(name = "TbProyectoOtass.findByIdUsuarioRegistro", query = "SELECT t FROM TbProyectoOtass t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
	@NamedQuery(name = "TbProyectoOtass.findByFechaRegistro", query = "SELECT t FROM TbProyectoOtass t WHERE t.fechaRegistro = :fechaRegistro")
})
public class TbProyectoOtass implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Basic(optional = false)
	@Column(name = "id_proyecto_otass")
	private Long idProyectoOtass;
	@Basic(optional = false)
	@Column(name = "nombre_proyecto_otass")
	private String nombreProyectoOtass;
	@Column(name = "abreviatura")
	private String abreviatura;
	@Basic(optional = false)
	@Column(name = "descripcion")
	private String descripcion;
	@Basic(optional = false)
	@Column(name = "descripcion_corta")
	private String descripcionCorta;
//    @Basic(optional = false)
	@Column(name = "meta")
	private String meta;
//    @Basic(optional = false)
	@Column(name = "total_financiero_programado")
	private BigDecimal totalFinancieroProgramado;
//    @Basic(optional = false)
	@Column(name = "total_financiero_transferido")
	private BigDecimal totalFinancieroTransferido;
	@Basic(optional = true)
	@Column(name = "fecha_inicio")
	@Temporal(TemporalType.DATE)
	private Date fechaInicio;
	@Basic(optional = true)
	@Column(name = "fecha_fin")
	@Temporal(TemporalType.DATE)
	private Date fechaFin;
	@Basic(optional = false)
	@Column(name = "fecha_registro")
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaRegistro;
	@Basic(optional = false)
	@Column(name = "id_usuario_registro")
	private String idUsuarioRegistro;
	
	public TbProyectoOtass() {
		
	}

	public TbProyectoOtass(Long idProyectoOtass) {
		this.idProyectoOtass = idProyectoOtass;
	}

	public Long getIdProyectoOtass() {
		return idProyectoOtass;
	}

	public void setIdProyectoOtass(Long idProyectoOtass) {
		this.idProyectoOtass = idProyectoOtass;
	}

	public String getNombreProyectoOtass() {
		return nombreProyectoOtass;
	}

	public void setNombreProyectoOtass(String nombreProyectoOtass) {
		this.nombreProyectoOtass = nombreProyectoOtass;
	}

	public String getAbreviatura() {
		return abreviatura;
	}

	public void setAbreviatura(String abreviatura) {
		this.abreviatura = abreviatura;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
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

	public String getDescripcionCorta() {
		return descripcionCorta;
	}

	public void setDescripcionCorta(String descripcionCorta) {
		this.descripcionCorta = descripcionCorta;
	}

	public String getMeta() {
		return meta;
	}

	public void setMeta(String meta) {
		this.meta = meta;
	}

	public BigDecimal getTotalFinancieroProgramado() {
		return totalFinancieroProgramado;
	}

	public void setTotalFinancieroProgramado(BigDecimal totalFinancieroProgramado) {
		this.totalFinancieroProgramado = totalFinancieroProgramado;
	}

	public BigDecimal getTotalFinancieroTransferido() {
		return totalFinancieroTransferido;
	}

	public void setTotalFinancieroTransferido(BigDecimal totalFinancieroTransferido) {
		this.totalFinancieroTransferido = totalFinancieroTransferido;
	}
	
	@Override
	public int hashCode() {
		int hash = 0;
		hash += (idProyectoOtass != null ? idProyectoOtass.hashCode() : 0);
		return hash;
	}

	@Override
	public boolean equals(Object object) {
		// TODO: Warning - this method won't work in the case the id fields are not set
		if (!(object instanceof TbProyectoOtass)) {
			return false;
		}
		TbProyectoOtass other = (TbProyectoOtass) object;
		if ((this.idProyectoOtass == null && other.idProyectoOtass != null)
				|| (this.idProyectoOtass != null && !this.idProyectoOtass.equals(other.idProyectoOtass))) {
			return false;
		}
		return true;
	}

	@Override
	public String toString() {
		return "TbProyectoOtass{" + "idProyectoOtass=" + idProyectoOtass + ", nombreProyectoOtass="
				+ nombreProyectoOtass + ", abreviatura=" + abreviatura + ", descripcion=" + descripcion
				+ ", descripcionCorta=" + descripcionCorta + ", meta=" + meta + ", totalFinancieroProgramado="
				+ totalFinancieroProgramado + ", totalFinancieroTransferido=" + totalFinancieroTransferido
				+ ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", fechaRegistro=" + fechaRegistro
				+ ", idUsuarioRegistro=" + idUsuarioRegistro + '}';
	}

}