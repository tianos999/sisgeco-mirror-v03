/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author root
 */
@Entity
@Table(name = "tb_ficha_catastral_conexion_desague")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastralConexionDesague.findAll", query = "SELECT t FROM TbFichaCatastralConexionDesague t"),
    @NamedQuery(name = "TbFichaCatastralConexionDesague.findByIdCorrFicha", query = "SELECT t FROM TbFichaCatastralConexionDesague t WHERE t.idCorrFicha = :idCorrFicha"),
    @NamedQuery(name = "TbFichaCatastralConexionDesague.findByIdSituacionCodesaT", query = "SELECT t FROM TbFichaCatastralConexionDesague t WHERE t.idSituacionCodesaT = :idSituacionCodesaT"),
    @NamedQuery(name = "TbFichaCatastralConexionDesague.findByIdDiametroCodesaT", query = "SELECT t FROM TbFichaCatastralConexionDesague t WHERE t.idDiametroCodesaT = :idDiametroCodesaT"),
    @NamedQuery(name = "TbFichaCatastralConexionDesague.findByIdUbicacionCajaDesagueT", query = "SELECT t FROM TbFichaCatastralConexionDesague t WHERE t.idUbicacionCajaDesagueT = :idUbicacionCajaDesagueT"),
    @NamedQuery(name = "TbFichaCatastralConexionDesague.findByIdMaterialCajaDesagueT", query = "SELECT t FROM TbFichaCatastralConexionDesague t WHERE t.idMaterialCajaDesagueT = :idMaterialCajaDesagueT"),
    @NamedQuery(name = "TbFichaCatastralConexionDesague.findByIdMaterialTapaT", query = "SELECT t FROM TbFichaCatastralConexionDesague t WHERE t.idMaterialTapaT = :idMaterialTapaT"),
    @NamedQuery(name = "TbFichaCatastralConexionDesague.findByIdEstadoTapaT", query = "SELECT t FROM TbFichaCatastralConexionDesague t WHERE t.idEstadoTapaT = :idEstadoTapaT")})
