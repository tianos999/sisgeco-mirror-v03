package pojo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_historico_lecturas")
public class HistoricoLecturas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "num_historico_lecturas")
    private Long numHistoricoLecturas;

    @Column(name = "num_inscripcion")
    private Long numInscripcion;

    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;

    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;

    @Column(name = "id_medidor")
    private String idMedidor;

    @Column(name = "lectura_diametro_mayor")
    private int lecturaDiametroMayor;

    @Column(name = "lectura_flag_criticada")
    private boolean lecturaFlagCriticada;

    @Column(name = "lectura_levantamiento_critica")
    private String lecturaLevantamientoCritica;

    @Column(name = "lectura_flag_final")
    private boolean lecturaFlagFinal;

    @Column(name = "fecha_lectura")
    private Date fechaLectura;

    @Column(name = "id_tipo_observacion_t")
    private int idTipoObservacionT;

    @Column(name = "flag_aplica_gradualidad")
    private boolean flagAplicaGradualidad;

    @Column(name = "id_lectura_tipo_criticada_t")
    private int idLecturaTipoCriticadaT;

    @Column(name = "lectura_diametro_menor")
    private int lecturaDiametroMenor;

    @Column(name = "lectura_facturable")
    private boolean lecturaFacturable;

    @Column(name = "estado_lectura")
    private int estadoLectura;

    @Column(name = "id_tipo_lectura")
    private int idTipoLectura;

    @Column(name = "id_tipo_impedimiento")
    private int idTipoImpedimiento;

    @Column(name = "id_origen_lectura")
    private int idOrigenLectura;

    @Column(name = "fecha_supervision_critica")
    private Date fechaSupervisionCritica;

    @Column(name = "lectura_supervision_critica")
    private Date lecturaSupervisionCritica;

    @Column(name = "id_usuario_correcion_lectura")
    private int idUsuarioCorrecionLectura;

    @Column(name = "id_tipo_levantamiento_critica_t")
    private int idTipoLevantamientoCriticaT;

    @Column(name = "fecha_subida_lectura")
    private Date fechaSubidaLectura;

    @Column(name = "latitud_medidor_predio")
    private String latitudMedidorPredio;

    @Column(name = "longitud_medidor_predio")
    private String longitudMedidorPredio;

    @Column(name = "lectura_criticada")
    private int lecturaCriticada;


}