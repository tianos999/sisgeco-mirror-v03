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
@Table(name = "tb_sustento_cambio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSustentoCambio.findAll", query = "SELECT t FROM TbSustentoCambio t"),
    @NamedQuery(name = "TbSustentoCambio.findByNumSustentoCambio", query = "SELECT t FROM TbSustentoCambio t WHERE t.numSustentoCambio = :numSustentoCambio"),
    @NamedQuery(name = "TbSustentoCambio.findBySubSistema", query = "SELECT t FROM TbSustentoCambio t WHERE t.subSistema = :subSistema"),
    @NamedQuery(name = "TbSustentoCambio.findByFecha", query = "SELECT t FROM TbSustentoCambio t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbSustentoCambio.findByNroDocumento", query = "SELECT t FROM TbSustentoCambio t WHERE t.nroDocumento = :nroDocumento"),
    @NamedQuery(name = "TbSustentoCambio.findByMotivoCambio", query = "SELECT t FROM TbSustentoCambio t WHERE t.motivoCambio = :motivoCambio"),
    @NamedQuery(name = "TbSustentoCambio.findByTipoCambioT", query = "SELECT t FROM TbSustentoCambio t WHERE t.tipoCambioT = :tipoCambioT"),
    @NamedQuery(name = "TbSustentoCambio.findByCampoAfectado", query = "SELECT t FROM TbSustentoCambio t WHERE t.campoAfectado = :campoAfectado"),
    @NamedQuery(name = "TbSustentoCambio.findByAntiguoValor", query = "SELECT t FROM TbSustentoCambio t WHERE t.antiguoValor = :antiguoValor"),
    @NamedQuery(name = "TbSustentoCambio.findByNuevoValor", query = "SELECT t FROM TbSustentoCambio t WHERE t.nuevoValor = :nuevoValor"),
    @NamedQuery(name = "TbSustentoCambio.findByTablasAfectadas", query = "SELECT t FROM TbSustentoCambio t WHERE t.tablasAfectadas = :tablasAfectadas"),
    @NamedQuery(name = "TbSustentoCambio.findByCampoIdentificador", query = "SELECT t FROM TbSustentoCambio t WHERE t.campoIdentificador = :campoIdentificador"),
    @NamedQuery(name = "TbSustentoCambio.findByIdentificador", query = "SELECT t FROM TbSustentoCambio t WHERE t.identificador = :identificador")})
public class TbSustentoCambio implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_sustento_cambio")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSustentoCambio")
    @SequenceGenerator(name="myGeneradorTbSustentoCambio", sequenceName="se_sustento_cambio",allocationSize=1)
    private Integer numSustentoCambio;
    @Basic(optional = false)
    @Column(name = "sub_sistema")
    private int subSistema;
    @Basic(optional = false)
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @Column(name = "nro_documento")
    private String nroDocumento;
    @Column(name = "motivo_cambio")
    private String motivoCambio;
    @Column(name = "tipo_cambio_t")
    private String tipoCambioT;
    @Column(name = "campo_afectado")
    private String campoAfectado;
    @Column(name = "antiguo_valor")
    private String antiguoValor;
    @Column(name = "nuevo_valor")
    private String nuevoValor;
    @Column(name = "tablas_afectadas")
    private String tablasAfectadas;
    @Column(name = "campo_identificador")
    private String campoIdentificador;
    @Column(name = "identificador")
    private String identificador;

    public TbSustentoCambio() {
    }

    public TbSustentoCambio(Integer numSustentoCambio) {
        this.numSustentoCambio = numSustentoCambio;
    }

    public TbSustentoCambio(Integer numSustentoCambio, int subSistema, Date fecha, String nroDocumento) {
        this.numSustentoCambio = numSustentoCambio;
        this.subSistema = subSistema;
        this.fecha = fecha;
        this.nroDocumento = nroDocumento;
    }

    public Integer getNumSustentoCambio() {
        return numSustentoCambio;
    }

    public void setNumSustentoCambio(Integer numSustentoCambio) {
        this.numSustentoCambio = numSustentoCambio;
    }

    public int getSubSistema() {
        return subSistema;
    }

    public void setSubSistema(int subSistema) {
        this.subSistema = subSistema;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getNroDocumento() {
        return nroDocumento;
    }

    public void setNroDocumento(String nroDocumento) {
        this.nroDocumento = nroDocumento;
    }

    public String getMotivoCambio() {
        return motivoCambio;
    }

    public void setMotivoCambio(String motivoCambio) {
        this.motivoCambio = motivoCambio;
    }

    public String getTipoCambioT() {
        return tipoCambioT;
    }

    public void setTipoCambioT(String tipoCambioT) {
        this.tipoCambioT = tipoCambioT;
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

    public String getCampoIdentificador() {
        return campoIdentificador;
    }

    public void setCampoIdentificador(String campoIdentificador) {
        this.campoIdentificador = campoIdentificador;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSustentoCambio != null ? numSustentoCambio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSustentoCambio)) {
            return false;
        }
        TbSustentoCambio other = (TbSustentoCambio) object;
        if ((this.numSustentoCambio == null && other.numSustentoCambio != null) || (this.numSustentoCambio != null && !this.numSustentoCambio.equals(other.numSustentoCambio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSustentoCambio[ numSustentoCambio=" + numSustentoCambio + " ]";
    }
    
}
