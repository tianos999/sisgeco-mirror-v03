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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_queja")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbQueja.findAll", query = "SELECT t FROM TbQueja t"),
    @NamedQuery(name = "TbQueja.findByIdCorrQueja", query = "SELECT t FROM TbQueja t WHERE t.idCorrQueja = :idCorrQueja"),
    @NamedQuery(name = "TbQueja.findByIdCorrProblemaReclamo", query = "SELECT t FROM TbQueja t WHERE t.idCorrProblemaReclamo = :idCorrProblemaReclamo"),
    @NamedQuery(name = "TbQueja.findByIdTipoDocumentoQuejaT", query = "SELECT t FROM TbQueja t WHERE t.idTipoDocumentoQuejaT = :idTipoDocumentoQuejaT"),
    @NamedQuery(name = "TbQueja.findByFundamento", query = "SELECT t FROM TbQueja t WHERE t.fundamento = :fundamento"),
    @NamedQuery(name = "TbQueja.findByFecha", query = "SELECT t FROM TbQueja t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbQueja.findByIdEstadoQuejaT", query = "SELECT t FROM TbQueja t WHERE t.idEstadoQuejaT = :idEstadoQuejaT"),
    @NamedQuery(name = "TbQueja.findByNumSeguimientoUlt", query = "SELECT t FROM TbQueja t WHERE t.numSeguimientoUlt = :numSeguimientoUlt"),
    @NamedQuery(name = "TbQueja.findByFechaSeguimientoUlt", query = "SELECT t FROM TbQueja t WHERE t.fechaSeguimientoUlt = :fechaSeguimientoUlt"),
    @NamedQuery(name = "TbQueja.findByIdUsuarioRegistro", query = "SELECT t FROM TbQueja t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbQueja.findByIdProvincia", query = "SELECT t FROM TbQueja t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbQueja.findByIdDistrito", query = "SELECT t FROM TbQueja t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbQueja.findByFundamentoProblemaReclamo", query = "SELECT t FROM TbQueja t WHERE t.fundamentoProblemaReclamo = :fundamentoProblemaReclamo"),
    @NamedQuery(name = "TbQueja.findByNombreUsuarioRegistro", query = "SELECT t FROM TbQueja t WHERE t.nombreUsuarioRegistro = :nombreUsuarioRegistro"),
    @NamedQuery(name = "TbQueja.findByIdUsuarioEnvioQuejaSunass", query = "SELECT t FROM TbQueja t WHERE t.idUsuarioEnvioQuejaSunass = :idUsuarioEnvioQuejaSunass")})
