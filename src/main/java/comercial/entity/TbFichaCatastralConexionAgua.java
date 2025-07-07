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
@Table(name = "tb_ficha_catastral_conexion_agua")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findAll", query = "SELECT t FROM TbFichaCatastralConexionAgua t"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdCorrFicha", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idCorrFicha = :idCorrFicha"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdSituacionConaguaT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idSituacionConaguaT = :idSituacionConaguaT"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdDiametroConaguaT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idDiametroConaguaT = :idDiametroConaguaT"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdMaterialConaguaT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idMaterialConaguaT = :idMaterialConaguaT"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdMarcoTapaT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idMarcoTapaT = :idMarcoTapaT"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdUbicacionCajaAguaT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idUbicacionCajaAguaT = :idUbicacionCajaAguaT"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdMaterialCajaAguaT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idMaterialCajaAguaT = :idMaterialCajaAguaT"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdMaterialMarcoTapaT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idMaterialMarcoTapaT = :idMaterialMarcoTapaT"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdEstadoMarcoTapaT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idEstadoMarcoTapaT = :idEstadoMarcoTapaT"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdExistenFugasT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idExistenFugasT = :idExistenFugasT"),
    @NamedQuery(name = "TbFichaCatastralConexionAgua.findByIdNivelPresionT", query = "SELECT t FROM TbFichaCatastralConexionAgua t WHERE t.idNivelPresionT = :idNivelPresionT")})
