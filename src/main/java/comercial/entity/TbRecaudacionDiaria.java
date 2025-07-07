/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_recaudacion_diaria")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecaudacionDiaria.findAll", query = "SELECT t FROM TbRecaudacionDiaria t"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByIdCorrRecaudacionDiaria", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.idCorrRecaudacionDiaria = :idCorrRecaudacionDiaria"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByIdCorrOficinaRecaudacion", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByFecha", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByHora", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.hora = :hora"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByDniRecaudador", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.dniRecaudador = :dniRecaudador"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByIdTipoDocumentoPagado", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.idTipoDocumentoPagado = :idTipoDocumentoPagado"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByIdTipoComprobante", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.idTipoComprobante = :idTipoComprobante"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByMontoRecaudado", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.montoRecaudado = :montoRecaudado"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByMontoEntregado", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.montoEntregado = :montoEntregado"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByMontoVuelto", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.montoVuelto = :montoVuelto"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByDocumentoSerie", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.documentoSerie = :documentoSerie"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByDocumentoCodigo", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.documentoCodigo = :documentoCodigo"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByDocumentoVerificacion", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.documentoVerificacion = :documentoVerificacion"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByDniRecaudadorFechaOficinaRecaudacion", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.fecha = :fecha and t.dniRecaudador = :dniRecaudador and t.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByRecaudacionPendienteDeposito", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.dniRecaudador = :dniRecaudador and t.fecha = :fecha and t.tbDepositosComerciales is null"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByFecha_IdCorrOficinaRecaudacion", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.fecha = :fecha and t.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion"),
    @NamedQuery(name = "TbRecaudacionDiaria.findByIdCorrTicket", query = "SELECT t FROM TbRecaudacionDiaria t WHERE t.idCorrTicket = :idCorrTicket")
})
public class TbRecaudacionDiaria implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_recaudacion_diaria")
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbRecaudacionDiaria")
//    @SequenceGenerator(name = "myGeneradorTbRecaudacionDiaria", sequenceName = "se_corr_recaudacion_diaria", allocationSize = 1)
    private Long idCorrRecaudacionDiaria;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_oficina_recaudacion")
    private long idCorrOficinaRecaudacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora")
    @Temporal(TemporalType.TIME)
    private Date hora;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "dni_recaudador")
    private String dniRecaudador;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_documento_pagado")
    private int idTipoDocumentoPagado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tipo_comprobante")
    private int idTipoComprobante;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_recaudado")
    private BigDecimal montoRecaudado;    
    @NotNull
    @Column(name = "monto_entregado")
    private BigDecimal montoEntregado;    
    @NotNull
    @Column(name = "monto_vuelto")
    private BigDecimal montoVuelto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4)
    @Column(name = "documento_serie")
    private String documentoSerie;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "documento_codigo")
    private String documentoCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "documento_verificacion")
    private String documentoVerificacion;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "flag_saneamiento")
    private boolean flagSaneamiento;
    @Basic(optional=false)
    @Column(name = "id_corr_ticket")    
    private Long idCorrTicket;
    @Column(name = "id_entidad_financiera")    
    private Short idEntidadFinanciera;
    @Column(name = "planilla_entidad_financiera")    
    private String planillaEntidadFinanciera;
    @Column(name = "numero_operacion_pos")
    private Long numeroOperacionPos;
    @JoinColumn(name = "id_corr_tipo_pago_recibo", referencedColumnName = "id_corr_tipo_pago_recibo")
    @ManyToOne
    private TbTipoPagoRecibo tbTipoPagoRecibo;
    @JoinColumn(name = "id_corr_cierre_operador", referencedColumnName = "id_corr_cierre_operador")
    @ManyToOne
    private TbCierreCajero tbCierreCajero;
    @JoinColumn(name = "id_corr_depositos_comerciales", referencedColumnName = "id_corr_depositos_comerciales")
    @ManyToOne
    private TbDepositosComerciales tbDepositosComerciales;    
    @JoinColumn(name = "id_corr_cheque", referencedColumnName = "id_corr_cheque")
    @ManyToOne
    private TbCheque tbCheque;
    @OneToMany(mappedBy = "tbRecaudacionDiaria")
    private Collection<TbRecaudacionDiariaSustento> tbRecaudacionDiariaSustentoCollection;
    @Column(name = "id_grupo_recaudador_t")    
    private Integer idGrupoRecaudadorT;
    @Column(name = "monto_redondeo")
    private BigDecimal montoRedondeo;
    @Column(name = "id_medio_pago_t")
    private Integer idMedioPagoT;
    @Column(name= "id_canal")
    private String idCanal;

    public TbRecaudacionDiaria() {
    }

    public TbRecaudacionDiaria(Long idCorrRecaudacionDiaria) {
        this.idCorrRecaudacionDiaria = idCorrRecaudacionDiaria;
    }

    public TbRecaudacionDiaria(Long idCorrRecaudacionDiaria, long idCorrOficinaRecaudacion, Date fecha, Date hora, String dniRecaudador, int idTipoDocumentoPagado, int idTipoComprobante, BigDecimal montoRecaudado, String documentoSerie, String documentoCodigo, String documentoVerificacion) {
        this.idCorrRecaudacionDiaria = idCorrRecaudacionDiaria;
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
        this.fecha = fecha;
        this.hora = hora;
        this.dniRecaudador = dniRecaudador;
        this.idTipoDocumentoPagado = idTipoDocumentoPagado;
        this.idTipoComprobante = idTipoComprobante;
        this.montoRecaudado = montoRecaudado;
        this.documentoSerie = documentoSerie;
        this.documentoCodigo = documentoCodigo;
        this.documentoVerificacion = documentoVerificacion;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getIdCorrRecaudacionDiaria() {
        return idCorrRecaudacionDiaria;
    }

    public void setIdCorrRecaudacionDiaria(Long idCorrRecaudacionDiaria) {
        this.idCorrRecaudacionDiaria = idCorrRecaudacionDiaria;
    }

    public long getIdCorrOficinaRecaudacion() {
        return idCorrOficinaRecaudacion;
    }

    public void setIdCorrOficinaRecaudacion(long idCorrOficinaRecaudacion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHora() {
        return hora;
    }

    public void setHora(Date hora) {
        this.hora = hora;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    public int getIdTipoDocumentoPagado() {
        return idTipoDocumentoPagado;
    }

    public void setIdTipoDocumentoPagado(int idTipoDocumentoPagado) {
        this.idTipoDocumentoPagado = idTipoDocumentoPagado;
    }

    public int getIdTipoComprobante() {
        return idTipoComprobante;
    }

    public void setIdTipoComprobante(int idTipoComprobante) {
        this.idTipoComprobante = idTipoComprobante;
    }

    public BigDecimal getMontoRecaudado() {
        return montoRecaudado;
    }

    public void setMontoRecaudado(BigDecimal montoRecaudado) {
        this.montoRecaudado = montoRecaudado;
    }

    public String getDocumentoSerie() {
        return documentoSerie;
    }

    public void setDocumentoSerie(String documentoSerie) {
        this.documentoSerie = documentoSerie;
    }

    public String getDocumentoCodigo() {
        return documentoCodigo;
    }

    public void setDocumentoCodigo(String documentoCodigo) {
        this.documentoCodigo = documentoCodigo;
    }

    public String getDocumentoVerificacion() {
        return documentoVerificacion;
    }

    public void setDocumentoVerificacion(String documentoVerificacion) {
        this.documentoVerificacion = documentoVerificacion;
    }
    
    public TbTipoPagoRecibo getTbTipoPagoRecibo() {
        return tbTipoPagoRecibo;
    }

    public void setTbTipoPagoRecibo(TbTipoPagoRecibo tbTipoPagoRecibo) {
        this.tbTipoPagoRecibo = tbTipoPagoRecibo;
    }
    
    public TbCierreCajero getTbCierreCajero() {
        return tbCierreCajero;
    }

    public void setTbCierreCajero(TbCierreCajero tbCierreCajero) {
        this.tbCierreCajero = tbCierreCajero;
    }
    
    public TbCheque getTbCheque() {
        return tbCheque;
    }

    public void setTbCheque(TbCheque tbCheque) {
        this.tbCheque = tbCheque;
    }
    
    public boolean isFlagSaneamiento() {
        return flagSaneamiento;
    }

    public void setFlagSaneamiento(boolean flagSaneamiento) {
        this.flagSaneamiento = flagSaneamiento;
    }

    public BigDecimal getMontoEntregado() {
        return montoEntregado;
    }

    public void setMontoEntregado(BigDecimal montoEntregado) {
        this.montoEntregado = montoEntregado;
    }

    public BigDecimal getMontoVuelto() {
        return montoVuelto;
    }

    public void setMontoVuelto(BigDecimal montoVuelto) {
        this.montoVuelto = montoVuelto;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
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
    
    public Long getNumeroOperacionPos() {
        return numeroOperacionPos;
    }

    public void setNumeroOperacionPos(Long numeroOperacionPos) {
        this.numeroOperacionPos = numeroOperacionPos;
    }
    public TbDepositosComerciales getTbDepositosComerciales() {
        return tbDepositosComerciales;
    }

    public void setTbDepositosComerciales(TbDepositosComerciales tbDepositosComerciales) {
        this.tbDepositosComerciales = tbDepositosComerciales;
    }
    
    @XmlTransient
    public Collection<TbRecaudacionDiariaSustento> getTbRecaudacionDiariaSustentoCollection() {
        return tbRecaudacionDiariaSustentoCollection;
    }

    public void setTbRecaudacionDiariaSustentoCollection(Collection<TbRecaudacionDiariaSustento> tbRecaudacionDiariaSustentoCollection) {
        this.tbRecaudacionDiariaSustentoCollection = tbRecaudacionDiariaSustentoCollection;
    }

    public Integer getIdGrupoRecaudadorT() {
        return idGrupoRecaudadorT;
    }

    public void setIdGrupoRecaudadorT(Integer idGrupoRecaudadorT) {
        this.idGrupoRecaudadorT = idGrupoRecaudadorT;
    }

    public BigDecimal getMontoRedondeo() {
        return montoRedondeo;
    }

    public void setMontoRedondeo(BigDecimal montoRedondeo) {
        this.montoRedondeo = montoRedondeo;
    }

    public Integer getIdMedioPagoT() {
        return idMedioPagoT;
    }

    public void setIdMedioPagoT(Integer idMedioPagoT) {
        this.idMedioPagoT = idMedioPagoT;
    }

    public String getIdCanal() {
        return idCanal;
    }

    public void setIdCanal(String idCanal) {
        this.idCanal = idCanal;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecaudacionDiaria != null ? idCorrRecaudacionDiaria.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecaudacionDiaria)) {
            return false;
        }
        TbRecaudacionDiaria other = (TbRecaudacionDiaria) object;
        if ((this.idCorrRecaudacionDiaria == null && other.idCorrRecaudacionDiaria != null) || (this.idCorrRecaudacionDiaria != null && !this.idCorrRecaudacionDiaria.equals(other.idCorrRecaudacionDiaria))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbRecaudacionDiaria{" + "idCorrRecaudacionDiaria=" + idCorrRecaudacionDiaria + ", idCorrOficinaRecaudacion=" + idCorrOficinaRecaudacion + ", fecha=" + fecha + ", hora=" + hora + ", dniRecaudador=" + dniRecaudador + ", idTipoDocumentoPagado=" + idTipoDocumentoPagado + ", idTipoComprobante=" + idTipoComprobante + ", montoRecaudado=" + montoRecaudado + ", montoEntregado=" + montoEntregado + ", montoVuelto=" + montoVuelto + ", documentoSerie=" + documentoSerie + ", documentoCodigo=" + documentoCodigo + ", documentoVerificacion=" + documentoVerificacion + ", numInscripcion=" + numInscripcion + ", flagSaneamiento=" + flagSaneamiento + ", tbCierreCajero=" + tbCierreCajero +", idCorrTicket "  +idCorrTicket+ ", montoRedondeo " + montoRedondeo + ", idMedioPagoT " + idMedioPagoT + '}';
    }
    
}
