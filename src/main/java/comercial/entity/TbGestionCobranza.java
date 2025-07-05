/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_gestion_cobranza")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbGestionCobranza.findAll", query = "SELECT t FROM TbGestionCobranza t"),
    @NamedQuery(name = "TbGestionCobranza.findByIdGestionCobranza", query = "SELECT t FROM TbGestionCobranza t WHERE t.idGestionCobranza = :idGestionCobranza"),
    @NamedQuery(name = "TbGestionCobranza.findByFechaRegistro", query = "SELECT t FROM TbGestionCobranza t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbGestionCobranza.findByIdUsuarioGeneracion", query = "SELECT t FROM TbGestionCobranza t WHERE t.idUsuarioGeneracion = :idUsuarioGeneracion"),
    @NamedQuery(name = "TbGestionCobranza.findByNombreUsuarioGeneracion", query = "SELECT t FROM TbGestionCobranza t WHERE t.nombreUsuarioGeneracion = :nombreUsuarioGeneracion"),
    @NamedQuery(name = "TbGestionCobranza.findByIdTipoGestionCobranzaT", query = "SELECT t FROM TbGestionCobranza t WHERE t.idTipoGestionCobranzaT = :idTipoGestionCobranzaT"),    
    @NamedQuery(name = "TbGestionCobranza.findByTotalSuministro", query = "SELECT t FROM TbGestionCobranza t WHERE t.totalSuministro = :totalSuministro"),
    @NamedQuery(name = "TbGestionCobranza.findByTotalDeuda", query = "SELECT t FROM TbGestionCobranza t WHERE t.totalDeuda = :totalDeuda"),
    @NamedQuery(name = "TbGestionCobranza.findByIdProvincia", query = "SELECT t FROM TbGestionCobranza t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbGestionCobranza.findByIdDistrito", query = "SELECT t FROM TbGestionCobranza t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbGestionCobranza.findByIdSector", query = "SELECT t FROM TbGestionCobranza t WHERE t.idSector = :idSector"),
    @NamedQuery(name = "TbGestionCobranza.findByIdCiclo", query = "SELECT t FROM TbGestionCobranza t WHERE t.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbGestionCobranza.findByNumZona", query = "SELECT t FROM TbGestionCobranza t WHERE t.numZona = :numZona"),
    @NamedQuery(name = "TbGestionCobranza.findByIdSituacionConaguaT", query = "SELECT t FROM TbGestionCobranza t WHERE t.idSituacionConaguaT = :idSituacionConaguaT"),    
    @NamedQuery(name = "TbGestionCobranza.findByIdClaseCategoriaT", query = "SELECT t FROM TbGestionCobranza t WHERE t.idClaseCategoriaT = :idClaseCategoriaT"),
    @NamedQuery(name = "TbGestionCobranza.findByIdModoConvenioT", query = "SELECT t FROM TbGestionCobranza t WHERE t.idModoConvenioT = :idModoConvenioT"),
    @NamedQuery(name = "TbGestionCobranza.findByDeudaMinima", query = "SELECT t FROM TbGestionCobranza t WHERE t.deudaMinima = :deudaMinima"),
    @NamedQuery(name = "TbGestionCobranza.findByNumCasoT", query = "SELECT t FROM TbGestionCobranza t WHERE t.numCaso = :numCaso"),
    @NamedQuery(name = "TbGestionCobranza.findByDesCasoT", query = "SELECT t FROM TbGestionCobranza t WHERE t.desCaso = :desCaso"),
    @NamedQuery(name = "TbGestionCobranza.findByFlagTotalizado", query = "SELECT t FROM TbGestionCobranza t WHERE t.flagTotalizado = :flagTotalizado"),
    @NamedQuery(name = "TbGestionCobranza.findByFlagArchivo", query = "SELECT t FROM TbGestionCobranza t WHERE t.flagArchivo = :flagArchivo"),
    @NamedQuery(name = "TbGestionCobranza.findByNombreArchivo", query = "SELECT t FROM TbGestionCobranza t WHERE t.nombreArchivo = :nombreArchivo")})

