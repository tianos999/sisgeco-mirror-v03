/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author edwinrogger
 */
@Entity
@Table(name = "tb_vale_guia_remision")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbValeGuiaRemision.findAll", query = "SELECT t FROM TbValeGuiaRemision t"),
    @NamedQuery(name = "TbValeGuiaRemision.findByIdCorrValeGuiaRemision", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.idCorrValeGuiaRemision = :idCorrValeGuiaRemision"),
    @NamedQuery(name = "TbValeGuiaRemision.findByIdMotivoTrasladoAguaT", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.idMotivoTrasladoAguaT = :idMotivoTrasladoAguaT"),
    @NamedQuery(name = "TbValeGuiaRemision.findByFlagOtroMotivoTrasladoAgua", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.flagOtroMotivoTrasladoAgua = :flagOtroMotivoTrasladoAgua"),
    @NamedQuery(name = "TbValeGuiaRemision.findByOtroMotivoTrasladoAgua", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.otroMotivoTrasladoAgua = :otroMotivoTrasladoAgua"),
    @NamedQuery(name = "TbValeGuiaRemision.findByFechaTramite", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.fechaTramite = :fechaTramite"),
    @NamedQuery(name = "TbValeGuiaRemision.findByDestinatario", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.destinatario = :destinatario"),
    @NamedQuery(name = "TbValeGuiaRemision.findByRuc", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.ruc = :ruc"),
    @NamedQuery(name = "TbValeGuiaRemision.findByDocIdentidad", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.docIdentidad = :docIdentidad"),
    @NamedQuery(name = "TbValeGuiaRemision.findByPuntoPartida", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.puntoPartida = :puntoPartida"),
    @NamedQuery(name = "TbValeGuiaRemision.findByPuntoLlegada", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.puntoLlegada = :puntoLlegada"),
    @NamedQuery(name = "TbValeGuiaRemision.findByDescBien", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.descBien = :descBien"),
    @NamedQuery(name = "TbValeGuiaRemision.findByCantidadBien", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.cantidadBien = :cantidadBien"),
    @NamedQuery(name = "TbValeGuiaRemision.findByRucTransportista", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.rucTransportista = :rucTransportista"),
    @NamedQuery(name = "TbValeGuiaRemision.findByDenominacionTransportista", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.denominacionTransportista = :denominacionTransportista"),
    @NamedQuery(name = "TbValeGuiaRemision.findByMarcaPlacaTransporte", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.marcaPlacaTransporte = :marcaPlacaTransporte"),
    @NamedQuery(name = "TbValeGuiaRemision.findByLicenciaConducirTransporte", query = "SELECT t FROM TbValeGuiaRemision t WHERE t.licenciaConducirTransporte = :licenciaConducirTransporte")})
public class TbValeGuiaRemision implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_vale_guia_remision")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbValeGuiaRemision")
    @SequenceGenerator(name = "myGeneradorTbValeGuiaRemision", sequenceName = "tb_vale_guia_remision_id_corr_vale_guia_remision_seq", allocationSize = 1)
    private Long idCorrValeGuiaRemision;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_motivo_traslado_agua_t")
    private String idMotivoTrasladoAguaT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_otro_motivo_traslado_agua")
    private boolean flagOtroMotivoTrasladoAgua;
    @Size(max = 512)
    @Column(name = "otro_motivo_traslado_agua")    
    private String otroMotivoTrasladoAgua;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_tramite")
    @Temporal(TemporalType.DATE)
    private Date fechaTramite;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "destinatario")
    private String destinatario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 11)
    @Column(name = "ruc")
    private String ruc;
    /*@Basic(optional = false)
    @NotNull*/
    @Size(min = 1, max = 8)
    @Column(name = "doc_identidad")
    private String docIdentidad;
    /*@Basic(optional = false)
    @NotNull*/
    @Size(min = 1, max = 150)
    @Column(name = "punto_partida")
    private String puntoPartida;
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "punto_llegada")
    private String puntoLlegada;
    @Column(name = "desc_bien")
    private Integer descBien;
    @Column(name = "cantidad_bien")
    private Integer cantidadBien;
    @Size(max = 11)
    @Column(name = "ruc_transportista")
    private String rucTransportista;
    @Size(max = 250)
    @Column(name = "denominacion_transportista")
    private String denominacionTransportista;
    @Size(max = 200)
    @Column(name = "marca_placa_transporte")
    private String marcaPlacaTransporte;
    @Size(max = 150)
    @Column(name = "licencia_conducir_transporte")
    private String licenciaConducirTransporte;
    @JoinColumn(name = "id_corr_vale", referencedColumnName = "id_corr_vale")
    @OneToOne(optional = true)
    private TbVale tbVale;
    public TbValeGuiaRemision() {
    }

    public TbValeGuiaRemision(Long idCorrValeGuiaRemision) {
        this.idCorrValeGuiaRemision = idCorrValeGuiaRemision;
    }

    public TbValeGuiaRemision(Long idCorrValeGuiaRemision, String idMotivoTrasladoAguaT, boolean flagOtroMotivoTrasladoAgua, String otroMotivoTrasladoAgua, Date fechaTramite, String destinatario, String ruc, String docIdentidad, String puntoPartida) {
        this.idCorrValeGuiaRemision = idCorrValeGuiaRemision;
        this.idMotivoTrasladoAguaT = idMotivoTrasladoAguaT;
        this.flagOtroMotivoTrasladoAgua = flagOtroMotivoTrasladoAgua;
        this.otroMotivoTrasladoAgua = otroMotivoTrasladoAgua;
        this.fechaTramite = fechaTramite;
        this.destinatario = destinatario;
        this.ruc = ruc;
        this.docIdentidad = docIdentidad;
        this.puntoPartida = puntoPartida;
    }

    public Long getIdCorrValeGuiaRemision() {
        return idCorrValeGuiaRemision;
    }

    public void setIdCorrValeGuiaRemision(Long idCorrValeGuiaRemision) {
        this.idCorrValeGuiaRemision = idCorrValeGuiaRemision;
    }

    public String getIdMotivoTrasladoAguaT() {
        return idMotivoTrasladoAguaT;
    }

    public void setIdMotivoTrasladoAguaT(String idMotivoTrasladoAguaT) {
        this.idMotivoTrasladoAguaT = idMotivoTrasladoAguaT;
    }

    public boolean getFlagOtroMotivoTrasladoAgua() {
        return flagOtroMotivoTrasladoAgua;
    }

    public void setFlagOtroMotivoTrasladoAgua(boolean flagOtroMotivoTrasladoAgua) {
        this.flagOtroMotivoTrasladoAgua = flagOtroMotivoTrasladoAgua;
    }

    public String getOtroMotivoTrasladoAgua() {
        return otroMotivoTrasladoAgua;
    }

    public void setOtroMotivoTrasladoAgua(String otroMotivoTrasladoAgua) {
        this.otroMotivoTrasladoAgua = otroMotivoTrasladoAgua;
    }

    public Date getFechaTramite() {
        return fechaTramite;
    }

    public void setFechaTramite(Date fechaTramite) {
        this.fechaTramite = fechaTramite;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getDocIdentidad() {
        return docIdentidad;
    }

    public void setDocIdentidad(String docIdentidad) {
        this.docIdentidad = docIdentidad;
    }

    public String getPuntoPartida() {
        return puntoPartida;
    }

    public void setPuntoPartida(String puntoPartida) {
        this.puntoPartida = puntoPartida;
    }

    public String getPuntoLlegada() {
        return puntoLlegada;
    }

    public void setPuntoLlegada(String puntoLlegada) {
        this.puntoLlegada = puntoLlegada;
    }

    public Integer getDescBien() {
        return descBien;
    }

    public void setDescBien(Integer descBien) {
        this.descBien = descBien;
    }

    public Integer getCantidadBien() {
        return cantidadBien;
    }

    public void setCantidadBien(Integer cantidadBien) {
        this.cantidadBien = cantidadBien;
    }

    public String getRucTransportista() {
        return rucTransportista;
    }

    public void setRucTransportista(String rucTransportista) {
        this.rucTransportista = rucTransportista;
    }

    public String getDenominacionTransportista() {
        return denominacionTransportista;
    }

    public void setDenominacionTransportista(String denominacionTransportista) {
        this.denominacionTransportista = denominacionTransportista;
    }

    public String getMarcaPlacaTransporte() {
        return marcaPlacaTransporte;
    }

    public void setMarcaPlacaTransporte(String marcaPlacaTransporte) {
        this.marcaPlacaTransporte = marcaPlacaTransporte;
    }

    public String getLicenciaConducirTransporte() {
        return licenciaConducirTransporte;
    }

    public void setLicenciaConducirTransporte(String licenciaConducirTransporte) {
        this.licenciaConducirTransporte = licenciaConducirTransporte;
    }
    
    public TbVale getTbVale() {
        return tbVale;
    }

    public void setTbVale(TbVale tbVale) {
        this.tbVale = tbVale;
    }
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrValeGuiaRemision != null ? idCorrValeGuiaRemision.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbValeGuiaRemision)) {
            return false;
        }
        TbValeGuiaRemision other = (TbValeGuiaRemision) object;
        if ((this.idCorrValeGuiaRemision == null && other.idCorrValeGuiaRemision != null) || (this.idCorrValeGuiaRemision != null && !this.idCorrValeGuiaRemision.equals(other.idCorrValeGuiaRemision))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbValeGuiaRemision[ idCorrValeGuiaRemision=" + idCorrValeGuiaRemision + " ]";
    }
    
}
