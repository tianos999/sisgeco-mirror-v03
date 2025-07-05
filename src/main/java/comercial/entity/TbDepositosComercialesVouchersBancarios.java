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
 * @author jacostap
 */
@Entity
@Table(name = "tb_depositos_comerciales_vouchers_bancarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDepositosComercialesVouchersBancarios.findAll", query = "SELECT t FROM TbDepositosComercialesVouchersBancarios t"),
    @NamedQuery(name = "TbDepositosComercialesVouchersBancarios.findByIdCorrDepositosComercialesVouchersBancarios", query = "SELECT t FROM TbDepositosComercialesVouchersBancarios t WHERE t.idCorrDepositosComercialesVouchersBancarios = :idCorrDepositosComercialesVouchersBancarios"),
    @NamedQuery(name = "TbDepositosComercialesVouchersBancarios.findByNumeroOperacion", query = "SELECT t FROM TbDepositosComercialesVouchersBancarios t WHERE t.numeroOperacion = :numeroOperacion"),
    @NamedQuery(name = "TbDepositosComercialesVouchersBancarios.findByFechaDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersBancarios t WHERE t.fechaDeposito = :fechaDeposito"),
    @NamedQuery(name = "TbDepositosComercialesVouchersBancarios.findByHoraDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersBancarios t WHERE t.horaDeposito = :horaDeposito"),
    @NamedQuery(name = "TbDepositosComercialesVouchersBancarios.findByNumeroCuentaCorrienteDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersBancarios t WHERE t.numeroCuentaCorrienteDeposito = :numeroCuentaCorrienteDeposito"),
    @NamedQuery(name = "TbDepositosComercialesVouchersBancarios.findByImporteDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersBancarios t WHERE t.importeDeposito = :importeDeposito")})
