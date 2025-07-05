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
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 *
 * @author cmop
 */
@Entity
@Table(name = "control_calidad.tb_control_calidad_puntos")
@NamedQueries({
    @NamedQuery(name = "TbControlCalidadPuntos.findAll", query = "SELECT t FROM TbControlCalidadPuntos t"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByIdCodigoPunto", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.idCodigoPunto = :idCodigoPunto"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByIdCategoriaPuntoT", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.idCategoriaPuntoT = :idCategoriaPuntoT"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByIdZonal", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.idZonal = :idZonal"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByIdLocalidad", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.idLocalidad = :idLocalidad"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByIdProvincia", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByIdDistrito", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByNumSectorComercial", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.numSectorComercial = :numSectorComercial"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByNumSectorAgua", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.numSectorAgua = :numSectorAgua"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByNumInscripcion", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByDescripcion", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByDireccion", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByCodigoSiccal", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.codigoSiccal = :codigoSiccal"),
    @NamedQuery(name = "TbControlCalidadPuntos.findByCodigoSunass", query = "SELECT t FROM TbControlCalidadPuntos t WHERE t.codigoSunass = :codigoSunass")})
public class TbControlCalidadPuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_codigo_punto")
    private String idCodigoPunto;
    @Basic(optional = false)
    @Column(name = "id_categoria_punto_t")
    private String idCategoriaPuntoT;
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
    @Column(name = "num_sector_comercial")
    private long numSectorComercial;
    @Basic(optional = false)
    @Column(name = "num_sector_agua")
    private long numSectorAgua;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "codigo_siccal")
    private String codigoSiccal;
    @Column(name = "codigo_sunass")
    private String codigoSunass;
    @Column(name = "fecha_registro")
    private Date fechaRegistro;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "codigo_minsa")
    private String codigoMinsa;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idCodigoPunto")
    private Collection<TbControlCalidadProgramaPuntos> tbControlCalidadProgramaPuntosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idCodigoPunto")
    private Collection<TbControlCalidadProgramacionAnual> tbControlCalidadProgramacionAnualCollection;

    public TbControlCalidadPuntos() {
    }

    public TbControlCalidadPuntos(String idCodigoPunto) {
        this.idCodigoPunto = idCodigoPunto;
    }

    public TbControlCalidadPuntos(String idCodigoPunto, String idCategoriaPuntoT, int idZonal, int idLocalidad, int idProvincia, int idDistrito, long numSectorComercial, long numSectorAgua, long numInscripcion, String descripcion, String direccion, String codigoSiccal, String codigoSunass, Date fechaRegistro, String usuarioRegistro) {
        this.idCodigoPunto = idCodigoPunto;
        this.idCategoriaPuntoT = idCategoriaPuntoT;
        this.idZonal = idZonal;
        this.idLocalidad = idLocalidad;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.numSectorComercial = numSectorComercial;
        this.numSectorAgua = numSectorAgua;
        this.numInscripcion = numInscripcion;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.codigoSiccal = codigoSiccal;
        this.codigoSunass = codigoSunass;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = usuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdCodigoPunto() {
        return idCodigoPunto;
    }

    public void setIdCodigoPunto(String idCodigoPunto) {
        this.idCodigoPunto = idCodigoPunto;
    }

    public String getIdCategoriaPuntoT() {
        return idCategoriaPuntoT;
    }

    public void setIdCategoriaPuntoT(String idCategoriaPuntoT) {
        this.idCategoriaPuntoT = idCategoriaPuntoT;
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

    public long getNumSectorComercial() {
        return numSectorComercial;
    }

    public void setNumSectorComercial(long numSectorComercial) {
        this.numSectorComercial = numSectorComercial;
    }

    public long getNumSectorAgua() {
        return numSectorAgua;
    }

    public void setNumSectorAgua(long numSectorAgua) {
        this.numSectorAgua = numSectorAgua;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCodigoSiccal() {
        return codigoSiccal;
    }

    public void setCodigoSiccal(String codigoSiccal) {
        this.codigoSiccal = codigoSiccal;
    }

    public String getCodigoSunass() {
        return codigoSunass;
    }

    public void setCodigoSunass(String codigoSunass) {
        this.codigoSunass = codigoSunass;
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

    public String getCodigoMinsa() {
        return codigoMinsa;
    }

    public void setCodigoMinsa(String codigoMinsa) {
        this.codigoMinsa = codigoMinsa;
    }

    public Collection<TbControlCalidadProgramaPuntos> getTbControlCalidadProgramaPuntosCollection() {
        return tbControlCalidadProgramaPuntosCollection;
    }

    public void setTbControlCalidadProgramaPuntosCollection(Collection<TbControlCalidadProgramaPuntos> tbControlCalidadProgramaPuntosCollection) {
        this.tbControlCalidadProgramaPuntosCollection = tbControlCalidadProgramaPuntosCollection;
    }

    public Collection<TbControlCalidadProgramacionAnual> getTbControlCalidadProgramacionAnualCollection() {
        return tbControlCalidadProgramacionAnualCollection;
    }

    public void setTbControlCalidadProgramacionAnualCollection(Collection<TbControlCalidadProgramacionAnual> tbControlCalidadProgramacionAnualCollection) {
        this.tbControlCalidadProgramacionAnualCollection = tbControlCalidadProgramacionAnualCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCodigoPunto != null ? idCodigoPunto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbControlCalidadPuntos)) {
            return false;
        }
        TbControlCalidadPuntos other = (TbControlCalidadPuntos) object;
        if ((this.idCodigoPunto == null && other.idCodigoPunto != null) || (this.idCodigoPunto != null && !this.idCodigoPunto.equals(other.idCodigoPunto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidadessisgeco.TbControlCalidadPuntos[ idCodigoPunto=" + idCodigoPunto + " ]";
    }

}
