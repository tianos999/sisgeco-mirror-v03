package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pk
 */
@Entity
@Table(name = "tb_problema_solicitante")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProblemaSolicitante.findAll", query = "SELECT t FROM TbProblemaSolicitante t"),
    @NamedQuery(name = "TbProblemaSolicitante.findByIdCorrTbProblemas", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.idCorrTbProblemas = :idCorrTbProblemas"),
    @NamedQuery(name = "TbProblemaSolicitante.findByApPaterno", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.apPaterno = :apPaterno"),
    @NamedQuery(name = "TbProblemaSolicitante.findByApMaterno", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.apMaterno = :apMaterno"),
    @NamedQuery(name = "TbProblemaSolicitante.findByNombres", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbProblemaSolicitante.findByDocumentoIdentidad", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.documentoIdentidad = :documentoIdentidad"),
    @NamedQuery(name = "TbProblemaSolicitante.findByRazonSocial", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.razonSocial = :razonSocial"),
    @NamedQuery(name = "TbProblemaSolicitante.findByVia", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.via = :via"),
    @NamedQuery(name = "TbProblemaSolicitante.findByZona", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.zona = :zona"),
    @NamedQuery(name = "TbProblemaSolicitante.findByIdProvincia", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbProblemaSolicitante.findByIdDistrito", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbProblemaSolicitante.findByTelefono", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.telefono = :telefono"),
    @NamedQuery(name = "TbProblemaSolicitante.findByEmail", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.email = :email"),
    @NamedQuery(name = "TbProblemaSolicitante.findByNumero", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.numero = :numero"),
    @NamedQuery(name = "TbProblemaSolicitante.findByLote", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbProblemaSolicitante.findByManzana", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.manzana = :manzana"),
    @NamedQuery(name = "TbProblemaSolicitante.findByIdTipoDocumentoT", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbProblemaSolicitante.findByIdTipoSolicitanteProblemaT", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.idTipoSolicitanteProblemaT = :idTipoSolicitanteProblemaT"),
    @NamedQuery(name = "TbProblemaSolicitante.findByReferencia", query = "SELECT t FROM TbProblemaSolicitante t WHERE t.referencia = :referencia")
})
public class TbProblemaSolicitante implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_problemas", nullable = false)
    private Long idCorrTbProblemas;
    @Column(name = "ap_paterno", length = 30)
    private String apPaterno;
    @Column(name = "ap_materno", length = 30)
    private String apMaterno;
    @Column(name = "nombres", length = 50)
    private String nombres;
    @Column(name = "documento_identidad", length = 8)
    private String documentoIdentidad;
    @Column(name = "razon_social", length = 200)
    private String razonSocial;
    @Column(name = "via", length = 200)
    private String via;
    @Column(name = "zona", length = 200)
    private String zona;
    @Basic(optional = false)
    @Column(name = "id_provincia", nullable = false)
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito", nullable = false)
    private int idDistrito;
    @Column(name = "num_zona")
    private Integer numZona;
    @Column(name = "num_via")
    private Integer numVia;
    @Column(name = "telefono", length = 20)
    private String telefono;
    @Column(name = "email", length = 100)
    private String email;
    @Column(name = "numero")
    private String numero;
    @Column(name = "lote")
    private String lote;
    @Column(name = "manzana", length = 5)
    private String manzana;
    @Column(name = "id_tipo_documento_t", length = 5)
    private String idTipoDocumentoT;
    @Column(name = "id_tipo_solicitante_problema_t", length = 5)
    private String idTipoSolicitanteProblemaT;    
    @Column(name="direccion_completa")
    private String direccionCompleta;
    @Column(name="referencia")
    private String referencia;
    @JoinColumn(name = "id_corr_tb_problemas", referencedColumnName = "id_corr_tb_problemas", nullable = false, insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbProblema tbProblema;

    public TbProblemaSolicitante() {
    }

    public TbProblemaSolicitante(Long idCorrTbProblemas) {
        this.idCorrTbProblemas = idCorrTbProblemas;
    }

    public TbProblemaSolicitante(Long idCorrTbProblemas, int idProvincia, int idDistrito) {
        this.idCorrTbProblemas = idCorrTbProblemas;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
    }

    public Long getIdCorrTbProblemas() {
        return idCorrTbProblemas;
    }

    public void setIdCorrTbProblemas(Long idCorrTbProblemas) {
        this.idCorrTbProblemas = idCorrTbProblemas;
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

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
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

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }


    
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdTipoSolicitanteProblemaT() {
        return idTipoSolicitanteProblemaT;
    }

    public void setIdTipoSolicitanteProblemaT(String idTipoSolicitanteProblemaT) {
        this.idTipoSolicitanteProblemaT = idTipoSolicitanteProblemaT;
    }
    
    public TbProblema getTbProblema() {
        return tbProblema;
    }

    public void setTbProblema(TbProblema tbProblema) {
        this.tbProblema = tbProblema;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbProblemas != null ? idCorrTbProblemas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProblemaSolicitante)) {
            return false;
        }
        TbProblemaSolicitante other = (TbProblemaSolicitante) object;
        if ((this.idCorrTbProblemas == null && other.idCorrTbProblemas != null) || (this.idCorrTbProblemas != null && !this.idCorrTbProblemas.equals(other.idCorrTbProblemas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidad.TbProblemaSolicitante[ idCorrTbProblemas=" + idCorrTbProblemas + " ]";
    }
}
