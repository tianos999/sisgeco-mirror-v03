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
 * @author jacosta
 */
@Entity
@Table(name = "tb_documentos_escaneados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDocumentosEscaneados.findAll", query = "SELECT t FROM TbDocumentosEscaneados t"),
    @NamedQuery(name = "TbDocumentosEscaneados.findByNumDocumento", query = "SELECT t FROM TbDocumentosEscaneados t WHERE t.numDocumento = :numDocumento"),
    @NamedQuery(name = "TbDocumentosEscaneados.findByIdTipoDocumentoT", query = "SELECT t FROM TbDocumentosEscaneados t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbDocumentosEscaneados.findByDireccionEscaneo", query = "SELECT t FROM TbDocumentosEscaneados t WHERE t.direccionEscaneo = :direccionEscaneo"),
    @NamedQuery(name = "TbDocumentosEscaneados.findByFechaSubida", query = "SELECT t FROM TbDocumentosEscaneados t WHERE t.fechaSubida = :fechaSubida"),
    @NamedQuery(name = "TbDocumentosEscaneados.findByIdOperador", query = "SELECT t FROM TbDocumentosEscaneados t WHERE t.idOperador = :idOperador")})
public class TbDocumentosEscaneados implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_documento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbDocumentosEscaneados")
    @SequenceGenerator(name="myGeneradorTbDocumentosEscaneados", sequenceName="se_documentos_escaneados",allocationSize=1)
    private Integer numDocumento;
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Column(name = "direccion_escaneo")
    private String direccionEscaneo;
    @Column(name = "fecha_subida")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSubida;
    @Column(name = "id_operador")
    private String idOperador;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne
    private TbSuministro tbSuministro;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne    
    private TbSolicitudServicio tbSolicitudServicio;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud", updatable = false, insertable = false)
    @ManyToOne
    private TbSolicitudServicioConvenio tbSolicitudServicioConvenio;

    public TbDocumentosEscaneados() {
    }

    public TbDocumentosEscaneados(Integer numDocumento) {
        this.numDocumento = numDocumento;
    }

    public Integer getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(Integer numDocumento) {
        this.numDocumento = numDocumento;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getDireccionEscaneo() {
        return direccionEscaneo;
    }

    public void setDireccionEscaneo(String direccionEscaneo) {
        this.direccionEscaneo = direccionEscaneo;
    }

    public Date getFechaSubida() {
        return fechaSubida;
    }

    public void setFechaSubida(Date fechaSubida) {
        this.fechaSubida = fechaSubida;
    }

    public String getIdOperador() {
        return idOperador;
    }

    public void setIdOperador(String idOperador) {
        this.idOperador = idOperador;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public TbSolicitudServicioConvenio getTbSolicitudServicioConvenio() {
        return tbSolicitudServicioConvenio;
    }

    public void setTbSolicitudServicioConvenio(TbSolicitudServicioConvenio tbSolicitudServicioConvenio) {
        this.tbSolicitudServicioConvenio = tbSolicitudServicioConvenio;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numDocumento != null ? numDocumento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDocumentosEscaneados)) {
            return false;
        }
        TbDocumentosEscaneados other = (TbDocumentosEscaneados) object;
        if ((this.numDocumento == null && other.numDocumento != null) || (this.numDocumento != null && !this.numDocumento.equals(other.numDocumento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbDocumentosEscaneados[ numDocumento=" + numDocumento + " ]";
    }
    
}
