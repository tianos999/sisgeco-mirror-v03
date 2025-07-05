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
 * @author jacos
 */
@Entity
@Table(name = "tb_usuario_potencial_inspeccionado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findAll", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByIdCorrUsuarioPotencialInspeccionado", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.idCorrUsuarioPotencialInspeccionado = :idCorrUsuarioPotencialInspeccionado")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByNumInscripcion", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.tbSuministro = :tbSuministro")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByFechaInspeccion", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.fechaInspeccion = :fechaInspeccion")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByHoraInspeccion", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.horaInspeccion = :horaInspeccion")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByInspector", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.inspector = :inspector")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByRecepcionadoPor", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.recepcionadoPor = :recepcionadoPor")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByNombreComercial", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.nombreComercial = :nombreComercial")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByRucCliente", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.rucCliente = :rucCliente")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByCodCiiu", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.codCiiu = :codCiiu")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByDescripcionCiiu", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.descripcionCiiu = :descripcionCiiu")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByIdEstadoPuntoMuestraT", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.idEstadoPuntoMuestraT = :idEstadoPuntoMuestraT")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByEmail", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.email = :email")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByCcPunto1", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.ccPunto1 = :ccPunto1")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByCcPunto2", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.ccPunto2 = :ccPunto2")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByCcPunto3", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.ccPunto3 = :ccPunto3")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByCcPunto4", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.ccPunto4 = :ccPunto4")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByCbrDescarga", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.cbrDescarga = :cbrDescarga")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByPtarDescarga", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.ptarDescarga = :ptarDescarga")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByObservacion", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.observacion = :observacion")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByFechaRegistro", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.fechaRegistro = :fechaRegistro")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByIdUsuarioRegistro", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")
    ,
    @NamedQuery(name = "TbUsuarioPotencialInspeccionado.findByIdCorrUsuarioPotencialUnd", query = "SELECT t FROM TbUsuarioPotencialInspeccionado t WHERE t.tbUsuarioPotencialUnd.idCorrUsuarioPotencialUnd = :idCorrUsuarioPotencialUnd")})
