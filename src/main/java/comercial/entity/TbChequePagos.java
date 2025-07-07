/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_cheque_pagos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbChequePagos.findAll", query = "SELECT t FROM TbChequePagos t"),
    @NamedQuery(name = "TbChequePagos.findByIdCorrCheque", query = "SELECT t FROM TbChequePagos t WHERE t.tbChequePagosPK.idCorrCheque = :idCorrCheque"),
    @NamedQuery(name = "TbChequePagos.findByNumDocumento", query = "SELECT t FROM TbChequePagos t WHERE t.tbChequePagosPK.numDocumento = :numDocumento"),
    @NamedQuery(name = "TbChequePagos.findByIdTipoDocumento", query = "SELECT t FROM TbChequePagos t WHERE t.idTipoDocumento = :idTipoDocumento")})
public class TbChequePagos implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbChequePagosPK tbChequePagosPK;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento")
    private int idTipoDocumento;
    @JoinColumn(name = "id_corr_cheque", referencedColumnName = "id_corr_cheque", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbCheque tbCheque;

    public TbChequePagos() {
    }

    public TbChequePagos(TbChequePagosPK tbChequePagosPK) {
        this.tbChequePagosPK = tbChequePagosPK;
    }

    public TbChequePagos(TbChequePagosPK tbChequePagosPK, int idTipoDocumento) {
        this.tbChequePagosPK = tbChequePagosPK;
        this.idTipoDocumento = idTipoDocumento;
    }

    public TbChequePagos(long idCorrCheque, long numDocumento) {
        this.tbChequePagosPK = new TbChequePagosPK(idCorrCheque, numDocumento);
    }

    public TbChequePagosPK getTbChequePagosPK() {
        return tbChequePagosPK;
    }

    public void setTbChequePagosPK(TbChequePagosPK tbChequePagosPK) {
        this.tbChequePagosPK = tbChequePagosPK;
    }

    public int getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(int idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public TbCheque getTbCheque() {
        return tbCheque;
    }

    public void setTbCheque(TbCheque tbCheque) {
        this.tbCheque = tbCheque;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbChequePagosPK != null ? tbChequePagosPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbChequePagos)) {
            return false;
        }
        TbChequePagos other = (TbChequePagos) object;
        if ((this.tbChequePagosPK == null && other.tbChequePagosPK != null) || (this.tbChequePagosPK != null && !this.tbChequePagosPK.equals(other.tbChequePagosPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbChequePagos[ tbChequePagosPK=" + tbChequePagosPK + " ]";
    }
    
}
