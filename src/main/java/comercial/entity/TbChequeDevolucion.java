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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author pk
 */
@Entity
@Table(name = "tb_cheque_devolucion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbChequeDevolucion.findAll", query = "SELECT t FROM TbChequeDevolucion t"),
    @NamedQuery(name = "TbChequeDevolucion.findByIdCorrChequeDevolucion", query = "SELECT t FROM TbChequeDevolucion t WHERE t.idCorrChequeDevolucion = :idCorrChequeDevolucion"),
    @NamedQuery(name = "TbChequeDevolucion.findByNumSolicitud", query = "SELECT t FROM TbChequeDevolucion t WHERE t.tbSolicitudServicio.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbChequeDevolucion.findByIdBancoNumCheque", query = "SELECT t FROM TbChequeDevolucion t WHERE t.tbBancoEmpresa.idCorrBancoEmpresa = :idBanco and t.codigoCheque = :numCheque"),
    @NamedQuery(name = "TbChequeDevolucion.findByCodigoCheque", query = "SELECT t FROM TbChequeDevolucion t WHERE t.codigoCheque = :codigoCheque"),
    @NamedQuery(name = "TbChequeDevolucion.findByCodigoGenerado", query = "SELECT t FROM TbChequeDevolucion t WHERE t.codigoGenerado = :codigoGenerado"),
    @NamedQuery(name = "TbChequeDevolucion.findByMonto", query = "SELECT t FROM TbChequeDevolucion t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbChequeDevolucion.findByFechaCheque", query = "SELECT t FROM TbChequeDevolucion t WHERE t.fechaCheque = :fechaCheque"),
    @NamedQuery(name = "TbChequeDevolucion.findByFechaRegistro", query = "SELECT t FROM TbChequeDevolucion t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbChequeDevolucion.findByIdUsuarioRegistro", query = "SELECT t FROM TbChequeDevolucion t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")
})
public class TbChequeDevolucion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_cheque_devolucion")
//    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbCheque")
//    @SequenceGenerator(name="myGeneradorTbCheque", sequenceName="se_corr_cheque",allocationSize=1)
    private Long idCorrChequeDevolucion;
    @Column(name = "codigo_cheque")
    private String codigoCheque;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation    
    @Column(name = "codigo_generado")
    private String codigoGenerado;
    @Column(name = "monto")
    private BigDecimal monto;
    @Basic(optional = false)
    @Column(name = "fecha_cheque")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCheque;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "numero_cuenta_corriente")
    private String numeroCuentaCorriente;        
    @Column(name = "num_operacion")
    private String numOperacion;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "fecha_modificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaModificacion;
    @Column(name = "id_usuario_modificacion")
    private String idUsuarioModificacion;
    @Column(name = "nombre_usuario_modificacion")
    private String nombreUsuarioModificacion;
    @Column(name = "id_estado_cheque_devolucion_t")
    private short idEstadoChequeDevolucionT;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Column(name = "nombre_usuario_anulacion")
    private String nombreUsuarioAnulacion;
    @JoinColumn(name = "id_corr_banco_empresa", referencedColumnName = "id_corr_banco_empresa")
    @ManyToOne
    private TbBancoEmpresa tbBancoEmpresa;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @OneToOne
    private TbSolicitudServicio tbSolicitudServicio;
  

    public TbChequeDevolucion() {
    }

    public TbChequeDevolucion(Long idCorrChequeDevolucion) {
        this.idCorrChequeDevolucion = idCorrChequeDevolucion;
    }

    public Long getIdCorrCheque() {
        return idCorrChequeDevolucion;
    }

    public void setIdCorrCheque(Long idCorrChequeDevolucion) {
        this.idCorrChequeDevolucion = idCorrChequeDevolucion;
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

    public Long getIdCorrChequeDevolucion() {
        return idCorrChequeDevolucion;
    }

    public void setIdCorrChequeDevolucion(Long idCorrChequeDevolucion) {
        this.idCorrChequeDevolucion = idCorrChequeDevolucion;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public String getNombreUsuarioModificacion() {
        return nombreUsuarioModificacion;
    }

    public void setNombreUsuarioModificacion(String nombreUsuarioModificacion) {
        this.nombreUsuarioModificacion = nombreUsuarioModificacion;
    }

    public short getIdEstadoChequeDevolucionT() {
        return idEstadoChequeDevolucionT;
    }

    public void setIdEstadoChequeDevolucionT(short idEstadoChequeDevolucionT) {
        this.idEstadoChequeDevolucionT = idEstadoChequeDevolucionT;
    }

    public String getNombreUsuarioAnulacion() {
        return nombreUsuarioAnulacion;
    }

    public void setNombreUsuarioAnulacion(String nombreUsuarioAnulacion) {
        this.nombreUsuarioAnulacion = nombreUsuarioAnulacion;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrChequeDevolucion != null ? idCorrChequeDevolucion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCheque)) {
            return false;
        }
        TbChequeDevolucion other = (TbChequeDevolucion) object;
        if ((this.idCorrChequeDevolucion == null && other.idCorrChequeDevolucion != null) || (this.idCorrChequeDevolucion != null && !this.idCorrChequeDevolucion.equals(other.idCorrChequeDevolucion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbCheque[ idCorrChequeDevolucion=" + idCorrChequeDevolucion + " ]";
    }

}
