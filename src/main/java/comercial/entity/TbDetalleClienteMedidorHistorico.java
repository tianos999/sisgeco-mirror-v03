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
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_detalle_cliente_medidor_historico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findAll", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByNumDetalle", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.numDetalle = :numDetalle"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByNumInscripcion", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.numInscripcion = :numInscripcion order by t.numDetalle desc"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByIdMedidor", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findUltMovimientoByIdMedidor", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.idMedidor = :idMedidor order by t.numDetalle desc"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByIdProvincia", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByIdDistrito", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByFechaInstalacion", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.fechaInstalacion = :fechaInstalacion"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByLecturaInicial", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.lecturaInicial = :lecturaInicial"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByIdUbicacionMedidorT", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.idUbicacionMedidorT = :idUbicacionMedidorT"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByIdMotivoT", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.idMotivoT = :idMotivoT"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByIdTipoMovT", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.idTipoMovT = :idTipoMovT"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByFechaProceso", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.fechaProceso = :fechaProceso"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByFlagDefinitivo", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.flagDefinitivo = :flagDefinitivo"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByUsuario", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.usuario = :usuario"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByRutaLectura", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.rutaLectura = :rutaLectura"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByFlagPunteroGirando", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.flagPunteroGirando = :flagPunteroGirando"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByFlagPrecintoSeguridad", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.flagPrecintoSeguridad = :flagPrecintoSeguridad"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByFlagVisorImposibilidadLectura", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.flagVisorImposibilidadLectura = :flagVisorImposibilidadLectura"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByIdTipoCajaT", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.idTipoCajaT = :idTipoCajaT"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByObservaciones", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbDetalleClienteMedidorHistorico.findByIdEstadoCajaMedidorT", query = "SELECT t FROM TbDetalleClienteMedidorHistorico t WHERE t.idEstadoCajaMedidorT = :idEstadoCajaMedidorT")})
public class TbDetalleClienteMedidorHistorico implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_detalle")
    private Integer numDetalle;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_medidor")
    private String idMedidor;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Column(name = "fecha_instalacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInstalacion;
    @Column(name = "lectura_inicial")
    private Integer lecturaInicial;
    @Column(name = "id_ubicacion_medidor_t")
    private String idUbicacionMedidorT;
    @Column(name = "id_motivo_t")
    private String idMotivoT;
    @Column(name = "id_tipo_mov_t")
    private String idTipoMovT;
    @Column(name = "fecha_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProceso;
    @Basic(optional = false)
    @Column(name = "flag_definitivo")
    private boolean flagDefinitivo;
    @Column(name = "usuario")
    private String usuario;
    @Column(name = "ruta_lectura")
    private Integer rutaLectura;
    @Basic(optional = false)
    @Column(name = "flag_puntero_girando")
    private boolean flagPunteroGirando;
    @Basic(optional = false)
    @Column(name = "flag_precinto_seguridad")
    private boolean flagPrecintoSeguridad;
    @Basic(optional = false)
    @Column(name = "flag_visor_imposibilidad_lectura")
    private boolean flagVisorImposibilidadLectura;
    @Basic(optional = false)
    @Column(name = "id_tipo_caja_t")
    private String idTipoCajaT;
    @Basic(optional = false)
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "id_estado_caja_medidor_t")
    private String idEstadoCajaMedidorT;
    @JoinColumn(name = "num_detalle", referencedColumnName = "num_detalle", insertable = false, updatable = false)
    @OneToOne(fetch= FetchType.LAZY,optional = false)
    private TbClienteMedidorHistorico tbClienteMedidorHistorico;

    public TbDetalleClienteMedidorHistorico() {
    }

    public TbDetalleClienteMedidorHistorico(Integer numDetalle) {
        this.numDetalle = numDetalle;
    }

    public TbDetalleClienteMedidorHistorico(Integer numDetalle, long numInscripcion, String idMedidor, int idProvincia, int idDistrito, boolean flagDefinitivo, boolean flagPunteroGirando, boolean flagPrecintoSeguridad, boolean flagVisorImposibilidadLectura, String idTipoCajaT, String observaciones) {
        this.numDetalle = numDetalle;
        this.numInscripcion = numInscripcion;
        this.idMedidor = idMedidor;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.flagDefinitivo = flagDefinitivo;
        this.flagPunteroGirando = flagPunteroGirando;
        this.flagPrecintoSeguridad = flagPrecintoSeguridad;
        this.flagVisorImposibilidadLectura = flagVisorImposibilidadLectura;
        this.idTipoCajaT = idTipoCajaT;
        this.observaciones = observaciones;
    }

    public Integer getNumDetalle() {
        return numDetalle;
    }

    public void setNumDetalle(Integer numDetalle) {
        this.numDetalle = numDetalle;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Date getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(Date fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public Integer getLecturaInicial() {
        return lecturaInicial;
    }

    public void setLecturaInicial(Integer lecturaInicial) {
        this.lecturaInicial = lecturaInicial;
    }

    public String getIdUbicacionMedidorT() {
        return idUbicacionMedidorT;
    }

    public void setIdUbicacionMedidorT(String idUbicacionMedidorT) {
        this.idUbicacionMedidorT = idUbicacionMedidorT;
    }

    public String getIdMotivoT() {
        return idMotivoT;
    }

    public void setIdMotivoT(String idMotivoT) {
        this.idMotivoT = idMotivoT;
    }

    public String getIdTipoMovT() {
        return idTipoMovT;
    }

    public void setIdTipoMovT(String idTipoMovT) {
        this.idTipoMovT = idTipoMovT;
    }

    public Date getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(Date fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public boolean getFlagDefinitivo() {
        return flagDefinitivo;
    }

    public void setFlagDefinitivo(boolean flagDefinitivo) {
        this.flagDefinitivo = flagDefinitivo;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Integer getRutaLectura() {
        return rutaLectura;
    }

    public void setRutaLectura(Integer rutaLectura) {
        this.rutaLectura = rutaLectura;
    }

    public boolean getFlagPunteroGirando() {
        return flagPunteroGirando;
    }

    public void setFlagPunteroGirando(boolean flagPunteroGirando) {
        this.flagPunteroGirando = flagPunteroGirando;
    }

    public boolean getFlagPrecintoSeguridad() {
        return flagPrecintoSeguridad;
    }

    public void setFlagPrecintoSeguridad(boolean flagPrecintoSeguridad) {
        this.flagPrecintoSeguridad = flagPrecintoSeguridad;
    }

    public boolean getFlagVisorImposibilidadLectura() {
        return flagVisorImposibilidadLectura;
    }

    public void setFlagVisorImposibilidadLectura(boolean flagVisorImposibilidadLectura) {
        this.flagVisorImposibilidadLectura = flagVisorImposibilidadLectura;
    }

    public String getIdTipoCajaT() {
        return idTipoCajaT;
    }

    public void setIdTipoCajaT(String idTipoCajaT) {
        this.idTipoCajaT = idTipoCajaT;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getIdEstadoCajaMedidorT() {
        return idEstadoCajaMedidorT;
    }

    public void setIdEstadoCajaMedidorT(String idEstadoCajaMedidorT) {
        this.idEstadoCajaMedidorT = idEstadoCajaMedidorT;
    }

    public TbClienteMedidorHistorico getTbClienteMedidorHistorico() {
        return tbClienteMedidorHistorico;
    }

    public void setTbClienteMedidorHistorico(TbClienteMedidorHistorico tbClienteMedidorHistorico) {
        this.tbClienteMedidorHistorico = tbClienteMedidorHistorico;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numDetalle != null ? numDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDetalleClienteMedidorHistorico)) {
            return false;
        }
        TbDetalleClienteMedidorHistorico other = (TbDetalleClienteMedidorHistorico) object;
        if ((this.numDetalle == null && other.numDetalle != null) || (this.numDetalle != null && !this.numDetalle.equals(other.numDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbDetalleClienteMedidorHistorico[ numDetalle=" + numDetalle + " ]";
    }
    
}
