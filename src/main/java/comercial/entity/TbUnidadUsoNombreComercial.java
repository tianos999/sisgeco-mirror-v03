/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
 * @author aandres
 */
@Entity
@Table(name = "tb_unidad_uso_nombre_comercial")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUnidadUsoNombreComercial.findAll", query = "SELECT t FROM TbUnidadUsoNombreComercial t")
    , @NamedQuery(name = "TbUnidadUsoNombreComercial.findByIdCorrUnidadUsoNombreComercial", query = "SELECT t FROM TbUnidadUsoNombreComercial t WHERE t.idCorrUnidadUsoNombreComercial = :idCorrUnidadUsoNombreComercial")
    , @NamedQuery(name = "TbUnidadUsoNombreComercial.findByRuc", query = "SELECT t FROM TbUnidadUsoNombreComercial t WHERE t.ruc = :ruc")
    , @NamedQuery(name = "TbUnidadUsoNombreComercial.findByNombreComercial", query = "SELECT t FROM TbUnidadUsoNombreComercial t WHERE t.nombreComercial = :nombreComercial")
    , @NamedQuery(name = "TbUnidadUsoNombreComercial.findByIdTipoNegocioT", query = "SELECT t FROM TbUnidadUsoNombreComercial t WHERE t.idTipoNegocioT = :idTipoNegocioT")
    , @NamedQuery(name = "TbUnidadUsoNombreComercial.findByFechaAlta", query = "SELECT t FROM TbUnidadUsoNombreComercial t WHERE t.fechaAlta = :fechaAlta")
    , @NamedQuery(name = "TbUnidadUsoNombreComercial.findByFechaBaja", query = "SELECT t FROM TbUnidadUsoNombreComercial t WHERE t.fechaBaja = :fechaBaja")
    , @NamedQuery(name = "TbUnidadUsoNombreComercial.findByHabilitado", query = "SELECT t FROM TbUnidadUsoNombreComercial t WHERE t.habilitado = :habilitado")})
public class TbUnidadUsoNombreComercial implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_unidad_uso_nombre_comercial")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbUnidadUsoNombreComercial")
    @SequenceGenerator(name="myGeneradorTbUnidadUsoNombreComercial", sequenceName="tb_unidad_uso_nombre_comercia_id_corr_unidad_uso_nombre_com_seq",allocationSize=1)
    private Long idCorrUnidadUsoNombreComercial;
    
    @Basic(optional = true)
    @Size(min = 11, max = 11)
    @Column(name = "ruc")
    private String ruc;
    
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "nombre_comercial")
    private String nombreComercial;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_negocio_t")
    private String idTipoNegocioT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;
    @Basic(optional = false)
    @NotNull
    @Column(name = "habilitado")
    private boolean habilitado;
    
    @JoinColumn(name = "num_unidad_uso", referencedColumnName = "num_unidad_uso")
    @ManyToOne(optional = false)
    private TbUnidadUso tbUnidadUso;

    public TbUnidadUsoNombreComercial() {
    }

    public TbUnidadUsoNombreComercial(Long idCorrUnidadUsoNombreComercial) {
        this.idCorrUnidadUsoNombreComercial = idCorrUnidadUsoNombreComercial;
    }

    public TbUnidadUsoNombreComercial(Long idCorrUnidadUsoNombreComercial, String ruc, String nombreComercial, String idTipoNegocioT, Date fechaAlta, boolean habilitado) {
        this.idCorrUnidadUsoNombreComercial = idCorrUnidadUsoNombreComercial;
        this.ruc = ruc;
        this.nombreComercial = nombreComercial;
        this.idTipoNegocioT = idTipoNegocioT;
        this.fechaAlta = fechaAlta;
        this.habilitado = habilitado;
    }
    
     public TbUnidadUsoNombreComercial(String ruc, String nombreComercial, String idTipoNegocioT) {
        this.ruc = ruc;
        this.nombreComercial = nombreComercial;
        this.idTipoNegocioT = idTipoNegocioT;
    }

    public Long getIdCorrUnidadUsoNombreComercial() {
        return idCorrUnidadUsoNombreComercial;
    }

    public void setIdCorrUnidadUsoNombreComercial(Long idCorrUnidadUsoNombreComercial) {
        this.idCorrUnidadUsoNombreComercial = idCorrUnidadUsoNombreComercial;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getIdTipoNegocioT() {
        return idTipoNegocioT;
    }

    public void setIdTipoNegocioT(String idTipoNegocioT) {
        this.idTipoNegocioT = idTipoNegocioT;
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

    public boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }
    
    public TbUnidadUso getTbUnidadUso() {
        return tbUnidadUso;
    }
    
    public void setTbUnidadUso(TbUnidadUso tbUnidadUso) {
        this.tbUnidadUso = tbUnidadUso;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrUnidadUsoNombreComercial != null ? idCorrUnidadUsoNombreComercial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUnidadUsoNombreComercial)) {
            return false;
        }
        TbUnidadUsoNombreComercial other = (TbUnidadUsoNombreComercial) object;
        if ((this.idCorrUnidadUsoNombreComercial == null && other.idCorrUnidadUsoNombreComercial != null) || (this.idCorrUnidadUsoNombreComercial != null && !this.idCorrUnidadUsoNombreComercial.equals(other.idCorrUnidadUsoNombreComercial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbUnidadUsoNombreComercial[ idCorrUnidadUsoNombreComercial=" + idCorrUnidadUsoNombreComercial + " ]";
    }
    
}
