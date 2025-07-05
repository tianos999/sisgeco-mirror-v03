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
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_suministro_autorizacion_pago_especial")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministroAutorizacionPagoEspecial.findAll", query = "SELECT t FROM TbSuministroAutorizacionPagoEspecial t"),
    @NamedQuery(name = "TbSuministroAutorizacionPagoEspecial.findByIdCorrSuministroAutorizacionPagoEspecial", query = "SELECT t FROM TbSuministroAutorizacionPagoEspecial t WHERE t.idCorrSuministroAutorizacionPagoEspecial = :idCorrSuministroAutorizacionPagoEspecial"),
    @NamedQuery(name = "TbSuministroAutorizacionPagoEspecial.findByFechaAutorizacion", query = "SELECT t FROM TbSuministroAutorizacionPagoEspecial t WHERE t.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "TbSuministroAutorizacionPagoEspecial.findByIdUsuarioAutorizacion", query = "SELECT t FROM TbSuministroAutorizacionPagoEspecial t WHERE t.idUsuarioAutorizacion = :idUsuarioAutorizacion"),
    @NamedQuery(name = "TbSuministroAutorizacionPagoEspecial.findByNombreUsuarioAutorizacion", query = "SELECT t FROM TbSuministroAutorizacionPagoEspecial t WHERE t.nombreUsuarioAutorizacion = :nombreUsuarioAutorizacion"),
    @NamedQuery(name = "TbSuministroAutorizacionPagoEspecial.findByFlagAutorizacionUsada", query = "SELECT t FROM TbSuministroAutorizacionPagoEspecial t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada"),    
    @NamedQuery(name = "TbSuministroAutorizacionPagoEspecial.findBySuministro", query = "SELECT t FROM TbSuministroAutorizacionPagoEspecial t WHERE t.tbSuministro.numInscripcion = :numInscripcion order by t.idCorrSuministroAutorizacionPagoEspecial desc")})
public class TbSuministroAutorizacionPagoEspecial implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_suministro_autorizacion_pago_especial")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSuministroAutorizacionPagoEspecial")
    @SequenceGenerator(name="myGeneradorTbSuministroAutorizacionPagoEspecial", sequenceName="se_suministro_autorizacion_pago_especial",allocationSize=1) 
    private Long idCorrSuministroAutorizacionPagoEspecial;
    @Column(name = "fecha_autorizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAutorizacion;
    @Column(name = "id_usuario_autorizacion")
    private String idUsuarioAutorizacion;
    @Column(name = "nombre_usuario_autorizacion")
    private String nombreUsuarioAutorizacion;
    @Column(name = "id_usuario_registro_pago")
    private String idUsuarioRegistroPago;
    @Column(name = "nombre_usuario_registro_pago")
    private String nombreUsuarioRegistroPago;
    @Column(name = "id_corr_ticket")
    private Long idCorrTicket;  
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "flag_autorizacion_usada")
    private Boolean flagAutorizacionUsada;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro; 

    public TbSuministroAutorizacionPagoEspecial() {
    }

    public TbSuministroAutorizacionPagoEspecial(Long idCorrSuministroAutorizacionPagoEspecial) {
        this.idCorrSuministroAutorizacionPagoEspecial = idCorrSuministroAutorizacionPagoEspecial;
    }

    public Long getIdCorrSuministroAutorizacionPagoEspecial() {
        return idCorrSuministroAutorizacionPagoEspecial;
    }

    public void setIdCorrSuministroAutorizacionPagoEspecial(Long idCorrSuministroAutorizacionPagoEspecial) {
        this.idCorrSuministroAutorizacionPagoEspecial = idCorrSuministroAutorizacionPagoEspecial;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getIdUsuarioAutorizacion() {
        return idUsuarioAutorizacion;
    }

    public void setIdUsuarioAutorizacion(String idUsuarioAutorizacion) {
        this.idUsuarioAutorizacion = idUsuarioAutorizacion;
    }

    public String getNombreUsuarioAutorizacion() {
        return nombreUsuarioAutorizacion;
    }

    public void setNombreUsuarioAutorizacion(String nombreUsuarioAutorizacion) {
        this.nombreUsuarioAutorizacion = nombreUsuarioAutorizacion;
    }

    public String getIdUsuarioRegistroPago() {
        return idUsuarioRegistroPago;
    }

    public void setIdUsuarioRegistroPago(String idUsuarioRegistroPago) {
        this.idUsuarioRegistroPago = idUsuarioRegistroPago;
    }

    public String getNombreUsuarioRegistroPago() {
        return nombreUsuarioRegistroPago;
    }

    public void setNombreUsuarioRegistroPago(String nombreUsuarioRegistroPago) {
        this.nombreUsuarioRegistroPago = nombreUsuarioRegistroPago;
    }
    
    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    public Boolean getFlagAutorizacionUsada() {
        return flagAutorizacionUsada;
    }

    public void setFlagAutorizacionUsada(Boolean flagAutorizacionUsada) {
        this.flagAutorizacionUsada = flagAutorizacionUsada;
    } 

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }    
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSuministroAutorizacionPagoEspecial != null ? idCorrSuministroAutorizacionPagoEspecial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministroAutorizacionPagoEspecial)) {
            return false;
        }
        TbSuministroAutorizacionPagoEspecial other = (TbSuministroAutorizacionPagoEspecial) object;
        if ((this.idCorrSuministroAutorizacionPagoEspecial == null && other.idCorrSuministroAutorizacionPagoEspecial != null) || (this.idCorrSuministroAutorizacionPagoEspecial != null && !this.idCorrSuministroAutorizacionPagoEspecial.equals(other.idCorrSuministroAutorizacionPagoEspecial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbSuministroAutorizacionPagoEspecial{" + "idCorrSuministroAutorizacionPagoEspecial=" + idCorrSuministroAutorizacionPagoEspecial + ", fechaAutorizacion=" + fechaAutorizacion + ", idUsuarioAutorizacion=" + idUsuarioAutorizacion + ", nombreUsuarioAutorizacion=" + nombreUsuarioAutorizacion + ", observacion=" + observacion + ", flagAutorizacionUsada=" + flagAutorizacionUsada + ", tbSuministro=" + tbSuministro + ", idCorrTicket=" + idCorrTicket + '}';
    }    
}
