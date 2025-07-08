/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;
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

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_historial_ingresos_salidas")
@NamedQueries({
    @NamedQuery(name = "TbHistorialIngresosSalidas.findAll", query = "SELECT t FROM TbHistorialIngresosSalidas t"),
    @NamedQuery(name = "TbHistorialIngresosSalidas.findByNumHistorial", query = "SELECT t FROM TbHistorialIngresosSalidas t WHERE t.numHistorial = :numHistorial"),
    @NamedQuery(name = "TbHistorialIngresosSalidas.findByIdUsuario", query = "SELECT t FROM TbHistorialIngresosSalidas t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbHistorialIngresosSalidas.findByTipoMovimiento", query = "SELECT t FROM TbHistorialIngresosSalidas t WHERE t.tipoMovimiento = :tipoMovimiento"),
    @NamedQuery(name = "TbHistorialIngresosSalidas.findByDireccionIp", query = "SELECT t FROM TbHistorialIngresosSalidas t WHERE t.direccionIp = :direccionIp"),
    @NamedQuery(name = "TbHistorialIngresosSalidas.findByNombreHost", query = "SELECT t FROM TbHistorialIngresosSalidas t WHERE t.nombreHost = :nombreHost"),
    @NamedQuery(name = "TbHistorialIngresosSalidas.findByDireccionMac", query = "SELECT t FROM TbHistorialIngresosSalidas t WHERE t.direccionMac = :direccionMac"),
    @NamedQuery(name = "TbHistorialIngresosSalidas.findByMomentoMovimiento", query = "SELECT t FROM TbHistorialIngresosSalidas t WHERE t.momentoMovimiento = :momentoMovimiento")})
public class TbHistorialIngresosSalidas implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_historial")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbHistorialIngresosSalidas")
    @SequenceGenerator(name="myGeneradorTbHistorialIngresosSalidas", sequenceName="tb_historial_ingresos_salidas_num_historial_seq",allocationSize=1)
    private Long numHistorial;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo_movimiento")
    private char tipoMovimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "direccion_ip")
    private String direccionIp;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nombre_host")
    private String nombreHost;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "direccion_mac")
    private String direccionMac;
    @Basic(optional = false)
    @NotNull
    @Column(name = "momento_movimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date momentoMovimiento;

    public TbHistorialIngresosSalidas() {
    }

    public TbHistorialIngresosSalidas(Long numHistorial) {
        this.numHistorial = numHistorial;
    }

    public TbHistorialIngresosSalidas(Long numHistorial, String idUsuario, char tipoMovimiento, String direccionIp, String nombreHost, String direccionMac, Date momentoMovimiento) {
        this.numHistorial = numHistorial;
        this.idUsuario = idUsuario;
        this.tipoMovimiento = tipoMovimiento;
        this.direccionIp = direccionIp;
        this.nombreHost = nombreHost;
        this.direccionMac = direccionMac;
        this.momentoMovimiento = momentoMovimiento;
    }

    public Long getNumHistorial() {
        return numHistorial;
    }

    public void setNumHistorial(Long numHistorial) {
        this.numHistorial = numHistorial;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public char getTipoMovimiento() {
        return tipoMovimiento;
    }

    public void setTipoMovimiento(char tipoMovimiento) {
        this.tipoMovimiento = tipoMovimiento;
    }

    public String getDireccionIp() {
        return direccionIp;
    }

    public void setDireccionIp(String direccionIp) {
        this.direccionIp = direccionIp;
    }

    public String getNombreHost() {
        return nombreHost;
    }

    public void setNombreHost(String nombreHost) {
        this.nombreHost = nombreHost;
    }

    public String getDireccionMac() {
        return direccionMac;
    }

    public void setDireccionMac(String direccionMac) {
        this.direccionMac = direccionMac;
    }

    public Date getMomentoMovimiento() {
        return momentoMovimiento;
    }

    public void setMomentoMovimiento(Date momentoMovimiento) {
        this.momentoMovimiento = momentoMovimiento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numHistorial != null ? numHistorial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistorialIngresosSalidas)) {
            return false;
        }
        TbHistorialIngresosSalidas other = (TbHistorialIngresosSalidas) object;
        if ((this.numHistorial == null && other.numHistorial != null) || (this.numHistorial != null && !this.numHistorial.equals(other.numHistorial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbHistorialIngresosSalidas[ numHistorial=" + numHistorial + " ]";
    }
    
}
