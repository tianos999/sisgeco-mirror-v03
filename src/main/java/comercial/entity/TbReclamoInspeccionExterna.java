/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Collection;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author pk
 */
@Entity
@Table(name = "tb_reclamo_inspeccion_externa")
@NamedQueries({
    @NamedQuery(name = "TbReclamoInspeccionExterna.findAll", query = "SELECT t FROM TbReclamoInspeccionExterna t"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByIdCorrReclamoInspeccionExterna", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.idCorrReclamoInspeccionExterna = :idCorrReclamoInspeccionExterna"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByNumInscripcion", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByFecha", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByHoraInicio", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.horaInicio = :horaInicio"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByHoraFin", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.horaFin = :horaFin"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByIdMedidor", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByIdDiametroT", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.idDiametroT = :idDiametroT"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByMedidorLectura", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.medidorLectura = :medidorLectura"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByFlagFunciona", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.flagFunciona = :flagFunciona"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByFlagFugaEnCaja", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.flagFugaEnCaja = :flagFugaEnCaja"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByIdTipoFugaCajaMedidorT", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.idTipoFugaCajaMedidorT = :idTipoFugaCajaMedidorT"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByIdUbicacionCajaAguaT", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.idUbicacionCajaAguaT = :idUbicacionCajaAguaT"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByIdEstadoSuministroInspeccionT", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.idEstadoSuministroInspeccionT = :idEstadoSuministroInspeccionT"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByIdTipoAbastecimientoInspeccionT", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.idTipoAbastecimientoInspeccionT = :idTipoAbastecimientoInspeccionT"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByNumeroHorasServicio", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.numeroHorasServicio = :numeroHorasServicio"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByObservacionesSuministro", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.observacionesSuministro = :observacionesSuministro"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByPersonaPresenteNombres", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.personaPresenteNombres = :personaPresenteNombres"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByPersonaPresenteDni", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.personaPresenteDni = :personaPresenteDni"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByPersonaPresenteFlagEsReclamante", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.personaPresenteFlagEsReclamante = :personaPresenteFlagEsReclamante"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByIdPersonaPresenteTipoT", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.idPersonaPresenteTipoT = :idPersonaPresenteTipoT"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByPersonaPresenteObservaciones", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.personaPresenteObservaciones = :personaPresenteObservaciones"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByFlagFugaVisible", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.flagFugaVisible = :flagFugaVisible"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByFlagFugaNoVisible", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.flagFugaNoVisible = :flagFugaNoVisible"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByFlagPresionNormal", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.flagPresionNormal = :flagPresionNormal"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByFlagConexionClandestina", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.flagConexionClandestina = :flagConexionClandestina"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByNumeroPisos", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.numeroPisos = :numeroPisos"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByIdCorrTbReclamoInspeccionPersona", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.idCorrTbReclamoInspeccionPersona = :idCorrTbReclamoInspeccionPersona"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByObservacionesMedidor", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.observacionesMedidor = :observacionesMedidor"),
    @NamedQuery(name = "TbReclamoInspeccionExterna.findByFlagInspeccionRealizada", query = "SELECT t FROM TbReclamoInspeccionExterna t WHERE t.flagInspeccionRealizada = :flagInspeccionRealizada")})
public class TbReclamoInspeccionExterna implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator="myGeneradorTbReclamoInspeccionExterna")
    @SequenceGenerator(name= "myGeneradorTbReclamoInspeccionExterna", sequenceName ="tb_reclamo_inspeccion_externa_id_corr_reclamo_inspeccion_ex_seq", allocationSize=1)
    @Column(name = "id_corr_reclamo_inspeccion_externa", nullable = false)
    private Long idCorrReclamoInspeccionExterna;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "hora_inicio")
    @Temporal(TemporalType.TIME)
    private Date horaInicio;
    @Column(name = "hora_fin")
    @Temporal(TemporalType.TIME)
    private Date horaFin;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Column(name = "id_diametro_t")
    private String idDiametroT;
    @Column(name = "medidor_lectura")
    private Integer medidorLectura;
    @Column(name = "flag_funciona")
    private Boolean flagFunciona;
    @Column(name = "flag_fuga_en_caja")
    private Boolean flagFugaEnCaja;
    @Column(name = "id_tipo_fuga_caja_medidor_t")
    private String idTipoFugaCajaMedidorT;
    @Column(name = "id_ubicacion_caja_agua_t")
    private String idUbicacionCajaAguaT;
    @Column(name = "id_estado_suministro_inspeccion_t")
    private String idEstadoSuministroInspeccionT;
    @Column(name = "id_tipo_abastecimiento_inspeccion_t")
    private String idTipoAbastecimientoInspeccionT;
    @Column(name = "numero_horas_servicio")
    private Integer numeroHorasServicio;
    @Column(name = "observaciones_suministro")
    private String observacionesSuministro;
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
    @Column(name = "flag_fuga_visible")
    private Boolean flagFugaVisible;
    @Column(name = "flag_fuga_no_visible")
    private Boolean flagFugaNoVisible;
    @Column(name = "flag_presion_normal")
    private Boolean flagPresionNormal;
    @Column(name = "flag_conexion_clandestina")
    private Boolean flagConexionClandestina;
    @Column(name = "numero_pisos")
    private Integer numeroPisos;
    @Column(name = "id_corr_tb_reclamo_inspeccion_persona")
    private BigInteger idCorrTbReclamoInspeccionPersona;
    @Column(name = "observaciones_medidor")
    private String observacionesMedidor;
    @Column(name = "flag_inspeccion_realizada")
    private Boolean flagInspeccionRealizada;
    @Column(name = "num_acta")
    private Integer numActa;
    @Column(name = "fecha_hora_inicio_atencion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicioAtencion;
    //@OneToMany(mappedBy = "tbReclamoInspeccionExterna", fetch = FetchType.LAZY)
    //private Collection<TbReclamoInspeccionPersona> tbReclamoInspeccionPersonaCollection;
    @OneToOne(mappedBy = "tbReclamoInspeccionExterna", fetch = FetchType.LAZY)
    private TbReclamoInspeccionPersona tbReclamoInspeccionPersona;
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbRecursoReconsideracion tbRecursoReconsideracion;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamo tbReclamo;

    public TbReclamoInspeccionExterna() {
    }

    public TbReclamoInspeccionExterna(Long idCorrReclamoInspeccionExterna) {
        this.idCorrReclamoInspeccionExterna = idCorrReclamoInspeccionExterna;
    }

    public TbReclamoInspeccionExterna(Long idCorrReclamoInspeccionExterna, long numInscripcion) {
        this.idCorrReclamoInspeccionExterna = idCorrReclamoInspeccionExterna;
        this.numInscripcion = numInscripcion;
    }

    public Long getIdCorrReclamoInspeccionExterna() {
        return idCorrReclamoInspeccionExterna;
    }

    public void setIdCorrReclamoInspeccionExterna(Long idCorrReclamoInspeccionExterna) {
        this.idCorrReclamoInspeccionExterna = idCorrReclamoInspeccionExterna;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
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

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdDiametroT() {
        return idDiametroT;
    }

    public void setIdDiametroT(String idDiametroT) {
        this.idDiametroT = idDiametroT;
    }

    public Integer getMedidorLectura() {
        return medidorLectura;
    }

    public void setMedidorLectura(Integer medidorLectura) {
        this.medidorLectura = medidorLectura;
    }

    public Boolean getFlagFunciona() {
        return flagFunciona;
    }

    public void setFlagFunciona(Boolean flagFunciona) {
        this.flagFunciona = flagFunciona;
    }

    public Boolean getFlagFugaEnCaja() {
        return flagFugaEnCaja;
    }

    public void setFlagFugaEnCaja(Boolean flagFugaEnCaja) {
        this.flagFugaEnCaja = flagFugaEnCaja;
    }

    public String getIdTipoFugaCajaMedidorT() {
        return idTipoFugaCajaMedidorT;
    }

    public void setIdTipoFugaCajaMedidorT(String idTipoFugaCajaMedidorT) {
        this.idTipoFugaCajaMedidorT = idTipoFugaCajaMedidorT;
    }

    public String getIdUbicacionCajaAguaT() {
        return idUbicacionCajaAguaT;
    }

    public void setIdUbicacionCajaAguaT(String idUbicacionCajaAguaT) {
        this.idUbicacionCajaAguaT = idUbicacionCajaAguaT;
    }

    public String getIdEstadoSuministroInspeccionT() {
        return idEstadoSuministroInspeccionT;
    }

    public void setIdEstadoSuministroInspeccionT(String idEstadoSuministroInspeccionT) {
        this.idEstadoSuministroInspeccionT = idEstadoSuministroInspeccionT;
    }

    public String getIdTipoAbastecimientoInspeccionT() {
        return idTipoAbastecimientoInspeccionT;
    }

    public void setIdTipoAbastecimientoInspeccionT(String idTipoAbastecimientoInspeccionT) {
        this.idTipoAbastecimientoInspeccionT = idTipoAbastecimientoInspeccionT;
    }

    public Integer getNumeroHorasServicio() {
        return numeroHorasServicio;
    }

    public void setNumeroHorasServicio(Integer numeroHorasServicio) {
        this.numeroHorasServicio = numeroHorasServicio;
    }

    public String getObservacionesSuministro() {
        return observacionesSuministro;
    }

    public void setObservacionesSuministro(String observacionesSuministro) {
        this.observacionesSuministro = observacionesSuministro;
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

    public Boolean getFlagFugaVisible() {
        return flagFugaVisible;
    }

    public void setFlagFugaVisible(Boolean flagFugaVisible) {
        this.flagFugaVisible = flagFugaVisible;
    }

    public Boolean getFlagFugaNoVisible() {
        return flagFugaNoVisible;
    }

    public void setFlagFugaNoVisible(Boolean flagFugaNoVisible) {
        this.flagFugaNoVisible = flagFugaNoVisible;
    }

    public Boolean getFlagPresionNormal() {
        return flagPresionNormal;
    }

    public void setFlagPresionNormal(Boolean flagPresionNormal) {
        this.flagPresionNormal = flagPresionNormal;
    }

    public Boolean getFlagConexionClandestina() {
        return flagConexionClandestina;
    }

    public void setFlagConexionClandestina(Boolean flagConexionClandestina) {
        this.flagConexionClandestina = flagConexionClandestina;
    }

    public Integer getNumeroPisos() {
        return numeroPisos;
    }

    public void setNumeroPisos(Integer numeroPisos) {
        this.numeroPisos = numeroPisos;
    }

    public BigInteger getIdCorrTbReclamoInspeccionPersona() {
        return idCorrTbReclamoInspeccionPersona;
    }

    public void setIdCorrTbReclamoInspeccionPersona(BigInteger idCorrTbReclamoInspeccionPersona) {
        this.idCorrTbReclamoInspeccionPersona = idCorrTbReclamoInspeccionPersona;
    }

    public String getObservacionesMedidor() {
        return observacionesMedidor;
    }

    public void setObservacionesMedidor(String observacionesMedidor) {
        this.observacionesMedidor = observacionesMedidor;
    }

    public Boolean getFlagInspeccionRealizada() {
        return flagInspeccionRealizada;
    }

    public void setFlagInspeccionRealizada(Boolean flagInspeccionRealizada) {
        this.flagInspeccionRealizada = flagInspeccionRealizada;
    }

    public TbReclamoInspeccionPersona getTbReclamoInspeccionPersona() {
        return tbReclamoInspeccionPersona;
    }

    /*
    public Collection<TbReclamoInspeccionPersona> getTbReclamoInspeccionPersonaCollection() {
    return tbReclamoInspeccionPersonaCollection;
    }
    public void setTbReclamoInspeccionPersonaCollection(Collection<TbReclamoInspeccionPersona> tbReclamoInspeccionPersonaCollection) {
    this.tbReclamoInspeccionPersonaCollection = tbReclamoInspeccionPersonaCollection;
    }
     */
    public void setTbReclamoInspeccionPersona(TbReclamoInspeccionPersona tbReclamoInspeccionPersona) {
        this.tbReclamoInspeccionPersona = tbReclamoInspeccionPersona;
    }

    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }
    
    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }

    public Integer getNumActa() {
        return numActa;
    }

    public void setNumActa(Integer numActa) {
        this.numActa = numActa;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoInspeccionExterna != null ? idCorrReclamoInspeccionExterna.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoInspeccionExterna)) {
            return false;
        }
        TbReclamoInspeccionExterna other = (TbReclamoInspeccionExterna) object;
        if ((this.idCorrReclamoInspeccionExterna == null && other.idCorrReclamoInspeccionExterna != null) || (this.idCorrReclamoInspeccionExterna != null && !this.idCorrReclamoInspeccionExterna.equals(other.idCorrReclamoInspeccionExterna))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbReclamoInspeccionExterna{" + "idCorrReclamoInspeccionExterna=" + idCorrReclamoInspeccionExterna + ", numInscripcion=" + numInscripcion + ", fecha=" + fecha + ", horaInicio=" + horaInicio + ", horaFin=" + horaFin + ", idMedidor=" + idMedidor + ", idDiametroT=" + idDiametroT + ", medidorLectura=" + medidorLectura + ", flagFunciona=" + flagFunciona + ", flagFugaEnCaja=" + flagFugaEnCaja + ", idTipoFugaCajaMedidorT=" + idTipoFugaCajaMedidorT + ", idUbicacionCajaAguaT=" + idUbicacionCajaAguaT + ", idEstadoSuministroInspeccionT=" + idEstadoSuministroInspeccionT + ", idTipoAbastecimientoInspeccionT=" + idTipoAbastecimientoInspeccionT + ", numeroHorasServicio=" + numeroHorasServicio + ", observacionesSuministro=" + observacionesSuministro + ", personaPresenteNombres=" + personaPresenteNombres + ", personaPresenteDni=" + personaPresenteDni + ", personaPresenteFlagEsReclamante=" + personaPresenteFlagEsReclamante + ", idPersonaPresenteTipoT=" + idPersonaPresenteTipoT + ", personaPresenteObservaciones=" + personaPresenteObservaciones + ", flagFugaVisible=" + flagFugaVisible + ", flagFugaNoVisible=" + flagFugaNoVisible + ", flagPresionNormal=" + flagPresionNormal + ", flagConexionClandestina=" + flagConexionClandestina + ", numeroPisos=" + numeroPisos + ", idCorrTbReclamoInspeccionPersona=" + idCorrTbReclamoInspeccionPersona + ", observacionesMedidor=" + observacionesMedidor + ", flagInspeccionRealizada=" + flagInspeccionRealizada + '}';
    }       
}