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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_codigo_qr_visanet")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCodigoQrVisanet.findAll", query = "SELECT t FROM TbCodigoQrVisanet t"),
    @NamedQuery(name = "TbCodigoQrVisanet.findByIdCorrCodigoQr", query = "SELECT t FROM TbCodigoQrVisanet t WHERE t.idCorrCodigoQr = :idCorrCodigoQr"),
    @NamedQuery(name = "TbCodigoQrVisanet.findByIdCorrRecfac", query = "SELECT t FROM TbCodigoQrVisanet t WHERE t.idCorrRecfac = :idCorrRecfac"),
    @NamedQuery(name = "TbCodigoQrVisanet.findByImagen", query = "SELECT t FROM TbCodigoQrVisanet t WHERE t.imagen = :imagen"),
    @NamedQuery(name = "TbCodigoQrVisanet.findByIdUsuarioRegistro", query = "SELECT t FROM TbCodigoQrVisanet t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbCodigoQrVisanet.findByFechaRegistro", query = "SELECT t FROM TbCodigoQrVisanet t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbCodigoQrVisanet implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_codigo_qr")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCodigoQr")
    @SequenceGenerator(name = "myGeneradorTbCodigoQr", sequenceName = "tb_codigo_qr_visanet_id_corr_codigo_qr_seq", allocationSize = 1)
    private Long idCorrCodigoQr;
    @Column(name = "id_corr_recfac")
    private Long idCorrRecfac;
    @Column(name = "imagen")
    private String imagen;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "id_periodo_mes")
    private Integer idPeriodoMes;
    @Column(name = "id_periodo_anio")
    private Integer idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_estado_imagen_codigo_qr_t")
    private String idEstadoImagenCodigoQrT;

    public TbCodigoQrVisanet() {
    }

    public TbCodigoQrVisanet(Long idCorrCodigoQr) {
        this.idCorrCodigoQr = idCorrCodigoQr;
    }

    public Long getIdCorrCodigoQr() {
        return idCorrCodigoQr;
    }

    public void setIdCorrCodigoQr(Long idCorrCodigoQr) {
        this.idCorrCodigoQr = idCorrCodigoQr;
    }

    public Long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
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

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }
    
    public String getIdEstadoImagenCodigoQrT() {
        return idEstadoImagenCodigoQrT;
    }

    public void setIdEstadoImagenCodigoQrT(String idEstadoImagenCodigoQrT) {
        this.idEstadoImagenCodigoQrT = idEstadoImagenCodigoQrT;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCodigoQr != null ? idCorrCodigoQr.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCodigoQrVisanet)) {
            return false;
        }
        TbCodigoQrVisanet other = (TbCodigoQrVisanet) object;
        if ((this.idCorrCodigoQr == null && other.idCorrCodigoQr != null) || (this.idCorrCodigoQr != null && !this.idCorrCodigoQr.equals(other.idCorrCodigoQr))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCodigoQr[ idCorrCodigoQr=" + idCorrCodigoQr + " ]";
    }
    
}
