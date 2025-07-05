/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_convenio_declaracion_jurada_01")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findAll", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByIdCorrConvenioDeclaracionJurada01", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.idCorrConvenioDeclaracionJurada01 = :idCorrConvenioDeclaracionJurada01"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByApPaterno", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.apPaterno = :apPaterno"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByApMaterno", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.apMaterno = :apMaterno"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByNombres", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByDocumentoIdentidad", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.documentoIdentidad = :documentoIdentidad"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByMotivo", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.motivo = :motivo"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByIdTipoFinalidadT", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.idTipoFinalidadT = :idTipoFinalidadT"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByFinalidadOtro", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.finalidadOtro = :finalidadOtro"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByIdTipoFiliacionT", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.idTipoFiliacionT = :idTipoFiliacionT"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByFiliacionOtro", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.filiacionOtro = :filiacionOtro"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByDireccionPredio", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.direccionPredio = :direccionPredio"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByNumInscripcion", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByIdProvincia", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbConvenioDeclaracionJurada01.findByIdDistrito", query = "SELECT t FROM TbConvenioDeclaracionJurada01 t WHERE t.idDistrito = :idDistrito")})
public class TbConvenioDeclaracionJurada01 implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_convenio_declaracion_jurada_01")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConvenioDeclaracionJurada01")
    @SequenceGenerator(name = "myGeneradorTbConvenioDeclaracionJurada01", sequenceName = "tb_convenio_declaracion_jurad_id_corr_convenio_declaracion__seq", allocationSize = 1)
    private Long idCorrConvenioDeclaracionJurada01;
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
    @Column(name = "motivo")
    private String motivo;
    @Basic(optional = false)
    @Column(name = "id_tipo_finalidad_t")
    private String idTipoFinalidadT;
    @Column(name = "finalidad_otro")
    private String finalidadOtro;
    @Column(name = "id_tipo_filiacion_t")
    private String idTipoFiliacionT;
    @Column(name = "filiacion_otro")
    private String filiacionOtro;
    @Basic(optional = false)
    @Column(name = "direccion_predio")
    private String direccionPredio;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios")
    @ManyToOne(optional = false)
    private TbConvenio tbConvenio;

    public TbConvenioDeclaracionJurada01() {
    }

    public TbConvenioDeclaracionJurada01(Long idCorrConvenioDeclaracionJurada01) {
        this.idCorrConvenioDeclaracionJurada01 = idCorrConvenioDeclaracionJurada01;
    }

    public TbConvenioDeclaracionJurada01(Long idCorrConvenioDeclaracionJurada01, String apPaterno, String apMaterno, String nombres, String documentoIdentidad, String motivo, String idTipoFinalidadT, String idTipoFiliacionT, String direccionPredio,int idProvincia, int idDistrito) {
        this.idCorrConvenioDeclaracionJurada01 = idCorrConvenioDeclaracionJurada01;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
        this.nombres = nombres;
        this.documentoIdentidad = documentoIdentidad;
        this.motivo = motivo;
        this.idTipoFinalidadT = idTipoFinalidadT;
        this.idTipoFiliacionT = idTipoFiliacionT;
        this.direccionPredio = direccionPredio;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
    }

    public Long getIdCorrConvenioDeclaracionJurada01() {
        return idCorrConvenioDeclaracionJurada01;
    }

    public void setIdCorrConvenioDeclaracionJurada01(Long idCorrConvenioDeclaracionJurada01) {
        this.idCorrConvenioDeclaracionJurada01 = idCorrConvenioDeclaracionJurada01;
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

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getIdTipoFinalidadT() {
        return idTipoFinalidadT;
    }

    public void setIdTipoFinalidadT(String idTipoFinalidadT) {
        this.idTipoFinalidadT = idTipoFinalidadT;
    }

    public String getFinalidadOtro() {
        return finalidadOtro;
    }

    public void setFinalidadOtro(String finalidadOtro) {
        this.finalidadOtro = finalidadOtro;
    }

    public String getIdTipoFiliacionT() {
        return idTipoFiliacionT;
    }

    public void setIdTipoFiliacionT(String idTipoFiliacionT) {
        this.idTipoFiliacionT = idTipoFiliacionT;
    }

    public String getFiliacionOtro() {
        return filiacionOtro;
    }

    public void setFiliacionOtro(String filiacionOtro) {
        this.filiacionOtro = filiacionOtro;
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

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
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
        hash += (idCorrConvenioDeclaracionJurada01 != null ? idCorrConvenioDeclaracionJurada01.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioDeclaracionJurada01)) {
            return false;
        }
        TbConvenioDeclaracionJurada01 other = (TbConvenioDeclaracionJurada01) object;
        if ((this.idCorrConvenioDeclaracionJurada01 == null && other.idCorrConvenioDeclaracionJurada01 != null) || (this.idCorrConvenioDeclaracionJurada01 != null && !this.idCorrConvenioDeclaracionJurada01.equals(other.idCorrConvenioDeclaracionJurada01))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbConvenioDeclaracionJurada01[ idCorrConvenioDeclaracionJurada01=" + idCorrConvenioDeclaracionJurada01 + " ]";
    }
    
}
