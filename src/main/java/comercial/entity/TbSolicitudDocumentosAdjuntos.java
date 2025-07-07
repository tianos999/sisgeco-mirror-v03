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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_solicitud_documentos_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudDocumentosAdjuntos.findAll", query = "SELECT t FROM TbSolicitudDocumentosAdjuntos t"),
    @NamedQuery(name = "TbSolicitudDocumentosAdjuntos.findByIdCorrTbSolicitudDocumentosAdjuntos", query = "SELECT t FROM TbSolicitudDocumentosAdjuntos t WHERE t.idCorrTbSolicitudDocumentosAdjuntos = :idCorrTbSolicitudDocumentosAdjuntos"),
    @NamedQuery(name = "TbSolicitudDocumentosAdjuntos.findByIdSolicitudTipoDocumentoT", query = "SELECT t FROM TbSolicitudDocumentosAdjuntos t WHERE t.idSolicitudTipoDocumentoT = :idSolicitudTipoDocumentoT"),
    @NamedQuery(name = "TbSolicitudDocumentosAdjuntos.findByNumeroDocumento", query = "SELECT t FROM TbSolicitudDocumentosAdjuntos t WHERE t.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "TbSolicitudDocumentosAdjuntos.findByLugar", query = "SELECT t FROM TbSolicitudDocumentosAdjuntos t WHERE t.lugar = :lugar"),
    @NamedQuery(name = "TbSolicitudDocumentosAdjuntos.findByFecha", query = "SELECT t FROM TbSolicitudDocumentosAdjuntos t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbSolicitudDocumentosAdjuntos.findByFlagRecibido", query = "SELECT t FROM TbSolicitudDocumentosAdjuntos t WHERE t.flagRecibido = :flagRecibido")})
public class TbSolicitudDocumentosAdjuntos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_corr_tb_solicitud_documentos_adjuntos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSolicitudDocumentosAdjuntos")
    @SequenceGenerator(name = "myGeneradorTbSolicitudDocumentosAdjuntos", sequenceName = "tb_solicitud_documentos_adjun_id_corr_tb_solicitud_document_seq", allocationSize = 1)
    private Long idCorrTbSolicitudDocumentosAdjuntos;
    //@Basic(optional = false)
    @Column(name = "id_solicitud_tipo_documento_t")
    private String idSolicitudTipoDocumentoT;
    //@Basic(optional = false)
    @Column(name = "numero_documento")
    private String numeroDocumento;
    @Column(name = "lugar")
    private String lugar;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "flag_recibido")
    private Boolean flagRecibido;
    @Column(name = "especificar_dato")
    private String especifiqueDato;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbSolicitudServicio tbSolicitudServicio;

    public TbSolicitudDocumentosAdjuntos() {
    }

    public TbSolicitudDocumentosAdjuntos(Long idCorrTbSolicitudDocumentosAdjuntos) {
        this.idCorrTbSolicitudDocumentosAdjuntos = idCorrTbSolicitudDocumentosAdjuntos;
    }

    public TbSolicitudDocumentosAdjuntos(Long idCorrTbSolicitudDocumentosAdjuntos, String idSolicitudTipoDocumentoT, String numeroDocumento, String lugar, Date fecha, Boolean flagRecibido) {
        this.idCorrTbSolicitudDocumentosAdjuntos = idCorrTbSolicitudDocumentosAdjuntos;
        this.idSolicitudTipoDocumentoT = idSolicitudTipoDocumentoT;
        this.numeroDocumento = numeroDocumento;
        this.lugar = lugar;
        this.fecha = fecha;
        this.flagRecibido = flagRecibido;
    }

    public Long getIdCorrTbSolicitudDocumentosAdjuntos() {
        return idCorrTbSolicitudDocumentosAdjuntos;
    }

    public void setIdCorrTbSolicitudDocumentosAdjuntos(Long idCorrTbSolicitudDocumentosAdjuntos) {
        this.idCorrTbSolicitudDocumentosAdjuntos = idCorrTbSolicitudDocumentosAdjuntos;
    }

    public String getIdSolicitudTipoDocumentoT() {
        return idSolicitudTipoDocumentoT;
    }

    public void setIdSolicitudTipoDocumentoT(String idSolicitudTipoDocumentoT) {
        this.idSolicitudTipoDocumentoT = idSolicitudTipoDocumentoT;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Boolean isFlagRecibido() {
        return flagRecibido;
    }

    public void setFlagRecibido(Boolean flagRecibido) {
        this.flagRecibido = flagRecibido;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public String getEspecifiqueDato() {
        return especifiqueDato;
    }

    public void setEspecifiqueDato(String especifiqueDato) {
        this.especifiqueDato = especifiqueDato;
    }
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbSolicitudDocumentosAdjuntos != null ? idCorrTbSolicitudDocumentosAdjuntos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudDocumentosAdjuntos)) {
            return false;
        }
        TbSolicitudDocumentosAdjuntos other = (TbSolicitudDocumentosAdjuntos) object;
        if ((this.idCorrTbSolicitudDocumentosAdjuntos == null && other.idCorrTbSolicitudDocumentosAdjuntos != null) || (this.idCorrTbSolicitudDocumentosAdjuntos != null && !this.idCorrTbSolicitudDocumentosAdjuntos.equals(other.idCorrTbSolicitudDocumentosAdjuntos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSolicitudDocumentosAdjuntos[ idCorrTbSolicitudDocumentosAdjuntos=" + idCorrTbSolicitudDocumentosAdjuntos + " ]";
    }
    
}
