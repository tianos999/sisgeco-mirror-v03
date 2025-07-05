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
import jakarta.persistence.FetchType;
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
@Table(name = "tb_prueba_contrastacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPruebaContrastacion.findAll", query = "SELECT t FROM TbPruebaContrastacion t"),
    @NamedQuery(name = "TbPruebaContrastacion.findByNumPrueba", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.numPrueba = :numPrueba"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdResultadoT", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idResultadoT = :idResultadoT"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdEstadoT", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idEstadoT = :idEstadoT"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdOperador", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idOperador = :idOperador"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdEstadoFiltroT", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idEstadoFiltroT = :idEstadoFiltroT"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdTipoPruebaT", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idTipoPruebaT = :idTipoPruebaT"),
    @NamedQuery(name = "TbPruebaContrastacion.findByHoraInicio", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.horaInicio = :horaInicio"),
    @NamedQuery(name = "TbPruebaContrastacion.findByHoraFin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.horaFin = :horaFin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdMapreT", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idMapreT = :idMapreT"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdMacoT", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idMacoT = :idMacoT"),
    @NamedQuery(name = "TbPruebaContrastacion.findByFlagManipulado", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.flagManipulado = :flagManipulado"),
    @NamedQuery(name = "TbPruebaContrastacion.findByObservacion", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbPruebaContrastacion.findByFecha", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbPruebaContrastacion.findByVolumenInicio", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.volumenInicio = :volumenInicio"),
    @NamedQuery(name = "TbPruebaContrastacion.findByVolumenFinal", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.volumenFinal = :volumenFinal"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdMedidor", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbPruebaContrastacion.findByValorCaudalPer", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.valorCaudalPer = :valorCaudalPer"),
    @NamedQuery(name = "TbPruebaContrastacion.findByLecInicialPer", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.lecInicialPer = :lecInicialPer"),
    @NamedQuery(name = "TbPruebaContrastacion.findByLecFinalPer", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.lecFinalPer = :lecFinalPer"),
    @NamedQuery(name = "TbPruebaContrastacion.findByPresionPer", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.presionPer = :presionPer"),
    @NamedQuery(name = "TbPruebaContrastacion.findByTemperaturaPer", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.temperaturaPer = :temperaturaPer"),
    @NamedQuery(name = "TbPruebaContrastacion.findByVolumenPatronPer", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.volumenPatronPer = :volumenPatronPer"),
    @NamedQuery(name = "TbPruebaContrastacion.findByDiferenciaPer", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.diferenciaPer = :diferenciaPer"),
    @NamedQuery(name = "TbPruebaContrastacion.findByErrorRelativoPer", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.errorRelativoPer = :errorRelativoPer"),
    @NamedQuery(name = "TbPruebaContrastacion.findByErrorPermisiblePer", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.errorPermisiblePer = :errorPermisiblePer"),
    @NamedQuery(name = "TbPruebaContrastacion.findByValorCaudalTran", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.valorCaudalTran = :valorCaudalTran"),
    @NamedQuery(name = "TbPruebaContrastacion.findByLecInicialTran", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.lecInicialTran = :lecInicialTran"),
    @NamedQuery(name = "TbPruebaContrastacion.findByLecFinalTran", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.lecFinalTran = :lecFinalTran"),
    @NamedQuery(name = "TbPruebaContrastacion.findByPresionTran", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.presionTran = :presionTran"),
    @NamedQuery(name = "TbPruebaContrastacion.findByTemperaturaTran", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.temperaturaTran = :temperaturaTran"),
    @NamedQuery(name = "TbPruebaContrastacion.findByVolumenPatronTran", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.volumenPatronTran = :volumenPatronTran"),
    @NamedQuery(name = "TbPruebaContrastacion.findByDiferenciaTran", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.diferenciaTran = :diferenciaTran"),
    @NamedQuery(name = "TbPruebaContrastacion.findByErrorRelativoTran", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.errorRelativoTran = :errorRelativoTran"),
    @NamedQuery(name = "TbPruebaContrastacion.findByErrorPermisibleTran", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.errorPermisibleTran = :errorPermisibleTran"),
    @NamedQuery(name = "TbPruebaContrastacion.findByValorCaudalMin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.valorCaudalMin = :valorCaudalMin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByLecInicialMin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.lecInicialMin = :lecInicialMin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByLecFinalMin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.lecFinalMin = :lecFinalMin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByPresionMin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.presionMin = :presionMin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByTemperaturaMin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.temperaturaMin = :temperaturaMin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByVolumenPatronMin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.volumenPatronMin = :volumenPatronMin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByDiferenciaMin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.diferenciaMin = :diferenciaMin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByErrorRelativoMin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.errorRelativoMin = :errorRelativoMin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByErrorPermisibleMin", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.errorPermisibleMin = :errorPermisibleMin"),
    @NamedQuery(name = "TbPruebaContrastacion.findByNumInscrip", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.numInscrip = :numInscrip"),
    @NamedQuery(name = "TbPruebaContrastacion.findByNombre", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "TbPruebaContrastacion.findByDomicilio", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.domicilio = :domicilio"),
    @NamedQuery(name = "TbPruebaContrastacion.findByMedidorDiametro", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.medidorDiametro = :medidorDiametro"),
    @NamedQuery(name = "TbPruebaContrastacion.findByMedidorMarca", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.medidorMarca = :medidorMarca"),
    @NamedQuery(name = "TbPruebaContrastacion.findByMedidorModelo", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.medidorModelo = :medidorModelo"),
    @NamedQuery(name = "TbPruebaContrastacion.findByMedidorClase", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.medidorClase = :medidorClase"),
    @NamedQuery(name = "TbPruebaContrastacion.findByMedidorCapacidad", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.medidorCapacidad = :medidorCapacidad"),
    @NamedQuery(name = "TbPruebaContrastacion.findByMedidorAnio", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.medidorAnio = :medidorAnio"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdProvincia", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbPruebaContrastacion.findByIdDistrito", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbPruebaContrastacion.findByJefeLab", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.jefeLab = :jefeLab"),
    @NamedQuery(name = "TbPruebaContrastacion.findByContrastadorLab", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.contrastadorLab = :contrastadorLab"),
    @NamedQuery(name = "TbPruebaContrastacion.findUltimPruebaContrastacionByTbMovimientoMedidor", query = "SELECT t FROM TbPruebaContrastacion t WHERE t.tbMovimientoMedidor.numMovimiento = :numMovimiento  order by t.numPrueba desc")})
public class TbPruebaContrastacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_prueba")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbPruebaContrastacion")
    @SequenceGenerator(name="myGeneradorTbPruebaContrastacion", sequenceName="se_prueba_contrastacion",allocationSize=1)
    private Integer numPrueba;
    @Column(name = "id_resultado_t")
    private String idResultadoT;
    @Column(name = "id_estado_t")
    private String idEstadoT;
    @Column(name = "id_operador")
    private String idOperador;
    @Column(name = "id_estado_filtro_t")
    private String idEstadoFiltroT;
    @Column(name = "id_tipo_prueba_t")
    private String idTipoPruebaT;
    @Column(name = "hora_inicio")
    private String horaInicio;
    @Column(name = "hora_fin")
    private String horaFin;
    @Column(name = "id_mapre_t")
    private String idMapreT;
    @Column(name = "id_maco_t")
    private String idMacoT;
    @Basic(optional = false)
    @Column(name = "flag_manipulado")
    private boolean flagManipulado;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "volumen_inicio")
    private Double volumenInicio;
    @Column(name = "volumen_final")
    private Double volumenFinal;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Column(name = "valor_caudal_per")
    private Double valorCaudalPer;
    @Column(name = "lec_inicial_per")
    private Double lecInicialPer;
    @Column(name = "lec_final_per")
    private Double lecFinalPer;
    @Column(name = "presion_per")
    private Double presionPer;
    @Column(name = "temperatura_per")
    private Double temperaturaPer;
    @Column(name = "volumen_patron_per")
    private Double volumenPatronPer;
    @Column(name = "diferencia_per")
    private Double diferenciaPer;
    @Column(name = "error_relativo_per")
    private Double errorRelativoPer;
    @Column(name = "error_permisible_per")
    private Double errorPermisiblePer;
    @Column(name = "valor_caudal_tran")
    private Double valorCaudalTran;
    @Column(name = "lec_inicial_tran")
    private Double lecInicialTran;
    @Column(name = "lec_final_tran")
    private Double lecFinalTran;
    @Column(name = "presion_tran")
    private Double presionTran;
    @Column(name = "temperatura_tran")
    private Double temperaturaTran;
    @Column(name = "volumen_patron_tran")
    private Double volumenPatronTran;
    @Column(name = "diferencia_tran")
    private Double diferenciaTran;
    @Column(name = "error_relativo_tran")
    private Double errorRelativoTran;
    @Column(name = "error_permisible_tran")
    private Double errorPermisibleTran;
    @Column(name = "valor_caudal_min")
    private Double valorCaudalMin;
    @Column(name = "lec_inicial_min")
    private Double lecInicialMin;
    @Column(name = "lec_final_min")
    private Double lecFinalMin;
    @Column(name = "presion_min")
    private Double presionMin;
    @Column(name = "temperatura_min")
    private Double temperaturaMin;
    @Column(name = "volumen_patron_min")
    private Double volumenPatronMin;
    @Column(name = "diferencia_min")
    private Double diferenciaMin;
    @Column(name = "error_relativo_min")
    private Double errorRelativoMin;
    @Column(name = "error_permisible_min")
    private Double errorPermisibleMin;
    @Column(name = "num_inscrip")
    private Long numInscrip;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "domicilio")
    private String domicilio;
    @Column(name = "medidor_diametro")
    private String medidorDiametro;
    @Column(name = "medidor_marca")
    private String medidorMarca;
    @Column(name = "medidor_modelo")
    private String medidorModelo;
    @Column(name = "medidor_clase")
    private String medidorClase;
    @Column(name = "medidor_capacidad")
    private String medidorCapacidad;
    @Column(name = "medidor_anio")
    private String medidorAnio;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "jefe_lab")
    private String jefeLab;
    @Column(name = "contrastador_lab")
    private String contrastadorLab;
    @Column(name = "flag_segunda_prueba")
    private boolean flagSegundaPrueba;
    @JoinColumn(name = "num_movimiento", referencedColumnName = "num_movimiento")
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbMovimientoMedidor tbMovimientoMedidor;
    @JoinColumn(name = "id_lugar_contras", referencedColumnName = "id_lugar_contras")
    @ManyToOne
    private TbLugarContrastacion tbLugarContrastacion;

    public TbPruebaContrastacion() {
    }

    public TbPruebaContrastacion(Integer numPrueba) {
        this.numPrueba = numPrueba;
    }

    public TbPruebaContrastacion(Integer numPrueba, boolean flagManipulado) {
        this.numPrueba = numPrueba;
        this.flagManipulado = flagManipulado;
    }

    public Integer getNumPrueba() {
        return numPrueba;
    }

    public void setNumPrueba(Integer numPrueba) {
        this.numPrueba = numPrueba;
    }

    public String getIdResultadoT() {
        return idResultadoT;
    }

    public void setIdResultadoT(String idResultadoT) {
        this.idResultadoT = idResultadoT;
    }

    public String getIdEstadoT() {
        return idEstadoT;
    }

    public void setIdEstadoT(String idEstadoT) {
        this.idEstadoT = idEstadoT;
    }

    public String getIdOperador() {
        return idOperador;
    }

    public void setIdOperador(String idOperador) {
        this.idOperador = idOperador;
    }

    public String getIdEstadoFiltroT() {
        return idEstadoFiltroT;
    }

    public void setIdEstadoFiltroT(String idEstadoFiltroT) {
        this.idEstadoFiltroT = idEstadoFiltroT;
    }

    public String getIdTipoPruebaT() {
        return idTipoPruebaT;
    }

    public void setIdTipoPruebaT(String idTipoPruebaT) {
        this.idTipoPruebaT = idTipoPruebaT;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public String getIdMapreT() {
        return idMapreT;
    }

    public void setIdMapreT(String idMapreT) {
        this.idMapreT = idMapreT;
    }

    public String getIdMacoT() {
        return idMacoT;
    }

    public void setIdMacoT(String idMacoT) {
        this.idMacoT = idMacoT;
    }

    public boolean getFlagManipulado() {
        return flagManipulado;
    }

    public void setFlagManipulado(boolean flagManipulado) {
        this.flagManipulado = flagManipulado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Double getVolumenInicio() {
        return volumenInicio;
    }

    public void setVolumenInicio(Double volumenInicio) {
        this.volumenInicio = volumenInicio;
    }

    public Double getVolumenFinal() {
        return volumenFinal;
    }

    public void setVolumenFinal(Double volumenFinal) {
        this.volumenFinal = volumenFinal;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public Double getValorCaudalPer() {
        return valorCaudalPer;
    }

    public void setValorCaudalPer(Double valorCaudalPer) {
        this.valorCaudalPer = valorCaudalPer;
    }

    public Double getLecInicialPer() {
        return lecInicialPer;
    }

    public void setLecInicialPer(Double lecInicialPer) {
        this.lecInicialPer = lecInicialPer;
    }

    public Double getLecFinalPer() {
        return lecFinalPer;
    }

    public void setLecFinalPer(Double lecFinalPer) {
        this.lecFinalPer = lecFinalPer;
    }

    public Double getPresionPer() {
        return presionPer;
    }

    public void setPresionPer(Double presionPer) {
        this.presionPer = presionPer;
    }

    public Double getTemperaturaPer() {
        return temperaturaPer;
    }

    public void setTemperaturaPer(Double temperaturaPer) {
        this.temperaturaPer = temperaturaPer;
    }

    public Double getVolumenPatronPer() {
        return volumenPatronPer;
    }

    public void setVolumenPatronPer(Double volumenPatronPer) {
        this.volumenPatronPer = volumenPatronPer;
    }

    public Double getDiferenciaPer() {
        return diferenciaPer;
    }

    public void setDiferenciaPer(Double diferenciaPer) {
        this.diferenciaPer = diferenciaPer;
    }

    public Double getErrorRelativoPer() {
        return errorRelativoPer;
    }

    public void setErrorRelativoPer(Double errorRelativoPer) {
        this.errorRelativoPer = errorRelativoPer;
    }

    public Double getErrorPermisiblePer() {
        return errorPermisiblePer;
    }

    public void setErrorPermisiblePer(Double errorPermisiblePer) {
        this.errorPermisiblePer = errorPermisiblePer;
    }

    public Double getValorCaudalTran() {
        return valorCaudalTran;
    }

    public void setValorCaudalTran(Double valorCaudalTran) {
        this.valorCaudalTran = valorCaudalTran;
    }

    public Double getLecInicialTran() {
        return lecInicialTran;
    }

    public void setLecInicialTran(Double lecInicialTran) {
        this.lecInicialTran = lecInicialTran;
    }

    public Double getLecFinalTran() {
        return lecFinalTran;
    }

    public void setLecFinalTran(Double lecFinalTran) {
        this.lecFinalTran = lecFinalTran;
    }

    public Double getPresionTran() {
        return presionTran;
    }

    public void setPresionTran(Double presionTran) {
        this.presionTran = presionTran;
    }

    public Double getTemperaturaTran() {
        return temperaturaTran;
    }

    public void setTemperaturaTran(Double temperaturaTran) {
        this.temperaturaTran = temperaturaTran;
    }

    public Double getVolumenPatronTran() {
        return volumenPatronTran;
    }

    public void setVolumenPatronTran(Double volumenPatronTran) {
        this.volumenPatronTran = volumenPatronTran;
    }

    public Double getDiferenciaTran() {
        return diferenciaTran;
    }

    public void setDiferenciaTran(Double diferenciaTran) {
        this.diferenciaTran = diferenciaTran;
    }

    public Double getErrorRelativoTran() {
        return errorRelativoTran;
    }

    public void setErrorRelativoTran(Double errorRelativoTran) {
        this.errorRelativoTran = errorRelativoTran;
    }

    public Double getErrorPermisibleTran() {
        return errorPermisibleTran;
    }

    public void setErrorPermisibleTran(Double errorPermisibleTran) {
        this.errorPermisibleTran = errorPermisibleTran;
    }

    public Double getValorCaudalMin() {
        return valorCaudalMin;
    }

    public void setValorCaudalMin(Double valorCaudalMin) {
        this.valorCaudalMin = valorCaudalMin;
    }

    public Double getLecInicialMin() {
        return lecInicialMin;
    }

    public void setLecInicialMin(Double lecInicialMin) {
        this.lecInicialMin = lecInicialMin;
    }

    public Double getLecFinalMin() {
        return lecFinalMin;
    }

    public void setLecFinalMin(Double lecFinalMin) {
        this.lecFinalMin = lecFinalMin;
    }

    public Double getPresionMin() {
        return presionMin;
    }

    public void setPresionMin(Double presionMin) {
        this.presionMin = presionMin;
    }

    public Double getTemperaturaMin() {
        return temperaturaMin;
    }

    public void setTemperaturaMin(Double temperaturaMin) {
        this.temperaturaMin = temperaturaMin;
    }

    public Double getVolumenPatronMin() {
        return volumenPatronMin;
    }

    public void setVolumenPatronMin(Double volumenPatronMin) {
        this.volumenPatronMin = volumenPatronMin;
    }

    public Double getDiferenciaMin() {
        return diferenciaMin;
    }

    public void setDiferenciaMin(Double diferenciaMin) {
        this.diferenciaMin = diferenciaMin;
    }

    public Double getErrorRelativoMin() {
        return errorRelativoMin;
    }

    public void setErrorRelativoMin(Double errorRelativoMin) {
        this.errorRelativoMin = errorRelativoMin;
    }

    public Double getErrorPermisibleMin() {
        return errorPermisibleMin;
    }

    public void setErrorPermisibleMin(Double errorPermisibleMin) {
        this.errorPermisibleMin = errorPermisibleMin;
    }

    public Long getNumInscrip() {
        return numInscrip;
    }

    public void setNumInscrip(Long numInscrip) {
        this.numInscrip = numInscrip;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getMedidorDiametro() {
        return medidorDiametro;
    }

    public void setMedidorDiametro(String medidorDiametro) {
        this.medidorDiametro = medidorDiametro;
    }

    public String getMedidorMarca() {
        return medidorMarca;
    }

    public void setMedidorMarca(String medidorMarca) {
        this.medidorMarca = medidorMarca;
    }

    public String getMedidorModelo() {
        return medidorModelo;
    }

    public void setMedidorModelo(String medidorModelo) {
        this.medidorModelo = medidorModelo;
    }

    public String getMedidorClase() {
        return medidorClase;
    }

    public void setMedidorClase(String medidorClase) {
        this.medidorClase = medidorClase;
    }

    public String getMedidorCapacidad() {
        return medidorCapacidad;
    }

    public void setMedidorCapacidad(String medidorCapacidad) {
        this.medidorCapacidad = medidorCapacidad;
    }

    public String getMedidorAnio() {
        return medidorAnio;
    }

    public void setMedidorAnio(String medidorAnio) {
        this.medidorAnio = medidorAnio;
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

    public String getJefeLab() {
        return jefeLab;
    }

    public void setJefeLab(String jefeLab) {
        this.jefeLab = jefeLab;
    }

    public String getContrastadorLab() {
        return contrastadorLab;
    }

    public void setContrastadorLab(String contrastadorLab) {
        this.contrastadorLab = contrastadorLab;
    }

    public boolean isFlagSegundaPrueba() {
        return flagSegundaPrueba;
    }

    public void setFlagSegundaPrueba(boolean flagSegundaPrueba) {
        this.flagSegundaPrueba = flagSegundaPrueba;
    }
    
    
    public TbMovimientoMedidor getTbMovimientoMedidor() {
        return tbMovimientoMedidor;
    }

    public void setTbMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) {
        this.tbMovimientoMedidor = tbMovimientoMedidor;
    }

    public TbLugarContrastacion getTbLugarContrastacion() {
        return tbLugarContrastacion;
    }

    public void setTbLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) {
        this.tbLugarContrastacion = tbLugarContrastacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numPrueba != null ? numPrueba.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPruebaContrastacion)) {
            return false;
        }
        TbPruebaContrastacion other = (TbPruebaContrastacion) object;
        if ((this.numPrueba == null && other.numPrueba != null) || (this.numPrueba != null && !this.numPrueba.equals(other.numPrueba))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPruebaContrastacion[ numPrueba=" + numPrueba + " ]";
    }
    
}
