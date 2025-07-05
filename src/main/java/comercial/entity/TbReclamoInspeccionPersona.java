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
import jakarta.persistence.FetchType;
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

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_reclamo_inspeccion_persona")
@NamedQueries({
    @NamedQuery(name = "TbReclamoInspeccionPersona.findAll", query = "SELECT t FROM TbReclamoInspeccionPersona t"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByIdCorrTbReclamoInspeccionPersona", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.idCorrTbReclamoInspeccionPersona = :idCorrTbReclamoInspeccionPersona"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByFecha", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByHoraInicio", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.horaInicio = :horaInicio"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByHoraFin", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.horaFin = :horaFin"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByPersonaPresenteNombres", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.personaPresenteNombres = :personaPresenteNombres"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByPersonaPresenteDni", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.personaPresenteDni = :personaPresenteDni"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByPersonaPresenteFlagEsReclamante", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.personaPresenteFlagEsReclamante = :personaPresenteFlagEsReclamante"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByIdPersonaPresenteTipoT", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.idPersonaPresenteTipoT = :idPersonaPresenteTipoT"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByPersonaPresenteObservaciones", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.personaPresenteObservaciones = :personaPresenteObservaciones"),
    @NamedQuery(name = "TbReclamoInspeccionPersona.findByIdTipoInspeccion", query = "SELECT t FROM TbReclamoInspeccionPersona t WHERE t.idTipoInspeccion = :idTipoInspeccion")})
public class TbReclamoInspeccionPersona implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneratorTbReclamoInspeccionPersona")
    @SequenceGenerator(name = "myGeneratorTbReclamoInspeccionPersona", sequenceName = "tb_reclamo_inspeccion_persona_id_corr_tb_reclamo_inspeccion_seq", allocationSize=1)
    @Column(name = "id_corr_tb_reclamo_inspeccion_persona", nullable = false)
    private Long idCorrTbReclamoInspeccionPersona;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "hora_inicio")
    @Temporal(TemporalType.TIME)
    private Date horaInicio;
    @Column(name = "hora_fin")
    @Temporal(TemporalType.TIME)
    private Date horaFin;
    @Column(name = "persona_presente_nombres")
    private String personaPresenteNombres;
    @Column(name = "persona_presente_dni")
    private String personaPresenteDni;
    @Column(name = "persona_presente_flag_es_reclamante")
    private Boolean personaPresenteFlagEsReclamante;
    @Column(name = "id_persona_presente_tipo_t")
    private String idPersonaPresenteTipoT;
    @Column(name = "persona_presente_observaciones")
    private String personaPresenteObservaciones;
    @Column(name = "id_tipo_inspeccion")
    private String idTipoInspeccion;
    @JoinColumn(name = "id_corr_reclamo_inspeccion_interna", referencedColumnName = "id_corr_reclamo_inspeccion_interna")
    @OneToOne(fetch = FetchType.LAZY)
    private TbReclamoInspeccionInterna tbReclamoInspeccionInterna;
    @JoinColumn(name = "id_corr_reclamo_inspeccion_externa", referencedColumnName = "id_corr_reclamo_inspeccion_externa")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbReclamoInspeccionExterna tbReclamoInspeccionExterna;

    public TbReclamoInspeccionPersona() {
    }

    public TbReclamoInspeccionPersona(Long idCorrTbReclamoInspeccionPersona) {
        this.idCorrTbReclamoInspeccionPersona = idCorrTbReclamoInspeccionPersona;
    }

    public Long getIdCorrTbReclamoInspeccionPersona() {
        return idCorrTbReclamoInspeccionPersona;
    }

    public void setIdCorrTbReclamoInspeccionPersona(Long idCorrTbReclamoInspeccionPersona) {
        this.idCorrTbReclamoInspeccionPersona = idCorrTbReclamoInspeccionPersona;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    public String getPersonaPresenteNombres() {
        return personaPresenteNombres;
    }

    public void setPersonaPresenteNombres(String personaPresenteNombres) {
        this.personaPresenteNombres = personaPresenteNombres;
    }

    public String getPersonaPresenteDni() {
        return personaPresenteDni;
    }

    public void setPersonaPresenteDni(String personaPresenteDni) {
        this.personaPresenteDni = personaPresenteDni;
    }

    public Boolean getPersonaPresenteFlagEsReclamante() {
        return personaPresenteFlagEsReclamante;
    }

    public void setPersonaPresenteFlagEsReclamante(Boolean personaPresenteFlagEsReclamante) {
        this.personaPresenteFlagEsReclamante = personaPresenteFlagEsReclamante;
    }

    public String getIdPersonaPresenteTipoT() {
        return idPersonaPresenteTipoT;
    }

    public void setIdPersonaPresenteTipoT(String idPersonaPresenteTipoT) {
        this.idPersonaPresenteTipoT = idPersonaPresenteTipoT;
    }

    public String getPersonaPresenteObservaciones() {
        return personaPresenteObservaciones;
    }

    public void setPersonaPresenteObservaciones(String personaPresenteObservaciones) {
        this.personaPresenteObservaciones = personaPresenteObservaciones;
    }

    public String getIdTipoInspeccion() {
        return idTipoInspeccion;
    }

    public void setIdTipoInspeccion(String idTipoInspeccion) {
        this.idTipoInspeccion = idTipoInspeccion;
    }

    public TbReclamoInspeccionInterna getTbReclamoInspeccionInterna() {
        return tbReclamoInspeccionInterna;
    }

    public void setTbReclamoInspeccionInterna(TbReclamoInspeccionInterna tbReclamoInspeccionInterna) {
        this.tbReclamoInspeccionInterna = tbReclamoInspeccionInterna;
    }

    public TbReclamoInspeccionExterna getTbReclamoInspeccionExterna() {
        return tbReclamoInspeccionExterna;
    }

    public void setTbReclamoInspeccionExterna(TbReclamoInspeccionExterna tbReclamoInspeccionExterna) {
        this.tbReclamoInspeccionExterna = tbReclamoInspeccionExterna;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbReclamoInspeccionPersona != null ? idCorrTbReclamoInspeccionPersona.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoInspeccionPersona)) {
            return false;
        }
        TbReclamoInspeccionPersona other = (TbReclamoInspeccionPersona) object;
        if ((this.idCorrTbReclamoInspeccionPersona == null && other.idCorrTbReclamoInspeccionPersona != null) || (this.idCorrTbReclamoInspeccionPersona != null && !this.idCorrTbReclamoInspeccionPersona.equals(other.idCorrTbReclamoInspeccionPersona))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoInspeccionPersona[ idCorrTbReclamoInspeccionPersona=" + idCorrTbReclamoInspeccionPersona + " ]";
    }
    
}
