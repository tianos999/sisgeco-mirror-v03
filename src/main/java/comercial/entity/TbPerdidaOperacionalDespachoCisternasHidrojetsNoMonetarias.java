/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EPS GRAU
 */
@Entity
@Table(name = "gis.tb_perdida_operacional_despacho_cisternas_hidrojets_no_monetarias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findAll", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByIdCorrPerOpeDespCistNoMon", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.idCorrPerOpeDespCistNoMon = :idCorrPerOpeDespCistNoMon")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByIdProvincia", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.idProvincia = :idProvincia")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByIdDistrito", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.idDistrito = :idDistrito")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByPeriodo", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.periodo = :periodo")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByFecha", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.fecha = :fecha")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByPlacaVehiculo", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.placaVehiculo = :placaVehiculo")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByCapacidadAlmacenamiento", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.capacidadAlmacenamiento = :capacidadAlmacenamiento")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findBySurtidor", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.surtidor = :surtidor")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByDestino", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.destino = :destino")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByLecturaInicial", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.lecturaInicial = :lecturaInicial")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByLecturaFinal", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.lecturaFinal = :lecturaFinal")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByIdUsuarioRegistro", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")
    , @NamedQuery(name = "TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias.findByFechaRegistro", query = "SELECT t FROM TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_per_ope_desp_cist_no_mon")
    private Long idCorrPerOpeDespCistNoMon;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "periodo")
    private long periodo;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "id_tipo_vehiculo_t")
    private Integer idTipoVehiculo;
    @Column(name = "placa_vehiculo")
    private String placaVehiculo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "capacidad_almacenamiento")
    private Double capacidadAlmacenamiento;
    @Column(name = "surtidor")
    private String surtidor;
    @Column(name = "destino")
    private String destino;
    @Column(name = "lectura_inicial")
    private Double lecturaInicial;
    @Column(name = "lectura_final")
    private Double lecturaFinal;
    @Column(name = "volumen_despachado")
    private Double volumenDespachado;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;

    public TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias() {
    }

    public TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias(Long idCorrPerOpeDespCistNoMon) {
        this.idCorrPerOpeDespCistNoMon = idCorrPerOpeDespCistNoMon;
    }

    public TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias(Long idCorrPerOpeDespCistNoMon, Integer idProvincia, Integer idDistrito, long periodo) {
        this.idCorrPerOpeDespCistNoMon = idCorrPerOpeDespCistNoMon;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.periodo = periodo;
    }

    public Long getIdCorrPerOpeDespCistNoMon() {
        return idCorrPerOpeDespCistNoMon;
    }

    public void setIdCorrPerOpeDespCistNoMon(Long idCorrPerOpeDespCistNoMon) {
        this.idCorrPerOpeDespCistNoMon = idCorrPerOpeDespCistNoMon;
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

    public long getPeriodo() {
        return periodo;
    }

    public void setPeriodo(long periodo) {
        this.periodo = periodo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Integer getIdTipoVehiculo() {
        return idTipoVehiculo;
    }

    public void setIdTipoVehiculo(Integer idTipoVehiculo) {
        this.idTipoVehiculo = idTipoVehiculo;
    }

    
    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }

    public Double getCapacidadAlmacenamiento() {
        return capacidadAlmacenamiento;
    }

    public void setCapacidadAlmacenamiento(Double capacidadAlmacenamiento) {
        this.capacidadAlmacenamiento = capacidadAlmacenamiento;
    }

    public String getSurtidor() {
        return surtidor;
    }

    public void setSurtidor(String surtidor) {
        this.surtidor = surtidor;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Double getLecturaInicial() {
        return lecturaInicial;
    }

    public void setLecturaInicial(Double lecturaInicial) {
        this.lecturaInicial = lecturaInicial;
    }

    public Double getLecturaFinal() {
        return lecturaFinal;
    }

    public void setLecturaFinal(Double lecturaFinal) {
        this.lecturaFinal = lecturaFinal;
    }

    public Double getVolumenDespachado() {
        return volumenDespachado;
    }

    public void setVolumenDespachado(Double volumenDespachado) {
        this.volumenDespachado = volumenDespachado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrPerOpeDespCistNoMon != null ? idCorrPerOpeDespCistNoMon.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias)) {
            return false;
        }
        TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias other = (TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias) object;
        if ((this.idCorrPerOpeDespCistNoMon == null && other.idCorrPerOpeDespCistNoMon != null) || (this.idCorrPerOpeDespCistNoMon != null && !this.idCorrPerOpeDespCistNoMon.equals(other.idCorrPerOpeDespCistNoMon))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pruebas.TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias[ idCorrPerOpeDespCistNoMon=" + idCorrPerOpeDespCistNoMon + " ]";
    }

}
