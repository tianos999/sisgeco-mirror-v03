/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_convenio_declaracion_jurada_02")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findAll", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByIdCorrConvenioDeclaracionJurada02", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.idCorrConvenioDeclaracionJurada02 = :idCorrConvenioDeclaracionJurada02"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByApPaterno", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.apPaterno = :apPaterno"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByApMaterno", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.apMaterno = :apMaterno"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByNombres", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByDocumentoIdentidad", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.documentoIdentidad = :documentoIdentidad"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByIdTipoCalidadDeT", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.idTipoCalidadDeT = :idTipoCalidadDeT"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByCalidadDeOtro", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.calidadDeOtro = :calidadDeOtro"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByDireccionPredio", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.direccionPredio = :direccionPredio"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByNumInscripcion", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByFlagCategoriaDomestica1", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.flagCategoriaDomestica1 = :flagCategoriaDomestica1"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByFlagCategoriaDomestica2", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.flagCategoriaDomestica2 = :flagCategoriaDomestica2"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByFlagCategoriaComercial", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.flagCategoriaComercial = :flagCategoriaComercial"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByFlagCategoriaEstatal", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.flagCategoriaEstatal = :flagCategoriaEstatal"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByFlagCategoriaIndustrial", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.flagCategoriaIndustrial = :flagCategoriaIndustrial"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByFlagCategoriaSocial", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.flagCategoriaSocial = :flagCategoriaSocial"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByIdProvincia", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByIdDistrito", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByFecha", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada02.findByMontoDeuda", query = "SELECT t FROM TbConvenioDeclaracionJurada02 t WHERE t.montoDeuda = :montoDeuda")})
public class TbConvenioDeclaracionJurada02 implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_convenio_declaracion_jurada_02")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConvenioDeclaracionJurada02")
    @SequenceGenerator(name = "myGeneradorTbConvenioDeclaracionJurada02", sequenceName = "tb_convenio_declaracion_jurad_id_corr_convenio_declaracion_seq1", allocationSize = 1)
    private Long idCorrConvenioDeclaracionJurada02;
    @Basic(optional = false)
    @Column(name = "ap_paterno")
    private String apPaterno;
    @Basic(optional = false)
    @Column(name = "ap_materno")
    private String apMaterno;
    @Basic(optional = false)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @Column(name = "documento_identidad")
    private String documentoIdentidad;
    @Basic(optional = false)
    @Column(name = "id_tipo_calidad_de_t")
    private String idTipoCalidadDeT;
    @Column(name = "calidad_de_otro")
    private String calidadDeOtro;
    @Basic(optional = false)
    @Column(name = "direccion_predio")
    private String direccionPredio;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "flag_categoria_domestica1")
    private boolean flagCategoriaDomestica1;
    @Basic(optional = false)
    @Column(name = "flag_categoria_domestica2")
    private boolean flagCategoriaDomestica2;
    @Basic(optional = false)
    @Column(name = "flag_categoria_comercial")
    private boolean flagCategoriaComercial;
    @Basic(optional = false)
    @Column(name = "flag_categoria_estatal")
    private boolean flagCategoriaEstatal;
    @Basic(optional = false)
    @Column(name = "flag_categoria_industrial")
    private boolean flagCategoriaIndustrial;
    @Basic(optional = false)
    @Column(name = "flag_categoria_social")
    private boolean flagCategoriaSocial;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_deuda")
    private BigDecimal montoDeuda;
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios")
    @ManyToOne(optional = false)
    private TbConvenio tbConvenio;

    public TbConvenioDeclaracionJurada02() {
    }

    public TbConvenioDeclaracionJurada02(Long idCorrConvenioDeclaracionJurada02) {
        this.idCorrConvenioDeclaracionJurada02 = idCorrConvenioDeclaracionJurada02;
    }

    public TbConvenioDeclaracionJurada02(Long idCorrConvenioDeclaracionJurada02, String apPaterno, String apMaterno, String nombres, String documentoIdentidad, String idTipoCalidadDeT, String direccionPredio, boolean flagCategoriaDomestica1, boolean flagCategoriaDomestica2, boolean flagCategoriaComercial, boolean flagCategoriaEstatal, boolean flagCategoriaIndustrial, boolean flagCategoriaSocial, int idProvincia, int idDistrito, Date fecha, BigDecimal montoDeuda) {
        this.idCorrConvenioDeclaracionJurada02 = idCorrConvenioDeclaracionJurada02;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
        this.nombres = nombres;
        this.documentoIdentidad = documentoIdentidad;
        this.idTipoCalidadDeT = idTipoCalidadDeT;
        this.direccionPredio = direccionPredio;
        this.flagCategoriaDomestica1 = flagCategoriaDomestica1;
        this.flagCategoriaDomestica2 = flagCategoriaDomestica2;
        this.flagCategoriaComercial = flagCategoriaComercial;
        this.flagCategoriaEstatal = flagCategoriaEstatal;
        this.flagCategoriaIndustrial = flagCategoriaIndustrial;
        this.flagCategoriaSocial = flagCategoriaSocial;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.fecha = fecha;
        this.montoDeuda = montoDeuda;
    }

    public Long getIdCorrConvenioDeclaracionJurada02() {
        return idCorrConvenioDeclaracionJurada02;
    }

    public void setIdCorrConvenioDeclaracionJurada02(Long idCorrConvenioDeclaracionJurada02) {
        this.idCorrConvenioDeclaracionJurada02 = idCorrConvenioDeclaracionJurada02;
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApPaterno(String apPaterno) {
        this.apPaterno = apPaterno;
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setApMaterno(String apMaterno) {
        this.apMaterno = apMaterno;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public void setDocumentoIdentidad(String documentoIdentidad) {
        this.documentoIdentidad = documentoIdentidad;
    }

    public String getIdTipoCalidadDeT() {
        return idTipoCalidadDeT;
    }

    public void setIdTipoCalidadDeT(String idTipoCalidadDeT) {
        this.idTipoCalidadDeT = idTipoCalidadDeT;
    }

    public String getCalidadDeOtro() {
        return calidadDeOtro;
    }

    public void setCalidadDeOtro(String calidadDeOtro) {
        this.calidadDeOtro = calidadDeOtro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public boolean getFlagCategoriaDomestica1() {
        return flagCategoriaDomestica1;
    }

    public void setFlagCategoriaDomestica1(boolean flagCategoriaDomestica1) {
        this.flagCategoriaDomestica1 = flagCategoriaDomestica1;
    }

    public boolean getFlagCategoriaDomestica2() {
        return flagCategoriaDomestica2;
    }

    public void setFlagCategoriaDomestica2(boolean flagCategoriaDomestica2) {
        this.flagCategoriaDomestica2 = flagCategoriaDomestica2;
    }

    public boolean getFlagCategoriaComercial() {
        return flagCategoriaComercial;
    }

    public void setFlagCategoriaComercial(boolean flagCategoriaComercial) {
        this.flagCategoriaComercial = flagCategoriaComercial;
    }

    public boolean getFlagCategoriaEstatal() {
        return flagCategoriaEstatal;
    }

    public void setFlagCategoriaEstatal(boolean flagCategoriaEstatal) {
        this.flagCategoriaEstatal = flagCategoriaEstatal;
    }

    public boolean getFlagCategoriaIndustrial() {
        return flagCategoriaIndustrial;
    }

    public void setFlagCategoriaIndustrial(boolean flagCategoriaIndustrial) {
        this.flagCategoriaIndustrial = flagCategoriaIndustrial;
    }

    public boolean getFlagCategoriaSocial() {
        return flagCategoriaSocial;
    }

    public void setFlagCategoriaSocial(boolean flagCategoriaSocial) {
        this.flagCategoriaSocial = flagCategoriaSocial;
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

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getMontoDeuda() {
        return montoDeuda;
    }

    public void setMontoDeuda(BigDecimal montoDeuda) {
        this.montoDeuda = montoDeuda;
    }

    public TbConvenio getTbConvenio() {
        return tbConvenio;
    }

    public void setTbConvenio(TbConvenio tbConvenio) {
        this.tbConvenio = tbConvenio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConvenioDeclaracionJurada02 != null ? idCorrConvenioDeclaracionJurada02.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioDeclaracionJurada02)) {
            return false;
        }
        TbConvenioDeclaracionJurada02 other = (TbConvenioDeclaracionJurada02) object;
        if ((this.idCorrConvenioDeclaracionJurada02 == null && other.idCorrConvenioDeclaracionJurada02 != null) || (this.idCorrConvenioDeclaracionJurada02 != null && !this.idCorrConvenioDeclaracionJurada02.equals(other.idCorrConvenioDeclaracionJurada02))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbConvenioDeclaracionJurada02[ idCorrConvenioDeclaracionJurada02=" + idCorrConvenioDeclaracionJurada02 + " ]";
    }
    
}
