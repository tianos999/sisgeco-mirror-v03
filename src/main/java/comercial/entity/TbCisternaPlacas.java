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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_cisterna_placas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCisternaPlacas.findAll", query = "SELECT t FROM TbCisternaPlacas t"),
    @NamedQuery(name = "TbCisternaPlacas.findByIdCorrCisternaPlaca", query = "SELECT t FROM TbCisternaPlacas t WHERE t.idCorrCisternaPlaca = :idCorrCisternaPlaca"),
    @NamedQuery(name = "TbCisternaPlacas.findByNumeroPlaca", query = "SELECT t FROM TbCisternaPlacas t WHERE t.numeroPlaca = :numeroPlaca")})
public class TbCisternaPlacas implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_cisterna_placa")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCisternaPlacas")
    @SequenceGenerator(name = "myGeneradorTbCisternaPlacas", sequenceName = "tb_cisterna_placas_id_corr_cisterna_placa_seq", allocationSize = 1)
    private Long idCorrCisternaPlaca;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_medio_despacho_t")
    private String idTipoMedioDespachoT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 15)
    @Column(name = "numero_placa")
    private String numeroPlaca;
    @Column(name = "tarjeta_propiedad")
    private String tarjetaPropiedad;
    @Column(name = "num_certificado_desinfeccion")
    private String numCertificadoDesinfeccion;
    @Column(name = "fecha_emision_certificado")
    @Temporal(TemporalType.DATE)
    private Date fechaEmisionCertificado;
    @Column(name = "fecha_caducidad_certificado")
    @Temporal(TemporalType.DATE)
    private Date fechaCaducidadCertificado;
    @Column(name = "num_autorizacion_sanitaria")
    private String numAutorizacionSanitaria;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_usuario_actualizacion")
    private String idUsuarioActualizacion;
    @Column(name = "fecha_actualizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
    

    public TbCisternaPlacas() {
    }

    public TbCisternaPlacas(Long idCorrCisternaPlaca) {
        this.idCorrCisternaPlaca = idCorrCisternaPlaca;
    }

    public TbCisternaPlacas(Long idCorrCisternaPlaca, String numeroPlaca) {
        this.idCorrCisternaPlaca = idCorrCisternaPlaca;
        this.numeroPlaca = numeroPlaca;
    }

    public Long getIdCorrCisternaPlaca() {
        return idCorrCisternaPlaca;
    }

    public void setIdCorrCisternaPlaca(Long idCorrCisternaPlaca) {
        this.idCorrCisternaPlaca = idCorrCisternaPlaca;
    }

    public String getNumeroPlaca() {
        return numeroPlaca;
    }

    public void setNumeroPlaca(String numeroPlaca) {
        this.numeroPlaca = numeroPlaca;
    }

    public String getIdTipoMedioDespachoT() {
        return idTipoMedioDespachoT;
    }

    public void setIdTipoMedioDespachoT(String idTipoMedioDespachoT) {
        this.idTipoMedioDespachoT = idTipoMedioDespachoT;
    }

    public String getTarjetaPropiedad() {
        return tarjetaPropiedad;
    }

    public void setTarjetaPropiedad(String tarjetaPropiedad) {
        this.tarjetaPropiedad = tarjetaPropiedad;
    }

    public String getNumCertificadoDesinfeccion() {
        return numCertificadoDesinfeccion;
    }

    public void setNumCertificadoDesinfeccion(String numCertificadoDesinfeccion) {
        this.numCertificadoDesinfeccion = numCertificadoDesinfeccion;
    }

    public Date getFechaEmisionCertificado() {
        return fechaEmisionCertificado;
    }

    public void setFechaEmisionCertificado(Date fechaEmisionCertificado) {
        this.fechaEmisionCertificado = fechaEmisionCertificado;
    }

    public Date getFechaCaducidadCertificado() {
        return fechaCaducidadCertificado;
    }

    public void setFechaCaducidadCertificado(Date fechaCaducidadCertificado) {
        this.fechaCaducidadCertificado = fechaCaducidadCertificado;
    }

    public String getNumAutorizacionSanitaria() {
        return numAutorizacionSanitaria;
    }

    public void setNumAutorizacionSanitaria(String numAutorizacionSanitaria) {
        this.numAutorizacionSanitaria = numAutorizacionSanitaria;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioActualizacion() {
        return idUsuarioActualizacion;
    }

    public void setIdUsuarioActualizacion(String idUsuarioActualizacion) {
        this.idUsuarioActualizacion = idUsuarioActualizacion;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCisternaPlaca != null ? idCorrCisternaPlaca.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCisternaPlacas)) {
            return false;
        }
        TbCisternaPlacas other = (TbCisternaPlacas) object;
        if ((this.idCorrCisternaPlaca == null && other.idCorrCisternaPlaca != null) || (this.idCorrCisternaPlaca != null && !this.idCorrCisternaPlaca.equals(other.idCorrCisternaPlaca))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCisternaPlacas[ idCorrCisternaPlaca=" + idCorrCisternaPlaca + " ]";
    }
    
}