public class TbUsuarioPotencialInspeccionado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_usuario_potencial_inspeccionado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbUsuarioPotencialInspeccionado")
    @SequenceGenerator(name = "myGeneradorTbUsuarioPotencialInspeccionado", sequenceName = "tb_usuario_potencial_inspecci_id_corr_usuario_potencial_ins_seq", allocationSize = 1)
    private Long idCorrUsuarioPotencialInspeccionado;
    @Basic(optional = false)
    @Column(name = "fecha_inspeccion")
    @Temporal(TemporalType.DATE)
    private Date fechaInspeccion;
    @Basic(optional = false)
    @Column(name = "hora_inspeccion")
    @Temporal(TemporalType.TIME)
    private Date horaInspeccion;
    @Basic(optional = false)
    @Column(name = "inspector")
    private String inspector;
    @Basic(optional = false)
    @Column(name = "recepcionado_por")
    private String recepcionadoPor;
    @Basic(optional = false)
    @Column(name = "nombre_comercial")
    private String nombreComercial;
    @Basic(optional = false)
    @Column(name = "ruc_cliente")
    private String rucCliente;
    @Basic(optional = false)
    @Column(name = "cod_ciiu")
    private String codCiiu;
    @Basic(optional = false)
    @Column(name = "descripcion_ciiu")
    private String descripcionCiiu;
    @Column(name = "id_estado_punto_muestra_t")
    private String idEstadoPuntoMuestraT;
    @Column(name = "email")
    private String email;
    @Column(name = "cc_punto_1")
    private String ccPunto1;
    @Column(name = "cc_punto_2")
    private String ccPunto2;
    @Column(name = "cc_punto_3")
    private String ccPunto3;
    @Column(name = "cc_punto_4")
    private String ccPunto4;
    @Column(name = "cbr_descarga")
    private String cbrDescarga;
    @Column(name = "ptar_descarga")
    private String ptarDescarga;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "url_archivo")
    private String urlArchivo;
    @Column(name = "flag_sin_notificar")
    private Boolean flagSinNotificar;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "id_corr_usuario_potencial_und", referencedColumnName = "id_corr_usuario_potencial_und")
    @ManyToOne(optional = false)
    private TbUsuarioPotencialUnd tbUsuarioPotencialUnd;
    @JoinColumn(name = "id_corr_usuario_potencial_notificado", referencedColumnName = "id_corr_usuario_potencial_notificado")
    @ManyToOne(optional = false)
    private TbUsuarioPotencialNotificado tbUsuarioPotencialNotificado;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbUsuarioPotencialInspeccionado")
    private Collection<TbUsuarioPotencialRegistrado> tbUsuarioPotencialRegistradoCollection;

    public TbUsuarioPotencialInspeccionado() {
    }

    public TbUsuarioPotencialInspeccionado(Long idCorrUsuarioPotencialInspeccionado) {
        this.idCorrUsuarioPotencialInspeccionado = idCorrUsuarioPotencialInspeccionado;
    }

    public TbUsuarioPotencialInspeccionado(Long idCorrUsuarioPotencialInspeccionado, Date fechaInspeccion, Date horaInspeccion, String inspector, String recepcionadoPor, String nombreComercial, String rucCliente, String codCiiu, String descripcionCiiu, String idEstadoPuntoMuestraT, Date fechaRegistro, String idUsuarioRegistro) {
        this.idCorrUsuarioPotencialInspeccionado = idCorrUsuarioPotencialInspeccionado;
        this.fechaInspeccion = fechaInspeccion;
        this.horaInspeccion = horaInspeccion;
        this.inspector = inspector;
        this.recepcionadoPor = recepcionadoPor;
        this.nombreComercial = nombreComercial;
        this.rucCliente = rucCliente;
        this.codCiiu = codCiiu;
        this.descripcionCiiu = descripcionCiiu;
        this.idEstadoPuntoMuestraT = idEstadoPuntoMuestraT;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdCorrUsuarioPotencialInspeccionado() {
        return idCorrUsuarioPotencialInspeccionado;
    }

    public void setIdCorrUsuarioPotencialInspeccionado(Long idCorrUsuarioPotencialInspeccionado) {
        this.idCorrUsuarioPotencialInspeccionado = idCorrUsuarioPotencialInspeccionado;
    }

    public Date getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(Date fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public Date getHoraInspeccion() {
        return horaInspeccion;
    }

    public void setHoraInspeccion(Date horaInspeccion) {
        this.horaInspeccion = horaInspeccion;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    public String getRecepcionadoPor() {
        return recepcionadoPor;
    }

    public void setRecepcionadoPor(String recepcionadoPor) {
        this.recepcionadoPor = recepcionadoPor;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getRucCliente() {
        return rucCliente;
    }

    public void setRucCliente(String rucCliente) {
        this.rucCliente = rucCliente;
    }

    public String getCodCiiu() {
        return codCiiu;
    }

    public void setCodCiiu(String codCiiu) {
        this.codCiiu = codCiiu;
    }

    public String getDescripcionCiiu() {
        return descripcionCiiu;
    }

    public void setDescripcionCiiu(String descripcionCiiu) {
        this.descripcionCiiu = descripcionCiiu;
    }

    public String getIdEstadoPuntoMuestraT() {
        return idEstadoPuntoMuestraT;
    }

    public void setIdEstadoPuntoMuestraT(String idEstadoPuntoMuestraT) {
        this.idEstadoPuntoMuestraT = idEstadoPuntoMuestraT;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCcPunto1() {
        return ccPunto1;
    }

    public void setCcPunto1(String ccPunto1) {
        this.ccPunto1 = ccPunto1;
    }

    public String getCcPunto2() {
        return ccPunto2;
    }

    public void setCcPunto2(String ccPunto2) {
        this.ccPunto2 = ccPunto2;
    }

    public String getCcPunto3() {
        return ccPunto3;
    }

    public void setCcPunto3(String ccPunto3) {
        this.ccPunto3 = ccPunto3;
    }

    public String getCcPunto4() {
        return ccPunto4;
    }

    public void setCcPunto4(String ccPunto4) {
        this.ccPunto4 = ccPunto4;
    }

    public String getCbrDescarga() {
        return cbrDescarga;
    }

    public void setCbrDescarga(String cbrDescarga) {
        this.cbrDescarga = cbrDescarga;
    }

    public String getPtarDescarga() {
        return ptarDescarga;
    }

    public void setPtarDescarga(String ptarDescarga) {
        this.ptarDescarga = ptarDescarga;
    }

    public String getObservarcion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getUrlArchivo() {
        return urlArchivo;
    }

    public void setUrlArchivo(String urlArchivo) {
        this.urlArchivo = urlArchivo;
    }
    
    public Boolean getFlagSinNotificar() {
        return flagSinNotificar;
    }

    public void setFlagSinNotificar(Boolean flagSinNotificar) {
        this.flagSinNotificar = flagSinNotificar;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public TbUsuarioPotencialUnd getTbUsuarioPotencialUnd() {
        return tbUsuarioPotencialUnd;
    }

    public void setTbUsuarioPotencialUnd(TbUsuarioPotencialUnd tbUsuarioPotencialUnd) {
        this.tbUsuarioPotencialUnd = tbUsuarioPotencialUnd;
    }

    public TbUsuarioPotencialNotificado getTbUsuarioPotencialNotificado() {
        return tbUsuarioPotencialNotificado;
    }

    public void setTbUsuarioPotencialNotificado(TbUsuarioPotencialNotificado tbUsuarioPotencialNotificado) {
        this.tbUsuarioPotencialNotificado = tbUsuarioPotencialNotificado;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    @XmlTransient
    public Collection<TbUsuarioPotencialRegistrado> getTbUsuarioPotencialRegistradoCollection() {
        return tbUsuarioPotencialRegistradoCollection;
    }

    public void setTbUsuarioPotencialRegistradoCollection(Collection<TbUsuarioPotencialRegistrado> tbUsuarioPotencialRegistradoCollection) {
        this.tbUsuarioPotencialRegistradoCollection = tbUsuarioPotencialRegistradoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrUsuarioPotencialInspeccionado != null ? idCorrUsuarioPotencialInspeccionado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUsuarioPotencialInspeccionado)) {
            return false;
        }
        TbUsuarioPotencialInspeccionado other = (TbUsuarioPotencialInspeccionado) object;
        if ((this.idCorrUsuarioPotencialInspeccionado == null && other.idCorrUsuarioPotencialInspeccionado != null) || (this.idCorrUsuarioPotencialInspeccionado != null && !this.idCorrUsuarioPotencialInspeccionado.equals(other.idCorrUsuarioPotencialInspeccionado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbUsuarioPotencialInspeccionado[ idCorrUsuarioPotencialInspeccionado=" + idCorrUsuarioPotencialInspeccionado + " ]";
    }

}
