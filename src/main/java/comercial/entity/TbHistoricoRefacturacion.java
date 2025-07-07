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
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_historico_refacturacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoRefacturacion.findAll", query = "SELECT t FROM TbHistoricoRefacturacion t"),
    @NamedQuery(name = "TbHistoricoRefacturacion.findByNumHistoricoRefacturacion", query = "SELECT t FROM TbHistoricoRefacturacion t WHERE t.numHistoricoRefacturacion = :numHistoricoRefacturacion"),
    @NamedQuery(name = "TbHistoricoRefacturacion.findByFechaRefacturacion", query = "SELECT t FROM TbHistoricoRefacturacion t WHERE t.fechaRefacturacion = :fechaRefacturacion"),
    @NamedQuery(name = "TbHistoricoRefacturacion.findByHoraRefacturacion", query = "SELECT t FROM TbHistoricoRefacturacion t WHERE t.horaRefacturacion = :horaRefacturacion"),
    @NamedQuery(name = "TbHistoricoRefacturacion.findByVolumenNuevo", query = "SELECT t FROM TbHistoricoRefacturacion t WHERE t.volumenNuevo = :volumenNuevo"),
    @NamedQuery(name = "TbHistoricoRefacturacion.findByVolumenAnterior", query = "SELECT t FROM TbHistoricoRefacturacion t WHERE t.volumenAnterior = :volumenAnterior"),
    @NamedQuery(name = "TbHistoricoRefacturacion.findByDniUsuario", query = "SELECT t FROM TbHistoricoRefacturacion t WHERE t.dniUsuario = :dniUsuario")})
public class TbHistoricoRefacturacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "num_historico_refacturacion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbHistoricoRefacturacion")
    @SequenceGenerator(name = "myGeneradorTbHistoricoRefacturacion", sequenceName = "tb_historico_refacturacion_num_historico_refacturacion_seq", allocationSize = 1)
    private Long numHistoricoRefacturacion;
    @Basic(optional = false)
    @Column(name = "fecha_refacturacion")
    @Temporal(TemporalType.DATE)
    private Date fechaRefacturacion;
    @Basic(optional = false)
    @Column(name = "hora_refacturacion")
    @Temporal(TemporalType.TIME)
    private Date horaRefacturacion;
    @Column(name = "volumen_nuevo")
    private Integer volumenNuevo;
    @Column(name = "volumen_anterior")
    private Integer volumenAnterior;
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @Column(name = "motivo_refacturacion")
    private String motivoRefacturacion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumns({
        @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio"),
        @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes")})
    @ManyToOne(optional = false)
    private TbPeriodo tbPeriodo;

    public TbHistoricoRefacturacion() {
    }

    public TbHistoricoRefacturacion(Long numHistoricoRefacturacion) {
        this.numHistoricoRefacturacion = numHistoricoRefacturacion;
    }

    public TbHistoricoRefacturacion(Long numHistoricoRefacturacion, Date fechaRefacturacion, Date horaRefacturacion) {
        this.numHistoricoRefacturacion = numHistoricoRefacturacion;
        this.fechaRefacturacion = fechaRefacturacion;
        this.horaRefacturacion = horaRefacturacion;
    }

    public Long getNumHistoricoRefacturacion() {
        return numHistoricoRefacturacion;
    }

    public void setNumHistoricoRefacturacion(Long numHistoricoRefacturacion) {
        this.numHistoricoRefacturacion = numHistoricoRefacturacion;
    }

    public Date getFechaRefacturacion() {
        return fechaRefacturacion;
    }

    public void setFechaRefacturacion(Date fechaRefacturacion) {
        this.fechaRefacturacion = fechaRefacturacion;
    }

    public Date getHoraRefacturacion() {
        return horaRefacturacion;
    }

    public void setHoraRefacturacion(Date horaRefacturacion) {
        this.horaRefacturacion = horaRefacturacion;
    }

    public Integer getVolumenNuevo() {
        return volumenNuevo;
    }

    public void setVolumenNuevo(Integer volumenNuevo) {
        this.volumenNuevo = volumenNuevo;
    }

    public Integer getVolumenAnterior() {
        return volumenAnterior;
    }

    public void setVolumenAnterior(Integer volumenAnterior) {
        this.volumenAnterior = volumenAnterior;
    }

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }
    
    public String getMotivoRefacturacion() {
        return motivoRefacturacion;
    }

    public void setMotivoRefacturacion(String motivoRefacturacion) {
        this.motivoRefacturacion = motivoRefacturacion;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbPeriodo getTbPeriodo() {
        return tbPeriodo;
    }

    public void setTbPeriodo(TbPeriodo tbPeriodo) {
        this.tbPeriodo = tbPeriodo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numHistoricoRefacturacion != null ? numHistoricoRefacturacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoRefacturacion)) {
            return false;
        }
        TbHistoricoRefacturacion other = (TbHistoricoRefacturacion) object;
        if ((this.numHistoricoRefacturacion == null && other.numHistoricoRefacturacion != null) || (this.numHistoricoRefacturacion != null && !this.numHistoricoRefacturacion.equals(other.numHistoricoRefacturacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbHistoricoRefacturacion[ numHistoricoRefacturacion=" + numHistoricoRefacturacion + " ]";
    }
    
}
