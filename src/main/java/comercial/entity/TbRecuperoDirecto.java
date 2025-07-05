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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_recupero_directo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecuperoDirecto.findAll", query = "SELECT t FROM TbRecuperoDirecto t"),
    @NamedQuery(name = "TbRecuperoDirecto.findByIdCorrRecuperoDirecto", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.idCorrRecuperoDirecto = :idCorrRecuperoDirecto"),
    @NamedQuery(name = "TbRecuperoDirecto.findByFechaEmision", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.fechaEmision = :fechaEmision"),
    @NamedQuery(name = "TbRecuperoDirecto.findByApellidoPaterno", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbRecuperoDirecto.findByApellidoMaterno", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbRecuperoDirecto.findByNombres", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbRecuperoDirecto.findByDireccion", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TbRecuperoDirecto.findByFlagRegularizada", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.flagRegularizada = :flagRegularizada"),
    @NamedQuery(name = "TbRecuperoDirecto.findByNumInscripcion", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbRecuperoDirecto.findByProvincia", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.provincia = :provincia"),
    @NamedQuery(name = "TbRecuperoDirecto.findByDistrito", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.distrito = :distrito"),
    @NamedQuery(name = "TbRecuperoDirecto.findBySector", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.sector = :sector"),
    @NamedQuery(name = "TbRecuperoDirecto.findByManzana", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.manzana = :manzana"),
    @NamedQuery(name = "TbRecuperoDirecto.findByLote", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbRecuperoDirecto.findBySublote", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.sublote = :sublote"),
    @NamedQuery(name = "TbRecuperoDirecto.findByDniVerificador", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.dniVerificador = :dniVerificador"),
    @NamedQuery(name = "TbRecuperoDirecto.findByNombreVerificador", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.nombreVerificador = :nombreVerificador"),
    @NamedQuery(name = "TbRecuperoDirecto.findByDniRecepciona", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.dniRecepciona = :dniRecepciona"),
    @NamedQuery(name = "TbRecuperoDirecto.findByNombresRecepciona", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.nombresRecepciona = :nombresRecepciona"),
    @NamedQuery(name = "TbRecuperoDirecto.findByFechaRecepcion", query = "SELECT t FROM TbRecuperoDirecto t WHERE t.fechaRecepcion = :fechaRecepcion")})
public class TbRecuperoDirecto implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbRecuperoDirecto")
    @SequenceGenerator(name="myGeneradorTbRecuperoDirecto", sequenceName="tb_recupero_directo_id_corr_recupero_directo_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_recupero_directo")
    private Long idCorrRecuperoDirecto;
    @Basic(optional = false)
    @Column(name = "fecha_emision")
    @Temporal(TemporalType.DATE)
    private Date fechaEmision;
    @Basic(optional = false)
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Basic(optional = false)
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Basic(optional = false)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @Column(name = "direccion")
    private String direccion;
    @Basic(optional = false)
    @Column(name = "flag_regularizada")
    private boolean flagRegularizada;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "provincia")
    private Integer provincia;
    @Column(name = "distrito")
    private Integer distrito;
    @Column(name = "sector")
    private Integer sector;
    @Column(name = "manzana")
    private Integer manzana;
    @Column(name = "lote")
    private Integer lote;
    @Column(name = "sublote")
    private Integer sublote;
    @Column(name = "dni_verificador")
    private String dniVerificador;
    @Column(name = "nombre_verificador")
    private String nombreVerificador;
    @Column(name = "dni_recepciona")
    private String dniRecepciona;
    @Column(name = "nombres_recepciona")
    private String nombresRecepciona;
    @Column(name = "fecha_recepcion")
    @Temporal(TemporalType.DATE)
    private Date fechaRecepcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecuperoDirecto")
    private Collection<TbRecuperoDirectoHecho> tbRecuperoDirectoHechoCollection;

    public TbRecuperoDirecto() {
    }

    public TbRecuperoDirecto(Long idCorrRecuperoDirecto) {
        this.idCorrRecuperoDirecto = idCorrRecuperoDirecto;
    }

    public TbRecuperoDirecto(Long idCorrRecuperoDirecto, Date fechaEmision, String apellidoPaterno, String apellidoMaterno, String nombres, String direccion, boolean flagRegularizada) {
        this.idCorrRecuperoDirecto = idCorrRecuperoDirecto;
        this.fechaEmision = fechaEmision;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.nombres = nombres;
        this.direccion = direccion;
        this.flagRegularizada = flagRegularizada;
    }

    public Long getIdCorrRecuperoDirecto() {
        return idCorrRecuperoDirecto;
    }

    public void setIdCorrRecuperoDirecto(Long idCorrRecuperoDirecto) {
        this.idCorrRecuperoDirecto = idCorrRecuperoDirecto;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean getFlagRegularizada() {
        return flagRegularizada;
    }

    public void setFlagRegularizada(boolean flagRegularizada) {
        this.flagRegularizada = flagRegularizada;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getProvincia() {
        return provincia;
    }

    public void setProvincia(Integer provincia) {
        this.provincia = provincia;
    }

    public Integer getDistrito() {
        return distrito;
    }

    public void setDistrito(Integer distrito) {
        this.distrito = distrito;
    }

    public Integer getSector() {
        return sector;
    }

    public void setSector(Integer sector) {
        this.sector = sector;
    }

    public Integer getManzana() {
        return manzana;
    }

    public void setManzana(Integer manzana) {
        this.manzana = manzana;
    }

    public Integer getLote() {
        return lote;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public Integer getSublote() {
        return sublote;
    }

    public void setSublote(Integer sublote) {
        this.sublote = sublote;
    }

    public String getDniVerificador() {
        return dniVerificador;
    }

    public void setDniVerificador(String dniVerificador) {
        this.dniVerificador = dniVerificador;
    }

    public String getNombreVerificador() {
        return nombreVerificador;
    }

    public void setNombreVerificador(String nombreVerificador) {
        this.nombreVerificador = nombreVerificador;
    }

    public String getDniRecepciona() {
        return dniRecepciona;
    }

    public void setDniRecepciona(String dniRecepciona) {
        this.dniRecepciona = dniRecepciona;
    }

    public String getNombresRecepciona() {
        return nombresRecepciona;
    }

    public void setNombresRecepciona(String nombresRecepciona) {
        this.nombresRecepciona = nombresRecepciona;
    }

    public Date getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(Date fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    @XmlTransient
    public Collection<TbRecuperoDirectoHecho> getTbRecuperoDirectoHechoCollection() {
        return tbRecuperoDirectoHechoCollection;
    }

    public void setTbRecuperoDirectoHechoCollection(Collection<TbRecuperoDirectoHecho> tbRecuperoDirectoHechoCollection) {
        this.tbRecuperoDirectoHechoCollection = tbRecuperoDirectoHechoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecuperoDirecto != null ? idCorrRecuperoDirecto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecuperoDirecto)) {
            return false;
        }
        TbRecuperoDirecto other = (TbRecuperoDirecto) object;
        if ((this.idCorrRecuperoDirecto == null && other.idCorrRecuperoDirecto != null) || (this.idCorrRecuperoDirecto != null && !this.idCorrRecuperoDirecto.equals(other.idCorrRecuperoDirecto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbRecuperoDirecto[ idCorrRecuperoDirecto=" + idCorrRecuperoDirecto + " ]";
    }
    
}
