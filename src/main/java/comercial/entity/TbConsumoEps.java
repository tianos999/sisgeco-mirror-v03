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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EPS GRAU - OFIN
 */
@Entity
@Table(name = "tb_consumo_eps")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConsumoEps.findAll", query = "SELECT t FROM TbConsumoEps t"),
    @NamedQuery(name = "TbConsumoEps.findByIdConsumo", query = "SELECT t FROM TbConsumoEps t WHERE t.idConsumo = :idConsumo"),
    @NamedQuery(name = "TbConsumoEps.findByNumInscripcion", query = "SELECT t FROM TbConsumoEps t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbConsumoEps.findByMes", query = "SELECT t FROM TbConsumoEps t WHERE t.mes = :mes"),
    @NamedQuery(name = "TbConsumoEps.findByAnio", query = "SELECT t FROM TbConsumoEps t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbConsumoEps.findByIdProvincia", query = "SELECT t FROM TbConsumoEps t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbConsumoEps.findByIdDistrito", query = "SELECT t FROM TbConsumoEps t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbConsumoEps.findByNumTrabajadores", query = "SELECT t FROM TbConsumoEps t WHERE t.numTrabajadores = :numTrabajadores")})
public class TbConsumoEps implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_consumo")
    private Integer idConsumo;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "mes")
    private Integer mes;
    @Basic(optional = false)
    @Column(name = "anio")
    private Integer anio;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Basic(optional = false)
    @Column(name = "num_trabajadores")
    private Integer numTrabajadores;
    @Basic(optional = false)
    @Column(name = "consumo_m3")
    private Double consumoM3;
    @Basic(optional = false)
    @Column(name = "importe_agua")
    private Double importeAgua;
    @Basic(optional = false)
    @Column(name = "importe_desague")
    private Double importeDesague;
    @Basic(optional = false)
    @Column(name = "cargo_fijo")
    private Double cargoFijo;
    @Basic(optional = false)
    @Column(name = "igv")
    private Double igv;
    @Column(name="observacion")
    private String observacion;
    @Column(name="id_usuario")
    private String idUsuario;
    @Column(name="fecha_registro")
    private Date fechaRegistro;
    public TbConsumoEps() {
    }

    public TbConsumoEps(Integer idConsumo) {
        this.idConsumo = idConsumo;
    }

    public TbConsumoEps(Integer idConsumo, Long numInscripcion, Integer mes, Integer anio, Integer idProvincia, Integer idDistrito, Integer numTrabajadores) {
        this.idConsumo = idConsumo;
        this.numInscripcion = numInscripcion;
        this.mes = mes;
        this.anio = anio;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.numTrabajadores = numTrabajadores;
    }

    public Integer getIdConsumo() {
        return idConsumo;
    }

    public void setIdConsumo(Integer idConsumo) {
        this.idConsumo = idConsumo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getNumTrabajadores() {
        return numTrabajadores;
    }

    public void setNumTrabajadores(Integer numTrabajadores) {
        this.numTrabajadores = numTrabajadores;
    }

    public Double getConsumoM3() {
        return consumoM3;
    }

    public void setConsumoM3(Double consumoM3) {
        this.consumoM3 = consumoM3;
    }

    public Double getImporteAgua() {
        return importeAgua;
    }

    public void setImporteAgua(Double importeAgua) {
        this.importeAgua = importeAgua;
    }

    public Double getImporteDesague() {
        return importeDesague;
    }

    public void setImporteDesague(Double importeDesague) {
        this.importeDesague = importeDesague;
    }

    public Double getCargoFijo() {
        return cargoFijo;
    }

    public void setCargoFijo(Double cargoFijo) {
        this.cargoFijo = cargoFijo;
    }

    public Double getIgv() {
        return igv;
    }

    public void setIgv(Double igv) {
        this.igv = igv;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idConsumo != null ? idConsumo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConsumoEps)) {
            return false;
        }
        TbConsumoEps other = (TbConsumoEps) object;
        if ((this.idConsumo == null && other.idConsumo != null) || (this.idConsumo != null && !this.idConsumo.equals(other.idConsumo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "cadena.TbConsumoEps[ idConsumo=" + idConsumo + " ]";
    }
    
}
