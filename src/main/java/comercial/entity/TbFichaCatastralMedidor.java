/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
@Table(name = "tb_ficha_catastral_medidor")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastralMedidor.findAll", query = "SELECT t FROM TbFichaCatastralMedidor t"),
    @NamedQuery(name = "TbFichaCatastralMedidor.findByIdCorrFicha", query = "SELECT t FROM TbFichaCatastralMedidor t WHERE t.idCorrFicha = :idCorrFicha"),
    @NamedQuery(name = "TbFichaCatastralMedidor.findByIdMedidor", query = "SELECT t FROM TbFichaCatastralMedidor t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbFichaCatastralMedidor.findByIdDiametroMedidorT", query = "SELECT t FROM TbFichaCatastralMedidor t WHERE t.idDiametroMedidorT = :idDiametroMedidorT"),
    @NamedQuery(name = "TbFichaCatastralMedidor.findByIdEstadoConservacionT", query = "SELECT t FROM TbFichaCatastralMedidor t WHERE t.idEstadoConservacionT = :idEstadoConservacionT"),
    @NamedQuery(name = "TbFichaCatastralMedidor.findByIdMarca", query = "SELECT t FROM TbFichaCatastralMedidor t WHERE t.idMarca = :idMarca"),
    @NamedQuery(name = "TbFichaCatastralMedidor.findByIdLlavesPasoT", query = "SELECT t FROM TbFichaCatastralMedidor t WHERE t.idLlavesPasoT = :idLlavesPasoT"),
    @NamedQuery(name = "TbFichaCatastralMedidor.findByIdSeguridadMedidorT", query = "SELECT t FROM TbFichaCatastralMedidor t WHERE t.idSeguridadMedidorT = :idSeguridadMedidorT"),
    @NamedQuery(name = "TbFichaCatastralMedidor.findByIdPosicionMedidorT", query = "SELECT t FROM TbFichaCatastralMedidor t WHERE t.idPosicionMedidorT = :idPosicionMedidorT"),
    @NamedQuery(name = "TbFichaCatastralMedidor.findByLecturaMedidor", query = "SELECT t FROM TbFichaCatastralMedidor t WHERE t.lecturaMedidor = :lecturaMedidor")})