public class TbGestionCobranza implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_gestion_cobranza")    
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator="myGeneradorTbGestionCobranza")
    @SequenceGenerator(name="myGeneradorTbGestionCobranza", sequenceName="tb_gestion_cobranza_seq", allocationSize=1)
    private Long idGestionCobranza;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_usuario_generacion")
    private String idUsuarioGeneracion;
    @Column(name = "nombre_usuario_generacion")
    private String nombreUsuarioGeneracion;        
    @Column(name = "total_suministro")
    private Integer totalSuministro;
    @Column(name = "total_deuda")
    private Integer totalDeuda;
    @Column(name = "id_tipo_gestion_conbranza_t")
    private String idTipoGestionCobranzaT;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_sector")
    private Integer idSector;
    @Column(name = "id_ciclo")
    private Integer idCiclo;
    @Column(name = "num_zona")
    private Integer numZona;
    @Column(name = "id_situacion_conagua_t")
    private String idSituacionConaguaT;    
    @Column(name = "id_clase_categoria_t")
    private String idClaseCategoriaT;
    @Column(name = "id_modo_convenio_t")
    private String idModoConvenioT;
    @Column(name = "deuda_minima")
    private BigInteger deudaMinima;
    @Column(name = "num_caso")
    private Integer numCaso;
    @Column(name = "des_caso")
    private String desCaso;
    @Column(name = "flag_totalizado")
    private Boolean flagTotalizado;
    @Column(name = "flag_archivo")
    private Boolean flagArchivo;
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
    @OneToMany(mappedBy = "idGestionCobranza")
    private Collection<TbGestionCobranzaDetalle> tbGestionCobranzaDetalleCollection;

    public TbGestionCobranza() {
    }

    public TbGestionCobranza(Long idGestionCobranza) {
        this.idGestionCobranza = idGestionCobranza;
    }

    public Long getIdGestionCobranza() {
        return idGestionCobranza;
    }

    public void setIdGestionCobranza(Long idGestionCobranza) {
        this.idGestionCobranza = idGestionCobranza;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getNumCaso() {
        return numCaso;
    }

    public void setNumCaso(Integer numCaso) {
        this.numCaso = numCaso;
    }
    
    public String getIdUsuarioGeneracion() {
        return idUsuarioGeneracion;
    }

    public void setIdUsuarioGeneracion(String idUsuarioGeneracion) {
        this.idUsuarioGeneracion = idUsuarioGeneracion;
    }

    public String getNombreUsuarioGeneracion() {
        return nombreUsuarioGeneracion;
    }

    public void setNombreUsuarioGeneracion(String nombreUsuarioGeneracion) {
        this.nombreUsuarioGeneracion = nombreUsuarioGeneracion;
    }

    public String getIdTipoGestionCobranzaT() {
        return idTipoGestionCobranzaT;
    }

    public void setIdTipoGestionCobranzaT(String idTipoGestionCobranzaT) {
        this.idTipoGestionCobranzaT = idTipoGestionCobranzaT;
    }

    public Integer getIdNumCasoT() {
        return numCaso;
    }

    public void setIdNumCasoT(Integer numCaso) {
        this.numCaso = numCaso;
    }
    
    public Integer getTotalSuministro() {
        return totalSuministro;
    }

    public void setTotalSuministro(Integer totalSuministro) {
        this.totalSuministro = totalSuministro;
    }

    public Integer getTotalDeuda() {
        return totalDeuda;
    }

    public void setTotalDeuda(Integer totalDeuda) {
        this.totalDeuda = totalDeuda;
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

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public String getIdSituacionConaguaT() {
        return idSituacionConaguaT;
    }

    public void setIdSituacionConaguaT(String idSituacionConaguaT) {
        this.idSituacionConaguaT = idSituacionConaguaT;
    }

    public String getIdClaseCategoriaT() {
        return idClaseCategoriaT;
    }

    public void setIdClaseCategoriaT(String idClaseCategoriaT) {
        this.idClaseCategoriaT = idClaseCategoriaT;
    }

    public String getIdModoConvenioT() {
        return idModoConvenioT;
    }

    public void setIdModoConvenioT(String idModoConvenioT) {
        this.idModoConvenioT = idModoConvenioT;
    }

    public BigInteger getDeudaMinima() {
        return deudaMinima;
    }

    public void setDeudaMinima(BigInteger deudaMinima) {
        this.deudaMinima = deudaMinima;
    }

    public String getDesCaso() {
        return desCaso;
    }

    public void setDesCaso(String desCaso) {
        this.desCaso = desCaso;
    }

    public Boolean getFlagTotalizado() {
        return flagTotalizado;
    }

    public void setFlagTotalizado(Boolean flagTotalizado) {
        this.flagTotalizado = flagTotalizado;
    }

    public Boolean getFlagArchivo() {
        return flagArchivo;
    }

    public void setFlagArchivo(Boolean flagArchivo) {
        this.flagArchivo = flagArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }
    
    @XmlTransient
    public Collection<TbGestionCobranzaDetalle> getTbGestionCobranzaDetalleCollection() {
        return tbGestionCobranzaDetalleCollection;
    }

    public void setTbGestionCobranzaDetalleCollection(Collection<TbGestionCobranzaDetalle> tbGestionCobranzaDetalleCollection) {
        this.tbGestionCobranzaDetalleCollection = tbGestionCobranzaDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGestionCobranza != null ? idGestionCobranza.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbGestionCobranza)) {
            return false;
        }
        TbGestionCobranza other = (TbGestionCobranza) object;
        if ((this.idGestionCobranza == null && other.idGestionCobranza != null) || (this.idGestionCobranza != null && !this.idGestionCobranza.equals(other.idGestionCobranza))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbGestionCobranza[ idGestionCobranza=" + idGestionCobranza + " ]";
    }
    
}
