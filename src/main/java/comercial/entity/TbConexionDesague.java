/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_conexion_desague")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConexionDesague.findAll", query = "SELECT t FROM TbConexionDesague t"),
    @NamedQuery(name = "TbConexionDesague.findByNumInscripcion", query = "SELECT t FROM TbConexionDesague t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbConexionDesague.findByIdSituacionCodesaT", query = "SELECT t FROM TbConexionDesague t WHERE t.idSituacionCodesaT = :idSituacionCodesaT"),
    @NamedQuery(name = "TbConexionDesague.findByFechaCodesa", query = "SELECT t FROM TbConexionDesague t WHERE t.fechaCodesa = :fechaCodesa"),
    @NamedQuery(name = "TbConexionDesague.findByIdCaracteristicaDesagueT", query = "SELECT t FROM TbConexionDesague t WHERE t.idCaracteristicaDesagueT = :idCaracteristicaDesagueT"),
    @NamedQuery(name = "TbConexionDesague.findByIdDiametroRedColectoraT", query = "SELECT t FROM TbConexionDesague t WHERE t.idDiametroRedColectoraT = :idDiametroRedColectoraT"),
    @NamedQuery(name = "TbConexionDesague.findByLongitudCodesa", query = "SELECT t FROM TbConexionDesague t WHERE t.longitudCodesa = :longitudCodesa"),
    @NamedQuery(name = "TbConexionDesague.findByIdMaterialCajaDesagueT", query = "SELECT t FROM TbConexionDesague t WHERE t.idMaterialCajaDesagueT = :idMaterialCajaDesagueT"),
    @NamedQuery(name = "TbConexionDesague.findByIdUbicacionCajaDesagueT", query = "SELECT t FROM TbConexionDesague t WHERE t.idUbicacionCajaDesagueT = :idUbicacionCajaDesagueT"),
    @NamedQuery(name = "TbConexionDesague.findByIdMaterialDesagueT", query = "SELECT t FROM TbConexionDesague t WHERE t.idMaterialDesagueT = :idMaterialDesagueT"),
    @NamedQuery(name = "TbConexionDesague.findByIdTipoDesagueT", query = "SELECT t FROM TbConexionDesague t WHERE t.idTipoDesagueT = :idTipoDesagueT"),
    @NamedQuery(name = "TbConexionDesague.findByIdDiametroCodesaT", query = "SELECT t FROM TbConexionDesague t WHERE t.idDiametroCodesaT = :idDiametroCodesaT"),
    @NamedQuery(name = "TbConexionDesague.findByIdTipoDesechoT", query = "SELECT t FROM TbConexionDesague t WHERE t.idTipoDesechoT = :idTipoDesechoT"),
    @NamedQuery(name = "TbConexionDesague.findByIdEntidadEjecutoraT", query = "SELECT t FROM TbConexionDesague t WHERE t.idEntidadEjecutoraT = :idEntidadEjecutoraT"),
    @NamedQuery(name = "TbConexionDesague.findByIdOrigenConexionFisicaT", query = "SELECT t FROM TbConexionDesague t WHERE t.idOrigenConexionFisicaT = :idOrigenConexionFisicaT")})
