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
 * @author jacostap
 */
@Entity
@Table(name = "tb_medidor_envio_laboratorio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMedidorEnvioLaboratorio.findAll", query = "SELECT t FROM TbMedidorEnvioLaboratorio t"),
    @NamedQuery(name = "TbMedidorEnvioLaboratorio.findByIdEnvio", query = "SELECT t FROM TbMedidorEnvioLaboratorio t WHERE t.idEnvio = :idEnvio"),
    @NamedQuery(name = "TbMedidorEnvioLaboratorio.findByFechaEnvio", query = "SELECT t FROM TbMedidorEnvioLaboratorio t WHERE t.fechaEnvio = :fechaEnvio"),
    @NamedQuery(name = "TbMedidorEnvioLaboratorio.findByFechaCitacion", query = "SELECT t FROM TbMedidorEnvioLaboratorio t WHERE t.fechaCitacion = :fechaCitacion"),
    @NamedQuery(name = "TbMedidorEnvioLaboratorio.findByHoraCitacion", query = "SELECT t FROM TbMedidorEnvioLaboratorio t WHERE t.horaCitacion = :horaCitacion"),
    @NamedQuery(name = "TbMedidorEnvioLaboratorio.findUltEnvioByTbMedidor", query = "SELECT t FROM TbMedidorEnvioLaboratorio t WHERE t.tbMedidor.idMedidor = :idMedidor  order by t.idEnvio desc")})
public class TbMedidorEnvioLaboratorio implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMedidorEnvioLaboratorio")
    @SequenceGenerator(name="myGeneradorTbMedidorEnvioLaboratorio", sequenceName="tb_medidor_envio_laboratorio_id_envio_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_envio")
    private Long idEnvio;
    @Basic(optional = false)
    @Column(name = "fecha_envio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEnvio;
    @Basic(optional = false)
    @Column(name = "fecha_citacion")
    @Temporal(TemporalType.DATE)
    private Date fechaCitacion;
    @Column(name = "hora_citacion")
    @Temporal(TemporalType.TIME)
    private Date horaCitacion;
    @Basic(optional = false)
    @Column(name = "usuario_registro")
    private String usuarioRegistro;
    @Column(name = "id_motivo_envio_laboratorio_t")
    private String idMotivoEnvioLaboratorioT;
    @Column(name = "lectura")
    private Integer lectura;
    @JoinColumn(name = "num_prueba_contrastacion", referencedColumnName = "num_prueba")
    @ManyToOne
    private TbPruebaContrastacion tbPruebaContrastacion;
    @JoinColumn(name = "id_medidor", referencedColumnName = "id_medidor")
    @ManyToOne(optional = false)
    private TbMedidor tbMedidor;

    public TbMedidorEnvioLaboratorio() {
    }

    public TbMedidorEnvioLaboratorio(Long idEnvio) {
        this.idEnvio = idEnvio;
    }

    public Long getIdEnvio() {
        return idEnvio;
    }

    public void setIdEnvio(Long idEnvio) {
        this.idEnvio = idEnvio;
    }

    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public Date getFechaCitacion() {
        return fechaCitacion;
    }

    public void setFechaCitacion(Date fechaCitacion) {
        this.fechaCitacion = fechaCitacion;
    }

    public Date getHoraCitacion() {
        return horaCitacion;
    }

    public void setHoraCitacion(Date horaCitacion) {
        this.horaCitacion = horaCitacion;
    }

    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
    }

    public String getIdMotivoEnvioLaboratorioT() {
        return idMotivoEnvioLaboratorioT;
    }

    public void setIdMotivoEnvioLaboratorioT(String idMotivoEnvioLaboratorioT) {
        this.idMotivoEnvioLaboratorioT = idMotivoEnvioLaboratorioT;
    }
    
    public Integer getLectura() {
        return lectura;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }
    
    public TbPruebaContrastacion getTbPruebaContrastacion() {
        return tbPruebaContrastacion;
    }

    public void setTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion) {
        this.tbPruebaContrastacion = tbPruebaContrastacion;
    }

    public TbMedidor getTbMedidor() {
        return tbMedidor;
    }

    public void setTbMedidor(TbMedidor tbMedidor) {
        this.tbMedidor = tbMedidor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEnvio != null ? idEnvio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMedidorEnvioLaboratorio)) {
            return false;
        }
        TbMedidorEnvioLaboratorio other = (TbMedidorEnvioLaboratorio) object;
        if ((this.idEnvio == null && other.idEnvio != null) || (this.idEnvio != null && !this.idEnvio.equals(other.idEnvio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbMedidorEnvioLaboratorio[ idEnvio=" + idEnvio + " ]";
    }
    
}
