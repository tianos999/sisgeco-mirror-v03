/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_reclamo_solicitante")
@NamedQueries({
    @NamedQuery(name = "TbReclamoSolicitante.findAll", query = "SELECT t FROM TbReclamoSolicitante t"),
    @NamedQuery(name = "TbReclamoSolicitante.findByIdCorrReclamo", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.idCorrReclamo = :idCorrReclamo"),
    @NamedQuery(name = "TbReclamoSolicitante.findByIdTipoDocumentoT", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbReclamoSolicitante.findByIdCliente", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbReclamoSolicitante.findByApPaterno", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.apPaterno = :apPaterno"),
    @NamedQuery(name = "TbReclamoSolicitante.findByApMaterno", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.apMaterno = :apMaterno"),
    @NamedQuery(name = "TbReclamoSolicitante.findByNombres", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbReclamoSolicitante.findByRazonSocial", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.razonSocial = :razonSocial"),
    @NamedQuery(name = "TbReclamoSolicitante.findByProvincia", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.provincia = :provincia"),
    @NamedQuery(name = "TbReclamoSolicitante.findByDistrito", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.distrito = :distrito"),
    @NamedQuery(name = "TbReclamoSolicitante.findByVia", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.via = :via"),
    @NamedQuery(name = "TbReclamoSolicitante.findByZona", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.zona = :zona"),
    @NamedQuery(name = "TbReclamoSolicitante.findByManzana", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.manzana = :manzana"),
    @NamedQuery(name = "TbReclamoSolicitante.findByLote", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbReclamoSolicitante.findByTelefono", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.telefono = :telefono"),
    @NamedQuery(name = "TbReclamoSolicitante.findByProvinciaProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.provinciaProcesal = :provinciaProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByDistritoProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.distritoProcesal = :distritoProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByViaProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.viaProcesal = :viaProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByZonaProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.zonaProcesal = :zonaProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByManzanaProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.manzanaProcesal = :manzanaProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByLoteProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.loteProcesal = :loteProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByNumeroProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.numeroProcesal = :numeroProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByCodigoPostalProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.codigoPostalProcesal = :codigoPostalProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByTelefonoCelularProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.telefonoCelularProcesal = :telefonoCelularProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByCorreoElectronicoProcesal", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.correoElectronicoProcesal = :correoElectronicoProcesal"),
    @NamedQuery(name = "TbReclamoSolicitante.findByNumero", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.numero = :numero"),
    @NamedQuery(name = "TbReclamoSolicitante.findByIdTipoSolicitanteReclamoT", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.idTipoSolicitanteReclamoT = :idTipoSolicitanteReclamoT"),
    @NamedQuery(name = "TbReclamoSolicitante.findByDireccionPredio", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.direccionPredio = :direccionPredio"),
    @NamedQuery(name = "TbReclamoSolicitante.findByTitularSuministro", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.titularSuministro = :titularSuministro"),
    @NamedQuery(name = "TbReclamoSolicitante.findByEmail", query = "SELECT t FROM TbReclamoSolicitante t WHERE t.email = :email")
})
public class TbReclamoSolicitante implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo")
    private Long idCorrReclamo;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Column(name = "ap_paterno")
    private String apPaterno;
    @Column(name = "ap_materno")
    private String apMaterno;
    @Column(name = "nombres")
    private String nombres;
    @Column(name = "razon_social")
    private String razonSocial;
    @Basic(optional = false)
    @Column(name = "provincia")
    private int provincia;
    @Basic(optional = false)
    @Column(name = "distrito")
    private int distrito;
    @Basic(optional = false)
    @Column(name = "via")
    private String via;
    @Basic(optional = false)
    @Column(name = "zona")
    private String zona;
    @Column(name = "manzana")
    private String manzana;
    @Column(name = "lote")
    private String lote;
    @Column(name = "telefono")
    private String telefono;
    @Basic(optional = false)
    @Column(name = "provincia_procesal")
    private int provinciaProcesal;
    @Basic(optional = false)
    @Column(name = "distrito_procesal")
    private int distritoProcesal;
    @Basic(optional = false)
    @Column(name = "via_procesal")
    private String viaProcesal;
    @Basic(optional = false)
    @Column(name = "zona_procesal")
    private String zonaProcesal;
    @Column(name = "manzana_procesal")
    private String manzanaProcesal;
    @Column(name = "lote_procesal")
    private String loteProcesal;
    @Column(name = "numero_procesal")
    private String numeroProcesal;
    @Column(name = "codigo_postal_procesal")
    private String codigoPostalProcesal;
    @Column(name = "telefono_celular_procesal")
    private String telefonoCelularProcesal;
    @Column(name = "correo_electronico_procesal")
    private String correoElectronicoProcesal;
    @Column(name = "numero")
    private String numero;
    @Column(name= "id_tipo_solicitante_reclamo_t")
    private String idTipoSolicitanteReclamoT; 
    @Column(name= "direccion_predio")
    private String direccionPredio; 
    @Column(name= "titular_suministro")
    private String titularSuministro; 
    @Column(name= "direccion_procesal")
    private String direccionProcesal; 
    @Column(name= "email")
    private String email; 
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo", insertable = false, updatable = false)
    @OneToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamo tbReclamo;

    public TbReclamoSolicitante() {
    }

    public TbReclamoSolicitante(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public TbReclamoSolicitante(Long idCorrReclamo, String idTipoDocumentoT, String idCliente, int provincia, int distrito, String via, String zona, int provinciaProcesal, int distritoProcesal, String viaProcesal, String zonaProcesal) {
        this.idCorrReclamo = idCorrReclamo;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.provincia = provincia;
        this.distrito = distrito;
        this.via = via;
        this.zona = zona;
        this.provinciaProcesal = provinciaProcesal;
        this.distritoProcesal = distritoProcesal;
        this.viaProcesal = viaProcesal;
        this.zonaProcesal = zonaProcesal;
    }

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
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

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public int getProvincia() {
        return provincia;
    }

    public void setProvincia(int provincia) {
        this.provincia = provincia;
    }

    public int getDistrito() {
        return distrito;
    }

    public void setDistrito(int distrito) {
        this.distrito = distrito;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getProvinciaProcesal() {
        return provinciaProcesal;
    }

    public void setProvinciaProcesal(int provinciaProcesal) {
        this.provinciaProcesal = provinciaProcesal;
    }

    public int getDistritoProcesal() {
        return distritoProcesal;
    }

    public void setDistritoProcesal(int distritoProcesal) {
        this.distritoProcesal = distritoProcesal;
    }

    public String getViaProcesal() {
        return viaProcesal;
    }

    public void setViaProcesal(String viaProcesal) {
        this.viaProcesal = viaProcesal;
    }

    public String getZonaProcesal() {
        return zonaProcesal;
    }

    public void setZonaProcesal(String zonaProcesal) {
        this.zonaProcesal = zonaProcesal;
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

    public String getCodigoPostalProcesal() {
        return codigoPostalProcesal;
    }

    public void setCodigoPostalProcesal(String codigoPostalProcesal) {
        this.codigoPostalProcesal = codigoPostalProcesal;
    }

    public String getTelefonoCelularProcesal() {
        return telefonoCelularProcesal;
    }

    public void setTelefonoCelularProcesal(String telefonoCelularProcesal) {
        this.telefonoCelularProcesal = telefonoCelularProcesal;
    }

    public String getCorreoElectronicoProcesal() {
        return correoElectronicoProcesal;
    }

    public void setCorreoElectronicoProcesal(String correoElectronicoProcesal) {
        this.correoElectronicoProcesal = correoElectronicoProcesal;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }

    public String getIdTipoSolicitanteReclamoT() {
        return idTipoSolicitanteReclamoT;
    }

    public void setIdTipoSolicitanteReclamoT(String idTipoSolicitanteReclamoT) {
        this.idTipoSolicitanteReclamoT = idTipoSolicitanteReclamoT;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getTitularSuministro() {
        return titularSuministro;
    }

    public void setTitularSuministro(String titularSuministro) {
        this.titularSuministro = titularSuministro;
    }

    public String getDireccionProcesal() {
        return direccionProcesal;
    }

    public void setDireccionProcesal(String direccionProcesal) {
        this.direccionProcesal = direccionProcesal;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamo != null ? idCorrReclamo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoSolicitante)) {
            return false;
        }
        TbReclamoSolicitante other = (TbReclamoSolicitante) object;
        if ((this.idCorrReclamo == null && other.idCorrReclamo != null) || (this.idCorrReclamo != null && !this.idCorrReclamo.equals(other.idCorrReclamo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoSolicitante[ idCorrReclamo=" + idCorrReclamo + " ]";
    }
    
}
