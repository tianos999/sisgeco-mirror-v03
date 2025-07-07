
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_reclamo_acta_extrajudicial")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findAll", query = "SELECT t FROM TbReclamoActaExtrajudicial t"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByIdCorrReclamoActaExtrajudicial", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.idCorrReclamoActaExtrajudicial = :idCorrReclamoActaExtrajudicial"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByAnio", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByFechaProceso", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.fechaProceso = :fechaProceso"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByAcuerdo", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.acuerdo = :acuerdo"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByIdEstadoProcesoReclamoT", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.idEstadoProcesoReclamoT = :idEstadoProcesoReclamoT"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByIdUsuario", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByNombreUsuario", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByIdCorrLocalidad", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.idCorrLocalidad = :idCorrLocalidad"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByDescripcionLocalidad", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.descripcionLocalidad = :descripcionLocalidad"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByFlagDesistimiento", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.flagDesistimiento = :flagDesistimiento"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByFlagRepresentante", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.flagRepresentante = :flagRepresentante"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByIdTipoDocumentoRepresentante", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.idTipoDocumentoRepresentante = :idTipoDocumentoRepresentante"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByIdRepresentante", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.idRepresentante = :idRepresentante"),
    @NamedQuery(name = "TbReclamoActaExtrajudicial.findByNombreRepresentante", query = "SELECT t FROM TbReclamoActaExtrajudicial t WHERE t.nombreRepresentante = :nombreRepresentante")    
})

