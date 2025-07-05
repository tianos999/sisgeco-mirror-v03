/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_facturacion_ocurrencias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFacturacionOcurrencias.findAll", query = "SELECT t FROM TbFacturacionOcurrencias t"),
    @NamedQuery(name = "TbFacturacionOcurrencias.findByPeriodoAnio", query = "SELECT t FROM TbFacturacionOcurrencias t WHERE t.tbFacturacionOcurrenciasPK.periodoAnio = :periodoAnio"),
    @NamedQuery(name = "TbFacturacionOcurrencias.findByPeriodoMes", query = "SELECT t FROM TbFacturacionOcurrencias t WHERE t.tbFacturacionOcurrenciasPK.periodoMes = :periodoMes"),
    @NamedQuery(name = "TbFacturacionOcurrencias.findByNumInscripcion", query = "SELECT t FROM TbFacturacionOcurrencias t WHERE t.tbFacturacionOcurrenciasPK.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbFacturacionOcurrencias.findByDescripcionOcurrencia", query = "SELECT t FROM TbFacturacionOcurrencias t WHERE t.descripcionOcurrencia = :descripcionOcurrencia"),
    @NamedQuery(name = "TbFacturacionOcurrencias.findByResuelta", query = "SELECT t FROM TbFacturacionOcurrencias t WHERE t.resuelta = :resuelta")})
public class TbFacturacionOcurrencias implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbFacturacionOcurrenciasPK tbFacturacionOcurrenciasPK;
    @Basic(optional = false)
    @Column(name = "descripcion_ocurrencia")
    private String descripcionOcurrencia;
    @Basic(optional = false)
    @Column(name = "resuelta")
    private boolean resuelta;

    public TbFacturacionOcurrencias() {
    }

    public TbFacturacionOcurrencias(TbFacturacionOcurrenciasPK tbFacturacionOcurrenciasPK) {
        this.tbFacturacionOcurrenciasPK = tbFacturacionOcurrenciasPK;
    }

    public TbFacturacionOcurrencias(TbFacturacionOcurrenciasPK tbFacturacionOcurrenciasPK, String descripcionOcurrencia, boolean resuelta) {
        this.tbFacturacionOcurrenciasPK = tbFacturacionOcurrenciasPK;
        this.descripcionOcurrencia = descripcionOcurrencia;
        this.resuelta = resuelta;
    }

    public TbFacturacionOcurrencias(int periodoAnio, int periodoMes, long numInscripcion) {
        this.tbFacturacionOcurrenciasPK = new TbFacturacionOcurrenciasPK(periodoAnio, periodoMes, numInscripcion);
    }

    public TbFacturacionOcurrenciasPK getTbFacturacionOcurrenciasPK() {
        return tbFacturacionOcurrenciasPK;
    }

    public void setTbFacturacionOcurrenciasPK(TbFacturacionOcurrenciasPK tbFacturacionOcurrenciasPK) {
        this.tbFacturacionOcurrenciasPK = tbFacturacionOcurrenciasPK;
    }

    public String getDescripcionOcurrencia() {
        return descripcionOcurrencia;
    }

    public void setDescripcionOcurrencia(String descripcionOcurrencia) {
        this.descripcionOcurrencia = descripcionOcurrencia;
    }

    public boolean getResuelta() {
        return resuelta;
    }

    public void setResuelta(boolean resuelta) {
        this.resuelta = resuelta;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbFacturacionOcurrenciasPK != null ? tbFacturacionOcurrenciasPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFacturacionOcurrencias)) {
            return false;
        }
        TbFacturacionOcurrencias other = (TbFacturacionOcurrencias) object;
        if ((this.tbFacturacionOcurrenciasPK == null && other.tbFacturacionOcurrenciasPK != null) || (this.tbFacturacionOcurrenciasPK != null && !this.tbFacturacionOcurrenciasPK.equals(other.tbFacturacionOcurrenciasPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFacturacionOcurrencias[ tbFacturacionOcurrenciasPK=" + tbFacturacionOcurrenciasPK + " ]";
    }
    
}
