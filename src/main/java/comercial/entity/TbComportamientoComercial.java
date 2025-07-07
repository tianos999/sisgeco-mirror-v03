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
 * @author luico
 */
@Entity
@Table(name = "tb_comportamiento_comercial")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbComportamientoComercial.findAll", query = "SELECT t FROM TbComportamientoComercial t"),
    @NamedQuery(name = "TbComportamientoComercial.findByNumCorrelativo", query = "SELECT t FROM TbComportamientoComercial t WHERE t.numCorrelativo = :numCorrelativo"),
    @NamedQuery(name = "TbComportamientoComercial.findByFechaProceso", query = "SELECT t FROM TbComportamientoComercial t WHERE t.fechaProceso = :fechaProceso"),
    @NamedQuery(name = "TbComportamientoComercial.findByDescripcion", query = "SELECT t FROM TbComportamientoComercial t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbComportamientoComercial.findByIdTipoAnexo", query = "SELECT t FROM TbComportamientoComercial t WHERE t.idTipoAnexo = :idTipoAnexo"),
    @NamedQuery(name = "TbComportamientoComercial.findByNumAnexo", query = "SELECT t FROM TbComportamientoComercial t WHERE t.numAnexo = :numAnexo")})
public class TbComportamientoComercial implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_correlativo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbComportamiento")
    @SequenceGenerator(name="myGeneradorTbComportamiento", sequenceName="se_comportamiento_comercial",allocationSize=1)
    private Long numCorrelativo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProceso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "descripcion")
    private String descripcion;
    @Size(max = 3)
    @Column(name = "id_tipo_anexo")
    private String idTipoAnexo;
    @Size(max = 50)
    @Column(name = "num_anexo")
    private String numAnexo;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Size(max = 10)
    @Column(name = "valor_anterior")
    private String valorAnterior;
    @Size(max = 10)
    @Column(name = "valor_nuevo")
    private String valorNuevo;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbSuministro tbSuministro;
    
    public TbComportamientoComercial() {
    }

    public TbComportamientoComercial(Long numCorrelativo) {
        this.numCorrelativo = numCorrelativo;
    }

    public TbComportamientoComercial(Long numCorrelativo, Date fechaProceso, String descripcion) {
        this.numCorrelativo = numCorrelativo;
        this.fechaProceso = fechaProceso;
        this.descripcion = descripcion;
    }

    public Long getNumCorrelativo() {
        return numCorrelativo;
    }

    public void setNumCorrelativo(Long numCorrelativo) {
        this.numCorrelativo = numCorrelativo;
    }

    public Date getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(Date fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getIdTipoAnexo() {
        return idTipoAnexo;
    }

    public void setIdTipoAnexo(String idTipoAnexo) {
        this.idTipoAnexo = idTipoAnexo;
    }

    public String getNumAnexo() {
        return numAnexo;
    }

    public void setNumAnexo(String numAnexo) {
        this.numAnexo = numAnexo;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getValorAnterior() {
        return valorAnterior;
    }

    public void setValorAnterior(String valorAnterior) {
        this.valorAnterior = valorAnterior;
    }

    public String getValorNuevo() {
        return valorNuevo;
    }

    public void setValorNuevo(String valorNuevo) {
        this.valorNuevo = valorNuevo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numCorrelativo != null ? numCorrelativo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbComportamientoComercial)) {
            return false;
        }
        TbComportamientoComercial other = (TbComportamientoComercial) object;
        if ((this.numCorrelativo == null && other.numCorrelativo != null) || (this.numCorrelativo != null && !this.numCorrelativo.equals(other.numCorrelativo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "basura.TbComportamientoComercial[ numCorrelativo=" + numCorrelativo + " ]";
    }
    
}
