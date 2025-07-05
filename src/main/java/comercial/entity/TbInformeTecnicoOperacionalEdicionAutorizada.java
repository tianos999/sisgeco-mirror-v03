/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_informe_tecnico_operacional_edicion_autorizada")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findAll", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByIdCorrInformeTecEdicionAutorizada", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.idCorrInformeTecEdicionAutorizada = :idCorrInformeTecEdicionAutorizada"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByIdCorrInformeTec", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.idCorrInformeTec = :idCorrInformeTec"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByFechaAutorizacion", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByIdUsuarioAutorizacion", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.idUsuarioAutorizacion = :idUsuarioAutorizacion"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByNombreUsuarioAutorizacion", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.nombreUsuarioAutorizacion = :nombreUsuarioAutorizacion"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByObservacionDeAutorizacion", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.observacionDeAutorizacion = :observacionDeAutorizacion"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByNumReclamo", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.numReclamo = :numReclamo"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByFlagInterrupcionAbastecimiento", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.flagInterrupcionAbastecimiento = :flagInterrupcionAbastecimiento"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByFlagReporteInterrupciones", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.flagReporteInterrupciones = :flagReporteInterrupciones"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByFlagVpaZona", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.flagVpaZona = :flagVpaZona"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByFlagVpaOperativo", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.flagVpaOperativo = :flagVpaOperativo"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByFlagVpaPlanoCurvo", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.flagVpaPlanoCurvo = :flagVpaPlanoCurvo"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByReportePresion", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.reportePresion = :reportePresion"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByConclusiones", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.conclusiones = :conclusiones"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByObservaciones", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByFechaInforme", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.fechaInforme = :fechaInforme"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByIdUsuarioEdicion", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.idUsuarioEdicion = :idUsuarioEdicion"),
    @NamedQuery(name = "TbInformeTecnicoOperacionalEdicionAutorizada.findByNombreUsuarioEdicion", query = "SELECT t FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.nombreUsuarioEdicion = :nombreUsuarioEdicion")})