public class TbFichaCatastralConexionAgua implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ficha")
    private Long idCorrFicha;
    @Basic(optional = false)
    @Column(name = "id_situacion_conagua_t")
    private String idSituacionConaguaT;
    @Basic(optional = false)
    @Column(name = "id_diametro_conagua_t")
    private String idDiametroConaguaT;
    @Basic(optional = false)
    @Column(name = "id_material_conagua_t")
    private String idMaterialConaguaT;
    @Basic(optional = false)
    @Column(name = "id_marco_tapa_t")
    private String idMarcoTapaT;
    @Basic(optional = false)
    @Column(name = "id_ubicacion_caja_agua_t")
    private String idUbicacionCajaAguaT;
    @Column(name = "id_material_caja_agua_t")
    private String idMaterialCajaAguaT;
    @Column(name = "id_material_marco_tapa_t")
    private String idMaterialMarcoTapaT;
    @Column(name = "id_estado_marco_tapa_t")
    private String idEstadoMarcoTapaT;
    @Basic(optional = false)
    @Column(name = "id_existen_fugas_t")
    private String idExistenFugasT;
    @Basic(optional = false)
    @Column(name = "id_nivel_presion_t")
    private String idNivelPresionT;
    @JoinColumn(name = "id_corr_ficha", referencedColumnName = "id_corr_ficha", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFichaCatastral tbFichaCatastral;
    @Column(name = "distancia_extremo_izq_caja")
    private BigDecimal distanciaExtremoIzqCaja;
    @Column(name = "distancia_frontera_caja")
    private BigDecimal distanciaFronteraCaja;
    @Column(name = "id_situacion_caja_agua_t")
    private String idSituacionCajaAguaT;
    @Column(name = "id_estado_caja_agua_t")
    private String idEstadoCajaAguaT;
    @Column(name = "flag_caja_visible")
    private Boolean flagCajaVisible;

    public TbFichaCatastralConexionAgua() {
    }

    public TbFichaCatastralConexionAgua(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public TbFichaCatastralConexionAgua(Long idCorrFicha, String idSituacionConaguaT, String idDiametroConaguaT, String idMaterialConaguaT, String idMarcoTapaT, String idUbicacionCajaAguaT, String idExistenFugasT, String idNivelPresionT) {
        this.idCorrFicha = idCorrFicha;
        this.idSituacionConaguaT = idSituacionConaguaT;
        this.idDiametroConaguaT = idDiametroConaguaT;
        this.idMaterialConaguaT = idMaterialConaguaT;
        this.idMarcoTapaT = idMarcoTapaT;
        this.idUbicacionCajaAguaT = idUbicacionCajaAguaT;
        this.idExistenFugasT = idExistenFugasT;
        this.idNivelPresionT = idNivelPresionT;
    }

    public Long getIdCorrFicha() {
        return idCorrFicha;
    }

    public void setIdCorrFicha(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public String getIdSituacionConaguaT() {
        return idSituacionConaguaT;
    }

    public void setIdSituacionConaguaT(String idSituacionConaguaT) {
        this.idSituacionConaguaT = idSituacionConaguaT;
    }

    public String getIdDiametroConaguaT() {
        return idDiametroConaguaT;
    }

    public void setIdDiametroConaguaT(String idDiametroConaguaT) {
        this.idDiametroConaguaT = idDiametroConaguaT;
    }

    public String getIdMaterialConaguaT() {
        return idMaterialConaguaT;
    }

    public void setIdMaterialConaguaT(String idMaterialConaguaT) {
        this.idMaterialConaguaT = idMaterialConaguaT;
    }

    public String getIdMarcoTapaT() {
        return idMarcoTapaT;
    }

    public void setIdMarcoTapaT(String idMarcoTapaT) {
        this.idMarcoTapaT = idMarcoTapaT;
    }

    public String getIdUbicacionCajaAguaT() {
        return idUbicacionCajaAguaT;
    }

    public void setIdUbicacionCajaAguaT(String idUbicacionCajaAguaT) {
        this.idUbicacionCajaAguaT = idUbicacionCajaAguaT;
    }

    public String getIdMaterialCajaAguaT() {
        return idMaterialCajaAguaT;
    }

    public void setIdMaterialCajaAguaT(String idMaterialCajaAguaT) {
        this.idMaterialCajaAguaT = idMaterialCajaAguaT;
    }

    public String getIdMaterialMarcoTapaT() {
        return idMaterialMarcoTapaT;
    }

    public void setIdMaterialMarcoTapaT(String idMaterialMarcoTapaT) {
        this.idMaterialMarcoTapaT = idMaterialMarcoTapaT;
    }

    public String getIdEstadoMarcoTapaT() {
        return idEstadoMarcoTapaT;
    }

    public void setIdEstadoMarcoTapaT(String idEstadoMarcoTapaT) {
        this.idEstadoMarcoTapaT = idEstadoMarcoTapaT;
    }

    public String getIdExistenFugasT() {
        return idExistenFugasT;
    }

    public void setIdExistenFugasT(String idExistenFugasT) {
        this.idExistenFugasT = idExistenFugasT;
    }

    public String getIdNivelPresionT() {
        return idNivelPresionT;
    }

    public void setIdNivelPresionT(String idNivelPresionT) {
        this.idNivelPresionT = idNivelPresionT;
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

    public String getIdSituacionCajaAguaT() {
        return idSituacionCajaAguaT;
    }

    public void setIdSituacionCajaAguaT(String idSituacionCajaAguaT) {
        this.idSituacionCajaAguaT = idSituacionCajaAguaT;
    }

    public String getIdEstadoCajaAguaT() {
        return idEstadoCajaAguaT;
    }

    public void setIdEstadoCajaAguaT(String idEstadoCajaAguaT) {
        this.idEstadoCajaAguaT = idEstadoCajaAguaT;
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
        if (!(object instanceof TbFichaCatastralConexionAgua)) {
            return false;
        }
        TbFichaCatastralConexionAgua other = (TbFichaCatastralConexionAgua) object;
        if ((this.idCorrFicha == null && other.idCorrFicha != null) || (this.idCorrFicha != null && !this.idCorrFicha.equals(other.idCorrFicha))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgecopruebas.TbFichaCatastralConexionAgua[ idCorrFicha=" + idCorrFicha + " ]";
    }
    
}
