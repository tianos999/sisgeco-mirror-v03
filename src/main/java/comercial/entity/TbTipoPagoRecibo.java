/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_tipo_pago_recibo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTipoPagoRecibo.findAll", query = "SELECT t FROM TbTipoPagoRecibo t"),
    @NamedQuery(name = "TbTipoPagoRecibo.findByIdCorrTipoPagoRecibo", query = "SELECT t FROM TbTipoPagoRecibo t WHERE t.idCorrTipoPagoRecibo = :idCorrTipoPagoRecibo"),
    @NamedQuery(name = "TbTipoPagoRecibo.findByDescripcion", query = "SELECT t FROM TbTipoPagoRecibo t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbTipoPagoRecibo.findByFlagMostrarOperadorRecaudacion", query = "SELECT t FROM TbTipoPagoRecibo t WHERE t.flagMostrarOperadorRecaudacion = :flagMostrarOperadorRecaudacion"),
    @NamedQuery(name = "TbTipoPagoRecibo.findByFlagHabilitado", query = "SELECT t FROM TbTipoPagoRecibo t WHERE t.flagHabilitado = :flagHabilitado")})
public class TbTipoPagoRecibo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_corr_tipo_pago_recibo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbTipoPagoRecibo")
    @SequenceGenerator(name="myGeneradorTbTipoPagoRecibo", sequenceName="se_corr_tipo_pago_recibo",allocationSize=1)
    private Integer idCorrTipoPagoRecibo;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "flag_mostrar_operador_recaudacion")
    private boolean flagMostrarOperadorRecaudacion;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @Column(name = "id_corr_banco")
    private Long idCorrBanco;
    @Column(name = "flag_usado_recaudador_electronico")
    private Boolean flagUsadoRecaudadorElectronico;
    @OneToMany(mappedBy = "tbTipoPagoRecibo")
    private Collection<TbReciboColateral> tbReciboColateralCollection;
    @OneToMany(mappedBy = "tbTipoPagoRecibo")
    private Collection<TbNota> tbNotaCollection;
    @OneToMany(mappedBy = "tbTipoPagoRecibo")
    private Collection<TbRecaudacionDiaria> tbRecaudacionDiariaCollection;
    @OneToMany(mappedBy = "tbTipoPagoRecibo")
    private Collection<TbRecaudacionDiariaSustento> tbRecaudacionDiariaSustentoCollection;

    public TbTipoPagoRecibo() {
    }

    public TbTipoPagoRecibo(Integer idCorrTipoPagoRecibo) {
        this.idCorrTipoPagoRecibo = idCorrTipoPagoRecibo;
    }

    public TbTipoPagoRecibo(Integer idCorrTipoPagoRecibo, String descripcion, boolean flagMostrarOperadorRecaudacion, boolean flagHabilitado) {
        this.idCorrTipoPagoRecibo = idCorrTipoPagoRecibo;
        this.descripcion = descripcion;
        this.flagMostrarOperadorRecaudacion = flagMostrarOperadorRecaudacion;
        this.flagHabilitado = flagHabilitado;
    }

    public Integer getIdCorrTipoPagoRecibo() {
        return idCorrTipoPagoRecibo;
    }

    public void setIdCorrTipoPagoRecibo(Integer idCorrTipoPagoRecibo) {
        this.idCorrTipoPagoRecibo = idCorrTipoPagoRecibo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getFlagMostrarOperadorRecaudacion() {
        return flagMostrarOperadorRecaudacion;
    }

    public void setFlagMostrarOperadorRecaudacion(boolean flagMostrarOperadorRecaudacion) {
        this.flagMostrarOperadorRecaudacion = flagMostrarOperadorRecaudacion;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Long getIdCorrBanco() {
        return idCorrBanco;
    }

    public void setIdCorrBanco(Long idCorrBanco) {
        this.idCorrBanco = idCorrBanco;
    }

    public Boolean getFlagUsadoRecaudadorElectronico() {
        return flagUsadoRecaudadorElectronico;
    }

    public void setFlagUsadoRecaudadorElectronico(Boolean flagUsadoRecaudadorElectronico) {
        this.flagUsadoRecaudadorElectronico = flagUsadoRecaudadorElectronico;
    }
    
    @XmlTransient
    public Collection<TbRecaudacionDiaria> getTbRecaudacionDiariaCollection() {
        return tbRecaudacionDiariaCollection;
    }

    public void setTbRecaudacionDiariaCollection(Collection<TbRecaudacionDiaria> tbRecaudacionDiariaCollection) {
        this.tbRecaudacionDiariaCollection = tbRecaudacionDiariaCollection;
    }
    
    @XmlTransient
    public Collection<TbReciboColateral> getTbReciboColateralCollection() {
        return tbReciboColateralCollection;
    }

    public void setTbReciboColateralCollection(Collection<TbReciboColateral> tbReciboColateralCollection) {
        this.tbReciboColateralCollection = tbReciboColateralCollection;
    }
    
    @XmlTransient
    public Collection<TbNota> getTbNotaCollection() {
        return tbNotaCollection;
    }

    public void setTbNotaCollection(Collection<TbNota> tbNotaCollection) {
        this.tbNotaCollection = tbNotaCollection;
    }
    
    @XmlTransient
    public Collection<TbRecaudacionDiariaSustento> getTbRecaudacionDiariaSustentoCollection() {
        return tbRecaudacionDiariaSustentoCollection;
    }

    public void setTbRecaudacionDiariaSustentoCollection(Collection<TbRecaudacionDiariaSustento> tbRecaudacionDiariaSustentoCollection) {
        this.tbRecaudacionDiariaSustentoCollection = tbRecaudacionDiariaSustentoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTipoPagoRecibo != null ? idCorrTipoPagoRecibo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTipoPagoRecibo)) {
            return false;
        }
        TbTipoPagoRecibo other = (TbTipoPagoRecibo) object;
        if ((this.idCorrTipoPagoRecibo == null && other.idCorrTipoPagoRecibo != null) || (this.idCorrTipoPagoRecibo != null && !this.idCorrTipoPagoRecibo.equals(other.idCorrTipoPagoRecibo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.TbTipoPagoRecibo[ idCorrTipoPagoRecibo=" + idCorrTipoPagoRecibo + " ]";
    }
    
}
