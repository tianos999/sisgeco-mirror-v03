/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_historico_interes_suministro")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoInteresSuministro.findAll", query = "SELECT t FROM TbHistoricoInteresSuministro t"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByNumHistoricoInteresSuministro", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.numHistoricoInteresSuministro = :numHistoricoInteresSuministro"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByNumInscripcion", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByMontoDeuda", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.montoDeuda = :montoDeuda"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByTasaInteres", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.tasaInteres = :tasaInteres"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByInteresCalculado", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.interesCalculado = :interesCalculado"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByDiasVencidoUltRecibo", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.diasVencidoUltRecibo = :diasVencidoUltRecibo"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByDiasDeUnPeriodo", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.diasDeUnPeriodo = :diasDeUnPeriodo"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByIdPeriodoAnio", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByIdPeriodoMes", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByFechaFacturacion", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.fechaFacturacion = :fechaFacturacion"),
    @NamedQuery(name = "TbHistoricoInteresSuministro.findByFechaVencimientoUltRecibo", query = "SELECT t FROM TbHistoricoInteresSuministro t WHERE t.fechaVencimientoUltRecibo = :fechaVencimientoUltRecibo")})
public class TbHistoricoInteresSuministro implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_historico_interes_suministro")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbHistoricoInteresSuministro")
    @SequenceGenerator(name="myGeneradorTbHistoricoInteresSuministro", sequenceName="tb_historico_interes_suminist_num_historico_interes_suminis_seq",allocationSize=1)
    private Long numHistoricoInteresSuministro;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_deuda")
    private BigDecimal montoDeuda;
    @Basic(optional = false)
    @Column(name = "tasa_interes")
    private BigDecimal tasaInteres;
    @Basic(optional = false)
    @Column(name = "interes_calculado")
    private BigDecimal interesCalculado;
    @Basic(optional = false)
    @Column(name = "dias_vencido_ult_recibo")
    private int diasVencidoUltRecibo;
    @Basic(optional = false)
    @Column(name = "dias_de_un_periodo")
    private int diasDeUnPeriodo;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "fecha_facturacion")
    @Temporal(TemporalType.DATE)
    private Date fechaFacturacion;
    @Basic(optional = false)
    @Column(name = "fecha_vencimiento_ult_recibo")
    @Temporal(TemporalType.DATE)
    private Date fechaVencimientoUltRecibo;
    @Basic(optional = false)
    @Column(name = "id_momento")
    private int idMomento;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbHistoricoInteresSuministro")
    private Collection<TbHistoricoInteresSuministroDetalle> tbHistoricoInteresSuministroDetalleCollection;

    public TbHistoricoInteresSuministro() {
    }

    public TbHistoricoInteresSuministro(Long numHistoricoInteresSuministro) {
        this.numHistoricoInteresSuministro = numHistoricoInteresSuministro;
    }

    public TbHistoricoInteresSuministro(Long numHistoricoInteresSuministro, long numInscripcion, BigDecimal montoDeuda, BigDecimal tasaInteres, BigDecimal interesCalculado, int diasVencidoUltRecibo, int diasDeUnPeriodo, int idPeriodoAnio, int idPeriodoMes, Date fechaFacturacion, Date fechaVencimientoUltRecibo, int idMomento) {
        this.numHistoricoInteresSuministro = numHistoricoInteresSuministro;
        this.numInscripcion = numInscripcion;
        this.montoDeuda = montoDeuda;
        this.tasaInteres = tasaInteres;
        this.interesCalculado = interesCalculado;
        this.diasVencidoUltRecibo = diasVencidoUltRecibo;
        this.diasDeUnPeriodo = diasDeUnPeriodo;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.fechaFacturacion = fechaFacturacion;
        this.fechaVencimientoUltRecibo = fechaVencimientoUltRecibo;
        this.idMomento = idMomento;
    }

    public Long getNumHistoricoInteresSuministro() {
        return numHistoricoInteresSuministro;
    }

    public void setNumHistoricoInteresSuministro(Long numHistoricoInteresSuministro) {
        this.numHistoricoInteresSuministro = numHistoricoInteresSuministro;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getMontoDeuda() {
        return montoDeuda;
    }

    public void setMontoDeuda(BigDecimal montoDeuda) {
        this.montoDeuda = montoDeuda;
    }

    public BigDecimal getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(BigDecimal tasaInteres) {
        this.tasaInteres = tasaInteres;
    }

    public BigDecimal getInteresCalculado() {
        return interesCalculado;
    }

    public void setInteresCalculado(BigDecimal interesCalculado) {
        this.interesCalculado = interesCalculado;
    }

    public int getDiasVencidoUltRecibo() {
        return diasVencidoUltRecibo;
    }

    public void setDiasVencidoUltRecibo(int diasVencidoUltRecibo) {
        this.diasVencidoUltRecibo = diasVencidoUltRecibo;
    }

    public int getDiasDeUnPeriodo() {
        return diasDeUnPeriodo;
    }

    public void setDiasDeUnPeriodo(int diasDeUnPeriodo) {
        this.diasDeUnPeriodo = diasDeUnPeriodo;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public Date getFechaFacturacion() {
        return fechaFacturacion;
    }

    public void setFechaFacturacion(Date fechaFacturacion) {
        this.fechaFacturacion = fechaFacturacion;
    }

    public Date getFechaVencimientoUltRecibo() {
        return fechaVencimientoUltRecibo;
    }

    public void setFechaVencimientoUltRecibo(Date fechaVencimientoUltRecibo) {
        this.fechaVencimientoUltRecibo = fechaVencimientoUltRecibo;
    }
    
    public int getIdMomento() {
        return idMomento;
    }

    public void setIdMomento(int idMomento) {
        this.idMomento = idMomento;
    }
    
    @XmlTransient
    public Collection<TbHistoricoInteresSuministroDetalle> getTbHistoricoInteresSuministroDetalleCollection() {
        return tbHistoricoInteresSuministroDetalleCollection;
    }

    public void setTbHistoricoInteresSuministroDetalleCollection(Collection<TbHistoricoInteresSuministroDetalle> tbHistoricoInteresSuministroDetalleCollection) {
        this.tbHistoricoInteresSuministroDetalleCollection = tbHistoricoInteresSuministroDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numHistoricoInteresSuministro != null ? numHistoricoInteresSuministro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoInteresSuministro)) {
            return false;
        }
        TbHistoricoInteresSuministro other = (TbHistoricoInteresSuministro) object;
        if ((this.numHistoricoInteresSuministro == null && other.numHistoricoInteresSuministro != null) || (this.numHistoricoInteresSuministro != null && !this.numHistoricoInteresSuministro.equals(other.numHistoricoInteresSuministro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbHistoricoInteresSuministro[ numHistoricoInteresSuministro=" + numHistoricoInteresSuministro + " ]";
    }
    
}
