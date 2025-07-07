/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
 * @author Administrador
 */
@Entity
@Table(name = "tb_pago_doble")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPagoDoble.findAll", query = "SELECT t FROM TbPagoDoble t"),
    @NamedQuery(name = "TbPagoDoble.findByIdCorrTbPagoDoble", query = "SELECT t FROM TbPagoDoble t WHERE t.idCorrTbPagoDoble = :idCorrTbPagoDoble"),
    @NamedQuery(name = "TbPagoDoble.findByNumInscripcion", query = "SELECT t FROM TbPagoDoble t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbPagoDoble.findByIdTipoDocumentoPagado", query = "SELECT t FROM TbPagoDoble t WHERE t.idTipoDocumentoPagado = :idTipoDocumentoPagado"),
    @NamedQuery(name = "TbPagoDoble.findByIdCorrRecfac", query = "SELECT t FROM TbPagoDoble t WHERE t.idCorrRecfac = :idCorrRecfac"),
    @NamedQuery(name = "TbPagoDoble.findByIdCorrReccol", query = "SELECT t FROM TbPagoDoble t WHERE t.idCorrReccol = :idCorrReccol"),
    @NamedQuery(name = "TbPagoDoble.findByIdCorrTbNota", query = "SELECT t FROM TbPagoDoble t WHERE t.idCorrTbNota = :idCorrTbNota"),
    @NamedQuery(name = "TbPagoDoble.findByMonto", query = "SELECT t FROM TbPagoDoble t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbPagoDoble.findByFechaRegistro", query = "SELECT t FROM TbPagoDoble t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbPagoDoble.findByIdUsuario", query = "SELECT t FROM TbPagoDoble t WHERE t.idUsuario = :idUsuario")})
public class TbPagoDoble implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_pago_doble")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbPagoDoble")
    @SequenceGenerator(name = "myGeneradorTbPagoDoble", sequenceName = "tb_pago_doble_id_corr_tb_pago_doble_seq", allocationSize = 1)
    private Long idCorrTbPagoDoble;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_pagado")
    private int idTipoDocumentoPagado;
    @Basic(optional = false)
    @Column(name = "id_corr_recfac")
    private long idCorrRecfac;
    @Basic(optional = false)
    @Column(name = "id_corr_reccol")
    private long idCorrReccol;
    @Basic(optional = false)
    @Column(name = "id_corr_tb_nota")
    private long idCorrTbNota;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto")
    private BigDecimal monto;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Column(name = "id_entidad_financiera")    
    private Short idEntidadFinanciera;
    @Column(name = "planilla_entidad_financiera")    
    private String planillaEntidadFinanciera;
    @Basic(optional = false)
    @Column(name = "fecha_pago_real")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaPagoReal;
    @Basic(optional = false)
    @Column(name = "id_corr_oficina_recaudacion")
    private Long idCorrOficinaRecaudacion;
    @JoinColumn(name = "id_corr_tb_cuenta_corriente_detalle", referencedColumnName = "id_corr_tb_cuenta_corriente_detalle")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle;

    public TbPagoDoble() {
    }

    public TbPagoDoble(Long idCorrTbPagoDoble) {
        this.idCorrTbPagoDoble = idCorrTbPagoDoble;
    }

    public TbPagoDoble(Long idCorrTbPagoDoble, long numInscripcion, int idTipoDocumentoPagado, long idCorrRecfac, long idCorrReccol, long idCorrTbNota, BigDecimal monto, Date fechaRegistro, String idUsuario) {
        this.idCorrTbPagoDoble = idCorrTbPagoDoble;
        this.numInscripcion = numInscripcion;
        this.idTipoDocumentoPagado = idTipoDocumentoPagado;
        this.idCorrRecfac = idCorrRecfac;
        this.idCorrReccol = idCorrReccol;
        this.idCorrTbNota = idCorrTbNota;
        this.monto = monto;
        this.fechaRegistro = fechaRegistro;
        this.idUsuario = idUsuario;
    }

    public Long getIdCorrTbPagoDoble() {
        return idCorrTbPagoDoble;
    }

    public void setIdCorrTbPagoDoble(Long idCorrTbPagoDoble) {
        this.idCorrTbPagoDoble = idCorrTbPagoDoble;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getIdTipoDocumentoPagado() {
        return idTipoDocumentoPagado;
    }

    public void setIdTipoDocumentoPagado(int idTipoDocumentoPagado) {
        this.idTipoDocumentoPagado = idTipoDocumentoPagado;
    }

    public long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public long getIdCorrReccol() {
        return idCorrReccol;
    }

    public void setIdCorrReccol(long idCorrReccol) {
        this.idCorrReccol = idCorrReccol;
    }

    public long getIdCorrTbNota() {
        return idCorrTbNota;
    }

    public void setIdCorrTbNota(long idCorrTbNota) {
        this.idCorrTbNota = idCorrTbNota;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public TbCuentaCorrienteDetalle getTbCuentaCorrienteDetalle() {
        return tbCuentaCorrienteDetalle;
    }

    public void setTbCuentaCorrienteDetalle(TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle) {
        this.tbCuentaCorrienteDetalle = tbCuentaCorrienteDetalle;
    }

    public Short getIdEntidadFinanciera() {
        return idEntidadFinanciera;
    }

    public void setIdEntidadFinanciera(Short idEntidadFinanciera) {
        this.idEntidadFinanciera = idEntidadFinanciera;
    }

    public String getPlanillaEntidadFinanciera() {
        return planillaEntidadFinanciera;
    }

    public void setPlanillaEntidadFinanciera(String planillaEntidadFinanciera) {
        this.planillaEntidadFinanciera = planillaEntidadFinanciera;
    }

    public Date getFechaPagoReal() {
        return fechaPagoReal;
    }

    public void setFechaPagoReal(Date fechaPagoReal) {
        this.fechaPagoReal = fechaPagoReal;
    }

    public void setIdCorrOficinaRecaudacion(Long idCorrOficinaRecaudacion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
    }

    public Long getIdCorrOficinaRecaudacion() {
        return idCorrOficinaRecaudacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbPagoDoble != null ? idCorrTbPagoDoble.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPagoDoble)) {
            return false;
        }
        TbPagoDoble other = (TbPagoDoble) object;
        if ((this.idCorrTbPagoDoble == null && other.idCorrTbPagoDoble != null) || (this.idCorrTbPagoDoble != null && !this.idCorrTbPagoDoble.equals(other.idCorrTbPagoDoble))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.appquartz.TbPagoDoble[ idCorrTbPagoDoble=" + idCorrTbPagoDoble + " ]";
    }
    
}
