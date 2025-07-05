/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_recurso_apelacion_solicitante")
@NamedQueries({
    @NamedQuery(name = "TbRecursoApelacionSolicitante.findAll", query = "SELECT t FROM TbRecursoApelacionSolicitante t"),
    @NamedQuery(name = "TbRecursoApelacionSolicitante.findByIdCorrRecursoApelacion", query = "SELECT t FROM TbRecursoApelacionSolicitante t WHERE t.idCorrRecursoApelacion = :idCorrRecursoApelacion"),
    @NamedQuery(name = "TbRecursoApelacionSolicitante.findByIdTipoDocumentoT", query = "SELECT t FROM TbRecursoApelacionSolicitante t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbRecursoApelacionSolicitante.findByIdCliente", query = "SELECT t FROM TbRecursoApelacionSolicitante t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbRecursoApelacionSolicitante.findByApPaterno", query = "SELECT t FROM TbRecursoApelacionSolicitante t WHERE t.apPaterno = :apPaterno"),
    @NamedQuery(name = "TbRecursoApelacionSolicitante.findByApMaterno", query = "SELECT t FROM TbRecursoApelacionSolicitante t WHERE t.apMaterno = :apMaterno"),
    @NamedQuery(name = "TbRecursoApelacionSolicitante.findByNombres", query = "SELECT t FROM TbRecursoApelacionSolicitante t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbRecursoApelacionSolicitante.findByRazonSocial", query = "SELECT t FROM TbRecursoApelacionSolicitante t WHERE t.razonSocial = :razonSocial")})
public class TbRecursoApelacionSolicitante implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_apelacion")
    private Long idCorrRecursoApelacion;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Column(name = "ap_paterno")
    private String apPaterno;
    @Column(name = "ap_materno")
    private String apMaterno;
    @Column(name = "nombres")
    private String nombres;
    @Column(name = "razon_social")
    private String razonSocial;
    @JoinColumn(name = "id_corr_recurso_apelacion", referencedColumnName = "id_corr_recurso_apelacion", insertable = false, updatable = false)
    @OneToOne(optional = false, fetch = FetchType.LAZY)
    private TbRecursoApelacion tbRecursoApelacion;

    public TbRecursoApelacionSolicitante() {
    }

    public TbRecursoApelacionSolicitante(Long idCorrRecursoApelacion) {
        this.idCorrRecursoApelacion = idCorrRecursoApelacion;
    }

    public TbRecursoApelacionSolicitante(Long idCorrRecursoApelacion, String idTipoDocumentoT, String idCliente) {
        this.idCorrRecursoApelacion = idCorrRecursoApelacion;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
    }

    public Long getIdCorrRecursoApelacion() {
        return idCorrRecursoApelacion;
    }

    public void setIdCorrRecursoApelacion(Long idCorrRecursoApelacion) {
        this.idCorrRecursoApelacion = idCorrRecursoApelacion;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApPaterno(String apPaterno) {
        this.apPaterno = apPaterno;
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setApMaterno(String apMaterno) {
        this.apMaterno = apMaterno;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public TbRecursoApelacion getTbRecursoApelacion() {
        return tbRecursoApelacion;
    }

    public void setTbRecursoApelacion(TbRecursoApelacion tbRecursoApelacion) {
        this.tbRecursoApelacion = tbRecursoApelacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecursoApelacion != null ? idCorrRecursoApelacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoApelacionSolicitante)) {
            return false;
        }
        TbRecursoApelacionSolicitante other = (TbRecursoApelacionSolicitante) object;
        if ((this.idCorrRecursoApelacion == null && other.idCorrRecursoApelacion != null) || (this.idCorrRecursoApelacion != null && !this.idCorrRecursoApelacion.equals(other.idCorrRecursoApelacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRecursoApelacionSolicitante[ idCorrRecursoApelacion=" + idCorrRecursoApelacion + " ]";
    }
    
}
