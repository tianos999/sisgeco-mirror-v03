/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_depositos_comerciales_vouchers_tarjetas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findAll", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByIdCorrDepositosComercialesVoucherTarjetas", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.idCorrDepositosComercialesVoucherTarjetas = :idCorrDepositosComercialesVoucherTarjetas"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByFecha", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByIdCorrLocalidad", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.idCorrLocalidad = :idCorrLocalidad"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByIdCorrTipoPagoRecibo", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.idCorrTipoPagoRecibo = :idCorrTipoPagoRecibo"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByTarjeta", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.tarjeta = :tarjeta"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByMontoTarjetaSisgeco", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.montoTarjetaSisgeco = :montoTarjetaSisgeco"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByNumeroOperacion", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.numeroOperacion = :numeroOperacion"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByFechaAbono", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.fechaAbono = :fechaAbono"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByIdCorrBancoEmpresa", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.idCorrBancoEmpresa = :idCorrBancoEmpresa"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByNumeroCuentaCorrienteDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.numeroCuentaCorrienteDeposito = :numeroCuentaCorrienteDeposito"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByImporteBrutoDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.importeBrutoDeposito = :importeBrutoDeposito"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByImporteNetoDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.importeNetoDeposito = :importeNetoDeposito"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByImporteComisionDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.importeComisionDeposito = :importeComisionDeposito"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByImporteIgvDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.importeIgvDeposito = :importeIgvDeposito"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByImportePortesDeposito", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.importePortesDeposito = :importePortesDeposito"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByObservaciones", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByIdUsuarioRegistro", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByNombresUsuarioRegistro", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.nombresUsuarioRegistro = :nombresUsuarioRegistro"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByFechaRegistro", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbDepositosComercialesVouchersTarjetas.findByCantidadDeOperaciones", query = "SELECT t FROM TbDepositosComercialesVouchersTarjetas t WHERE t.cantidadDeOperaciones = :cantidadDeOperaciones")})
public class TbDepositosComercialesVouchersTarjetas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbDepositosComercialesVouchersTarjetas")
    @SequenceGenerator(name = "myGeneradorTbDepositosComercialesVouchersTarjetas", sequenceName = "tb_depositos_comerciales_vouc_id_corr_depositos_comerciale_seq1", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_depositos_comerciales_voucher_tarjetas")
    private Long idCorrDepositosComercialesVoucherTarjetas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_localidad")
    private long idCorrLocalidad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_tipo_pago_recibo")
    private long idCorrTipoPagoRecibo;
    @Size(max = 2147483647)
    @Column(name = "tarjeta")
    private String tarjeta;
    @Column(name = "monto_tarjeta_sisgeco")
    private BigDecimal montoTarjetaSisgeco;
    @Size(max = 16)
    @Column(name = "numero_operacion")
    private String numeroOperacion;
    @Column(name = "fecha_abono")
    @Temporal(TemporalType.DATE)
    private Date fechaAbono;
    @Column(name = "id_corr_banco_empresa")
    private Long idCorrBancoEmpresa;
    @Size(max = 50)
    @Column(name = "numero_cuenta_corriente_deposito")
    private String numeroCuentaCorrienteDeposito;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "importe_bruto_deposito")
    private BigDecimal importeBrutoDeposito;
    @Column(name = "importe_neto_deposito")
    private BigDecimal importeNetoDeposito;
    @Column(name = "importe_comision_deposito")
    private BigDecimal importeComisionDeposito;
    @Column(name = "importe_igv_deposito")
    private BigDecimal importeIgvDeposito;
    @Column(name = "importe_portes_deposito")
    private BigDecimal importePortesDeposito;
    @Size(max = 256)
    @Column(name = "observaciones")
    private String observaciones;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Size(max = 50)
    @Column(name = "nombres_usuario_registro")
    private String nombresUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "cantidad_de_operaciones")
    private Integer cantidadDeOperaciones;
    @Column(name = "id_tarjeta_adicional_t")
    private String idTarjetaAdicionalT;
    @Column(name = "id_grupo_recaudador_t")
    private Integer idGrupoRecaudadorT;
    
    public TbDepositosComercialesVouchersTarjetas() {
    }

    public TbDepositosComercialesVouchersTarjetas(Long idCorrDepositosComercialesVoucherTarjetas) {
        this.idCorrDepositosComercialesVoucherTarjetas = idCorrDepositosComercialesVoucherTarjetas;
    }

    public TbDepositosComercialesVouchersTarjetas(Long idCorrDepositosComercialesVoucherTarjetas, Date fecha, long idCorrLocalidad, long idCorrTipoPagoRecibo) {
        this.idCorrDepositosComercialesVoucherTarjetas = idCorrDepositosComercialesVoucherTarjetas;
        this.fecha = fecha;
        this.idCorrLocalidad = idCorrLocalidad;
        this.idCorrTipoPagoRecibo = idCorrTipoPagoRecibo;
    }

    public Long getIdCorrDepositosComercialesVoucherTarjetas() {
        return idCorrDepositosComercialesVoucherTarjetas;
    }

    public void setIdCorrDepositosComercialesVoucherTarjetas(Long idCorrDepositosComercialesVoucherTarjetas) {
        this.idCorrDepositosComercialesVoucherTarjetas = idCorrDepositosComercialesVoucherTarjetas;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public long getIdCorrLocalidad() {
        return idCorrLocalidad;
    }

    public void setIdCorrLocalidad(long idCorrLocalidad) {
        this.idCorrLocalidad = idCorrLocalidad;
    }

    public long getIdCorrTipoPagoRecibo() {
        return idCorrTipoPagoRecibo;
    }

    public void setIdCorrTipoPagoRecibo(long idCorrTipoPagoRecibo) {
        this.idCorrTipoPagoRecibo = idCorrTipoPagoRecibo;
    }

    public String getTarjeta() {
        return tarjeta;
    }

    public void setTarjeta(String tarjeta) {
        this.tarjeta = tarjeta;
    }

    public BigDecimal getMontoTarjetaSisgeco() {
        return montoTarjetaSisgeco;
    }

    public void setMontoTarjetaSisgeco(BigDecimal montoTarjetaSisgeco) {
        this.montoTarjetaSisgeco = montoTarjetaSisgeco;
    }

    public String getNumeroOperacion() {
        return numeroOperacion;
    }

    public void setNumeroOperacion(String numeroOperacion) {
        this.numeroOperacion = numeroOperacion;
    }

    public Date getFechaAbono() {
        return fechaAbono;
    }

    public void setFechaAbono(Date fechaAbono) {
        this.fechaAbono = fechaAbono;
    }

    public Long getIdCorrBancoEmpresa() {
        return idCorrBancoEmpresa;
    }

    public void setIdCorrBancoEmpresa(Long idCorrBancoEmpresa) {
        this.idCorrBancoEmpresa = idCorrBancoEmpresa;
    }

    public String getNumeroCuentaCorrienteDeposito() {
        return numeroCuentaCorrienteDeposito;
    }

    public void setNumeroCuentaCorrienteDeposito(String numeroCuentaCorrienteDeposito) {
        this.numeroCuentaCorrienteDeposito = numeroCuentaCorrienteDeposito;
    }

    public BigDecimal getImporteBrutoDeposito() {
        return importeBrutoDeposito;
    }

    public void setImporteBrutoDeposito(BigDecimal importeBrutoDeposito) {
        this.importeBrutoDeposito = importeBrutoDeposito;
    }

    public BigDecimal getImporteNetoDeposito() {
        return importeNetoDeposito;
    }

    public void setImporteNetoDeposito(BigDecimal importeNetoDeposito) {
        this.importeNetoDeposito = importeNetoDeposito;
    }

    public BigDecimal getImporteComisionDeposito() {
        return importeComisionDeposito;
    }

    public void setImporteComisionDeposito(BigDecimal importeComisionDeposito) {
        this.importeComisionDeposito = importeComisionDeposito;
    }

    public BigDecimal getImporteIgvDeposito() {
        return importeIgvDeposito;
    }

    public void setImporteIgvDeposito(BigDecimal importeIgvDeposito) {
        this.importeIgvDeposito = importeIgvDeposito;
    }

    public BigDecimal getImportePortesDeposito() {
        return importePortesDeposito;
    }

    public void setImportePortesDeposito(BigDecimal importePortesDeposito) {
        this.importePortesDeposito = importePortesDeposito;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombresUsuarioRegistro() {
        return nombresUsuarioRegistro;
    }

    public void setNombresUsuarioRegistro(String nombresUsuarioRegistro) {
        this.nombresUsuarioRegistro = nombresUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getCantidadDeOperaciones() {
        return cantidadDeOperaciones;
    }

    public void setCantidadDeOperaciones(Integer cantidadDeOperaciones) {
        this.cantidadDeOperaciones = cantidadDeOperaciones;
    }

    public String getIdTarjetaAdicionalT() {
        return idTarjetaAdicionalT;
    }

    public void setIdTarjetaAdicionalT(String idTarjetaAdicionalT) {
        this.idTarjetaAdicionalT = idTarjetaAdicionalT;
    }

    public Integer getIdGrupoRecaudadorT() {
        return idGrupoRecaudadorT;
    }

    public void setIdGrupoRecaudadorT(Integer idGrupoRecaudadorT) {
        this.idGrupoRecaudadorT = idGrupoRecaudadorT;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDepositosComercialesVoucherTarjetas != null ? idCorrDepositosComercialesVoucherTarjetas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDepositosComercialesVouchersTarjetas)) {
            return false;
        }
        TbDepositosComercialesVouchersTarjetas other = (TbDepositosComercialesVouchersTarjetas) object;
        if ((this.idCorrDepositosComercialesVoucherTarjetas == null && other.idCorrDepositosComercialesVoucherTarjetas != null) || (this.idCorrDepositosComercialesVoucherTarjetas != null && !this.idCorrDepositosComercialesVoucherTarjetas.equals(other.idCorrDepositosComercialesVoucherTarjetas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbDepositosComercialesVouchersTarjetas[ idCorrDepositosComercialesVoucherTarjetas=" + idCorrDepositosComercialesVoucherTarjetas + " ]";
    }

}