public class TbDepositosComercialesVouchersBancarios implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_depositos_comerciales_vouchers_bancarios")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbDepositosComercialesVouchersBancarios")
    @SequenceGenerator(name="myGeneradorTbDepositosComercialesVouchersBancarios", sequenceName="tb_depositos_comerciales_vouc_id_corr_depositos_comerciales_seq",allocationSize=1)
    private Long idCorrDepositosComercialesVouchersBancarios;
    @Basic(optional = false)
    @Column(name = "numero_operacion")
    private String numeroOperacion;
    @Basic(optional = false)
    @Column(name = "fecha_deposito")
    @Temporal(TemporalType.DATE)
    private Date fechaDeposito;
    @Basic(optional = false)
    @Column(name = "hora_deposito")
    @Temporal(TemporalType.TIME)
    private Date horaDeposito;
    @Basic(optional = false)
    @Column(name = "numero_cuenta_corriente_deposito")
    private String numeroCuentaCorrienteDeposito;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "importe_deposito")
    private BigDecimal importeDeposito;
    @Basic(optional = false)
    @Column(name = "diferencial_deposito")
    private BigDecimal diferencialDeposito;
    @Column(name = "observaciones")
    private String observaciones;
    @Basic(optional = false)
    @Column(name = "id_estado_voucher_t")
    private String idEstadoVoucherT;
    @Column(name = "id_usuario_confirmacion")
    private String idUsuarioConfirmacion;
    @Column(name = "fecha_confirmacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaConfirmacion;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @JoinColumn(name = "id_corr_depositos_comerciales", referencedColumnName = "id_corr_depositos_comerciales")
    @ManyToOne(optional = false)
    private TbDepositosComerciales tbDepositosComerciales;
    @JoinColumn(name = "id_corr_cheque", referencedColumnName = "id_corr_cheque")
    @ManyToOne
    private TbCheque tbCheque;
    @JoinColumn(name = "id_corr_banco_empresa", referencedColumnName = "id_corr_banco_empresa")
    @ManyToOne(optional = false)
    private TbBancoEmpresa tbBancoEmpresa;

    public TbDepositosComercialesVouchersBancarios() {
    }

    public TbDepositosComercialesVouchersBancarios(Long idCorrDepositosComercialesVouchersBancarios) {
        this.idCorrDepositosComercialesVouchersBancarios = idCorrDepositosComercialesVouchersBancarios;
    }

    public TbDepositosComercialesVouchersBancarios(Long idCorrDepositosComercialesVouchersBancarios, String numeroOperacion, Date fechaDeposito, Date horaDeposito, String numeroCuentaCorrienteDeposito, BigDecimal importeDeposito) {
        this.idCorrDepositosComercialesVouchersBancarios = idCorrDepositosComercialesVouchersBancarios;
        this.numeroOperacion = numeroOperacion;
        this.fechaDeposito = fechaDeposito;
        this.horaDeposito = horaDeposito;
        this.numeroCuentaCorrienteDeposito = numeroCuentaCorrienteDeposito;
        this.importeDeposito = importeDeposito;
    }

    public Long getIdCorrDepositosComercialesVouchersBancarios() {
        return idCorrDepositosComercialesVouchersBancarios;
    }

    public void setIdCorrDepositosComercialesVouchersBancarios(Long idCorrDepositosComercialesVouchersBancarios) {
        this.idCorrDepositosComercialesVouchersBancarios = idCorrDepositosComercialesVouchersBancarios;
    }

    public String getNumeroOperacion() {
        return numeroOperacion;
    }

    public void setNumeroOperacion(String numeroOperacion) {
        this.numeroOperacion = numeroOperacion;
    }

    public Date getFechaDeposito() {
        return fechaDeposito;
    }

    public void setFechaDeposito(Date fechaDeposito) {
        this.fechaDeposito = fechaDeposito;
    }

    public Date getHoraDeposito() {
        return horaDeposito;
    }

    public void setHoraDeposito(Date horaDeposito) {
        this.horaDeposito = horaDeposito;
    }

    public String getNumeroCuentaCorrienteDeposito() {
        return numeroCuentaCorrienteDeposito;
    }

    public void setNumeroCuentaCorrienteDeposito(String numeroCuentaCorrienteDeposito) {
        this.numeroCuentaCorrienteDeposito = numeroCuentaCorrienteDeposito;
    }

    public BigDecimal getImporteDeposito() {
        return importeDeposito;
    }

    public void setImporteDeposito(BigDecimal importeDeposito) {
        this.importeDeposito = importeDeposito;
    }

    public BigDecimal getDiferencialDeposito() {
        return diferencialDeposito;
    }

    public void setDiferencialDeposito(BigDecimal diferencialDeposito) {
        this.diferencialDeposito = diferencialDeposito;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getIdEstadoVoucherT() {
        return idEstadoVoucherT;
    }

    public void setIdEstadoVoucherT(String idEstadoVoucherT) {
        this.idEstadoVoucherT = idEstadoVoucherT;
    }

    public String getIdUsuarioConfirmacion() {
        return idUsuarioConfirmacion;
    }

    public void setIdUsuarioConfirmacion(String idUsuarioConfirmacion) {
        this.idUsuarioConfirmacion = idUsuarioConfirmacion;
    }   

    public Date getFechaConfirmacion() {
        return fechaConfirmacion;
    }

    public void setFechaConfirmacion(Date fechaConfirmacion) {
        this.fechaConfirmacion = fechaConfirmacion;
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

    public TbDepositosComerciales getTbDepositosComerciales() {
        return tbDepositosComerciales;
    }

    public void setTbDepositosComerciales(TbDepositosComerciales tbDepositosComerciales) {
        this.tbDepositosComerciales = tbDepositosComerciales;
    }

    public TbCheque getTbCheque() {
        return tbCheque;
    }

    public void setTbCheque(TbCheque tbCheque) {
        this.tbCheque = tbCheque;
    }

    public TbBancoEmpresa getTbBancoEmpresa() {
        return tbBancoEmpresa;
    }

    public void setTbBancoEmpresa(TbBancoEmpresa tbBancoEmpresa) {
        this.tbBancoEmpresa = tbBancoEmpresa;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDepositosComercialesVouchersBancarios != null ? idCorrDepositosComercialesVouchersBancarios.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDepositosComercialesVouchersBancarios)) {
            return false;
        }
        TbDepositosComercialesVouchersBancarios other = (TbDepositosComercialesVouchersBancarios) object;
        if ((this.idCorrDepositosComercialesVouchersBancarios == null && other.idCorrDepositosComercialesVouchersBancarios != null) || (this.idCorrDepositosComercialesVouchersBancarios != null && !this.idCorrDepositosComercialesVouchersBancarios.equals(other.idCorrDepositosComercialesVouchersBancarios))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbDepositosComercialesVouchersBancarios[ idCorrDepositosComercialesVouchersBancarios=" + idCorrDepositosComercialesVouchersBancarios + " ]";
    }
    
}
