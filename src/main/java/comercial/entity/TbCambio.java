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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_cambio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCambio.findAll", query = "SELECT t FROM TbCambio t"),
    @NamedQuery(name = "TbCambio.findByNumCambio", query = "SELECT t FROM TbCambio t WHERE t.numCambio = :numCambio"),
    @NamedQuery(name = "TbCambio.findBySubSistema", query = "SELECT t FROM TbCambio t WHERE t.subSistema = :subSistema"),
    @NamedQuery(name = "TbCambio.findByFechaCambio", query = "SELECT t FROM TbCambio t WHERE t.fechaCambio = :fechaCambio"),
    @NamedQuery(name = "TbCambio.findByNumDocumento", query = "SELECT t FROM TbCambio t WHERE t.numDocumento = :numDocumento"),
    @NamedQuery(name = "TbCambio.findByMotivoCambioT", query = "SELECT t FROM TbCambio t WHERE t.motivoCambioT = :motivoCambioT"),
    @NamedQuery(name = "TbCambio.findByCampoAfectado", query = "SELECT t FROM TbCambio t WHERE t.campoAfectado = :campoAfectado"),
    @NamedQuery(name = "TbCambio.findByAntiguoValor", query = "SELECT t FROM TbCambio t WHERE t.antiguoValor = :antiguoValor"),
    @NamedQuery(name = "TbCambio.findByNuevoValor", query = "SELECT t FROM TbCambio t WHERE t.nuevoValor = :nuevoValor"),
    @NamedQuery(name = "TbCambio.findByTablasAfectadas", query = "SELECT t FROM TbCambio t WHERE t.tablasAfectadas = :tablasAfectadas")})
public class TbCambio implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_cambio")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbCambio")
    @SequenceGenerator(name="myGeneradorTbCambio", sequenceName="se_cambio",allocationSize=1)
    private Integer numCambio;
    @Basic(optional = false)
    @Column(name = "sub_sistema")
    private int subSistema;
    @Basic(optional = false)
    @Column(name = "fecha_cambio")
    @Temporal(TemporalType.DATE)
    private Date fechaCambio;
    @Basic(optional = false)
    @Column(name = "num_documento")
    private int numDocumento;
    @Column(name = "motivo_cambio_t")
    private String motivoCambioT;
    @Column(name = "campo_afectado")
    private String campoAfectado;
    @Column(name = "antiguo_valor")
    private String antiguoValor;
    @Column(name = "nuevo_valor")
    private String nuevoValor;
    @Column(name = "tablas_afectadas")
    private String tablasAfectadas;

    public TbCambio() {
    }

    public TbCambio(Integer numCambio) {
        this.numCambio = numCambio;
    }

    public TbCambio(Integer numCambio, int subSistema, Date fechaCambio, int numDocumento) {
        this.numCambio = numCambio;
        this.subSistema = subSistema;
        this.fechaCambio = fechaCambio;
        this.numDocumento = numDocumento;
    }

    public Integer getNumCambio() {
        return numCambio;
    }

    public void setNumCambio(Integer numCambio) {
        this.numCambio = numCambio;
    }

    public int getSubSistema() {
        return subSistema;
    }

    public void setSubSistema(int subSistema) {
        this.subSistema = subSistema;
    }

    public Date getFechaCambio() {
        return fechaCambio;
    }

    public void setFechaCambio(Date fechaCambio) {
        this.fechaCambio = fechaCambio;
    }

    public int getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(int numDocumento) {
        this.numDocumento = numDocumento;
    }

    public String getMotivoCambioT() {
        return motivoCambioT;
    }

    public void setMotivoCambioT(String motivoCambioT) {
        this.motivoCambioT = motivoCambioT;
    }

    public String getCampoAfectado() {
        return campoAfectado;
    }

    public void setCampoAfectado(String campoAfectado) {
        this.campoAfectado = campoAfectado;
    }

    public String getAntiguoValor() {
        return antiguoValor;
    }

    public void setAntiguoValor(String antiguoValor) {
        this.antiguoValor = antiguoValor;
    }

    public String getNuevoValor() {
        return nuevoValor;
    }

    public void setNuevoValor(String nuevoValor) {
        this.nuevoValor = nuevoValor;
    }

    public String getTablasAfectadas() {
        return tablasAfectadas;
    }

    public void setTablasAfectadas(String tablasAfectadas) {
        this.tablasAfectadas = tablasAfectadas;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numCambio != null ? numCambio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCambio)) {
            return false;
        }
        TbCambio other = (TbCambio) object;
        if ((this.numCambio == null && other.numCambio != null) || (this.numCambio != null && !this.numCambio.equals(other.numCambio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCambio[ numCambio=" + numCambio + " ]";
    }
    
}
