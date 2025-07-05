/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
 * @author jacos
 */
@Entity
@Table(name = "tb_mora_descontar")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMoraDescontar.findAll", query = "SELECT t FROM TbMoraDescontar t"),
    @NamedQuery(name = "TbMoraDescontar.findByIdCorrMoraDescontar", query = "SELECT t FROM TbMoraDescontar t WHERE t.idCorrMoraDescontar = :idCorrMoraDescontar"),
    @NamedQuery(name = "TbMoraDescontar.findByNumCuota", query = "SELECT t FROM TbMoraDescontar t WHERE t.numCuota = :numCuota"),
    @NamedQuery(name = "TbMoraDescontar.findByMoraCalculada", query = "SELECT t FROM TbMoraDescontar t WHERE t.moraCalculada = :moraCalculada"),
    @NamedQuery(name = "TbMoraDescontar.findByMoraIncluida", query = "SELECT t FROM TbMoraDescontar t WHERE t.moraIncluida = :moraIncluida"),
    @NamedQuery(name = "TbMoraDescontar.findByFechaRegistro", query = "SELECT t FROM TbMoraDescontar t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbMoraDescontar.findByIdUsuarioRegistro", query = "SELECT t FROM TbMoraDescontar t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbMoraDescontar.findByNombreUsuarioRegistro", query = "SELECT t FROM TbMoraDescontar t WHERE t.nombreUsuarioRegistro = :nombreUsuarioRegistro"),
    @NamedQuery(name = "TbMoraDescontar.findByDescontadoEnRecibo", query = "SELECT t FROM TbMoraDescontar t WHERE t.descontadoEnRecibo = :descontadoEnRecibo")})
public class TbMoraDescontar implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_mora_descontar")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMoraDescontar")
    @SequenceGenerator(name="myGeneradorTbMoraDescontar", sequenceName="tb_mora_descontar_id_corr_mora_descontar_seq",allocationSize=1)
    private Long idCorrMoraDescontar;
    @Basic(optional = false)
    @Column(name = "num_cuota")
    private int numCuota;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "mora_calculada")
    private BigDecimal moraCalculada;
    @Basic(optional = false)
    @Column(name = "mora_incluida")
    private BigDecimal moraIncluida;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "descontado_en_recibo")
    private boolean descontadoEnRecibo;
    @Basic(optional=false)
    @Column(name = "id_corr_ticket")    
    private Long idCorrTicket;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios")
    @ManyToOne(optional = false)
    private TbConvenio tbConvenio;

    public TbMoraDescontar() {
    }

    public TbMoraDescontar(Long idCorrMoraDescontar) {
        this.idCorrMoraDescontar = idCorrMoraDescontar;
    }

    public TbMoraDescontar(Long idCorrMoraDescontar, int numCuota, BigDecimal moraCalculada, BigDecimal moraIncluida, Date fechaRegistro, String idUsuarioRegistro, String nombreUsuarioRegistro, boolean descontadoEnRecibo) {
        this.idCorrMoraDescontar = idCorrMoraDescontar;
        this.numCuota = numCuota;
        this.moraCalculada = moraCalculada;
        this.moraIncluida = moraIncluida;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
        this.descontadoEnRecibo = descontadoEnRecibo;
    }

    public Long getIdCorrMoraDescontar() {
        return idCorrMoraDescontar;
    }

    public void setIdCorrMoraDescontar(Long idCorrMoraDescontar) {
        this.idCorrMoraDescontar = idCorrMoraDescontar;
    }

    public int getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(int numCuota) {
        this.numCuota = numCuota;
    }

    public BigDecimal getMoraCalculada() {
        return moraCalculada;
    }

    public void setMoraCalculada(BigDecimal moraCalculada) {
        this.moraCalculada = moraCalculada;
    }

    public BigDecimal getMoraIncluida() {
        return moraIncluida;
    }

    public void setMoraIncluida(BigDecimal moraIncluida) {
        this.moraIncluida = moraIncluida;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public boolean getDescontadoEnRecibo() {
        return descontadoEnRecibo;
    }

    public void setDescontadoEnRecibo(boolean descontadoEnRecibo) {
        this.descontadoEnRecibo = descontadoEnRecibo;
    }
    
    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbConvenio getTbConvenio() {
        return tbConvenio;
    }

    public void setTbConvenio(TbConvenio tbConvenio) {
        this.tbConvenio = tbConvenio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrMoraDescontar != null ? idCorrMoraDescontar.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMoraDescontar)) {
            return false;
        }
        TbMoraDescontar other = (TbMoraDescontar) object;
        if ((this.idCorrMoraDescontar == null && other.idCorrMoraDescontar != null) || (this.idCorrMoraDescontar != null && !this.idCorrMoraDescontar.equals(other.idCorrMoraDescontar))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMoraDescontar[ idCorrMoraDescontar=" + idCorrMoraDescontar + " ]";
    }
    
}
