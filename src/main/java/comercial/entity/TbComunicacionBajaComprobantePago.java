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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_comunicacion_baja_comprobante_pago")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbComunicacionBajaComprobantePago.findAll", query = "SELECT t FROM TbComunicacionBajaComprobantePago t"),
    @NamedQuery(name = "TbComunicacionBajaComprobantePago.findByIdCorrComunicacionBaja", query = "SELECT t FROM TbComunicacionBajaComprobantePago t WHERE t.idCorrComunicacionBaja = :idCorrComunicacionBaja"),
    @NamedQuery(name = "TbComunicacionBajaComprobantePago.findByFechaEmisionDocumentoDadoBaja", query = "SELECT t FROM TbComunicacionBajaComprobantePago t WHERE t.fechaEmisionDocumentoDadoBaja = :fechaEmisionDocumentoDadoBaja"),
    @NamedQuery(name = "TbComunicacionBajaComprobantePago.findByFechaComunicacionBaja", query = "SELECT t FROM TbComunicacionBajaComprobantePago t WHERE t.fechaComunicacionBaja = :fechaComunicacionBaja"),
    @NamedQuery(name = "TbComunicacionBajaComprobantePago.findByIdTipoComprobanteT", query = "SELECT t FROM TbComunicacionBajaComprobantePago t WHERE t.idTipoComprobanteT = :idTipoComprobanteT"),
    @NamedQuery(name = "TbComunicacionBajaComprobantePago.findByReccolSerie", query = "SELECT t FROM TbComunicacionBajaComprobantePago t WHERE t.reccolSerie = :reccolSerie"),
    @NamedQuery(name = "TbComunicacionBajaComprobantePago.findByReccolCodigo", query = "SELECT t FROM TbComunicacionBajaComprobantePago t WHERE t.reccolCodigo = :reccolCodigo"),
    @NamedQuery(name = "TbComunicacionBajaComprobantePago.findByDescripcionMotivoBaja", query = "SELECT t FROM TbComunicacionBajaComprobantePago t WHERE t.descripcionMotivoBaja = :descripcionMotivoBaja"),
    @NamedQuery(name = "TbComunicacionBajaComprobantePago.findByFlagValidadoSunat", query = "SELECT t FROM TbComunicacionBajaComprobantePago t WHERE t.flagValidadoSunat = :flagValidadoSunat")})
public class TbComunicacionBajaComprobantePago implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbComunicacionBajaComprobantePago", sequenceName = "facturacion_electronica.tb_comunicacion_baja_comprobante__id_corr_comunicacion_baja_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbComunicacionBajaComprobantePago", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "id_corr_comunicacion_baja")
    private Long idCorrComunicacionBaja;
    @Basic(optional = false)
    @Column(name = "fecha_emision_documento_dado_baja")
    @Temporal(TemporalType.DATE)
    private Date fechaEmisionDocumentoDadoBaja;
    @Basic(optional = false)
    @Column(name = "fecha_comunicacion_baja")
    @Temporal(TemporalType.DATE)
    private Date fechaComunicacionBaja;
    @Basic(optional = false)
    @Column(name = "id_tipo_comprobante_t")
    private String idTipoComprobanteT;
    @Basic(optional = false)
    @Column(name = "reccol_serie")
    private String reccolSerie;
    @Basic(optional = false)
    @Column(name = "reccol_codigo")
    private String reccolCodigo;
    @Basic(optional = false)
    @Column(name = "descripcion_motivo_baja")
    private String descripcionMotivoBaja;
    @Basic(optional = false)
    @Column(name = "flag_validado_sunat")
    private boolean flagValidadoSunat;
    @JoinColumn(name = "id_corr_comprobante", referencedColumnName = "id_corr_comprobante")
    @ManyToOne(optional = false)
    private TbComprobantePago tbComprobantePago;

    public TbComunicacionBajaComprobantePago() {
    }

    public TbComunicacionBajaComprobantePago(Long idCorrComunicacionBaja) {
        this.idCorrComunicacionBaja = idCorrComunicacionBaja;
    }

    public TbComunicacionBajaComprobantePago(Long idCorrComunicacionBaja, Date fechaEmisionDocumentoDadoBaja, Date fechaComunicacionBaja, String idTipoComprobanteT, String reccolSerie, String reccolCodigo, String descripcionMotivoBaja, boolean flagValidadoSunat) {
        this.idCorrComunicacionBaja = idCorrComunicacionBaja;
        this.fechaEmisionDocumentoDadoBaja = fechaEmisionDocumentoDadoBaja;
        this.fechaComunicacionBaja = fechaComunicacionBaja;
        this.idTipoComprobanteT = idTipoComprobanteT;
        this.reccolSerie = reccolSerie;
        this.reccolCodigo = reccolCodigo;
        this.descripcionMotivoBaja = descripcionMotivoBaja;
        this.flagValidadoSunat = flagValidadoSunat;
    }

    public Long getIdCorrComunicacionBaja() {
        return idCorrComunicacionBaja;
    }

    public void setIdCorrComunicacionBaja(Long idCorrComunicacionBaja) {
        this.idCorrComunicacionBaja = idCorrComunicacionBaja;
    }

    public Date getFechaEmisionDocumentoDadoBaja() {
        return fechaEmisionDocumentoDadoBaja;
    }

    public void setFechaEmisionDocumentoDadoBaja(Date fechaEmisionDocumentoDadoBaja) {
        this.fechaEmisionDocumentoDadoBaja = fechaEmisionDocumentoDadoBaja;
    }

    public Date getFechaComunicacionBaja() {
        return fechaComunicacionBaja;
    }

    public void setFechaComunicacionBaja(Date fechaComunicacionBaja) {
        this.fechaComunicacionBaja = fechaComunicacionBaja;
    }

    public String getIdTipoComprobanteT() {
        return idTipoComprobanteT;
    }

    public void setIdTipoComprobanteT(String idTipoComprobanteT) {
        this.idTipoComprobanteT = idTipoComprobanteT;
    }

    public String getReccolSerie() {
        return reccolSerie;
    }

    public void setReccolSerie(String reccolSerie) {
        this.reccolSerie = reccolSerie;
    }

    public String getReccolCodigo() {
        return reccolCodigo;
    }

    public void setReccolCodigo(String reccolCodigo) {
        this.reccolCodigo = reccolCodigo;
    }

    public String getDescripcionMotivoBaja() {
        return descripcionMotivoBaja;
    }

    public void setDescripcionMotivoBaja(String descripcionMotivoBaja) {
        this.descripcionMotivoBaja = descripcionMotivoBaja;
    }
    
    public boolean getFlagValidadoSunat() {
        return flagValidadoSunat;
    }

    public void setFlagValidadoSunat(boolean flagValidadoSunat) {
        this.flagValidadoSunat = flagValidadoSunat;
    }
    
    public TbComprobantePago getTbComprobantePago() {
        return tbComprobantePago;
    }

    public void setTbComprobantePago(TbComprobantePago tbComprobantePago) {
        this.tbComprobantePago = tbComprobantePago;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrComunicacionBaja != null ? idCorrComunicacionBaja.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbComunicacionBajaComprobantePago)) {
            return false;
        }
        TbComunicacionBajaComprobantePago other = (TbComunicacionBajaComprobantePago) object;
        if ((this.idCorrComunicacionBaja == null && other.idCorrComunicacionBaja != null) || (this.idCorrComunicacionBaja != null && !this.idCorrComunicacionBaja.equals(other.idCorrComunicacionBaja))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbComunicacionBajaComprobantePago[ idCorrComunicacionBaja=" + idCorrComunicacionBaja + " ]";
    }
    
}
