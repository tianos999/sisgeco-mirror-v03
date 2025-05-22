/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_bien")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassBien.findAll", query = "SELECT t FROM TbProyectoOtassBien t"),
    @NamedQuery(name = "TbProyectoOtassBien.findByIdBien", query = "SELECT t FROM TbProyectoOtassBien t WHERE t.idBien = :idBien"),
    @NamedQuery(name = "TbProyectoOtassBien.findByDescripcion", query = "SELECT t FROM TbProyectoOtassBien t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbProyectoOtassBien.findByPrecioUnitario", query = "SELECT t FROM TbProyectoOtassBien t WHERE t.precioUnitario = :precioUnitario"),
    @NamedQuery(name = "TbProyectoOtassBien.findByCantidad", query = "SELECT t FROM TbProyectoOtassBien t WHERE t.cantidad = :cantidad"),
    @NamedQuery(name = "TbProyectoOtassBien.findByTotal", query = "SELECT t FROM TbProyectoOtassBien t WHERE t.total = :total"),
    @NamedQuery(name = "TbProyectoOtassBien.findByTiempo", query = "SELECT t FROM TbProyectoOtassBien t WHERE t.tiempo = :tiempo"),
    @NamedQuery(name = "TbProyectoOtassBien.findByCsvIdProyectoOtass", query = "SELECT t FROM TbProyectoOtassBien t WHERE t.csvIdProyectoOtass = :csvIdProyectoOtass")})
public class TbProyectoOtassBien implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_bien")
    private Integer idBien;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "precio_unitario")
    private BigDecimal precioUnitario;
    @Basic(optional = false)
    @Column(name = "cantidad")
    private int cantidad;
    @Basic(optional = false)
    @Column(name = "total")
    private BigDecimal total;
    @Basic(optional = false)
    @Column(name = "tiempo")
    private BigDecimal tiempo;
    @Basic(optional = false)
    @Column(name = "csv_id_proyecto_otass")
    private String csvIdProyectoOtass;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;

    public TbProyectoOtassBien() {
    }

    public TbProyectoOtassBien(Integer idBien) {
        this.idBien = idBien;
    }

    public Integer getIdBien() {
        return idBien;
    }

    public void setIdBien(Integer idBien) {
        this.idBien = idBien;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getTiempo() {
        return tiempo;
    }

    public void setTiempo(BigDecimal tiempo) {
        this.tiempo = tiempo;
    }

    public String getCsvIdProyectoOtass() {
        return csvIdProyectoOtass;
    }

    public void setCsvIdProyectoOtass(String csvIdProyectoOtass) {
        this.csvIdProyectoOtass = csvIdProyectoOtass;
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
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBien != null ? idBien.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassBien)) {
            return false;
        }
        TbProyectoOtassBien other = (TbProyectoOtassBien) object;
        if ((this.idBien == null && other.idBien != null) || (this.idBien != null && !this.idBien.equals(other.idBien))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbProyectoOtassBien[ idBien=" + idBien + " ]";
    }
    
}
