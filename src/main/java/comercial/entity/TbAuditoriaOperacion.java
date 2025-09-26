package comercial.entity;


import java.io.Serializable;
import java.sql.Timestamp;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "tb_auditoria_operaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAuditoriaOperaciones.findAll", query = "SELECT t FROM TbAuditoriaOperacion t"),
    @NamedQuery(name = "TbAuditoriaOperaciones.findByIdAuditoria", query = "SELECT t FROM TbAuditoriaOperacion t WHERE t.idAuditoria = :idAuditoria"),
    @NamedQuery(name = "TbAuditoriaOperaciones.findByIdUsuario", query = "SELECT t FROM TbAuditoriaOperacion t WHERE t.idUsuario = :idUsuario")
})
public class TbAuditoriaOperacion implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "auditoria_seq")
    @SequenceGenerator(name = "auditoria_seq", sequenceName = "se_auditoria_operaciones_id", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_auditoria")
    private Long idAuditoria;


    @Basic(optional = false)
    @Column(name = "id_registro")
    private String idRegistro;

    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;

    @Column(name = "cuenta_corriente")
    private String cuentaCorriente;

    @Basic(optional = false)
    @Column(name = "operacion")
    private String operacion;

    @Basic(optional = false)
    @Column(name = "fecha_ingreso")
    private Timestamp fechaIngreso;

    @Basic(optional = false)
    @Column(name = "hora_ingreso")
    private String horaIngreso;

    @Column(name = "fecha_salida")
    private Timestamp fechaSalida;

    @Column(name = "hora_salida")
    private String horaSalida;

    @Column(name = "id_equipo")
    private String idEquipo;

    @Column(name = "mac_dispositivo")
    private String macDispositivo;

    @Column(name = "detalle")
    private String detalle;

    @Basic(optional = false)
    @Column(name = "usuario_registro")
    private String usuarioRegistro;

    @Basic(optional = false)
    @Column(name = "fecha_registro")
    private Timestamp fechaRegistro;

    @Column(name = "usuario_actualizacion")
    private String usuarioActualizacion;

    @Column(name = "fecha_actualizacion")
    private Timestamp fechaActualizacion;

    // Getters y Setters

    public Long getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(Long idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public String getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(String idRegistro) {
        this.idRegistro = idRegistro;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getCuentaCorriente() {
        return cuentaCorriente;
    }

    public void setCuentaCorriente(String cuentaCorriente) {
        this.cuentaCorriente = cuentaCorriente;
    }

    public String getOperacion() {
        return operacion;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public Timestamp getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Timestamp fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getHoraIngreso() {
        return horaIngreso;
    }

    public void setHoraIngreso(String horaIngreso) {
        this.horaIngreso = horaIngreso;
    }

    public Timestamp getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(Timestamp fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(String idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getMacDispositivo() {
        return macDispositivo;
    }

    public void setMacDispositivo(String macDispositivo) {
        this.macDispositivo = macDispositivo;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
    }

    public Timestamp getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Timestamp fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public Timestamp getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Timestamp fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}