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
@Table(name = "tb_ficha_catastral_suministro")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastralSuministro.findAll", query = "SELECT t FROM TbFichaCatastralSuministro t"),
    @NamedQuery(name = "TbFichaCatastralSuministro.findByIdCorrFicha", query = "SELECT t FROM TbFichaCatastralSuministro t WHERE t.idCorrFicha = :idCorrFicha"),
    @NamedQuery(name = "TbFichaCatastralSuministro.findByIdTipoSuministroT", query = "SELECT t FROM TbFichaCatastralSuministro t WHERE t.idTipoSuministroT = :idTipoSuministroT"),
    @NamedQuery(name = "TbFichaCatastralSuministro.findByIdTipoServicioT", query = "SELECT t FROM TbFichaCatastralSuministro t WHERE t.idTipoServicioT = :idTipoServicioT"),
    @NamedQuery(name = "TbFichaCatastralSuministro.findByIdCorrCategoriaPrincipal", query = "SELECT t FROM TbFichaCatastralSuministro t WHERE t.idCorrCategoriaPrincipal = :idCorrCategoriaPrincipal")})
public class TbFichaCatastralSuministro implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ficha")
    private Long idCorrFicha;
    @Column(name = "id_tipo_suministro_t")
    private String idTipoSuministroT;
    @Column(name = "id_tipo_servicio_t")
    private String idTipoServicioT;
    @Column(name = "id_corr_categoria_principal")
    private Integer idCorrCategoriaPrincipal;
    @JoinColumn(name = "id_corr_ficha", referencedColumnName = "id_corr_ficha", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFichaCatastral tbFichaCatastral;

    public TbFichaCatastralSuministro() {
    }

    public TbFichaCatastralSuministro(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public TbFichaCatastralSuministro(Long idCorrFicha, String idTipoSuministroT, String idTipoServicioT, int idCorrCategoriaPrincipal) {
        this.idCorrFicha = idCorrFicha;
        this.idTipoSuministroT = idTipoSuministroT;
        this.idTipoServicioT = idTipoServicioT;
        this.idCorrCategoriaPrincipal = idCorrCategoriaPrincipal;
    }

    public Long getIdCorrFicha() {
        return idCorrFicha;
    }

    public void setIdCorrFicha(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public String getIdTipoSuministroT() {
        return idTipoSuministroT;
    }

    public void setIdTipoSuministroT(String idTipoSuministroT) {
        this.idTipoSuministroT = idTipoSuministroT;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public Integer getIdCorrCategoriaPrincipal() {
        return idCorrCategoriaPrincipal;
    }

    public void setIdCorrCategoriaPrincipal(Integer idCorrCategoriaPrincipal) {
        this.idCorrCategoriaPrincipal = idCorrCategoriaPrincipal;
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
        if (!(object instanceof TbFichaCatastralSuministro)) {
            return false;
        }
        TbFichaCatastralSuministro other = (TbFichaCatastralSuministro) object;
        if ((this.idCorrFicha == null && other.idCorrFicha != null) || (this.idCorrFicha != null && !this.idCorrFicha.equals(other.idCorrFicha))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbFichaCatastralSuministro{" + "idCorrFicha=" + idCorrFicha + ", idTipoSuministroT=" + idTipoSuministroT + ", idTipoServicioT=" + idTipoServicioT + ", idCorrCategoriaPrincipal=" + idCorrCategoriaPrincipal + ", tbFichaCatastral=" + tbFichaCatastral + '}';
    }

   
    
}