public class TbFichaCatastralMedidor implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ficha")
    private Long idCorrFicha;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Basic(optional = false)
    @Column(name = "id_diametro_medidor_t")
    private String idDiametroMedidorT;
    @Basic(optional = false)
    @Column(name = "id_estado_conservacion_t")
    private String idEstadoConservacionT;
    @Basic(optional = false)
    @Column(name = "id_marca")
    private String idMarca;
    @Basic(optional = false)
    @Column(name = "id_llaves_paso_t")
    private String idLlavesPasoT;
    @Basic(optional = false)
    @Column(name = "id_seguridad_medidor_t")
    private String idSeguridadMedidorT;
    @Basic(optional = false)
    @Column(name = "id_posicion_medidor_t")
    private String idPosicionMedidorT;
    @Column(name = "lectura_medidor")
    private Integer lecturaMedidor;
    @Column(name="flag_numero_medidor_ilegible")
    private Boolean flagNumeroMedidorIlegible;
    @Column(name="flag_lectura_ilegible")
    private Boolean flagLecturaIlegible;
    @Column(name="flag_tiene_medidor")
    private Boolean flagTieneMedidor;
    @JoinColumn(name = "id_corr_ficha", referencedColumnName = "id_corr_ficha", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFichaCatastral tbFichaCatastral;

    public TbFichaCatastralMedidor() {
    }

    public TbFichaCatastralMedidor(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public TbFichaCatastralMedidor(Long idCorrFicha, String idMedidor, String idDiametroMedidorT, String idEstadoConservacionT, String idMarca, String idLlavesPasoT, String idSeguridadMedidorT, String idPosicionMedidorT, Integer lecturaMedidor) {
        this.idCorrFicha = idCorrFicha;
        this.idMedidor = idMedidor;
        this.idDiametroMedidorT = idDiametroMedidorT;
        this.idEstadoConservacionT = idEstadoConservacionT;
        this.idMarca = idMarca;
        this.idLlavesPasoT = idLlavesPasoT;
        this.idSeguridadMedidorT = idSeguridadMedidorT;
        this.idPosicionMedidorT = idPosicionMedidorT;
        this.lecturaMedidor = lecturaMedidor;
    }

    public Long getIdCorrFicha() {
        return idCorrFicha;
    }

    public void setIdCorrFicha(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdDiametroMedidorT() {
        return idDiametroMedidorT;
    }

    public void setIdDiametroMedidorT(String idDiametroMedidorT) {
        this.idDiametroMedidorT = idDiametroMedidorT;
    }

    public String getIdEstadoConservacionT() {
        return idEstadoConservacionT;
    }

    public void setIdEstadoConservacionT(String idEstadoConservacionT) {
        this.idEstadoConservacionT = idEstadoConservacionT;
    }

    public String getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(String idMarca) {
        this.idMarca = idMarca;
    }

    public String getIdLlavesPasoT() {
        return idLlavesPasoT;
    }

    public void setIdLlavesPasoT(String idLlavesPasoT) {
        this.idLlavesPasoT = idLlavesPasoT;
    }

    public String getIdSeguridadMedidorT() {
        return idSeguridadMedidorT;
    }

    public void setIdSeguridadMedidorT(String idSeguridadMedidorT) {
        this.idSeguridadMedidorT = idSeguridadMedidorT;
    }

    public String getIdPosicionMedidorT() {
        return idPosicionMedidorT;
    }

    public void setIdPosicionMedidorT(String idPosicionMedidorT) {
        this.idPosicionMedidorT = idPosicionMedidorT;
    }

    public Integer getLecturaMedidor() {
        return lecturaMedidor;
    }

    public void setLecturaMedidor(Integer lecturaMedidor) {
        this.lecturaMedidor = lecturaMedidor;
    }

    public Boolean getFlagNumeroMedidorIlegible() {
        return flagNumeroMedidorIlegible;
    }

    public void setFlagNumeroMedidorIlegible(Boolean flagNumeroMedidorIlegible) {
        this.flagNumeroMedidorIlegible = flagNumeroMedidorIlegible;
    }

    public Boolean getFlagLecturaIlegible() {
        return flagLecturaIlegible;
    }

    public void setFlagLecturaIlegible(Boolean flagLecturaIlegible) {
        this.flagLecturaIlegible = flagLecturaIlegible;
    }

    public Boolean getFlagTieneMedidor() {
        return flagTieneMedidor;
    }

    public void setFlagTieneMedidor(Boolean flagTieneMedidor) {
        this.flagTieneMedidor = flagTieneMedidor;
    }

    public TbFichaCatastral getTbFichaCatastral() {
        return tbFichaCatastral;
    }

    public void setTbFichaCatastral(TbFichaCatastral tbFichaCatastral) {
        this.tbFichaCatastral = tbFichaCatastral;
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
        if (!(object instanceof TbFichaCatastralMedidor)) {
            return false;
        }
        TbFichaCatastralMedidor other = (TbFichaCatastralMedidor) object;
        if ((this.idCorrFicha == null && other.idCorrFicha != null) || (this.idCorrFicha != null && !this.idCorrFicha.equals(other.idCorrFicha))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbFichaCatastralMedidor{" + "idCorrFicha=" + idCorrFicha + ", idMedidor=" + idMedidor + ", idDiametroMedidorT=" + idDiametroMedidorT + ", idEstadoConservacionT=" + idEstadoConservacionT + ", idMarca=" + idMarca + ", idLlavesPasoT=" + idLlavesPasoT + ", idSeguridadMedidorT=" + idSeguridadMedidorT + ", idPosicionMedidorT=" + idPosicionMedidorT + ", lecturaMedidor=" + lecturaMedidor + ", flagNumeroMedidorIlegible=" + flagNumeroMedidorIlegible + ", flagLecturaIlegible=" + flagLecturaIlegible + ", flagTieneMedidor=" + flagTieneMedidor + ", tbFichaCatastral=" + tbFichaCatastral + '}';
    }

   
    
}
