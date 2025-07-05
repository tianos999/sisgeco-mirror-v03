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
@Table(name = "tb_recurso_reconsideracion_solicitante")
@NamedQueries({
    @NamedQuery(name = "TbRecursoReconsideracionSolicitante.findAll", query = "SELECT t FROM TbRecursoReconsideracionSolicitante t"),
    @NamedQuery(name = "TbRecursoReconsideracionSolicitante.findByIdCorrRecursoReconsideracion", query = "SELECT t FROM TbRecursoReconsideracionSolicitante t WHERE t.idCorrRecursoReconsideracion = :idCorrRecursoReconsideracion"),
    @NamedQuery(name = "TbRecursoReconsideracionSolicitante.findByIdTipoDocumentoT", query = "SELECT t FROM TbRecursoReconsideracionSolicitante t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbRecursoReconsideracionSolicitante.findByIdCliente", query = "SELECT t FROM TbRecursoReconsideracionSolicitante t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbRecursoReconsideracionSolicitante.findByApPaterno", query = "SELECT t FROM TbRecursoReconsideracionSolicitante t WHERE t.apPaterno = :apPaterno"),
    @NamedQuery(name = "TbRecursoReconsideracionSolicitante.findByApMaterno", query = "SELECT t FROM TbRecursoReconsideracionSolicitante t WHERE t.apMaterno = :apMaterno"),
    @NamedQuery(name = "TbRecursoReconsideracionSolicitante.findByNombres", query = "SELECT t FROM TbRecursoReconsideracionSolicitante t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbRecursoReconsideracionSolicitante.findByRazonSocial", query = "SELECT t FROM TbRecursoReconsideracionSolicitante t WHERE t.razonSocial = :razonSocial")})
public class TbRecursoReconsideracionSolicitante implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_reconsideracion")
    private Long idCorrRecursoReconsideracion;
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
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "email")
    private String email;
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion", insertable = false, updatable = false)
    @OneToOne(optional = false, fetch = FetchType.LAZY)
    private TbRecursoReconsideracion tbRecursoReconsideracion;

    public TbRecursoReconsideracionSolicitante() {
    }

    public TbRecursoReconsideracionSolicitante(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
    }

    public TbRecursoReconsideracionSolicitante(Long idCorrRecursoReconsideracion, String idTipoDocumentoT, String idCliente) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
    }

    public Long getIdCorrRecursoReconsideracion() {
        return idCorrRecursoReconsideracion;
    }

    public void setIdCorrRecursoReconsideracion(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecursoReconsideracion != null ? idCorrRecursoReconsideracion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoReconsideracionSolicitante)) {
            return false;
        }
        TbRecursoReconsideracionSolicitante other = (TbRecursoReconsideracionSolicitante) object;
        if ((this.idCorrRecursoReconsideracion == null && other.idCorrRecursoReconsideracion != null) || (this.idCorrRecursoReconsideracion != null && !this.idCorrRecursoReconsideracion.equals(other.idCorrRecursoReconsideracion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRecursoReconsideracionSolicitante[ idCorrRecursoReconsideracion=" + idCorrRecursoReconsideracion + " ]";
    }
    
}
