/*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_predio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPredio.findAll", query = "SELECT t FROM TbPredio t"),
    @NamedQuery(name = "TbPredio.findByNumPredio", query = "SELECT t FROM TbPredio t WHERE t.numPredio = :numPredio"),
    @NamedQuery(name = "TbPredio.findByLote", query = "SELECT t FROM TbPredio t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbPredio.findBySublote", query = "SELECT t FROM TbPredio t WHERE t.sublote = :sublote"),
    @NamedQuery(name = "TbPredio.findByDireccionPredioConjunta", query = "SELECT t FROM TbPredio t WHERE t.direccionPredioConjunta = :direccionPredioConjunta"),
    @NamedQuery(name = "TbPredio.findByIdEstadoPredioT", query = "SELECT t FROM TbPredio t WHERE t.idEstadoPredioT = :idEstadoPredioT"),
    @NamedQuery(name = "TbPredio.findByIdTipoConstruccionT", query = "SELECT t FROM TbPredio t WHERE t.idTipoConstruccionT = :idTipoConstruccionT"),
    @NamedQuery(name = "TbPredio.findByFechaRegistro", query = "SELECT t FROM TbPredio t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbPredio implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_predio")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbPredio")
    @SequenceGenerator(name="myGeneradorTbPredio", sequenceName="se_predio",allocationSize=1)
    private Long numPredio;
    @Basic(optional = false)
    @Column(name = "lote")
    private int lote;
    @Basic(optional = false)
    @Column(name = "sublote")
    private int sublote;
    @Basic(optional = false)
    @Column(name = "direccion_predio_conjunta")
    private String direccionPredioConjunta;
    @Basic(optional = false)
    @Column(name = "id_estado_predio_t")
    private String idEstadoPredioT;
    @Basic(optional = false)
    @Column(name = "id_tipo_construccion_t")
    private String idTipoConstruccionT;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "flag_conexion_agua")
    private Boolean flagConexionAgua;
    @Column(name = "flag_conexion_desague")
    private Boolean flagConexionDesague;
    @Column(name = "id_origen_coagua_fisica_t")
    private String idOrigenCoaguaFisicaT;
    @Column(name = "id_origen_codesa_fisica_t")
    private String idOrigenCodesaFisicaT;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPredio")
    private Collection<TbSuministro> tbSuministroCollection;
    @JoinColumns({
        @JoinColumn(name = "id_manzana", referencedColumnName = "id_manzana"),
        @JoinColumn(name = "id_sector_comercial", referencedColumnName = "id_sector_comercial"),
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia"),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito")})
    @ManyToOne(optional = false)
    private TbManzana tbManzana;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad")
    @ManyToOne
    private TbFactibilidad tbFactibilidad;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPredio")
    private Collection<TbHistoricoCodigoCatastral> tbHistoricoCodigoCatastralCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPredio")
    private Collection<TbPredioDeudasPendientes> tbPredioDeudasPendientesCollection;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbPredio")
    private TbPredioComplementario tbPredioComplementario;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbPredio")
    private TbPredioDireccion tbPredioDireccion;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbPredio")
    private TbPredioTitular tbPredioTitular;
    @JoinColumn(name = "id_corr_proyecto_coagua", referencedColumnName = "id_corr_proyecto_conexiones")
    @ManyToOne
    private TbProyectoConexiones tbProyectoConexionesAgua;
    @JoinColumn(name = "id_corr_proyecto_codesa", referencedColumnName = "id_corr_proyecto_conexiones")
    @ManyToOne
    private TbProyectoConexiones tbProyectoConexionesDesague;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "num_suministro_electrico")
    private Long numSuministroElectrico;
    
    public TbPredio() {
    }

    public TbPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public TbPredio(Long numPredio, int lote, int sublote, String direccionPredioConjunta, String idEstadoPredioT, String idTipoConstruccionT, Date fechaRegistro) {
        this.numPredio = numPredio;
        this.lote = lote;
        this.sublote = sublote;
        this.direccionPredioConjunta = direccionPredioConjunta;
        this.idEstadoPredioT = idEstadoPredioT;
        this.idTipoConstruccionT = idTipoConstruccionT;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public int getSublote() {
        return sublote;
    }

    public void setSublote(int sublote) {
        this.sublote = sublote;
    }

    public String getDireccionPredioConjunta() {
        return direccionPredioConjunta;
    }

    public void setDireccionPredioConjunta(String direccionPredioConjunta) {
        this.direccionPredioConjunta = direccionPredioConjunta;
    }

    public String getIdEstadoPredioT() {
        return idEstadoPredioT;
    }

    public void setIdEstadoPredioT(String idEstadoPredioT) {
        this.idEstadoPredioT = idEstadoPredioT;
    }

    public String getIdTipoConstruccionT() {
        return idTipoConstruccionT;
    }

    public void setIdTipoConstruccionT(String idTipoConstruccionT) {
        this.idTipoConstruccionT = idTipoConstruccionT;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @XmlTransient
    public Collection<TbSuministro> getTbSuministroCollection() {
        return tbSuministroCollection;
    }

    public void setTbSuministroCollection(Collection<TbSuministro> tbSuministroCollection) {
        this.tbSuministroCollection = tbSuministroCollection;
    }

    public TbManzana getTbManzana() {
        return tbManzana;
    }

    public void setTbManzana(TbManzana tbManzana) {
        this.tbManzana = tbManzana;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    @XmlTransient
    public Collection<TbHistoricoCodigoCatastral> getTbHistoricoCodigoCatastralCollection() {
        return tbHistoricoCodigoCatastralCollection;
    }

    public void setTbHistoricoCodigoCatastralCollection(Collection<TbHistoricoCodigoCatastral> tbHistoricoCodigoCatastralCollection) {
        this.tbHistoricoCodigoCatastralCollection = tbHistoricoCodigoCatastralCollection;
    }

    public TbPredioComplementario getTbPredioComplementario() {
        return tbPredioComplementario;
    }

    public void setTbPredioComplementario(TbPredioComplementario tbPredioComplementario) {
        this.tbPredioComplementario = tbPredioComplementario;
    }

    public TbPredioDireccion getTbPredioDireccion() {
        return tbPredioDireccion;
    }

    public void setTbPredioDireccion(TbPredioDireccion tbPredioDireccion) {
        this.tbPredioDireccion = tbPredioDireccion;
    }
    
    @XmlTransient
    public Collection<TbPredioDeudasPendientes> getTbPredioDeudasPendientesCollection() {
        return tbPredioDeudasPendientesCollection;
    }

    public void setTbPredioDeudasPendientesCollection(Collection<TbPredioDeudasPendientes> tbPredioDeudasPendientesCollection) {
        this.tbPredioDeudasPendientesCollection = tbPredioDeudasPendientesCollection;
    }
    
    public TbPredioTitular getTbPredioTitular() {
        return tbPredioTitular;
    }

    public void setTbPredioTitular(TbPredioTitular tbPredioTitular) {
        this.tbPredioTitular = tbPredioTitular;
    }

    public Boolean getFlagConexionAgua() {
        return flagConexionAgua;
    }

    public void setFlagConexionAgua(Boolean flagConexionAgua) {
        this.flagConexionAgua = flagConexionAgua;
    }

    public Boolean getFlagConexionDesague() {
        return flagConexionDesague;
    }

    public void setFlagConexionDesague(Boolean flagConexionDesague) {
        this.flagConexionDesague = flagConexionDesague;
    }

    public String getIdOrigenCoaguaFisicaT() {
        return idOrigenCoaguaFisicaT;
    }

    public void setIdOrigenCoaguaFisicaT(String idOrigenCoaguaFisicaT) {
        this.idOrigenCoaguaFisicaT = idOrigenCoaguaFisicaT;
    }

    public String getIdOrigenCodesaFisicaT() {
        return idOrigenCodesaFisicaT;
    }

    public void setIdOrigenCodesaFisicaT(String idOrigenCodesaFisicaT) {
        this.idOrigenCodesaFisicaT = idOrigenCodesaFisicaT;
    }

    public TbProyectoConexiones getTbProyectoConexionesAgua() {
        return tbProyectoConexionesAgua;
    }

    public void setTbProyectoConexionesAgua(TbProyectoConexiones tbProyectoConexionesAgua) {
        this.tbProyectoConexionesAgua = tbProyectoConexionesAgua;
    }

    public TbProyectoConexiones getTbProyectoConexionesDesague() {
        return tbProyectoConexionesDesague;
    }

    public void setTbProyectoConexionesDesague(TbProyectoConexiones tbProyectoConexionesDesague) {
        this.tbProyectoConexionesDesague = tbProyectoConexionesDesague;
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

    public Long getNumSuministroElectrico() {
        return numSuministroElectrico;
    }

    public void setNumSuministroElectrico(Long numSuministroElectrico) {
        this.numSuministroElectrico = numSuministroElectrico;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numPredio != null ? numPredio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPredio)) {
            return false;
        }
        TbPredio other = (TbPredio) object;
        if ((this.numPredio == null && other.numPredio != null) || (this.numPredio != null && !this.numPredio.equals(other.numPredio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPredio[ numPredio=" + numPredio + " ]";
    }
    
}
