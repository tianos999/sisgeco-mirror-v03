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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_cierre_diario_oficina_recaudacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findAll", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByIdCorrCierreOficinaRecaudacion", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.idCorrCierreOficinaRecaudacion = :idCorrCierreOficinaRecaudacion"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByFecha", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByHora", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.hora = :hora"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByDniUsuario", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.dniUsuario = :dniUsuario"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByNumeroRecibosFacturacion", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.numeroRecibosFacturacion = :numeroRecibosFacturacion"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByMontoRecibosFacturacion", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.montoRecibosFacturacion = :montoRecibosFacturacion"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByNumeroRecibosColateralesBoletas", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.numeroRecibosColateralesBoletas = :numeroRecibosColateralesBoletas"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByMontoRecibosColateralesBoletas", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.montoRecibosColateralesBoletas = :montoRecibosColateralesBoletas"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByNumeroRecibosColateralesFacturas", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.numeroRecibosColateralesFacturas = :numeroRecibosColateralesFacturas"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByMontoRecibosColateralesFacturas", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.montoRecibosColateralesFacturas = :montoRecibosColateralesFacturas"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByNumeroNotas", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.numeroNotas = :numeroNotas"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByMontoNotas", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.montoNotas = :montoNotas"),
    @NamedQuery(name = "TbCierreDiarioOficinaRecaudacion.findByTotalCierre", query = "SELECT t FROM TbCierreDiarioOficinaRecaudacion t WHERE t.totalCierre = :totalCierre")})
public class TbCierreDiarioOficinaRecaudacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_cierre_oficina_recaudacion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCierreDiarioOficinaRecaudacion")
    @SequenceGenerator(name = "myGeneradorTbCierreDiarioOficinaRecaudacion", sequenceName = "se_corr_cierre_oficina_recaudacion", allocationSize = 1)
    private Long idCorrCierreOficinaRecaudacion;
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
    @Column(name = "fecha_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProceso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_recibos_facturacion")
    private int numeroRecibosFacturacion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_recibos_facturacion")
    private BigDecimal montoRecibosFacturacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_recibos_colaterales_boletas")
    private int numeroRecibosColateralesBoletas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_recibos_colaterales_boletas")
    private BigDecimal montoRecibosColateralesBoletas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_recibos_colaterales_facturas")
    private int numeroRecibosColateralesFacturas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_recibos_colaterales_facturas")
    private BigDecimal montoRecibosColateralesFacturas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_notas")
    private int numeroNotas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_notas")
    private BigDecimal montoNotas;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_recibos_saneados")
    private int numeroRecibosSaneados;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_recibos_saneados")
    private BigDecimal montoRecibosSaneados;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_notas_cobranza")
    private int numeroNotasCobranza;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_notas_cobranza")
    private BigDecimal montoNotasCobranza;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_comprobantes_electronicos")
    private int numeroComprobantesElectronicos;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_comprobantes_electronicos")
    private BigDecimal montoComprobantesElectronicos;
    @Basic(optional = false)
    @NotNull
    @Column(name = "total_cierre")
    private BigDecimal totalCierre;
    @JoinColumn(name = "id_corr_oficina_recaudacion", referencedColumnName = "id_corr_oficina_recaudacion")
    @ManyToOne(optional = false)
    private TbOficinaRecaudacion tbOficinaRecaudacion;

    public TbCierreDiarioOficinaRecaudacion() {
    }

    public TbCierreDiarioOficinaRecaudacion(Long idCorrCierreOficinaRecaudacion) {
        this.idCorrCierreOficinaRecaudacion = idCorrCierreOficinaRecaudacion;
    }

    public TbCierreDiarioOficinaRecaudacion(Long idCorrCierreOficinaRecaudacion, Date fecha, Date hora, String dniUsuario, int numeroRecibosFacturacion, BigDecimal montoRecibosFacturacion, int numeroRecibosColateralesBoletas, BigDecimal montoRecibosColateralesBoletas, int numeroRecibosColateralesFacturas, BigDecimal montoRecibosColateralesFacturas, int numeroNotas, BigDecimal montoNotas, BigDecimal totalCierre) {
        this.idCorrCierreOficinaRecaudacion = idCorrCierreOficinaRecaudacion;
        this.fecha = fecha;
        this.hora = hora;
        this.dniUsuario = dniUsuario;
        this.numeroRecibosFacturacion = numeroRecibosFacturacion;
        this.montoRecibosFacturacion = montoRecibosFacturacion;
        this.numeroRecibosColateralesBoletas = numeroRecibosColateralesBoletas;
        this.montoRecibosColateralesBoletas = montoRecibosColateralesBoletas;
        this.numeroRecibosColateralesFacturas = numeroRecibosColateralesFacturas;
        this.montoRecibosColateralesFacturas = montoRecibosColateralesFacturas;
        this.numeroNotas = numeroNotas;
        this.montoNotas = montoNotas;
        this.totalCierre = totalCierre;
    }

    public BigDecimal getMontoRecibosSaneados() {
        return montoRecibosSaneados;
    }

    public void setMontoRecibosSaneados(BigDecimal montoRecibosSaneados) {
        this.montoRecibosSaneados = montoRecibosSaneados;
    }

    public int getNumeroRecibosSaneados() {
        return numeroRecibosSaneados;
    }

    public void setNumeroRecibosSaneados(int numeroRecibosSaneados) {
        this.numeroRecibosSaneados = numeroRecibosSaneados;
    }

    public Long getIdCorrCierreOficinaRecaudacion() {
        return idCorrCierreOficinaRecaudacion;
    }

    public void setIdCorrCierreOficinaRecaudacion(Long idCorrCierreOficinaRecaudacion) {
        this.idCorrCierreOficinaRecaudacion = idCorrCierreOficinaRecaudacion;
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

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }

    public int getNumeroRecibosFacturacion() {
        return numeroRecibosFacturacion;
    }

    public void setNumeroRecibosFacturacion(int numeroRecibosFacturacion) {
        this.numeroRecibosFacturacion = numeroRecibosFacturacion;
    }

    public BigDecimal getMontoRecibosFacturacion() {
        return montoRecibosFacturacion;
    }

    public void setMontoRecibosFacturacion(BigDecimal montoRecibosFacturacion) {
        this.montoRecibosFacturacion = montoRecibosFacturacion;
    }

    public int getNumeroRecibosColateralesBoletas() {
        return numeroRecibosColateralesBoletas;
    }

    public void setNumeroRecibosColateralesBoletas(int numeroRecibosColateralesBoletas) {
        this.numeroRecibosColateralesBoletas = numeroRecibosColateralesBoletas;
    }

    public BigDecimal getMontoRecibosColateralesBoletas() {
        return montoRecibosColateralesBoletas;
    }

    public void setMontoRecibosColateralesBoletas(BigDecimal montoRecibosColateralesBoletas) {
        this.montoRecibosColateralesBoletas = montoRecibosColateralesBoletas;
    }

    public int getNumeroRecibosColateralesFacturas() {
        return numeroRecibosColateralesFacturas;
    }

    public void setNumeroRecibosColateralesFacturas(int numeroRecibosColateralesFacturas) {
        this.numeroRecibosColateralesFacturas = numeroRecibosColateralesFacturas;
    }

    public BigDecimal getMontoRecibosColateralesFacturas() {
        return montoRecibosColateralesFacturas;
    }

    public void setMontoRecibosColateralesFacturas(BigDecimal montoRecibosColateralesFacturas) {
        this.montoRecibosColateralesFacturas = montoRecibosColateralesFacturas;
    }

    public int getNumeroNotas() {
        return numeroNotas;
    }

    public void setNumeroNotas(int numeroNotas) {
        this.numeroNotas = numeroNotas;
    }

    public BigDecimal getMontoNotas() {
        return montoNotas;
    }

    public void setMontoNotas(BigDecimal montoNotas) {
        this.montoNotas = montoNotas;
    }

    public int getNumeroComprobantesElectronicos() {
        return numeroComprobantesElectronicos;
    }

    public void setNumeroComprobantesElectronicos(int numeroComprobantesElectronicos) {
        this.numeroComprobantesElectronicos = numeroComprobantesElectronicos;
    }

    public BigDecimal getMontoComprobantesElectronicos() {
        return montoComprobantesElectronicos;
    }

    public void setMontoComprobantesElectronicos(BigDecimal montoComprobantesElectronicos) {
        this.montoComprobantesElectronicos = montoComprobantesElectronicos;
    }

    public BigDecimal getTotalCierre() {
        return totalCierre;
    }

    public void setTotalCierre(BigDecimal totalCierre) {
        this.totalCierre = totalCierre;
    }

    public Date getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(Date fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public TbOficinaRecaudacion getTbOficinaRecaudacion() {
        return tbOficinaRecaudacion;
    }

    public void setTbOficinaRecaudacion(TbOficinaRecaudacion tbOficinaRecaudacion) {
        this.tbOficinaRecaudacion = tbOficinaRecaudacion;
    }

    public int getNumeroNotasCobranza() {
        return numeroNotasCobranza;
    }

    public void setNumeroNotasCobranza(int numeroNotasCobranza) {
        this.numeroNotasCobranza = numeroNotasCobranza;
    }

    public BigDecimal getMontoNotasCobranza() {
        return montoNotasCobranza;
    }

    public void setMontoNotasCobranza(BigDecimal montoNotasCobranza) {
        this.montoNotasCobranza = montoNotasCobranza;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCierreOficinaRecaudacion != null ? idCorrCierreOficinaRecaudacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCierreDiarioOficinaRecaudacion)) {
            return false;
        }
        TbCierreDiarioOficinaRecaudacion other = (TbCierreDiarioOficinaRecaudacion) object;
        if ((this.idCorrCierreOficinaRecaudacion == null && other.idCorrCierreOficinaRecaudacion != null) || (this.idCorrCierreOficinaRecaudacion != null && !this.idCorrCierreOficinaRecaudacion.equals(other.idCorrCierreOficinaRecaudacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbCierreDiarioOficinaRecaudacion{" + "idCorrCierreOficinaRecaudacion=" + idCorrCierreOficinaRecaudacion + ", fecha=" + fecha + ", hora=" + hora + ", fechaProceso=" + fechaProceso + ", dniUsuario=" + dniUsuario + ", numeroRecibosFacturacion=" + numeroRecibosFacturacion + ", montoRecibosFacturacion=" + montoRecibosFacturacion + ", numeroRecibosColateralesBoletas=" + numeroRecibosColateralesBoletas + ", montoRecibosColateralesBoletas=" + montoRecibosColateralesBoletas + ", numeroRecibosColateralesFacturas=" + numeroRecibosColateralesFacturas + ", montoRecibosColateralesFacturas=" + montoRecibosColateralesFacturas + ", numeroNotas=" + numeroNotas + ", montoNotas=" + montoNotas + ", numeroRecibosSaneados=" + numeroRecibosSaneados + ", montoRecibosSaneados=" + montoRecibosSaneados + ", totalCierre=" + totalCierre + ", tbOficinaRecaudacion=" + tbOficinaRecaudacion + '}';
    }
    
}
