/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_informe_tecnico_operacional")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbInformeTecnicoOperacional.findAll", query = "SELECT t FROM TbInformeTecnicoOperacional t"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByIdCorrInformeTec", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.idCorrInformeTec = :idCorrInformeTec"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByNumReclamo", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.numReclamo = :numReclamo"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByFlagInterrupcionAbastecimiento", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.flagInterrupcionAbastecimiento = :flagInterrupcionAbastecimiento"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByFlagReporteInterrupciones", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.flagReporteInterrupciones = :flagReporteInterrupciones"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByFlagVpaZona", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.flagVpaZona = :flagVpaZona"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByFlagVpaOperativo", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.flagVpaOperativo = :flagVpaOperativo"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByFlagVpaPlanoCurvo", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.flagVpaPlanoCurvo = :flagVpaPlanoCurvo"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByReportePresion", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.reportePresion = :reportePresion"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByConclusiones", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.conclusiones = :conclusiones"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByObservaciones", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByFechaInforme", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.fechaInforme = :fechaInforme"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByFlagHabilitado", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByIdUsuarioRegistro", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbInformeTecnicoOperacional.findByFechaRegistro", query = "SELECT t FROM TbInformeTecnicoOperacional t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbInformeTecnicoOperacional implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_informe_tec")
    private Long idCorrInformeTec;
    @Basic(optional = false)
    @Column(name = "num_reclamo")
    private long numReclamo;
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
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @JoinColumn(name = "id_corr_informe_tec_edicion_autorizada", referencedColumnName = "id_corr_informe_tec_edicion_autorizada")
    @ManyToOne
    private TbInformeTecnicoOperacionalEdicionAutorizada idCorrInformeTecEdicionAutorizada;

    public TbInformeTecnicoOperacional() {
    }

    public TbInformeTecnicoOperacional(Long idCorrInformeTec) {
        this.idCorrInformeTec = idCorrInformeTec;
    }

    public TbInformeTecnicoOperacional(Long idCorrInformeTec, long numReclamo, boolean flagHabilitado, Date fechaRegistro) {
        this.idCorrInformeTec = idCorrInformeTec;
        this.numReclamo = numReclamo;
        this.flagHabilitado = flagHabilitado;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdCorrInformeTec() {
        return idCorrInformeTec;
    }

    public void setIdCorrInformeTec(Long idCorrInformeTec) {
        this.idCorrInformeTec = idCorrInformeTec;
    }

    public long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(long numReclamo) {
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

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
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

    public TbInformeTecnicoOperacionalEdicionAutorizada getIdCorrInformeTecEdicionAutorizada() {
        return idCorrInformeTecEdicionAutorizada;
    }

    public void setIdCorrInformeTecEdicionAutorizada(TbInformeTecnicoOperacionalEdicionAutorizada idCorrInformeTecEdicionAutorizada) {
        this.idCorrInformeTecEdicionAutorizada = idCorrInformeTecEdicionAutorizada;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrInformeTec != null ? idCorrInformeTec.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbInformeTecnicoOperacional)) {
            return false;
        }
        TbInformeTecnicoOperacional other = (TbInformeTecnicoOperacional) object;
        if ((this.idCorrInformeTec == null && other.idCorrInformeTec != null) || (this.idCorrInformeTec != null && !this.idCorrInformeTec.equals(other.idCorrInformeTec))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbInformeTecnicoOperacional[ idCorrInformeTec=" + idCorrInformeTec + " ]";
    }
    
}
