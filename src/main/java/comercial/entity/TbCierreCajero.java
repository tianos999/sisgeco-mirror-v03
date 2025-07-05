/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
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
@Table(name = "tb_cierre_cajero")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCierreCajero.findAll", query = "SELECT t FROM TbCierreCajero t"),
    @NamedQuery(name = "TbCierreCajero.findByIdCorrCierreOperador", query = "SELECT t FROM TbCierreCajero t WHERE t.idCorrCierreOperador = :idCorrCierreOperador"),
    @NamedQuery(name = "TbCierreCajero.findByIdCorrOficinaRecaudacion", query = "SELECT t FROM TbCierreCajero t WHERE t.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion"),
    @NamedQuery(name = "TbCierreCajero.findByFecha", query = "SELECT t FROM TbCierreCajero t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbCierreCajero.findByHora", query = "SELECT t FROM TbCierreCajero t WHERE t.hora = :hora"),
    @NamedQuery(name = "TbCierreCajero.findByDniRecaudador", query = "SELECT t FROM TbCierreCajero t WHERE t.dniRecaudador = :dniRecaudador"),
    @NamedQuery(name = "TbCierreCajero.findByNumeroRecibosFacturacion", query = "SELECT t FROM TbCierreCajero t WHERE t.numeroRecibosFacturacion = :numeroRecibosFacturacion"),
    @NamedQuery(name = "TbCierreCajero.findByMontoRecibosFacturacion", query = "SELECT t FROM TbCierreCajero t WHERE t.montoRecibosFacturacion = :montoRecibosFacturacion"),
    @NamedQuery(name = "TbCierreCajero.findByNumeroRecibosColateralesBoletas", query = "SELECT t FROM TbCierreCajero t WHERE t.numeroRecibosColateralesBoletas = :numeroRecibosColateralesBoletas"),
    @NamedQuery(name = "TbCierreCajero.findByMontoRecibosColateralesBoletas", query = "SELECT t FROM TbCierreCajero t WHERE t.montoRecibosColateralesBoletas = :montoRecibosColateralesBoletas"),
    @NamedQuery(name = "TbCierreCajero.findByNumeroRecibosColateralesFacturas", query = "SELECT t FROM TbCierreCajero t WHERE t.numeroRecibosColateralesFacturas = :numeroRecibosColateralesFacturas"),
    @NamedQuery(name = "TbCierreCajero.findByMontoRecibosColateralesFacturas", query = "SELECT t FROM TbCierreCajero t WHERE t.montoRecibosColateralesFacturas = :montoRecibosColateralesFacturas"),
    @NamedQuery(name = "TbCierreCajero.findByNumeroNotas", query = "SELECT t FROM TbCierreCajero t WHERE t.numeroNotas = :numeroNotas"),
    @NamedQuery(name = "TbCierreCajero.findByMontoNotas", query = "SELECT t FROM TbCierreCajero t WHERE t.montoNotas = :montoNotas"),
    @NamedQuery(name = "TbCierreCajero.findByTotalCierre", query = "SELECT t FROM TbCierreCajero t WHERE t.totalCierre = :totalCierre"),
    @NamedQuery(name = "TbCierreCajero.findByIdCorrCierreOficinaRecaudacion", query = "SELECT t FROM TbCierreCajero t WHERE t.idCorrCierreOficinaRecaudacion = :idCorrCierreOficinaRecaudacion")})
public class TbCierreCajero implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_cierre_operador")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCierreCajero")
    @SequenceGenerator(name = "myGeneradorTbCierreCajero", sequenceName = "se_corr_cierre_operador", allocationSize = 1)
    private Long idCorrCierreOperador;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_oficina_recaudacion")
    private long idCorrOficinaRecaudacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;    
    @Column(name = "fecha_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProceso;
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
    @Column(name = "numero_recibos_saneados")
    private int numeroRecibosSaneados;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_recibos_saneados")
    private BigDecimal montoRecibosSaneados;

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
    @Column(name = "id_corr_cierre_oficina_recaudacion")
    private BigInteger idCorrCierreOficinaRecaudacion;
    @OneToMany(mappedBy = "tbCierreCajero")
    private Collection<TbRecaudacionDiaria> tbRecaudacionDiariaCollection;

    public TbCierreCajero() {
    }

    public TbCierreCajero(Long idCorrCierreOperador) {
        this.idCorrCierreOperador = idCorrCierreOperador;
    }

    public TbCierreCajero(Long idCorrCierreOperador, long idCorrOficinaRecaudacion, Date fecha, Date hora, String dniRecaudador, int numeroRecibosFacturacion, BigDecimal montoRecibosFacturacion, int numeroRecibosColateralesBoletas, BigDecimal montoRecibosColateralesBoletas, int numeroRecibosColateralesFacturas, BigDecimal montoRecibosColateralesFacturas, int numeroNotas, BigDecimal montoNotas, BigDecimal totalCierre) {
        this.idCorrCierreOperador = idCorrCierreOperador;
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
        this.fecha = fecha;
        this.hora = hora;
        this.dniRecaudador = dniRecaudador;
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

    public Long getIdCorrCierreOperador() {
        return idCorrCierreOperador;
    }

    public void setIdCorrCierreOperador(Long idCorrCierreOperador) {
        this.idCorrCierreOperador = idCorrCierreOperador;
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

    public BigInteger getIdCorrCierreOficinaRecaudacion() {
        return idCorrCierreOficinaRecaudacion;
    }

    public void setIdCorrCierreOficinaRecaudacion(BigInteger idCorrCierreOficinaRecaudacion) {
        this.idCorrCierreOficinaRecaudacion = idCorrCierreOficinaRecaudacion;
    }

    public void setFechaProceso(Date fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public Date getFechaProceso() {
        return fechaProceso;
    }

    @XmlTransient
    public Collection<TbRecaudacionDiaria> getTbRecaudacionDiariaCollection() {
        return tbRecaudacionDiariaCollection;
    }

    public void setTbRecaudacionDiariaCollection(Collection<TbRecaudacionDiaria> tbRecaudacionDiariaCollection) {
        this.tbRecaudacionDiariaCollection = tbRecaudacionDiariaCollection;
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
        hash += (idCorrCierreOperador != null ? idCorrCierreOperador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCierreCajero)) {
            return false;
        }
        TbCierreCajero other = (TbCierreCajero) object;
        if ((this.idCorrCierreOperador == null && other.idCorrCierreOperador != null) || (this.idCorrCierreOperador != null && !this.idCorrCierreOperador.equals(other.idCorrCierreOperador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "fe.TbCierreCajero[ idCorrCierreOperador=" + idCorrCierreOperador + " ]";
    }
}