public class TbReclamoActaExtrajudicial implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbReclamoActaExtrajudicial")
    @SequenceGenerator(name = "myGeneradorTbReclamoActaExtrajudicial", sequenceName = "se_corr_reclamo_acta_extrajudicial", allocationSize = 1)    
    @Column(name = "id_corr_reclamo_acta_extrajudicial")
    private Long idCorrReclamoActaExtrajudicial;
    @Basic(optional = false)
    @Column(name = "anio")
    private int anio;
    @Basic(optional = false)
    @Column(name = "fecha_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProceso;
    @Column(name = "acuerdo")
    private String acuerdo;
    @Column(name = "id_estado_proceso_reclamo_t")
    private Integer idEstadoProcesoReclamoT;
    @Column(name = "id_usuario")
    private String idUsuario;
    @Column(name = "nombre_usuario")
    private String nombreUsuario;    
    @Column(name = "id_corr_localidad")
    private Long idCorrLocalidad;    
    @Column(name = "descripcion_localidad")
    private String descripcionLocalidad;
    @Column(name = "flag_desistimiento")
    private Boolean flagDesistimiento;
    @Column(name = "flag_representante")
    private Boolean flagRepresentante;
    @Column(name = "id_tipo_documento_representante")
    private String idTipoDocumentoRepresentante;
    @Column(name = "id_representante")
    private String idRepresentante;
    @Column(name = "nombre_representante")
    private String nombreRepresentante;
    @Column(name = "desistimiento")
    private String desistimiento;
    @JoinColumn(name = "id_corr_recurso_apelacion", referencedColumnName = "id_corr_recurso_apelacion")
    @OneToOne
    private TbRecursoApelacion tbRecursoApelacion;
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion")
    @OneToOne
    private TbRecursoReconsideracion tbRecursoReconsideracion;
    @JoinColumn(name = "id_corr_negociacion", referencedColumnName = "id_corr_negociacion")
    @OneToOne
    private TbNegociacion tbNegociacion;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @OneToOne
    private TbReclamo tbReclamo;

    public TbReclamoActaExtrajudicial() {
    }

    public TbReclamoActaExtrajudicial(Long idCorrReclamoActaExtrajudicial) {
        this.idCorrReclamoActaExtrajudicial = idCorrReclamoActaExtrajudicial;
    }

    public TbReclamoActaExtrajudicial(Long idCorrReclamoActaExtrajudicial, int anio, Date fechaProceso) {
        this.idCorrReclamoActaExtrajudicial = idCorrReclamoActaExtrajudicial;
        this.anio = anio;
        this.fechaProceso = fechaProceso;
    }

    public Long getIdCorrReclamoActaExtrajudicial() {
        return idCorrReclamoActaExtrajudicial;
    }

    public void setIdCorrReclamoActaExtrajudicial(Long idCorrReclamoActaExtrajudicial) {
        this.idCorrReclamoActaExtrajudicial = idCorrReclamoActaExtrajudicial;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public Date getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(Date fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public String getAcuerdo() {
        return acuerdo;
    }

    public void setAcuerdo(String acuerdo) {
        this.acuerdo = acuerdo;
    }

    public Integer getIdEstadoProcesoReclamoT() {
        return idEstadoProcesoReclamoT;
    }

    public void setIdEstadoProcesoReclamoT(Integer idEstadoProcesoReclamoT) {
        this.idEstadoProcesoReclamoT = idEstadoProcesoReclamoT;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public long getIdCorrLocalidad() {
        return idCorrLocalidad;
    }

    public void setIdCorrLocalidad(Long idCorrLocalidad) {
        this.idCorrLocalidad = idCorrLocalidad;
    }

    public String getDescripcionLocalidad() {
        return descripcionLocalidad;
    }

    public void setDescripcionLocalidad(String descripcionLocalidad) {
        this.descripcionLocalidad = descripcionLocalidad;
    }

    public Boolean getFlagDesistimiento() {
        return flagDesistimiento;
    }

    public void setFlagDesistimiento(Boolean flagDesistimiento) {
        this.flagDesistimiento = flagDesistimiento;
    }
    
    public Boolean getFlagRepresentante() {
        return flagRepresentante;
    }

    public void setFlagRepresentante(Boolean flagRepresentante) {
        this.flagRepresentante = flagRepresentante;
    }
    
    public String getIdTipoDocumentoRepresentante() {
        return idTipoDocumentoRepresentante;
    }

    public void setIdTipoDocumentoRepresentante(String idTipoDocumentoRepresentante) {
        this.idTipoDocumentoRepresentante = idTipoDocumentoRepresentante;
    }

    public String getIdRepresentante() {
        return idRepresentante;
    }

    public void setIdRepresentante(String idRepresentante) {
        this.idRepresentante = idRepresentante;
    }

    public String getNombreRepresentante() {
        return nombreRepresentante;
    }

    public void setNombreRepresentante(String nombreRepresentante) {
        this.nombreRepresentante = nombreRepresentante;
    }

    public String getDesistimiento() {
        return desistimiento;
    }

    public void setDesistimiento(String desistimiento) {
        this.desistimiento = desistimiento;
    }
    
    public TbRecursoApelacion getTbRecursoApelacion() {
        return tbRecursoApelacion;
    }

    public void setTbRecursoApelacion(TbRecursoApelacion tbRecursoApelacion) {
        this.tbRecursoApelacion = tbRecursoApelacion;
    }

    public TbNegociacion getTbNegociacion() {
        return tbNegociacion;
    }

    public void setTbNegociacion(TbNegociacion tbNegociacion) {
        this.tbNegociacion = tbNegociacion;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }

    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoActaExtrajudicial != null ? idCorrReclamoActaExtrajudicial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoActaExtrajudicial)) {
            return false;
        }
        TbReclamoActaExtrajudicial other = (TbReclamoActaExtrajudicial) object;
        if ((this.idCorrReclamoActaExtrajudicial == null && other.idCorrReclamoActaExtrajudicial != null) || (this.idCorrReclamoActaExtrajudicial != null && !this.idCorrReclamoActaExtrajudicial.equals(other.idCorrReclamoActaExtrajudicial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "newpackage.TbReclamoActaExtrajudicial[ idCorrReclamoActaExtrajudicial=" + idCorrReclamoActaExtrajudicial + " ]";
    }
    
}