public class TbConexionDesague implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "id_situacion_codesa_t")
    private String idSituacionCodesaT;
    @Column(name = "fecha_codesa")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCodesa;
    @Column(name = "id_caracteristica_desague_t")
    private String idCaracteristicaDesagueT;
    @Basic(optional = false)
    @Column(name = "id_diametro_red_colectora_t")
    private String idDiametroRedColectoraT;
    @Basic(optional = false)
    @Column(name = "longitud_codesa")
    private String longitudCodesa;
    @Column(name = "id_material_caja_desague_t")
    private String idMaterialCajaDesagueT;
    @Basic(optional = false)
    @Column(name = "id_ubicacion_caja_desague_t")
    private String idUbicacionCajaDesagueT;
    @Basic(optional = false)
    @Column(name = "id_material_desague_t")
    private String idMaterialDesagueT;
    @Basic(optional = false)
    @Column(name = "id_tipo_desague_t")
    private String idTipoDesagueT;
    @Basic(optional = false)
    @Column(name = "id_diametro_codesa_t")
    private String idDiametroCodesaT;
    @Basic(optional = false)
    @Column(name = "id_tipo_desecho_t")
    private String idTipoDesechoT;
    @Basic(optional = false)
    @Column(name = "id_entidad_ejecutora_t")
    private String idEntidadEjecutoraT;
    @Basic(optional = false)
    @Column(name = "id_origen_conexion_fisica_t")
    private String idOrigenConexionFisicaT;
    @Column(name = "id_material_marco_tapa_t")
    private String idMaterialMarcoTapaT;
    @Column(name = "id_estado_caja_desague_t")
    private String idEstadoCajaDesagueT;
    @Column(name = "flag_posee_trampa_grasa")
    private Boolean flagPoseeTrampaGrasa;
    @Column(name = "id_tipo_caja_desague_t")
    private String idTipoCajaDesagueT;
    @Column(name = "flag_punto_muestreo")
    private Boolean flagPuntoMuestreo;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "distancia_caja_izquierda_derecha")
    private BigDecimal distanciaCajaIzquierdaDerecha;
    @Column(name = "distancia_caja_dentro_fuera")
    private BigDecimal distanciaCajaDentroFuera;
    @Column(name = "distancia_caja_al_predio")
    private BigDecimal distanciaCajaAlPredio;
    @Column(name = "id_marco_tapa_t")
    private String idMarcoTapaT;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion", insertable = false, updatable = false)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    private TbSuministro tbSuministro;
    @JoinColumns({
        @JoinColumn(name = "num_sector_desague", referencedColumnName = "num_sector_desague"),
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia"),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito")})
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private TbSectorDesague tbSectorDesague;
    @Column(name = "id_material_tapa_t")
    private String idMaterialTapaT;
    @Column(name = "id_estado_tapa_t")
    private String idEstadoTapaT;
    @Column(name = "flag_independizacion")
    private Boolean flagIndependizacion;
    @Column(name = "num_papeleta_inscripcion_des")
    private String numPapeletaInscripcionDes;

    public TbConexionDesague() {
    }

    public TbConexionDesague(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TbConexionDesague(Long numInscripcion, String idDiametroRedColectoraT, String longitudCodesa, String idMaterialCajaDesagueT, String idUbicacionCajaDesagueT, String idMaterialDesagueT, String idTipoDesagueT, String idDiametroCodesaT, String idTipoDesechoT, String idEntidadEjecutoraT, String idOrigenConexionFisicaT, String idMaterialMarcoTapaT, String idEstadoCajaDesagueT, Boolean flagPoseeTrampaGrasa, String idTipoCajaDesagueT) {
        this.numInscripcion = numInscripcion;
        this.idDiametroRedColectoraT = idDiametroRedColectoraT;
        this.longitudCodesa = longitudCodesa;
        this.idMaterialCajaDesagueT = idMaterialCajaDesagueT;
        this.idUbicacionCajaDesagueT = idUbicacionCajaDesagueT;
        this.idMaterialDesagueT = idMaterialDesagueT;
        this.idTipoDesagueT = idTipoDesagueT;
        this.idDiametroCodesaT = idDiametroCodesaT;
        this.idTipoDesechoT = idTipoDesechoT;
        this.idEntidadEjecutoraT = idEntidadEjecutoraT;
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
        this.idEstadoCajaDesagueT = idEstadoCajaDesagueT;
        this.flagPoseeTrampaGrasa = flagPoseeTrampaGrasa;
        this.idTipoCajaDesagueT = idTipoCajaDesagueT;
    }
    
    public String getIdTipoCajaDesague(){
        return idTipoCajaDesagueT;
    }
    
    public void setIdTipoCajaDesagueT(String idTipoCajaDesagueT){
        this.idTipoCajaDesagueT = idTipoCajaDesagueT;
    }
    
    public Boolean getFlagPoseeTrampaGrasa(){
        return flagPoseeTrampaGrasa;
    }
    
    public void setFlagPoseeTrampaGrasa(Boolean poseeTrampaGrasa){
        this.flagPoseeTrampaGrasa = poseeTrampaGrasa;
    }
    
    public String getIdEstadoCajaDesagueT(){
        return idEstadoCajaDesagueT;
    }
    
    public void setIdEstadoCajaDesagueT(String idEstadoCajaDesagueT){
        this.idEstadoCajaDesagueT = idEstadoCajaDesagueT;
    }
    
    public String getIdMaterialMarcoTapaT(){
        return idMaterialMarcoTapaT;
    }
    
    public void setIdMaterialMarcoTapaT(String idMaterialMarcoTapaT){
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdSituacionCodesaT() {
        return idSituacionCodesaT;
    }

    public void setIdSituacionCodesaT(String idSituacionCodesaT) {
        this.idSituacionCodesaT = idSituacionCodesaT;
    }

    public Date getFechaCodesa() {
        return fechaCodesa;
    }

    public void setFechaCodesa(Date fechaCodesa) {
        this.fechaCodesa = fechaCodesa;
    }

    public String getIdCaracteristicaDesagueT() {
        return idCaracteristicaDesagueT;
    }

    public void setIdCaracteristicaDesagueT(String idCaracteristicaDesagueT) {
        this.idCaracteristicaDesagueT = idCaracteristicaDesagueT;
    }

    public String getIdDiametroRedColectoraT() {
        return idDiametroRedColectoraT;
    }

    public void setIdDiametroRedColectoraT(String idDiametroRedColectoraT) {
        this.idDiametroRedColectoraT = idDiametroRedColectoraT;
    }

    public String getLongitudCodesa() {
        return longitudCodesa;
    }

    public void setLongitudCodesa(String longitudCodesa) {
        this.longitudCodesa = longitudCodesa;
    }

    public String getIdMaterialCajaDesagueT() {
        return idMaterialCajaDesagueT;
    }

    public void setIdMaterialCajaDesagueT(String idMaterialCajaDesagueT) {
        this.idMaterialCajaDesagueT = idMaterialCajaDesagueT;
    }

    public String getIdUbicacionCajaDesagueT() {
        return idUbicacionCajaDesagueT;
    }

    public void setIdUbicacionCajaDesagueT(String idUbicacionCajaDesagueT) {
        this.idUbicacionCajaDesagueT = idUbicacionCajaDesagueT;
    }

    public String getIdMaterialDesagueT() {
        return idMaterialDesagueT;
    }

    public void setIdMaterialDesagueT(String idMaterialDesagueT) {
        this.idMaterialDesagueT = idMaterialDesagueT;
    }

    public String getIdTipoDesagueT() {
        return idTipoDesagueT;
    }

    public void setIdTipoDesagueT(String idTipoDesagueT) {
        this.idTipoDesagueT = idTipoDesagueT;
    }

    public String getIdDiametroCodesaT() {
        return idDiametroCodesaT;
    }

    public void setIdDiametroCodesaT(String idDiametroCodesaT) {
        this.idDiametroCodesaT = idDiametroCodesaT;
    }

    public String getIdTipoDesechoT() {
        return idTipoDesechoT;
    }

    public void setIdTipoDesechoT(String idTipoDesechoT) {
        this.idTipoDesechoT = idTipoDesechoT;
    }

    public String getIdEntidadEjecutoraT() {
        return idEntidadEjecutoraT;
    }

    public void setIdEntidadEjecutoraT(String idEntidadEjecutoraT) {
        this.idEntidadEjecutoraT = idEntidadEjecutoraT;
    }
    
    public Boolean getFlagPuntoMuestreo() {
        return flagPuntoMuestreo;
    }

    public void setFlagPuntoMuestreo(Boolean flagPuntoMuestreo) {
        this.flagPuntoMuestreo = flagPuntoMuestreo;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public BigDecimal getDistanciaCajaIzquierdaDerecha() {
        return distanciaCajaIzquierdaDerecha;
    }

    public void setDistanciaCajaIzquierdaDerecha(BigDecimal distanciaCajaIzquierdaDerecha) {
        this.distanciaCajaIzquierdaDerecha = distanciaCajaIzquierdaDerecha;
    }

    public BigDecimal getDistanciaCajaDentroFuera() {
        return distanciaCajaDentroFuera;
    }

    public void setDistanciaCajaDentroFuera(BigDecimal distanciaCajaDentroFuera) {
        this.distanciaCajaDentroFuera = distanciaCajaDentroFuera;
    }

    public BigDecimal getDistanciaCajaAlPredio() {
        return distanciaCajaAlPredio;
    }

    public void setDistanciaCajaAlPredio(BigDecimal distanciaCajaAlPredio) {
        this.distanciaCajaAlPredio = distanciaCajaAlPredio;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbSectorDesague getTbSectorDesague() {
        return tbSectorDesague;
    }

    public void setTbSectorDesague(TbSectorDesague tbSectorDesague) {
        this.tbSectorDesague = tbSectorDesague;
    }

    public String getIdOrigenConexionFisicaT() {
        return idOrigenConexionFisicaT;
    }

    public void setIdOrigenConexionFisicaT(String idOrigenConexionFisicaT) {
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
    }

    public String getIdMarcoTapaT() {
        return idMarcoTapaT;
    }

    public void setIdMarcoTapaT(String idMarcoTapaT) {
        this.idMarcoTapaT = idMarcoTapaT;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numInscripcion != null ? numInscripcion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConexionDesague)) {
            return false;
        }
        TbConexionDesague other = (TbConexionDesague) object;
        if ((this.numInscripcion == null && other.numInscripcion != null) || (this.numInscripcion != null && !this.numInscripcion.equals(other.numInscripcion))) {
            return false;
        }
        return true;
    }

    public Boolean getFlagIndependizacion() {
        return flagIndependizacion;
    }

    public void setFlagIndependizacion(Boolean flagIndependizacion) {
        this.flagIndependizacion = flagIndependizacion;
    }

    public String getNumPapeletaInscripcionDes() {
        return numPapeletaInscripcionDes;
    }

    public void setNumPapeletaInscripcionDes(String numPapeletaInscripcionDes) {
        this.numPapeletaInscripcionDes = numPapeletaInscripcionDes;
    }

    @Override
    public String toString() {
        return "TbConexionDesague{" + "numInscripcion=" + numInscripcion + ", idSituacionCodesaT=" + idSituacionCodesaT + ", fechaCodesa=" + fechaCodesa + ", idCaracteristicaDesagueT=" + idCaracteristicaDesagueT + ", idDiametroRedColectoraT=" + idDiametroRedColectoraT + ", longitudCodesa=" + longitudCodesa + ", idMaterialCajaDesagueT=" + idMaterialCajaDesagueT + ", idUbicacionCajaDesagueT=" + idUbicacionCajaDesagueT + ", idMaterialDesagueT=" + idMaterialDesagueT + ", idTipoDesagueT=" + idTipoDesagueT + ", idDiametroCodesaT=" + idDiametroCodesaT + ", idTipoDesechoT=" + idTipoDesechoT + ", idEntidadEjecutoraT=" + idEntidadEjecutoraT + ", idOrigenConexionFisicaT=" + idOrigenConexionFisicaT + ", idMaterialMarcoTapaT=" + idMaterialMarcoTapaT + ", idEstadoCajaDesagueT=" + idEstadoCajaDesagueT + ", flagPoseeTrampaGrasa=" + flagPoseeTrampaGrasa + ", idTipoCajaDesagueT=" + idTipoCajaDesagueT + ", flagPuntoMuestreo=" + flagPuntoMuestreo  + '}';
    }   
}   
