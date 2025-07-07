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
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "tb_negociacion_edicion_autorizada")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findAll", query = "SELECT t FROM TbNegociacionEdicionAutorizada t"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByIdCorrNegociacionEdicionAutorizada", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.idCorrNegociacionEdicionAutorizada = :idCorrNegociacionEdicionAutorizada"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFechaAutorizacion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByIdUsuarioAutorizacion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.idUsuarioAutorizacion = :idUsuarioAutorizacion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByNombreUsuarioAutorizacion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.nombreUsuarioAutorizacion = :nombreUsuarioAutorizacion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagEdicionResolucion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagEdicionResolucion = :flagEdicionResolucion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagEdicionActa", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagEdicionActa = :flagEdicionActa"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagEdicionRecibo", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagEdicionRecibo = :flagEdicionRecibo"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFechaEdicion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.fechaEdicion = :fechaEdicion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByIdUsuarioEdicion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.idUsuarioEdicion = :idUsuarioEdicion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByNombreUsuarioEdicion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.nombreUsuarioEdicion = :nombreUsuarioEdicion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByObservacion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagAutorizacionUsada", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagAutorizacionUsada = :flagAutorizacionUsada"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByPropuestaEps", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.propuestaEps = :propuestaEps"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByPropuestaReclamante", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.propuestaReclamante = :propuestaReclamante"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByPuntosAcuerdo", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.puntosAcuerdo = :puntosAcuerdo"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByPuntosDesacuerdo", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.puntosDesacuerdo = :puntosDesacuerdo"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByObservaciones", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagFundado", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagFundado = :flagFundado"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagImprocedente", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagImprocedente = :flagImprocedente"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagClienteDesacuerdo", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagClienteDesacuerdo = :flagClienteDesacuerdo"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagClienteDesacuerdoParcial", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagClienteDesacuerdoParcial = :flagClienteDesacuerdoParcial"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagClientePresente", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagClientePresente = :flagClientePresente"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByFlagTieneResolucion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.flagTieneResolucion = :flagTieneResolucion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByVisto", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.visto = :visto"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByConsideracion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.consideracion = :consideracion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByAnalisis", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.analisis = :analisis"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByResolucion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.resolucion = :resolucion"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizada.findByNegociacion", query = "SELECT t FROM TbNegociacionEdicionAutorizada t WHERE t.tbNegociacion.idCorrNegociacion = :idCorrNegociacion order by t.idCorrNegociacionEdicionAutorizada desc")})
public class TbNegociacionEdicionAutorizada implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_negociacion_edicion_autorizada")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbNegociacionEdicionAutorizada")
    @SequenceGenerator(name="myGeneradorTbNegociacionEdicionAutorizada", sequenceName="se_negociacion_edicion_autorizada",allocationSize=1)        
    private Long idCorrNegociacionEdicionAutorizada;
    @Column(name = "fecha_autorizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAutorizacion;
    @Column(name = "id_usuario_autorizacion")
    private String idUsuarioAutorizacion;
    @Column(name = "nombre_usuario_autorizacion")
    private String nombreUsuarioAutorizacion;
    @Column(name = "flag_edicion_resolucion")
    private Boolean flagEdicionResolucion;
    @Column(name = "flag_edicion_acta")
    private Boolean flagEdicionActa;
    @Column(name = "flag_edicion_recibo")
    private Boolean flagEdicionRecibo;
    @Column(name = "fecha_edicion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEdicion;
    @Column(name = "id_usuario_edicion")
    private String idUsuarioEdicion;
    @Column(name = "nombre_usuario_edicion")
    private String nombreUsuarioEdicion;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "flag_autorizacion_usada")
    private Boolean flagAutorizacionUsada;
    @Column(name = "propuesta_eps")
    private String propuestaEps;
    @Column(name = "propuesta_reclamante")
    private String propuestaReclamante;
    @Column(name = "puntos_acuerdo")
    private String puntosAcuerdo;
    @Column(name = "puntos_desacuerdo")
    private String puntosDesacuerdo;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "flag_fundado")
    private Boolean flagFundado;
    @Column(name = "flag_improcedente")
    private Boolean flagImprocedente;
    @Column(name = "flag_cliente_desacuerdo")
    private Boolean flagClienteDesacuerdo;
    @Column(name = "flag_cliente_desacuerdo_parcial")
    private Boolean flagClienteDesacuerdoParcial;
    @Column(name = "flag_cliente_presente")
    private Boolean flagClientePresente;
    @Column(name = "flag_tiene_resolucion")
    private Boolean flagTieneResolucion;
    @Column(name = "flag_subsiste_reclamo")
    private Boolean flagSubsisteReclamo;
    @Column(name = "visto")
    private String visto;
    @Column(name = "consideracion")
    private String consideracion;
    @Column(name = "analisis")
    private String analisis;
    @Column(name = "resolucion")
    private String resolucion;
    @JoinColumn(name = "id_corr_negociacion", referencedColumnName = "id_corr_negociacion")
    @ManyToOne(optional = false)
    private TbNegociacion tbNegociacion;

    public TbNegociacionEdicionAutorizada() {
    }

    public TbNegociacionEdicionAutorizada(Long idCorrNegociacionEdicionAutorizada) {
        this.idCorrNegociacionEdicionAutorizada = idCorrNegociacionEdicionAutorizada;
    }

    public Long getIdCorrNegociacionEdicionAutorizada() {
        return idCorrNegociacionEdicionAutorizada;
    }

    public void setIdCorrNegociacionEdicionAutorizada(Long idCorrNegociacionEdicionAutorizada) {
        this.idCorrNegociacionEdicionAutorizada = idCorrNegociacionEdicionAutorizada;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public String getIdUsuarioAutorizacion() {
        return idUsuarioAutorizacion;
    }

    public void setIdUsuarioAutorizacion(String idUsuarioAutorizacion) {
        this.idUsuarioAutorizacion = idUsuarioAutorizacion;
    }

    public String getNombreUsuarioAutorizacion() {
        return nombreUsuarioAutorizacion;
    }

    public void setNombreUsuarioAutorizacion(String nombreUsuarioAutorizacion) {
        this.nombreUsuarioAutorizacion = nombreUsuarioAutorizacion;
    }

    public Boolean getFlagEdicionResolucion() {
        return flagEdicionResolucion;
    }

    public void setFlagEdicionResolucion(Boolean flagEdicionResolucion) {
        this.flagEdicionResolucion = flagEdicionResolucion;
    }

    public Boolean getFlagEdicionActa() {
        return flagEdicionActa;
    }

    public void setFlagEdicionActa(Boolean flagEdicionActa) {
        this.flagEdicionActa = flagEdicionActa;
    }

    public Boolean getFlagEdicionRecibo() {
        return flagEdicionRecibo;
    }

    public void setFlagEdicionRecibo(Boolean flagEdicionRecibo) {
        this.flagEdicionRecibo = flagEdicionRecibo;
    }

    public Date getFechaEdicion() {
        return fechaEdicion;
    }

    public void setFechaEdicion(Date fechaEdicion) {
        this.fechaEdicion = fechaEdicion;
    }

    public String getIdUsuarioEdicion() {
        return idUsuarioEdicion;
    }

    public void setIdUsuarioEdicion(String idUsuarioEdicion) {
        this.idUsuarioEdicion = idUsuarioEdicion;
    }

    public String getNombreUsuarioEdicion() {
        return nombreUsuarioEdicion;
    }

    public void setNombreUsuarioEdicion(String nombreUsuarioEdicion) {
        this.nombreUsuarioEdicion = nombreUsuarioEdicion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getFlagAutorizacionUsada() {
        return flagAutorizacionUsada;
    }

    public void setFlagAutorizacionUsada(Boolean flagAutorizacionUsada) {
        this.flagAutorizacionUsada = flagAutorizacionUsada;
    }

    public String getPropuestaEps() {
        return propuestaEps;
    }

    public void setPropuestaEps(String propuestaEps) {
        this.propuestaEps = propuestaEps;
    }

    public String getPropuestaReclamante() {
        return propuestaReclamante;
    }

    public void setPropuestaReclamante(String propuestaReclamante) {
        this.propuestaReclamante = propuestaReclamante;
    }

    public String getPuntosAcuerdo() {
        return puntosAcuerdo;
    }

    public void setPuntosAcuerdo(String puntosAcuerdo) {
        this.puntosAcuerdo = puntosAcuerdo;
    }

    public String getPuntosDesacuerdo() {
        return puntosDesacuerdo;
    }

    public void setPuntosDesacuerdo(String puntosDesacuerdo) {
        this.puntosDesacuerdo = puntosDesacuerdo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Boolean getFlagFundado() {
        return flagFundado;
    }

    public void setFlagFundado(Boolean flagFundado) {
        this.flagFundado = flagFundado;
    }

    public Boolean getFlagImprocedente() {
        return flagImprocedente;
    }

    public void setFlagImprocedente(Boolean flagImprocedente) {
        this.flagImprocedente = flagImprocedente;
    }

    public Boolean getFlagClienteDesacuerdo() {
        return flagClienteDesacuerdo;
    }

    public void setFlagClienteDesacuerdo(Boolean flagClienteDesacuerdo) {
        this.flagClienteDesacuerdo = flagClienteDesacuerdo;
    }

    public Boolean getFlagClienteDesacuerdoParcial() {
        return flagClienteDesacuerdoParcial;
    }

    public void setFlagClienteDesacuerdoParcial(Boolean flagClienteDesacuerdoParcial) {
        this.flagClienteDesacuerdoParcial = flagClienteDesacuerdoParcial;
    }

    public Boolean getFlagClientePresente() {
        return flagClientePresente;
    }

    public void setFlagClientePresente(Boolean flagClientePresente) {
        this.flagClientePresente = flagClientePresente;
    }

    public Boolean getFlagTieneResolucion() {
        return flagTieneResolucion;
    }

    public void setFlagTieneResolucion(Boolean flagTieneResolucion) {
        this.flagTieneResolucion = flagTieneResolucion;
    }

    public Boolean getFlagSubsisteReclamo() {
        return flagSubsisteReclamo;
    }

    public void setFlagSubsisteReclamo(Boolean flagSubsisteReclamo) {
        this.flagSubsisteReclamo = flagSubsisteReclamo;
    }
    
    public String getVisto() {
        return visto;
    }

    public void setVisto(String visto) {
        this.visto = visto;
    }

    public String getConsideracion() {
        return consideracion;
    }

    public void setConsideracion(String consideracion) {
        this.consideracion = consideracion;
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public TbNegociacion getTbNegociacion() {
        return tbNegociacion;
    }

    public void setTbNegociacion(TbNegociacion tbNegociacion) {
        this.tbNegociacion = tbNegociacion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNegociacionEdicionAutorizada != null ? idCorrNegociacionEdicionAutorizada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNegociacionEdicionAutorizada)) {
            return false;
        }
        TbNegociacionEdicionAutorizada other = (TbNegociacionEdicionAutorizada) object;
        if ((this.idCorrNegociacionEdicionAutorizada == null && other.idCorrNegociacionEdicionAutorizada != null) || (this.idCorrNegociacionEdicionAutorizada != null && !this.idCorrNegociacionEdicionAutorizada.equals(other.idCorrNegociacionEdicionAutorizada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades2.TbNegociacionEdicionAutorizada[ idCorrNegociacionEdicionAutorizada=" + idCorrNegociacionEdicionAutorizada + " ]";
    }
    
}
