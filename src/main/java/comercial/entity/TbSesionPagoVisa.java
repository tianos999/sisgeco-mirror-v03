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
@Table(name = "tb_sesion_pago_visa")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSesionPagoVisa.findAll", query = "SELECT t FROM TbSesionPagoVisa t"),
    @NamedQuery(name = "TbSesionPagoVisa.findByIdCorrSesionPagoVisa", query = "SELECT t FROM TbSesionPagoVisa t WHERE t.idCorrSesionPagoVisa = :idCorrSesionPagoVisa"),
    @NamedQuery(name = "TbSesionPagoVisa.findByNumInscripcion", query = "SELECT t FROM TbSesionPagoVisa t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbSesionPagoVisa.findByTotalDeuda", query = "SELECT t FROM TbSesionPagoVisa t WHERE t.totalDeuda = :totalDeuda"),
    @NamedQuery(name = "TbSesionPagoVisa.findByTokenParaPago", query = "SELECT t FROM TbSesionPagoVisa t WHERE t.tokenParaPago = :tokenParaPago"),
    @NamedQuery(name = "TbSesionPagoVisa.findByFechaGeneracion", query = "SELECT t FROM TbSesionPagoVisa t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbSesionPagoVisa.findByFlagSesionPagoFinalizada", query = "SELECT t FROM TbSesionPagoVisa t WHERE t.flagSesionPagoFinalizada = :flagSesionPagoFinalizada"),
    @NamedQuery(name = "TbSesionPagoVisa.findByFechaFinalizacionSesion", query = "SELECT t FROM TbSesionPagoVisa t WHERE t.fechaFinalizacionSesion = :fechaFinalizacionSesion"),
    @NamedQuery(name = "TbSesionPagoVisa.findByIdCorrTicket", query = "SELECT t FROM TbSesionPagoVisa t WHERE t.idCorrTicket = :idCorrTicket")})
public class TbSesionPagoVisa implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_sesion_pago_visa")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSesionPagoVisa")
    @SequenceGenerator(name="myGeneradorTbSesionPagoVisa", sequenceName="tb_sesion_pago_visa_id_corr_sesion_pago_visa_seq",allocationSize=1)
    private Long idCorrSesionPagoVisa;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "total_deuda")
    private BigDecimal totalDeuda;
    @Basic(optional = false)
    @Column(name = "token_para_pago")
    private String tokenParaPago;
    @Basic(optional = false)
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaGeneracion;
    @Basic(optional = false)
    @Column(name = "flag_sesion_pago_finalizada")
    private boolean flagSesionPagoFinalizada;
    @Column(name = "fecha_finalizacion_sesion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFinalizacionSesion;
    @Basic(optional = false)
    @Column(name = "flag_pago_realizado")
    private boolean flagPagoRealizado;
    @Column(name = "fecha_pago_transaccion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaPagoTransaccion;
    @Column(name = "token_seguridad_visa")
    private String tokenSeguridadVisa;
    @Column(name = "token_session_visa")
    private String tokenSessionVisa;
    @Column(name = "monto_pagado")
    private BigDecimal montoPagado;
    @Column(name = "numero_documento_pagar")
    private String numeroDocumentoPagar;
    @Column(name = "id_corr_ticket")
    private Long idCorrTicket;
    
    public TbSesionPagoVisa() {
    }

    public TbSesionPagoVisa(Long idCorrSesionPagoVisa) {
        this.idCorrSesionPagoVisa = idCorrSesionPagoVisa;
    }

    public TbSesionPagoVisa(Long idCorrSesionPagoVisa, Long numInscripcion, BigDecimal totalDeuda, String tokenParaPago, Date fechaGeneracion, boolean flagSesionPagoFinalizada) {
        this.idCorrSesionPagoVisa = idCorrSesionPagoVisa;
        this.numInscripcion = numInscripcion;
        this.totalDeuda = totalDeuda;
        this.tokenParaPago = tokenParaPago;
        this.fechaGeneracion = fechaGeneracion;
        this.flagSesionPagoFinalizada = flagSesionPagoFinalizada;
    }

    public Long getIdCorrSesionPagoVisa() {
        return idCorrSesionPagoVisa;
    }

    public void setIdCorrSesionPagoVisa(Long idCorrSesionPagoVisa) {
        this.idCorrSesionPagoVisa = idCorrSesionPagoVisa;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getTotalDeuda() {
        return totalDeuda;
    }

    public void setTotalDeuda(BigDecimal totalDeuda) {
        this.totalDeuda = totalDeuda;
    }

    public String getTokenParaPago() {
        return tokenParaPago;
    }

    public void setTokenParaPago(String tokenParaPago) {
        this.tokenParaPago = tokenParaPago;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public boolean getFlagSesionPagoFinalizada() {
        return flagSesionPagoFinalizada;
    }

    public void setFlagSesionPagoFinalizada(boolean flagSesionPagoFinalizada) {
        this.flagSesionPagoFinalizada = flagSesionPagoFinalizada;
    }

    public Date getFechaFinalizacionSesion() {
        return fechaFinalizacionSesion;
    }
    
    public boolean getFlagPagoRealizado() {
        return flagPagoRealizado;
    }

    public void setFlagPagoRealizado(boolean flagPagoRealizado) {
        this.flagPagoRealizado = flagPagoRealizado;
    }

    public Date getFechaPagoTransaccion() {
        return fechaPagoTransaccion;
    }

    public void setFechaPagoTransaccion(Date fechaPagoTransaccion) {
        this.fechaPagoTransaccion = fechaPagoTransaccion;
    }
    
    public void setFechaFinalizacionSesion(Date fechaFinalizacionSesion) {
        this.fechaFinalizacionSesion = fechaFinalizacionSesion;
    }
    
    public String getTokenSeguridadVisa() {
        return tokenSeguridadVisa;
    }

    public void setTokenSeguridadVisa(String tokenSeguridadVisa) {
        this.tokenSeguridadVisa = tokenSeguridadVisa;
    }

    public String getTokenSessionVisa() {
        return tokenSessionVisa;
    }

    public void setTokenSessionVisa(String tokenSessionVisa) {
        this.tokenSessionVisa = tokenSessionVisa;
    }

    public BigDecimal getMontoPagado() {
        return montoPagado;
    }

    public void setMontoPagado(BigDecimal montoPagado) {
        this.montoPagado = montoPagado;
    }
    
    public String getNumeroDocumentoPagar() {
        return numeroDocumentoPagar;
    }

    public void setNumeroDocumentoPagar(String numeroDocumentoPagar) {
        this.numeroDocumentoPagar = numeroDocumentoPagar;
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
        hash += (idCorrSesionPagoVisa != null ? idCorrSesionPagoVisa.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSesionPagoVisa)) {
            return false;
        }
        TbSesionPagoVisa other = (TbSesionPagoVisa) object;
        if ((this.idCorrSesionPagoVisa == null && other.idCorrSesionPagoVisa != null) || (this.idCorrSesionPagoVisa != null && !this.idCorrSesionPagoVisa.equals(other.idCorrSesionPagoVisa))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSesionPagoVisa[ idCorrSesionPagoVisa=" + idCorrSesionPagoVisa + " ]";
    }
    
}