public class TbInformeTecnicoOperacionalEdicionAutorizada implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_informe_tec_edicion_autorizada")
    private Long idCorrInformeTecEdicionAutorizada;
    @Column(name = "id_corr_informe_tec")
    private Long idCorrInformeTec;
    @Column(name = "fecha_autorizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAutorizacion;
    @Column(name = "id_usuario_autorizacion")
    private String idUsuarioAutorizacion;
    @Column(name = "nombre_usuario_autorizacion")
    private String nombreUsuarioAutorizacion;
    @Column(name = "observacion_de_autorizacion")
    private String observacionDeAutorizacion;
    @Column(name = "num_reclamo")
    private Long numReclamo;
    @Column(name = "flag_interrupcion_abastecimiento")
    private Boolean flagInterrupcionAbastecimiento;
    @Column(name = "flag_reporte_interrupciones")
    private Boolean flagReporteInterrupciones;
    @Column(name = "flag_vpa_zona")
    private Boolean flagVpaZona;
    @Column(name = "flag_vpa_operativo")
    private Boolean flagVpaOperativo;
    @Column(name = "flag_vpa_plano_curvo")
    private Boolean flagVpaPlanoCurvo;
    @Column(name = "reporte_presion")
    private String reportePresion;
    @Column(name = "conclusiones")
    private String conclusiones;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "fecha_informe")
    @Temporal(TemporalType.DATE)
    private Date fechaInforme;
    @Column(name = "id_usuario_edicion")
    private String idUsuarioEdicion;
    @Column(name = "nombre_usuario_edicion")
    private String nombreUsuarioEdicion;
    @OneToMany(mappedBy = "idCorrInformeTecEdicionAutorizada")
    private Collection<TbInformeTecnicoOperacional> tbInformeTecnicoOperacionalCollection;

    public TbInformeTecnicoOperacionalEdicionAutorizada() {
    }

    public TbInformeTecnicoOperacionalEdicionAutorizada(Long idCorrInformeTecEdicionAutorizada) {
        this.idCorrInformeTecEdicionAutorizada = idCorrInformeTecEdicionAutorizada;
    }

    public Long getIdCorrInformeTecEdicionAutorizada() {
        return idCorrInformeTecEdicionAutorizada;
    }

    public void setIdCorrInformeTecEdicionAutorizada(Long idCorrInformeTecEdicionAutorizada) {
        this.idCorrInformeTecEdicionAutorizada = idCorrInformeTecEdicionAutorizada;
    }

    public Long getIdCorrInformeTec() {
        return idCorrInformeTec;
    }

    public void setIdCorrInformeTec(Long idCorrInformeTec) {
        this.idCorrInformeTec = idCorrInformeTec;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getIdUsuarioAutorizacion() {
        return idUsuarioAutorizacion;
    }

    public void setIdUsuarioAutorizacion(String idUsuarioAutorizacion) {
        this.idUsuarioAutorizacion = idUsuarioAutorizacion;
    }

    public String getNombreUsuarioAutorizacion() {
        return nombreUsuarioAutorizacion;
    }

    public void setNombreUsuarioAutorizacion(String nombreUsuarioAutorizacion) {
        this.nombreUsuarioAutorizacion = nombreUsuarioAutorizacion;
    }

    public String getObservacionDeAutorizacion() {
        return observacionDeAutorizacion;
    }

    public void setObservacionDeAutorizacion(String observacionDeAutorizacion) {
        this.observacionDeAutorizacion = observacionDeAutorizacion;
    }

    public Long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(Long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public Boolean getFlagInterrupcionAbastecimiento() {
        return flagInterrupcionAbastecimiento;
    }

    public void setFlagInterrupcionAbastecimiento(Boolean flagInterrupcionAbastecimiento) {
        this.flagInterrupcionAbastecimiento = flagInterrupcionAbastecimiento;
    }

    public Boolean getFlagReporteInterrupciones() {
        return flagReporteInterrupciones;
    }

    public void setFlagReporteInterrupciones(Boolean flagReporteInterrupciones) {
        this.flagReporteInterrupciones = flagReporteInterrupciones;
    }

    public Boolean getFlagVpaZona() {
        return flagVpaZona;
    }

    public void setFlagVpaZona(Boolean flagVpaZona) {
        this.flagVpaZona = flagVpaZona;
    }

    public Boolean getFlagVpaOperativo() {
        return flagVpaOperativo;
    }

    public void setFlagVpaOperativo(Boolean flagVpaOperativo) {
        this.flagVpaOperativo = flagVpaOperativo;
    }

    public Boolean getFlagVpaPlanoCurvo() {
        return flagVpaPlanoCurvo;
    }

    public void setFlagVpaPlanoCurvo(Boolean flagVpaPlanoCurvo) {
        this.flagVpaPlanoCurvo = flagVpaPlanoCurvo;
    }

    public String getReportePresion() {
        return reportePresion;
    }

    public void setReportePresion(String reportePresion) {
        this.reportePresion = reportePresion;
    }

    public String getConclusiones() {
        return conclusiones;
    }

    public void setConclusiones(String conclusiones) {
        this.conclusiones = conclusiones;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Date getFechaInforme() {
        return fechaInforme;
    }

    public void setFechaInforme(Date fechaInforme) {
        this.fechaInforme = fechaInforme;
    }

    public String getIdUsuarioEdicion() {
        return idUsuarioEdicion;
    }

    public void setIdUsuarioEdicion(String idUsuarioEdicion) {
        this.idUsuarioEdicion = idUsuarioEdicion;
    }

    public String getNombreUsuarioEdicion() {
        return nombreUsuarioEdicion;
    }

    public void setNombreUsuarioEdicion(String nombreUsuarioEdicion) {
        this.nombreUsuarioEdicion = nombreUsuarioEdicion;
    }

    @XmlTransient
    public Collection<TbInformeTecnicoOperacional> getTbInformeTecnicoOperacionalCollection() {
        return tbInformeTecnicoOperacionalCollection;
    }

    public void setTbInformeTecnicoOperacionalCollection(Collection<TbInformeTecnicoOperacional> tbInformeTecnicoOperacionalCollection) {
        this.tbInformeTecnicoOperacionalCollection = tbInformeTecnicoOperacionalCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrInformeTecEdicionAutorizada != null ? idCorrInformeTecEdicionAutorizada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbInformeTecnicoOperacionalEdicionAutorizada)) {
            return false;
        }
        TbInformeTecnicoOperacionalEdicionAutorizada other = (TbInformeTecnicoOperacionalEdicionAutorizada) object;
        if ((this.idCorrInformeTecEdicionAutorizada == null && other.idCorrInformeTecEdicionAutorizada != null) || (this.idCorrInformeTecEdicionAutorizada != null && !this.idCorrInformeTecEdicionAutorizada.equals(other.idCorrInformeTecEdicionAutorizada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbInformeTecnicoOperacionalEdicionAutorizada[ idCorrInformeTecEdicionAutorizada=" + idCorrInformeTecEdicionAutorizada + " ]";
    }
    
}
