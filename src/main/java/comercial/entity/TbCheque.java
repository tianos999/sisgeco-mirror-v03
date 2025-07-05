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
import jakarta.persistence.CascadeType;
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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_cheque")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCheque.findAll", query = "SELECT t FROM TbCheque t"),
    @NamedQuery(name = "TbCheque.findByIdCorrCheque", query = "SELECT t FROM TbCheque t WHERE t.idCorrCheque = :idCorrCheque"),
    @NamedQuery(name = "TbCheque.findByIdBancoNumChequeTipoChequeTransferencia", query = "SELECT t FROM TbCheque t WHERE t.tbBancoEmpresa.idCorrBancoEmpresa = :idBanco and t.codigoCheque = :numCheque"),
    @NamedQuery(name = "TbCheque.findByCodigoCheque", query = "SELECT t FROM TbCheque t WHERE t.codigoCheque = :codigoCheque"),
    @NamedQuery(name = "TbCheque.findByCodigoGenerado", query = "SELECT t FROM TbCheque t WHERE t.codigoGenerado = :codigoGenerado"),
    @NamedQuery(name = "TbCheque.findByMonto", query = "SELECT t FROM TbCheque t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbCheque.findByFechaCheque", query = "SELECT t FROM TbCheque t WHERE t.fechaCheque = :fechaCheque"),
    @NamedQuery(name = "TbCheque.findByFechaRegistro", query = "SELECT t FROM TbCheque t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbCheque.findByIdUsuarioRegistro", query = "SELECT t FROM TbCheque t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbCheque.findTransfByNumOper", query = "SELECT t FROM TbCheque t WHERE t.tbBancoEmpresa.idCorrBancoEmpresa = :idBanco and t.numOperacion = :numOperacion and t.fechaCheque = :fechaOperacion"),
    @NamedQuery(name = "TbCheque.findTransfByNumOperIdTipoRegimenT", query = "SELECT t FROM TbCheque t WHERE t.tbBancoEmpresa.idCorrBancoEmpresa = :idBanco and t.numOperacion = :numOperacion and t.fechaCheque = :fechaOperacion and t.idTipoRegimenT = :idTipoRegimenT")
})
public class TbCheque implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_cheque")
//    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbCheque")
//    @SequenceGenerator(name="myGeneradorTbCheque", sequenceName="se_corr_cheque",allocationSize=1)
    private Long idCorrCheque;
    @Column(name = "codigo_cheque")
    private String codigoCheque;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto")
    private BigDecimal monto;
    @Column(name = "codigo_generado")
    private String codigoGenerado;
    @Basic(optional = false)
    @Column(name = "fecha_cheque")
    @Temporal(TemporalType.DATE)
    private Date fechaCheque;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "id_tipo_cht_t")
    private String idTipoChtT;
    @Column(name = "numero_cuenta_corriente")
    private String numeroCuentaCorriente;
    @Column(name = "num_operacion")
    private String numOperacion;
    @Column(name = "observaciones")
    private String observaciones;
    @JoinColumn(name = "id_corr_banco_empresa", referencedColumnName = "id_corr_banco_empresa")
    @ManyToOne
    private TbBancoEmpresa tbBancoEmpresa;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCheque")
    private Collection<TbChequePagos> tbChequePagosCollection;
    @OneToMany(mappedBy = "tbCheque")
    private Collection<TbRecaudacionDiaria> tbRecaudacionDiariaCollection;
    @OneToMany(mappedBy = "tbCheque")
    private Collection<TbDepositosComercialesVouchersBancarios> tbDepositosComercialesVouchersBancariosCollection;
    @OneToMany(mappedBy = "tbCheque")
    private Collection<TbDepositosComercialesRemitoDetalle> tbDepositosComercialesRemitoDetalleCollection;
    @OneToMany(mappedBy = "tbCheque")
    private Collection<TbRecaudacionDiariaSustento> tbRecaudacionDiariaSustentoCollection;
    @Column(name = "fecha_modificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaModificacion;
    @Column(name = "id_usuario_modificacion")
    private String idUsuarioModificacion;
    @Column(name = "id_estado_cheque_t")
    private short idEstadoChequeT;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Column(name = "nro_documento")
    private String nroDocumento;
    @Column(name = "id_tipo_regimen_t")
    private String idTipoRegimenT;
    @Column(name = "nro_expediente")
    private String nroExpediente;
    @Basic(optional = false)
    @Column(name = "flag_retencion_judicial")
    private boolean flagRetencionJudicial;
    @Column(name = "cuenta_contable")
    private String cuentaContable;

    public TbCheque() {
    }

    public TbCheque(Long idCorrCheque) {
        this.idCorrCheque = idCorrCheque;
    }

    public Long getIdCorrCheque() {
        return idCorrCheque;
    }

    public void setIdCorrCheque(Long idCorrCheque) {
        this.idCorrCheque = idCorrCheque;
    }

    public String getCodigoCheque() {
        return codigoCheque;
    }

    public void setCodigoCheque(String codigoCheque) {
        this.codigoCheque = codigoCheque;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getCodigoGenerado() {
        return codigoGenerado;
    }

    public void setCodigoGenerado(String codigoGenerado) {
        this.codigoGenerado = codigoGenerado;
    }

    public Date getFechaCheque() {
        return fechaCheque;
    }

    public void setFechaCheque(Date fechaCheque) {
        this.fechaCheque = fechaCheque;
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

    public String getIdTipoChtT() {
        return idTipoChtT;
    }

    public void setIdTipoChtT(String idTipoChtT) {
        this.idTipoChtT = idTipoChtT;
    }

    public String getNumeroCuentaCorriente() {
        return numeroCuentaCorriente;
    }

    public void setNumeroCuentaCorriente(String numeroCuentaCorriente) {
        this.numeroCuentaCorriente = numeroCuentaCorriente;
    }

    public TbBancoEmpresa getTbBancoEmpresa() {
        return tbBancoEmpresa;
    }

    public void setTbBancoEmpresa(TbBancoEmpresa tbBancoEmpresa) {
        this.tbBancoEmpresa = tbBancoEmpresa;
    }

    public String getNumOperacion() {
        return numOperacion;
    }

    public void setNumOperacion(String numOperacion) {
        this.numOperacion = numOperacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @XmlTransient
    public Collection<TbChequePagos> getTbChequePagosCollection() {
        return tbChequePagosCollection;
    }

    public void setTbChequePagosCollection(Collection<TbChequePagos> tbChequePagosCollection) {
        this.tbChequePagosCollection = tbChequePagosCollection;
    }

    @XmlTransient
    public Collection<TbRecaudacionDiaria> getTbRecaudacionDiariaCollection() {
        return tbRecaudacionDiariaCollection;
    }

    public void setTbRecaudacionDiariaCollection(Collection<TbRecaudacionDiaria> tbRecaudacionDiariaCollection) {
        this.tbRecaudacionDiariaCollection = tbRecaudacionDiariaCollection;
    }

    @XmlTransient
    public Collection<TbDepositosComercialesVouchersBancarios> getTbDepositosComercialesVouchersBancariosCollection() {
        return tbDepositosComercialesVouchersBancariosCollection;
    }

    public void setTbDepositosComercialesVouchersBancariosCollection(Collection<TbDepositosComercialesVouchersBancarios> tbDepositosComercialesVouchersBancariosCollection) {
        this.tbDepositosComercialesVouchersBancariosCollection = tbDepositosComercialesVouchersBancariosCollection;
    }

    @XmlTransient
    public Collection<TbDepositosComercialesRemitoDetalle> getTbDepositosComercialesRemitoDetalleCollection() {
        return tbDepositosComercialesRemitoDetalleCollection;
    }

    public void setTbDepositosComercialesRemitoDetalleCollection(Collection<TbDepositosComercialesRemitoDetalle> tbDepositosComercialesRemitoDetalleCollection) {
        this.tbDepositosComercialesRemitoDetalleCollection = tbDepositosComercialesRemitoDetalleCollection;
    }

    @XmlTransient
    public Collection<TbRecaudacionDiariaSustento> getTbRecaudacionDiariaSustentoCollection() {
        return tbRecaudacionDiariaSustentoCollection;
    }

    public void setTbRecaudacionDiariaSustentoCollection(Collection<TbRecaudacionDiariaSustento> tbRecaudacionDiariaSustentoCollection) {
        this.tbRecaudacionDiariaSustentoCollection = tbRecaudacionDiariaSustentoCollection;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getIdUsuarioModificacion() {
        return idUsuarioModificacion;
    }

    public void setIdUsuarioModificacion(String idUsuarioModificacion) {
        this.idUsuarioModificacion = idUsuarioModificacion;
    }

    public short getIdEstadoChequeT() {
        return idEstadoChequeT;
    }

    public void setIdEstadoChequeT(short idEstadoChequeT) {
        this.idEstadoChequeT = idEstadoChequeT;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public String getNroDocumento() {
        return nroDocumento;
    }

    public void setNroDocumento(String nroDocumento) {
        this.nroDocumento = nroDocumento;
    }

    public String getIdTipoRegimenT() {
        return idTipoRegimenT;
    }

    public void setIdTipoRegimenT(String idTipoRegimenT) {
        this.idTipoRegimenT = idTipoRegimenT;
    }

    public String getNroExpediente() {
        return nroExpediente;
    }

    public void setNroExpediente(String nroExpediente) {
        this.nroExpediente = nroExpediente;
    }

    public boolean getFlagRetencionJudicial() {
        return flagRetencionJudicial;
    }

    public void setFlagRetencionJudicial(boolean flagRetencionJudicial) {
        this.flagRetencionJudicial = flagRetencionJudicial;
    }

    public String getCuentaContable() {
        return cuentaContable;
    }

    public void setCuentaContable(String cuentaContable) {
        this.cuentaContable = cuentaContable;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCheque != null ? idCorrCheque.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCheque)) {
            return false;
        }
        TbCheque other = (TbCheque) object;
        if ((this.idCorrCheque == null && other.idCorrCheque != null) || (this.idCorrCheque != null && !this.idCorrCheque.equals(other.idCorrCheque))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbCheque[ idCorrCheque=" + idCorrCheque + " ]";
    }

}