public class TbFichaCatastralConexionDesague implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ficha")
    private Long idCorrFicha;
    @Basic(optional = false)
    @Column(name = "id_situacion_codesa_t")
    private String idSituacionCodesaT;
    @Basic(optional = false)
    @Column(name = "id_diametro_codesa_t")
    private String idDiametroCodesaT;
    @Basic(optional = false)
    @Column(name = "id_ubicacion_caja_desague_t")
    private String idUbicacionCajaDesagueT;
    @Basic(optional = false)
    @Column(name = "id_material_caja_desague_t")
    private String idMaterialCajaDesagueT;
    @Basic(optional = false)
    @Column(name = "id_material_tapa_t")
    private String idMaterialTapaT;
    @Basic(optional = false)
    @Column(name = "id_estado_tapa_t")
    private String idEstadoTapaT;
    @JoinColumn(name = "id_corr_ficha", referencedColumnName = "id_corr_ficha", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFichaCatastral tbFichaCatastral;
    @Column(name = "distancia_extremo_izq_caja")
    private BigDecimal distanciaExtremoIzqCaja;
    @Column(name = "distancia_frontera_caja")
    private BigDecimal distanciaFronteraCaja;
    @Column(name = "id_marco_tapa_t")
    private String idMarcoTapaT;
    @Column(name = "id_estado_caja_desague_t")
    private String idEstadoCajaDesagueT;
    @Column(name = "flag_atoros_fugas")
    private Boolean flagAtorosFugas;
    @Column(name = "flag_posee_trampa_grasa")
    private Boolean flagPoseeTrampaGrasa;
    @Column(name = "id_localizacion_trampa_grasa")
    private String idLocalizacionTrampaGrasa;
    @Column(name = "flag_punto_muestreo")
    private Boolean flagPuntoMuestreo;
    @Column(name = "id_localizacion_punto_muestreo")
    private String idLocalizacionPuntoMuestreo;
    @Column(name = "id_ciuu")
    private String idCiuu;
    @Column(name = "descripcion_ciuu")
    private String descripcionCiuu;
    @Column(name = "razon_social")
    private String razonSocial;
    @Column(name = "actividades")
    private String actividades;
    @Column(name = "flag_caja_visible")
    private Boolean flagCajaVisible;

    public TbFichaCatastralConexionDesague() {
    }

    public TbFichaCatastralConexionDesague(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public TbFichaCatastralConexionDesague(Long idCorrFicha, String idSituacionCodesaT, String idDiametroCodesaT, String idUbicacionCajaDesagueT, String idMaterialCajaDesagueT, String idMaterialTapaT, String idEstadoTapaT) {
        this.idCorrFicha = idCorrFicha;
        this.idSituacionCodesaT = idSituacionCodesaT;
        this.idDiametroCodesaT = idDiametroCodesaT;
        this.idUbicacionCajaDesagueT = idUbicacionCajaDesagueT;
        this.idMaterialCajaDesagueT = idMaterialCajaDesagueT;
        this.idMaterialTapaT = idMaterialTapaT;
        this.idEstadoTapaT = idEstadoTapaT;
    }

    public Long getIdCorrFicha() {
        return idCorrFicha;
    }

    public void setIdCorrFicha(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public String getIdSituacionCodesaT() {
        return idSituacionCodesaT;
    }

    public void setIdSituacionCodesaT(String idSituacionCodesaT) {
        this.idSituacionCodesaT = idSituacionCodesaT;
    }

    public String getIdDiametroCodesaT() {
        return idDiametroCodesaT;
    }

    public void setIdDiametroCodesaT(String idDiametroCodesaT) {
        this.idDiametroCodesaT = idDiametroCodesaT;
    }

    public String getIdUbicacionCajaDesagueT() {
        return idUbicacionCajaDesagueT;
    }

    public void setIdUbicacionCajaDesagueT(String idUbicacionCajaDesagueT) {
        this.idUbicacionCajaDesagueT = idUbicacionCajaDesagueT;
    }

    public String getIdMaterialCajaDesagueT() {
        return idMaterialCajaDesagueT;
    }

    public void setIdMaterialCajaDesagueT(String idMaterialCajaDesagueT) {
        this.idMaterialCajaDesagueT = idMaterialCajaDesagueT;
    }

    public String getIdMaterialTapaT() {
        return idMaterialTapaT;
    }

    public void setIdMaterialTapaT(String idMaterialTapaT) {
        this.idMaterialTapaT = idMaterialTapaT;
    }

    public String getIdEstadoTapaT() {
        return idEstadoTapaT;
    }

    public void setIdEstadoTapaT(String idEstadoTapaT) {
        this.idEstadoTapaT = idEstadoTapaT;
    }

    public TbFichaCatastral getTbFichaCatastral() {
        return tbFichaCatastral;
    }

    public void setTbFichaCatastral(TbFichaCatastral tbFichaCatastral) {
        this.tbFichaCatastral = tbFichaCatastral;
    }

    public BigDecimal getDistanciaExtremoIzqCaja() {
        return distanciaExtremoIzqCaja;
    }

    public void setDistanciaExtremoIzqCaja(BigDecimal distanciaExtremoIzqCaja) {
        this.distanciaExtremoIzqCaja = distanciaExtremoIzqCaja;
    }

    public BigDecimal getDistanciaFronteraCaja() {
        return distanciaFronteraCaja;
    }

    public void setDistanciaFronteraCaja(BigDecimal distanciaFronteraCaja) {
        this.distanciaFronteraCaja = distanciaFronteraCaja;
    }

    public String getIdMarcoTapaT() {
        return idMarcoTapaT;
    }

    public void setIdMarcoTapaT(String idMarcoTapaT) {
        this.idMarcoTapaT = idMarcoTapaT;
    }

    public String getIdEstadoCajaDesagueT() {
        return idEstadoCajaDesagueT;
    }

    public void setIdEstadoCajaDesagueT(String idEstadoCajaDesagueT) {
        this.idEstadoCajaDesagueT = idEstadoCajaDesagueT;
    }

    public Boolean getFlagPoseeTrampaGrasa() {
        return flagPoseeTrampaGrasa;
    }

    public void setFlagPoseeTrampaGrasa(Boolean flagPoseeTrampaGrasa) {
        this.flagPoseeTrampaGrasa = flagPoseeTrampaGrasa;
    }

    public String getIdLocalizacionTrampaGrasa() {
        return idLocalizacionTrampaGrasa;
    }

    public void setIdLocalizacionTrampaGrasa(String idLocalizacionTrampaGrasa) {
        this.idLocalizacionTrampaGrasa = idLocalizacionTrampaGrasa;
    }

    public Boolean getFlagPuntoMuestreo() {
        return flagPuntoMuestreo;
    }

    public void setFlagPuntoMuestreo(Boolean flagPuntoMuestreo) {
        this.flagPuntoMuestreo = flagPuntoMuestreo;
    }

    public String getIdLocalizacionPuntoMuestreo() {
        return idLocalizacionPuntoMuestreo;
    }

    public void setIdLocalizacionPuntoMuestreo(String idLocalizacionPuntoMuestreo) {
        this.idLocalizacionPuntoMuestreo = idLocalizacionPuntoMuestreo;
    }

    public String getIdCiuu() {
        return idCiuu;
    }

    public void setIdCiuu(String idCiuu) {
        this.idCiuu = idCiuu;
    }

    public String getDescripcionCiuu() {
        return descripcionCiuu;
    }

    public void setDescripcionCiuu(String descripcionCiuu) {
        this.descripcionCiuu = descripcionCiuu;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getActividades() {
        return actividades;
    }

    public void setActividades(String actividades) {
        this.actividades = actividades;
    }

    public Boolean getFlagAtorosFugas() {
        return flagAtorosFugas;
    }

    public void setFlagAtorosFugas(Boolean flagAtorosFugas) {
        this.flagAtorosFugas = flagAtorosFugas;
    }

    public Boolean getFlagCajaVisible() {
        return flagCajaVisible;
    }

    public void setFlagCajaVisible(Boolean flagCajaVisible) {
        this.flagCajaVisible = flagCajaVisible;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFicha != null ? idCorrFicha.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaCatastralConexionDesague)) {
            return false;
        }
        TbFichaCatastralConexionDesague other = (TbFichaCatastralConexionDesague) object;
        if ((this.idCorrFicha == null && other.idCorrFicha != null) || (this.idCorrFicha != null && !this.idCorrFicha.equals(other.idCorrFicha))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgecopruebas.TbFichaCatastralConexionDesague[ idCorrFicha=" + idCorrFicha + " ]";
    }
    
}
