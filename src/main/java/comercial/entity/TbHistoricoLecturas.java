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
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_historico_lecturas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoLecturas.findAll", query = "SELECT t FROM TbHistoricoLecturas t"),
    @NamedQuery(name = "TbHistoricoLecturas.findByNumHistoricoLectura", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.numHistoricoLectura = :numHistoricoLectura"),
    @NamedQuery(name = "TbHistoricoLecturas.findByIdMedidor", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbHistoricoLecturas.findByLecturaDiametroMayor", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.lecturaDiametroMayor = :lecturaDiametroMayor"),
    @NamedQuery(name = "TbHistoricoLecturas.findByLecturaFlagCriticada", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.lecturaFlagCriticada = :lecturaFlagCriticada"),
    @NamedQuery(name = "TbHistoricoLecturas.findByLecturaLevantamientoCritica", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.lecturaLevantamientoCritica = :lecturaLevantamientoCritica"),
    @NamedQuery(name = "TbHistoricoLecturas.findByLecturaFlagFinal", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.lecturaFlagFinal = :lecturaFlagFinal"),
    @NamedQuery(name = "TbHistoricoLecturas.findByFechaLectura", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.fechaLectura = :fechaLectura"),
    @NamedQuery(name = "TbHistoricoLecturas.findByIdTipoObservacionT", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.idTipoObservacionT = :idTipoObservacionT"),
    @NamedQuery(name = "TbHistoricoLecturas.findByFlagAplicaGradualidad", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.flagAplicaGradualidad = :flagAplicaGradualidad"),
    @NamedQuery(name = "TbHistoricoLecturas.findByIdLecturaTipoCriticaT", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.idLecturaTipoCriticaT = :idLecturaTipoCriticaT"),
    @NamedQuery(name = "TbHistoricoLecturas.findByLecturaDiametroMenor", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.lecturaDiametroMenor = :lecturaDiametroMenor"),
    @NamedQuery(name = "TbHistoricoLecturas.findByLecturaFacturable", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.lecturaFacturable = :lecturaFacturable"),
    @NamedQuery(name = "TbHistoricoLecturas.findByEstadoLectura", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.estadoLectura = :estadoLectura"),
    @NamedQuery(name = "TbHistoricoLecturas.findByIdTipoLecturaT", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.idTipoLecturaT = :idTipoLecturaT"),
    @NamedQuery(name = "TbHistoricoLecturas.findByIdTipoImpedimentoT", query = "SELECT t FROM TbHistoricoLecturas t WHERE t.idTipoImpedimentoT = :idTipoImpedimentoT")})
public class TbHistoricoLecturas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_historico_lectura")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbHistoricoLecturas")
    @SequenceGenerator(name = "myGeneradorTbHistoricoLecturas", sequenceName = "se_corr_historico_lecturas", allocationSize = 1)
    private Long numHistoricoLectura;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "id_medidor")
    private String idMedidor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "lectura_diametro_mayor")
    private int lecturaDiametroMayor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "lectura_flag_criticada")
    private boolean lecturaFlagCriticada;
    @Size(max = 50)
    @Column(name = "lectura_levantamiento_critica")
    private String lecturaLevantamientoCritica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "lectura_flag_final")
    private boolean lecturaFlagFinal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_lectura")
    @Temporal(TemporalType.DATE)
    private Date fechaLectura;
    @Size(max = 4)
    @Column(name = "id_tipo_observacion_t")
    private String idTipoObservacionT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_aplica_gradualidad")
    private boolean flagAplicaGradualidad;
    @Size(max = 5)
    @Column(name = "id_lectura_tipo_critica_t")
    private String idLecturaTipoCriticaT;
    @Column(name = "lectura_diametro_menor")
    private Integer lecturaDiametroMenor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "lectura_facturable")
    private boolean lecturaFacturable;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado_lectura")
    private int estadoLectura;
    @Column(name = "id_origen_lectura")
    private int idOrigenLectura;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_lectura_t")
    private String idTipoLecturaT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_impedimento_t")
    private String idTipoImpedimentoT;
    @Column(name = "fecha_supervision_critica")
    @Temporal(TemporalType.DATE)
    private Date fechaSupervisionCritica;
    @Column(name = "lectura_supervision_critica")
    private Integer lecturaSupervisionCritica;
    @Column(name = "id_usuario_correccion_lectura")
    private String idUsuarioCorreccionLectura;
    @Column(name = "id_tipo_levantamiento_critica_t")
    private String idTipoLevantamientoCriticaT;
    @Column(name = "fecha_subida_lectura")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSubidaLectura;
    @Column(name = "latitud_medidor_predio")
    private String latitudMedidorPredio;
    @Column(name = "longitud_medidor_predio")
    private String longitudMedidorPredio;
    @Column(name = "lectura_criticada")
    private Integer lecturaCriticada;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumns({
        @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio"),
        @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes")})
    @ManyToOne(optional = false)
    private TbPeriodo tbPeriodo;
    //  @OneToMany(mappedBy = "tbHistoricoLecturas")
    //private Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection;

    public TbHistoricoLecturas() {
    }

    public TbHistoricoLecturas(Long numHistoricoLectura) {
        this.numHistoricoLectura = numHistoricoLectura;
    }

    public TbHistoricoLecturas(Long numHistoricoLectura, String idMedidor, int lecturaDiametroMayor, boolean lecturaFlagCriticada, boolean lecturaFlagFinal, Date fechaLectura, boolean flagAplicaGradualidad, boolean lecturaFacturable, int estadoLectura, String idTipoLecturaT, String idTipoImpedimentoT) {
        this.numHistoricoLectura = numHistoricoLectura;
        this.idMedidor = idMedidor;
        this.lecturaDiametroMayor = lecturaDiametroMayor;
        this.lecturaFlagCriticada = lecturaFlagCriticada;
        this.lecturaFlagFinal = lecturaFlagFinal;
        this.fechaLectura = fechaLectura;
        this.flagAplicaGradualidad = flagAplicaGradualidad;
        this.lecturaFacturable = lecturaFacturable;
        this.estadoLectura = estadoLectura;
        this.idTipoLecturaT = idTipoLecturaT;
        this.idTipoImpedimentoT = idTipoImpedimentoT;
    }

    public Long getNumHistoricoLectura() {
        return numHistoricoLectura;
    }

    public void setNumHistoricoLectura(Long numHistoricoLectura) {
        this.numHistoricoLectura = numHistoricoLectura;
    }

    public int getIdOrigenLectura() {
        return idOrigenLectura;
    }

    public void setIdOrigenLectura(int idOrigenLectura) {
        this.idOrigenLectura = idOrigenLectura;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public int getLecturaDiametroMayor() {
        return lecturaDiametroMayor;
    }

    public void setLecturaDiametroMayor(int lecturaDiametroMayor) {
        this.lecturaDiametroMayor = lecturaDiametroMayor;
    }

    public boolean getLecturaFlagCriticada() {
        return lecturaFlagCriticada;
    }

    public void setLecturaFlagCriticada(boolean lecturaFlagCriticada) {
        this.lecturaFlagCriticada = lecturaFlagCriticada;
    }

    public String getLecturaLevantamientoCritica() {
        return lecturaLevantamientoCritica;
    }

    public void setLecturaLevantamientoCritica(String lecturaLevantamientoCritica) {
        this.lecturaLevantamientoCritica = lecturaLevantamientoCritica;
    }

    public boolean getLecturaFlagFinal() {
        return lecturaFlagFinal;
    }

    public void setLecturaFlagFinal(boolean lecturaFlagFinal) {
        this.lecturaFlagFinal = lecturaFlagFinal;
    }

    public Date getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(Date fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public String getIdTipoObservacionT() {
        return idTipoObservacionT;
    }

    public void setIdTipoObservacionT(String idTipoObservacionT) {
        this.idTipoObservacionT = idTipoObservacionT;
    }

    public boolean getFlagAplicaGradualidad() {
        return flagAplicaGradualidad;
    }

    public void setFlagAplicaGradualidad(boolean flagAplicaGradualidad) {
        this.flagAplicaGradualidad = flagAplicaGradualidad;
    }

    public String getIdLecturaTipoCriticaT() {
        return idLecturaTipoCriticaT;
    }

    public void setIdLecturaTipoCriticaT(String idLecturaTipoCriticaT) {
        this.idLecturaTipoCriticaT = idLecturaTipoCriticaT;
    }

    public Integer getLecturaDiametroMenor() {
        return lecturaDiametroMenor;
    }

    public void setLecturaDiametroMenor(Integer lecturaDiametroMenor) {
        this.lecturaDiametroMenor = lecturaDiametroMenor;
    }

    public boolean getLecturaFacturable() {
        return lecturaFacturable;
    }

    public void setLecturaFacturable(boolean lecturaFacturable) {
        this.lecturaFacturable = lecturaFacturable;
    }

    public int getEstadoLectura() {
        return estadoLectura;
    }

    public void setEstadoLectura(int estadoLectura) {
        this.estadoLectura = estadoLectura;
    }

    public String getIdTipoLecturaT() {
        return idTipoLecturaT;
    }

    public void setIdTipoLecturaT(String idTipoLecturaT) {
        this.idTipoLecturaT = idTipoLecturaT;
    }

    public String getIdTipoImpedimentoT() {
        return idTipoImpedimentoT;
    }

    public void setIdTipoImpedimentoT(String idTipoImpedimentoT) {
        this.idTipoImpedimentoT = idTipoImpedimentoT;
    }
    public Date getFechaSupervisionCritica() {
        return fechaSupervisionCritica;
    }

    public void setFechaSupervisionCritica(Date fechaSupervisionCritica) {
        this.fechaSupervisionCritica = fechaSupervisionCritica;
    }

    public Integer getLecturaSupervisionCritica() {
        return lecturaSupervisionCritica;
    }

    public void setLecturaSupervisionCritica(Integer lecturaSupervisionCritica) {
        this.lecturaSupervisionCritica = lecturaSupervisionCritica;
    }

    public String getIdUsuarioCorreccionLectura() {
        return idUsuarioCorreccionLectura;
    }

    public void setIdUsuarioCorreccionLectura(String idUsuarioCorreccionLectura) {
        this.idUsuarioCorreccionLectura = idUsuarioCorreccionLectura;
    }
    
    public String getIdTipoLevantamientoCriticaT() {
        return idTipoLevantamientoCriticaT;
    }

    public void setIdTipoLevantamientoCriticaT(String idTipoLevantamientoCriticaT) {
        this.idTipoLevantamientoCriticaT = idTipoLevantamientoCriticaT;
    }
    
    public Date getFechaSubidaLectura() {
        return fechaSubidaLectura;
    }

    public void setFechaSubidaLectura(Date fechaSubidaLectura) {
        this.fechaSubidaLectura = fechaSubidaLectura;
    }
    
    public String getLatitudMedidorPredio() {
        return latitudMedidorPredio;
    }

    public void setLatitudMedidorPredio(String latitudMedidorPredio) {
        this.latitudMedidorPredio = latitudMedidorPredio;
    }

    public String getLongitudMedidorPredio() {
        return longitudMedidorPredio;
    }

    public void setLongitudMedidorPredio(String longitudMedidorPredio) {
        this.longitudMedidorPredio = longitudMedidorPredio;
    }
    
    public Integer getLecturaCriticada() {
        return lecturaCriticada;
    }

    public void setLecturaCriticada(Integer lecturaCriticada) {
        this.lecturaCriticada = lecturaCriticada;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbPeriodo getTbPeriodo() {
        return tbPeriodo;
    }

    public void setTbPeriodo(TbPeriodo tbPeriodo) {
        this.tbPeriodo = tbPeriodo;
    }
    /*
    @XmlTransient
    public Collection<TbHistoricoConsumos> getTbHistoricoConsumosCollection() {
    return tbHistoricoConsumosCollection;
    }
    
    public void setTbHistoricoConsumosCollection(Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection) {
    this.tbHistoricoConsumosCollection = tbHistoricoConsumosCollection;
    }*/

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numHistoricoLectura != null ? numHistoricoLectura.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoLecturas)) {
            return false;
        }
        TbHistoricoLecturas other = (TbHistoricoLecturas) object;
        if ((this.numHistoricoLectura == null && other.numHistoricoLectura != null) || (this.numHistoricoLectura != null && !this.numHistoricoLectura.equals(other.numHistoricoLectura))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "d.TbHistoricoLecturas[ numHistoricoLectura=" + numHistoricoLectura + " ]";
    }
}