public class TbQueja implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_queja")
    private Long idCorrQueja;
    @Basic(optional = false)
    @Column(name = "id_corr_problema_reclamo")
    private long idCorrProblemaReclamo;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_tipo_documento_queja_t")
    private String idTipoDocumentoQuejaT;
    @Column(name = "fundamento_problema_reclamo")
    private String fundamentoProblemaReclamo;
    @Basic(optional = false)
    @Column(name = "fundamento")
    private String fundamento;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Column(name = "id_estado_queja_t")
    private String idEstadoQuejaT;
    @Column(name = "flag_acepta_notificado_email")
    private Boolean flagAceptaNotificadoEmail;
    @Column(name = "num_seguimiento_ult")
    private Integer numSeguimientoUlt;
    @Column(name = "fecha_seguimiento_ult")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "id_usuario_envio_queja_sunass")
    private String idUsuarioEnvioQuejaSunass;
    @Column(name = "nombre_usuario_envio_Queja_Sunass")
    private String nombreUsuarioEnvioQuejaSunnas;
    @Column(name = "fecha_envio_queja_sunass")
    private Date fechaEnvioQuejaSunass;    
    @Column(name = "fecha_finalizacion_queja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFinalizacionQueja;
    @Column(name="id_tipo_finalizacion_queja_t")
    private Integer idTipoFinalizacionQuejaT;
    @Column(name = "observacion_finalizacion")
    private String observacionFinalizacion;
    @Column(name = "id_usuario_finalizacion_queja")
    private String idUsuarioFinalizacionQueja;
    @Column(name = "id_tipo_plataforma_t")
    private Integer idTipoPlataformaT;
    @Column(name = "flag_queja_finalizada")
    private Boolean flagQuejaFinalizada;
    @Column(name = "Flag_finalizado_automatico")
    private Boolean flagFinalizadoAutomatico;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbQueja")
    private Collection<TbQuejaPruebas> tbQuejaPruebas;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbQueja")
    private TbQuejaSolicitante tbQuejaSolicitante;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbQueja")
    private Collection<TbSeguimientoQuejas> tbSeguimientoQuejasCollection;
    @JoinColumn(name = "id_corr_tipo_reclamo_problema", referencedColumnName = "id_corr_tipo_reclamo_problema")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbTipoReclamoProblema tbTipoReclamoProblema;
    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")   
    private TbSuministro tbSuministro;    
    @OneToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_corr_tb_queja_resolucion_sunass", referencedColumnName = "id_corr_tb_queja_resolucion_sunass")   
    private TbQuejaResolucionSunass tbQuejaResolucionSunass;    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbQueja", fetch = FetchType.LAZY)
    private Collection<TbQuejaMesesReclamados> tbQuejaMesesReclamadosCollection;    
    //@OneToOne(cascade = CascadeType.ALL, mappedBy = "tbQueja", fetch = FetchType.LAZY)    
    //private TbQuejaResolucionSunass tbQuejaResolucionSunass;           
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbQueja")
    private Collection<TbQuejaResolucionSunassMesesRefacturar> tbQuejaResolucionSunassMesesRefacturarCollection;
    

    public TbQueja() {
    }

    public TbQueja(Long idCorrQueja) {
        this.idCorrQueja = idCorrQueja;
    }

    public TbQueja(Long idCorrQueja, long idCorrProblemaReclamo, Integer idProvincia, Integer idDistrito, String idTipoDocumentoQuejaT, String fundamentoProblemaReclamo, String fundamento, Date fecha, String idEstadoQuejaT, Integer numSeguimientoUlt, Date fechaSeguimientoUlt, String idUsuarioRegistro, String nombreUsuarioRegistro, String idUsuarioEnvioQuejaSunass, String nombreUsuarioEnvioQuejaSunnas, Collection<TbQuejaPruebas> tbQuejaPruebas, TbQuejaSolicitante tbQuejaSolicitante, Collection<TbSeguimientoQuejas> tbSeguimientoQuejasCollection, TbTipoReclamoProblema tbTipoReclamoProblema, TbSuministro tbSuministro, TbQuejaResolucionSunass tbQuejaResolucionSunass) {
        this.idCorrQueja = idCorrQueja;
        this.idCorrProblemaReclamo = idCorrProblemaReclamo;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idTipoDocumentoQuejaT = idTipoDocumentoQuejaT;
        this.fundamentoProblemaReclamo = fundamentoProblemaReclamo;
        this.fundamento = fundamento;
        this.fecha = fecha;
        this.idEstadoQuejaT = idEstadoQuejaT;
        this.numSeguimientoUlt = numSeguimientoUlt;
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
        this.idUsuarioEnvioQuejaSunass = idUsuarioEnvioQuejaSunass;
        this.nombreUsuarioEnvioQuejaSunnas = nombreUsuarioEnvioQuejaSunnas;
        this.tbQuejaPruebas = tbQuejaPruebas;
        this.tbQuejaSolicitante = tbQuejaSolicitante;
        this.tbSeguimientoQuejasCollection = tbSeguimientoQuejasCollection;
        this.tbTipoReclamoProblema = tbTipoReclamoProblema;
        this.tbSuministro = tbSuministro;
        this.tbQuejaResolucionSunass = tbQuejaResolucionSunass;
    }

    public Long getIdCorrQueja() {
        return idCorrQueja;
    }

    public void setIdCorrQueja(Long idCorrQueja) {
        this.idCorrQueja = idCorrQueja;
    }

    public long getIdCorrProblemaReclamo() {
        return idCorrProblemaReclamo;
    }

    public void setIdCorrProblemaReclamo(long idCorrProblemaReclamo) {
        this.idCorrProblemaReclamo = idCorrProblemaReclamo;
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

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public String getIdTipoDocumentoQuejaT() {
        return idTipoDocumentoQuejaT;
    }

    public void setIdTipoDocumentoQuejaT(String idTipoDocumentoQuejaT) {
        this.idTipoDocumentoQuejaT = idTipoDocumentoQuejaT;
    }

    public String getFundamentoProblemaReclamo() {
        return fundamentoProblemaReclamo;
    }

    public void setFundamentoProblemaReclamo(String fundamentoProblemaReclamo) {
        this.fundamentoProblemaReclamo = fundamentoProblemaReclamo;
    }
    
    public String getFundamento() {
        return fundamento;
    }

    public void setFundamento(String fundamento) {
        this.fundamento = fundamento;
    }

    public Date getFechaRegistro() {
        return fecha;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fecha = fechaRegistro;
    }


    public String getIdEstadoQuejaT() {
        return idEstadoQuejaT;
    }

    public void setIdEstadoQuejaT(String idEstadoQuejaT) {
        this.idEstadoQuejaT = idEstadoQuejaT;
    }

    public Boolean getFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(Boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }
    
    public Integer getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(Integer numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }

    public Date getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(Date fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getIdUsuarioEnvioQuejaSunass() {
        return idUsuarioEnvioQuejaSunass;
    }

    public void setIdUsuarioEnvioQuejaSunass(String idUsuarioEnvioQuejaSunass) {
        this.idUsuarioEnvioQuejaSunass = idUsuarioEnvioQuejaSunass;
    }

    public String getNombreUsuarioEnvioQuejaSunnas() {
        return nombreUsuarioEnvioQuejaSunnas;
    }

    public void setNombreUsuarioEnvioQuejaSunnas(String nombreUsuarioEnvioQuejaSunnas) {
        this.nombreUsuarioEnvioQuejaSunnas = nombreUsuarioEnvioQuejaSunnas;
    }

    public Date getFechaEnvioQuejaSunass() {
        return fechaEnvioQuejaSunass;
    }

    public void setFechaEnvioQuejaSunass(Date fechaEnvioQuejaSunass) {
        this.fechaEnvioQuejaSunass = fechaEnvioQuejaSunass;
    }
    
    public Collection<TbQuejaPruebas> getTbQuejaPruebas() {
        return tbQuejaPruebas;
    }

    public void setTbQuejaPruebas(Collection<TbQuejaPruebas> tbQuejaPruebas) {
        this.tbQuejaPruebas = tbQuejaPruebas;
    }

    public TbQuejaSolicitante getTbQuejaSolicitante() {
        return tbQuejaSolicitante;
    }

    public void setTbQuejaSolicitante(TbQuejaSolicitante tbQuejaSolicitante) {
        this.tbQuejaSolicitante = tbQuejaSolicitante;
    }

    public Collection<TbSeguimientoQuejas> getTbSeguimientoQuejasCollection() {
        return tbSeguimientoQuejasCollection;
    }

    public void setTbSeguimientoQuejasCollection(Collection<TbSeguimientoQuejas> tbSeguimientoQuejasCollection) {
        this.tbSeguimientoQuejasCollection = tbSeguimientoQuejasCollection;
    }

    public TbTipoReclamoProblema getTbTipoReclamoProblema() {
        return tbTipoReclamoProblema;
    }

    public void setTbTipoReclamoProblema(TbTipoReclamoProblema tbTipoReclamoProblema) {
        this.tbTipoReclamoProblema = tbTipoReclamoProblema;
    }

    public TbQuejaResolucionSunass getTbQuejaResolucionSunass() {
        return tbQuejaResolucionSunass;
    }

    public void setTbQuejaResolucionSunass(TbQuejaResolucionSunass tbQuejaResolucionSunass) {
        this.tbQuejaResolucionSunass = tbQuejaResolucionSunass;
    }
    
    public Collection<TbQuejaResolucionSunassMesesRefacturar> getTbQuejaResolucionSunassMesesRefacturarCollection() {
        return tbQuejaResolucionSunassMesesRefacturarCollection;
    }

    public void setTbQuejaResolucionSunassMesesRefacturarCollection(Collection<TbQuejaResolucionSunassMesesRefacturar> tbQuejaResolucionSunassMesesRefacturarCollection) {
        this.tbQuejaResolucionSunassMesesRefacturarCollection = tbQuejaResolucionSunassMesesRefacturarCollection;
    }
    
    public Collection<TbQuejaMesesReclamados> getTbQuejaMesesReclamadosCollection() {
        return tbQuejaMesesReclamadosCollection;
    }

    public void setTbQuejaMesesReclamadosCollection(Collection<TbQuejaMesesReclamados> tbQuejaMesesReclamadosCollection) {
        this.tbQuejaMesesReclamadosCollection = tbQuejaMesesReclamadosCollection;
    }

    public Date getFechaFinalizacionQueja() {
        return fechaFinalizacionQueja;
    }

    public void setFechaFinalizacionQueja(Date fechaFinalizacionQueja) {
        this.fechaFinalizacionQueja = fechaFinalizacionQueja;
    }   

    public Integer getIdTipoFinalizacionQuejaT() {
        return idTipoFinalizacionQuejaT;
    }

    public void setIdTipoFinalizacionQuejaT(Integer idTipoFinalizacionQuejaT) {
        this.idTipoFinalizacionQuejaT = idTipoFinalizacionQuejaT;
    }

    public String getObservacionFinalizacion() {
        return observacionFinalizacion;
    }

    public void setObservacionFinalizacion(String observacionFinalizacion) {
        this.observacionFinalizacion = observacionFinalizacion;
    }
    
    public String getIdUsuarioFinalizacionQueja() {
        return idUsuarioFinalizacionQueja;
    }

    public void setIdUsuarioFinalizacionQueja(String idUsuarioFinalizacionQueja) {
        this.idUsuarioFinalizacionQueja = idUsuarioFinalizacionQueja;
    }

    public Integer getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }

    public Boolean getFlagQuejaFinalizada() {
        return flagQuejaFinalizada;
    }

    public void setFlagQuejaFinalizada(Boolean flagQuejaFinalizada) {
        this.flagQuejaFinalizada = flagQuejaFinalizada;
    }

    public Boolean getFlagFinalizadoAutomatico() {
        return flagFinalizadoAutomatico;
    }

    public void setFlagFinalizadoAutomatico(Boolean flagFinalizadoAutomatico) {
        this.flagFinalizadoAutomatico = flagFinalizadoAutomatico;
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
        if (!(object instanceof TbQueja)) {
            return false;
        }
        TbQueja other = (TbQueja) object;
        if ((this.idCorrQueja == null && other.idCorrQueja != null) || (this.idCorrQueja != null && !this.idCorrQueja.equals(other.idCorrQueja))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbQueja[ idCorrQueja=" + idCorrQueja + " ]";
    }

}
