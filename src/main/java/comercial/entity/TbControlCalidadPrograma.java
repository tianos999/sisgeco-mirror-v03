/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author cmop
 */
@Entity
@Table(name = "control_calidad.tb_control_calidad_programa")
@NamedQueries({
    @NamedQuery(name = "TbControlCalidadPrograma.findAll", query = "SELECT t FROM TbControlCalidadPrograma t"),
    @NamedQuery(name = "TbControlCalidadPrograma.findByNumeroPrograma", query = "SELECT t FROM TbControlCalidadPrograma t WHERE t.numeroPrograma = :numeroPrograma"),
    @NamedQuery(name = "TbControlCalidadPrograma.findByIdZonal", query = "SELECT t FROM TbControlCalidadPrograma t WHERE t.idZonal = :idZonal"),
    @NamedQuery(name = "TbControlCalidadPrograma.findByIdLocalidad", query = "SELECT t FROM TbControlCalidadPrograma t WHERE t.idLocalidad = :idLocalidad"),
    @NamedQuery(name = "TbControlCalidadPrograma.findByIdProvincia", query = "SELECT t FROM TbControlCalidadPrograma t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbControlCalidadPrograma.findByIdDistrito", query = "SELECT t FROM TbControlCalidadPrograma t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbControlCalidadPrograma.findByCantidad", query = "SELECT t FROM TbControlCalidadPrograma t WHERE t.cantidad = :cantidad"),
    @NamedQuery(name = "TbControlCalidadPrograma.findByFechaGeneracion", query = "SELECT t FROM TbControlCalidadPrograma t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbControlCalidadPrograma.findByFlagCierre", query = "SELECT t FROM TbControlCalidadPrograma t WHERE t.flagCierre = :flagCierre"),
    @NamedQuery(name = "TbControlCalidadPrograma.findByIdTipoProgramaSiccalT", query = "SELECT t FROM TbControlCalidadPrograma t WHERE t.idTipoProgramaSiccalT = :idTipoProgramaSiccalT")})
public class TbControlCalidadPrograma implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbControlCalidadPrograma", sequenceName = "control_calidad.tb_control_calidad_programa_numero_programa_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbControlCalidadPrograma", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "numero_programa")
    private Long numeroPrograma;
    @Basic(optional = false)
    @Column(name = "id_zonal")
    private int idZonal;
    @Basic(optional = false)
    @Column(name = "id_localidad")
    private int idLocalidad;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "cantidad")
    private int cantidad;
    @Basic(optional = false)
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaGeneracion;
    @Basic(optional = false)
    @Column(name = "flag_cierre")
    private boolean flagCierre;
    @Basic(optional = true)
    @Column(name = "fecha")
    private Date fecha;
    @Basic(optional = false)
    @Column(name = "id_tipo_programa_siccal_t")
    private String idTipoProgramaSiccalT;
    @Basic(optional = true)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "id_tipo_ingreso_programa_t")
    private String idTipoIngresoProgramaT;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "numeroPrograma")
    private Collection<TbControlCalidadProgramaPuntos> tbControlCalidadProgramaPuntosCollection;

    public TbControlCalidadPrograma() {
    }

    public TbControlCalidadPrograma(Long numeroPrograma) {
        this.numeroPrograma = numeroPrograma;
    }

    public TbControlCalidadPrograma(Long numeroPrograma, int idZonal, int idLocalidad, int idProvincia, int idDistrito, int cantidad, Date fechaGeneracion, boolean flagCierre, Date fecha, String idTipoProgramaSiccalT, String usuarioRegistro) {
        this.numeroPrograma = numeroPrograma;
        this.idZonal = idZonal;
        this.idLocalidad = idLocalidad;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.cantidad = cantidad;
        this.fechaGeneracion = fechaGeneracion;
        this.flagCierre = flagCierre;
        this.fecha = fecha;
        this.idTipoProgramaSiccalT = idTipoProgramaSiccalT;
        this.idUsuarioRegistro = usuarioRegistro;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Long getNumeroPrograma() {
        return numeroPrograma;
    }

    public void setNumeroPrograma(Long numeroPrograma) {
        this.numeroPrograma = numeroPrograma;
    }

    public int getIdZonal() {
        return idZonal;
    }

    public void setIdZonal(int idZonal) {
        this.idZonal = idZonal;
    }

    public int getIdLocalidad() {
        return idLocalidad;
    }

    public void setIdLocalidad(int idLocalidad) {
        this.idLocalidad = idLocalidad;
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

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public boolean getFlagCierre() {
        return flagCierre;
    }

    public void setFlagCierre(boolean flagCierre) {
        this.flagCierre = flagCierre;
    }

    public String getIdTipoProgramaSiccalT() {
        return idTipoProgramaSiccalT;
    }

    public void setIdTipoProgramaSiccalT(String idTipoProgramaSiccalT) {
        this.idTipoProgramaSiccalT = idTipoProgramaSiccalT;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public String getIdTipoIngresoProgramaT() {
        return idTipoIngresoProgramaT;
    }

    public void setIdTipoIngresoProgramaT(String idTipoIngresoProgramaT) {
        this.idTipoIngresoProgramaT = idTipoIngresoProgramaT;
    }

    public Collection<TbControlCalidadProgramaPuntos> getTbControlCalidadProgramaPuntosCollection() {
        return tbControlCalidadProgramaPuntosCollection;
    }

    public void setTbControlCalidadProgramaPuntosCollection(Collection<TbControlCalidadProgramaPuntos> tbControlCalidadProgramaPuntosCollection) {
        this.tbControlCalidadProgramaPuntosCollection = tbControlCalidadProgramaPuntosCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numeroPrograma != null ? numeroPrograma.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbControlCalidadPrograma)) {
            return false;
        }
        TbControlCalidadPrograma other = (TbControlCalidadPrograma) object;
        if ((this.numeroPrograma == null && other.numeroPrograma != null) || (this.numeroPrograma != null && !this.numeroPrograma.equals(other.numeroPrograma))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidadessisgeco.TbControlCalidadPrograma[ numeroPrograma=" + numeroPrograma + " ]";
    }

}
