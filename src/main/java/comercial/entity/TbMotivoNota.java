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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "facturacion_electronica.tb_motivo_nota")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMotivoNota.findAll", query = "SELECT t FROM TbMotivoNota t"),
    @NamedQuery(name = "TbMotivoNota.findByIdCorrMotivo", query = "SELECT t FROM TbMotivoNota t WHERE t.idCorrMotivo = :idCorrMotivo"),
    @NamedQuery(name = "TbMotivoNota.findByIdMotivoT", query = "SELECT t FROM TbMotivoNota t WHERE t.idMotivoT = :idMotivoT"),
    @NamedQuery(name = "TbMotivoNota.findByDescripcionMotivo", query = "SELECT t FROM TbMotivoNota t WHERE t.descripcionMotivo = :descripcionMotivo"),
    @NamedQuery(name = "TbMotivoNota.findByIdTipoNota", query = "SELECT t FROM TbMotivoNota t WHERE t.idTipoNota = :idTipoNota"),
    @NamedQuery(name = "TbMotivoNota.findByFlagVigente", query = "SELECT t FROM TbMotivoNota t WHERE t.flagVigente = :flagVigente")})
public class TbMotivoNota implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbMotivoNota", sequenceName = "facturacion_electronica.tb_motivo_nota_id_corr_motivo_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbMotivoNota", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "id_corr_motivo")
    private Long idCorrMotivo;
    @Basic(optional = false)
    @Column(name = "id_motivo_t")
    private String idMotivoT;
    @Basic(optional = false)
    @Column(name = "descripcion_motivo")
    private String descripcionMotivo;
    @Basic(optional = false)
    @Column(name = "id_tipo_nota")
    private String idTipoNota;
    @Basic(optional = false)
    @Column(name = "flag_vigente")
    private boolean flagVigente;

    public TbMotivoNota() {
    }

    public TbMotivoNota(Long idCorrMotivo) {
        this.idCorrMotivo = idCorrMotivo;
    }

    public TbMotivoNota(Long idCorrMotivo, String idMotivoT, String descripcionMotivo, String idTipoNota, boolean flagVigente) {
        this.idCorrMotivo = idCorrMotivo;
        this.idMotivoT = idMotivoT;
        this.descripcionMotivo = descripcionMotivo;
        this.idTipoNota = idTipoNota;
        this.flagVigente = flagVigente;
    }

    public Long getIdCorrMotivo() {
        return idCorrMotivo;
    }

    public void setIdCorrMotivo(Long idCorrMotivo) {
        this.idCorrMotivo = idCorrMotivo;
    }

    public String getIdMotivoT() {
        return idMotivoT;
    }

    public void setIdMotivoT(String idMotivoT) {
        this.idMotivoT = idMotivoT;
    }

    public String getDescripcionMotivo() {
        return descripcionMotivo;
    }

    public void setDescripcionMotivo(String descripcionMotivo) {
        this.descripcionMotivo = descripcionMotivo;
    }

    public String getIdTipoNota() {
        return idTipoNota;
    }

    public void setIdTipoNota(String idTipoNota) {
        this.idTipoNota = idTipoNota;
    }

    public boolean getFlagVigente() {
        return flagVigente;
    }

    public void setFlagVigente(boolean flagVigente) {
        this.flagVigente = flagVigente;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrMotivo != null ? idCorrMotivo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMotivoNota)) {
            return false;
        }
        TbMotivoNota other = (TbMotivoNota) object;
        if ((this.idCorrMotivo == null && other.idCorrMotivo != null) || (this.idCorrMotivo != null && !this.idCorrMotivo.equals(other.idCorrMotivo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbMotivoNota[ idCorrMotivo=" + idCorrMotivo + " ]";
    }
    
}
