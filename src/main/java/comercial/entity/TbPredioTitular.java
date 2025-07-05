/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_predio_titular")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPredioTitular.findAll", query = "SELECT t FROM TbPredioTitular t"),
    @NamedQuery(name = "TbPredioTitular.findByNumPredio", query = "SELECT t FROM TbPredioTitular t WHERE t.numPredio = :numPredio"),
    @NamedQuery(name = "TbPredioTitular.findByIdTipoDocumentoT", query = "SELECT t FROM TbPredioTitular t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbPredioTitular.findByIdCliente", query = "SELECT t FROM TbPredioTitular t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbPredioTitular.findByIdProvincia", query = "SELECT t FROM TbPredioTitular t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbPredioTitular.findByIdDistrito", query = "SELECT t FROM TbPredioTitular t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbPredioTitular.findByHabilitado", query = "SELECT t FROM TbPredioTitular t WHERE t.habilitado = :habilitado"),
    @NamedQuery(name = "TbPredioTitular.findByFechaAlta", query = "SELECT t FROM TbPredioTitular t WHERE t.fechaAlta = :fechaAlta"),
    @NamedQuery(name = "TbPredioTitular.findByNombre", query = "SELECT t FROM TbPredioTitular t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "TbPredioTitular.findByApellidoPaterno", query = "SELECT t FROM TbPredioTitular t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbPredioTitular.findByApellidoMaterno", query = "SELECT t FROM TbPredioTitular t WHERE t.apellidoMaterno = :apellidoMaterno")})
public class TbPredioTitular implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_predio")
    private Long numPredio;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "habilitado")
    private boolean habilitado;
    @Basic(optional = false)
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Column(name = "nombre")
    private String nombre;
    @JoinColumn(name = "num_predio", referencedColumnName = "num_predio", insertable = false, updatable = false)
    @OneToOne(fetch= FetchType.LAZY,optional = false)
    private TbPredio tbPredio;
    @Column(name = "id_usuario_registro_alta")
    private String idUsuarioRegistroAlta;
    @Column(name = "id_usuario_registro_baja")
    private String idUsuarioRegistroBaja;

    public TbPredioTitular() {
    }

    public TbPredioTitular(Long numPredio) {
        this.numPredio = numPredio;
    }

    public TbPredioTitular(Long numPredio, String idTipoDocumentoT, String idCliente, int idProvincia, int idDistrito, boolean habilitado, Date fechaAlta) {
        this.numPredio = numPredio;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.habilitado = habilitado;
        this.fechaAlta = fechaAlta;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public TbPredio getTbPredio() {
        return tbPredio;
    }

    public void setTbPredio(TbPredio tbPredio) {
        this.tbPredio = tbPredio;
    }

    public String getIdUsuarioRegistroAlta() {
        return idUsuarioRegistroAlta;
    }

    public void setIdUsuarioRegistroAlta(String idUsuarioRegistroAlta) {
        this.idUsuarioRegistroAlta = idUsuarioRegistroAlta;
    }

    public String getIdUsuarioRegistroBaja() {
        return idUsuarioRegistroBaja;
    }

    public void setIdUsuarioRegistroBaja(String idUsuarioRegistroBaja) {
        this.idUsuarioRegistroBaja = idUsuarioRegistroBaja;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numPredio != null ? numPredio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPredioTitular)) {
            return false;
        }
        TbPredioTitular other = (TbPredioTitular) object;
        if ((this.numPredio == null && other.numPredio != null) || (this.numPredio != null && !this.numPredio.equals(other.numPredio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPredioTitular[ numPredio=" + numPredio + " ]";
    }
    
}
