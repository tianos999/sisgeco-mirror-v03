/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_queja_solicitante")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbQuejaSolicitante.findAll", query = "SELECT t FROM TbQuejaSolicitante t"),
    @NamedQuery(name = "TbQuejaSolicitante.findByIdCorrQueja", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.idCorrQueja = :idCorrQueja"),
    @NamedQuery(name = "TbQuejaSolicitante.findByIdTipoDocumentoT", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbQuejaSolicitante.findByIdSolicitante", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.idSolicitante = :idSolicitante"),
    @NamedQuery(name = "TbQuejaSolicitante.findByNombres", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbQuejaSolicitante.findByApPaterno", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.apPaterno = :apPaterno"),
    @NamedQuery(name = "TbQuejaSolicitante.findByApMaterno", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.apMaterno = :apMaterno"),
    @NamedQuery(name = "TbQuejaSolicitante.findByRazonSocial", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.razonSocial = :razonSocial"),
    @NamedQuery(name = "TbQuejaSolicitante.findByIdProvincia", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbQuejaSolicitante.findByIdDistrito", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbQuejaSolicitante.findByNumVia", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.numVia = :numVia"),
    @NamedQuery(name = "TbQuejaSolicitante.findByNumZona", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.numZona = :numZona"),
    @NamedQuery(name = "TbQuejaSolicitante.findByManzana", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.manzana = :manzana"),
    @NamedQuery(name = "TbQuejaSolicitante.findByLote", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbQuejaSolicitante.findByNumero", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.numero = :numero"),
    @NamedQuery(name = "TbQuejaSolicitante.findByDireccionCompleta", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.direccionCompleta = :direccionCompleta"),
    @NamedQuery(name = "TbQuejaSolicitante.findByEmail", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.email = :email"),
    @NamedQuery(name = "TbQuejaSolicitante.findByTelefonoCelular", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.telefonoCelular = :telefonoCelular"),
    @NamedQuery(name = "TbQuejaSolicitante.findByTelefonoFijo", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.telefonoFijo= :telefonoFijo"),
    @NamedQuery(name = "TbQuejaSolicitante.findByIdProvinciaProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.idProvinciaProcesal = :idProvinciaProcesal"),
    @NamedQuery(name = "TbQuejaSolicitante.findByIdDistritoProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.idDistritoProcesal = :idDistritoProcesal"),
    @NamedQuery(name = "TbQuejaSolicitante.findByNumViaProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.numViaProcesal = :numViaProcesal"),
    @NamedQuery(name = "TbQuejaSolicitante.findByNumZonaProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.numZonaProcesal = :numZonaProcesal"),
    @NamedQuery(name = "TbQuejaSolicitante.findByManzanaProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.manzanaProcesal = :manzanaProcesal"),
    @NamedQuery(name = "TbQuejaSolicitante.findByLoteProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.loteProcesal = :loteProcesal"),
    @NamedQuery(name = "TbQuejaSolicitante.findByNumeroProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.numeroProcesal = :numeroProcesal"),
    @NamedQuery(name = "TbQuejaSolicitante.findByDireccionCompletaProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.direccionCompletaProcesal = :direccionCompletaProcesal"),
    @NamedQuery(name = "TbQuejaSolicitante.findByEmailProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.emailProcesal = :emailProcesal"),
    @NamedQuery(name = "TbQuejaSolicitante.findByTelefonoCelularProcesal", query = "SELECT t FROM TbQuejaSolicitante t WHERE t.telefonoCelularProcesal = :telefonoCelularProcesal")})
public class TbQuejaSolicitante implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_queja")
    private Long idCorrQueja;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_solicitante")
    private String idSolicitante;
    @Column(name = "digito_verificador_solicitante")
    private String digitoVerificadorSolicitante;
    @Basic(optional = false)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @Column(name = "ap_paterno")
    private String apPaterno;
    @Basic(optional = false)
    @Column(name = "ap_materno")
    private String apMaterno;
    @Basic(optional = false)
    @Column(name = "nombre_completo")
    private String nombreCompleto;
    @Column(name = "razon_social")
    private String razonSocial;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "num_via")
    private Integer numVia;
    @Column(name = "num_zona")
    private Integer numZona;
    @Column(name = "manzana")
    private String manzana;
    @Column(name = "lote")
    private String lote;
    @Column(name = "numero")
    private String numero;
    @Column(name = "direccion_completa")
    private String direccionCompleta;
    @Column(name = "email")
    private String email;
    @Column(name = "telefono_celular")
    private String telefonoCelular;
    @Column(name = "telefono_fijo")
    private String telefonoFijo;
    @Column(name = "id_provincia_procesal")
    private Integer idProvinciaProcesal;
    @Column(name = "id_distrito_procesal")
    private Integer idDistritoProcesal;    
    @Column(name = "num_zona_procesal")
    private Integer numZonaProcesal;
    @Column(name = "num_via_procesal")
    private Integer numViaProcesal;
    @Column(name = "manzana_procesal")
    private String manzanaProcesal;
    @Column(name = "lote_procesal")
    private String loteProcesal;
    @Column(name = "numero_procesal")
    private String numeroProcesal;
    @Column(name = "direccion_completa_procesal")
    private String direccionCompletaProcesal;
    @Column(name = "email_procesal")
    private String emailProcesal;
    @Column(name = "telefono_celular_procesal")
    private String telefonoCelularProcesal;
    @Column(name = "telefono_fijo_procesal")
    private String telefonoFijoProcesal;
    @JoinColumn(name = "id_corr_queja", referencedColumnName = "id_corr_queja", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbQueja tbQueja;

    public TbQuejaSolicitante() {
    }

    public TbQuejaSolicitante(Long idCorrQueja) {
        this.idCorrQueja = idCorrQueja;
    }

    public TbQuejaSolicitante(Long idCorrQueja, String idTipoDocumentoT, String idSolicitante, String nombres, String apPaterno, String apMaterno) {
        this.idCorrQueja = idCorrQueja;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idSolicitante = idSolicitante;
        this.nombres = nombres;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
    }

    public Long getIdCorrQueja() {
        return idCorrQueja;
    }

    public void setIdCorrQueja(Long idCorrQueja) {
        this.idCorrQueja = idCorrQueja;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }   

    public String getIdSolicitante() {
        return idSolicitante;
    }

    public void setIdSolicitante(String idSolicitante) {
        this.idSolicitante = idSolicitante;
    }

    public String getDigitoVerificadorSolicitante() {
        return digitoVerificadorSolicitante;
    }

    public void setDigitoVerificadorSolicitante(String digitoVerificadorSolicitante) {
        this.digitoVerificadorSolicitante = digitoVerificadorSolicitante;
    }
    
    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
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

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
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

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefonoCelular() {
        return telefonoCelular;
    }

    public void setTelefonoCelular(String telefonoCelular) {
        this.telefonoCelular = telefonoCelular;
    }

    public String getTelefonoFijo() {
        return telefonoFijo;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }

    public Integer getIdProvinciaProcesal() {
        return idProvinciaProcesal;
    }

    public void setIdProvinciaProcesal(Integer idProvinciaProcesal) {
        this.idProvinciaProcesal = idProvinciaProcesal;
    }

    public Integer getIdDistritoProcesal() {
        return idDistritoProcesal;
    }

    public void setIdDistritoProcesal(Integer idDistritoProcesal) {
        this.idDistritoProcesal = idDistritoProcesal;
    }

    public Integer getNumViaProcesal() {
        return numViaProcesal;
    }

    public void setNumViaProcesal(Integer numViaProcesal) {
        this.numViaProcesal = numViaProcesal;
    }

    public Integer getNumZonaProcesal() {
        return numZonaProcesal;
    }

    public void setNumZonaProcesal(Integer numZonaProcesal) {
        this.numZonaProcesal = numZonaProcesal;
    }

    public String getManzanaProcesal() {
        return manzanaProcesal;
    }

    public void setManzanaProcesal(String manzanaProcesal) {
        this.manzanaProcesal = manzanaProcesal;
    }

    public String getLoteProcesal() {
        return loteProcesal;
    }

    public void setLoteProcesal(String loteProcesal) {
        this.loteProcesal = loteProcesal;
    }

    public String getNumeroProcesal() {
        return numeroProcesal;
    }

    public void setNumeroProcesal(String numeroProcesal) {
        this.numeroProcesal = numeroProcesal;
    }

    public String getDireccionCompletaProcesal() {
        return direccionCompletaProcesal;
    }

    public void setDireccionCompletaProcesal(String direccionCompletaProcesal) {
        this.direccionCompletaProcesal = direccionCompletaProcesal;
    }

    public String getEmailProcesal() {
        return emailProcesal;
    }

    public void setEmailProcesal(String emailProcesal) {
        this.emailProcesal = emailProcesal;
    }

    public String getTelefonoCelularProcesal() {
        return telefonoCelularProcesal;
    }

    public void setTelefonoCelularProcesal(String telefonoCelularProcesal) {
        this.telefonoCelularProcesal = telefonoCelularProcesal;
    }

    public String getTelefonoFijoProcesal() {
        return telefonoFijoProcesal;
    }

    public void setTelefonoFijoProcesal(String telefonoFijoProcesal) {
        this.telefonoFijoProcesal = telefonoFijoProcesal;
    }
    
    public TbQueja getTbQueja() {
        return tbQueja;
    }

    public void setTbQueja(TbQueja tbQueja) {
        this.tbQueja = tbQueja;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrQueja != null ? idCorrQueja.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbQuejaSolicitante)) {
            return false;
        }
        TbQuejaSolicitante other = (TbQuejaSolicitante) object;
        if ((this.idCorrQueja == null && other.idCorrQueja != null) || (this.idCorrQueja != null && !this.idCorrQueja.equals(other.idCorrQueja))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbQuejaSolicitante[ idCorrQueja=" + idCorrQueja + " ]";
    }
    
}
