/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_cronograma_facturacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCronogramaFacturacion.findAll", query = "SELECT t FROM TbCronogramaFacturacion t"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByAnio", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.tbCronogramaFacturacionPK.anio = :anio"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByMes", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.tbCronogramaFacturacionPK.mes = :mes"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByProvincia", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.tbCronogramaFacturacionPK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByDistrito", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.tbCronogramaFacturacionPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByCiclo", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.tbCronogramaFacturacionPK.ciclo = :ciclo"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByFechaInicioTomaLecturas", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.fechaInicioTomaLecturas = :fechaInicioTomaLecturas"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByFechaFinTomaLecturas", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.fechaFinTomaLecturas = :fechaFinTomaLecturas"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByFechaFacturacion", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.fechaFacturacion = :fechaFacturacion"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByFechaInicioCortes", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.fechaInicioCortes = :fechaInicioCortes"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByFechaFinCortes", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.fechaFinCortes = :fechaFinCortes"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByFechaAcuerdo", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.fechaAcuerdo = :fechaAcuerdo"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByFlagPendiente", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.flagPendiente = :flagPendiente"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByFechaVencimientoRecibos", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.fechaVencimientoRecibos = :fechaVencimientoRecibos"),
    @NamedQuery(name = "TbCronogramaFacturacion.findByFechaVencimientoRecibosConvenio", query = "SELECT t FROM TbCronogramaFacturacion t WHERE t.fechaVencimientoRecibosConvenio = :fechaVencimientoRecibosConvenio")})
public class TbCronogramaFacturacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbCronogramaFacturacionPK tbCronogramaFacturacionPK;
    @Basic(optional = false)
    @Column(name = "fecha_inicio_toma_lecturas")
    @Temporal(TemporalType.DATE)
    private Date fechaInicioTomaLecturas;
    @Basic(optional = false)
    @Column(name = "fecha_fin_toma_lecturas")
    @Temporal(TemporalType.DATE)
    private Date fechaFinTomaLecturas;
    @Basic(optional = false)
    @Column(name = "fecha_facturacion")
    @Temporal(TemporalType.DATE)
    private Date fechaFacturacion;
    @Basic(optional = false)
    @Column(name = "fecha_inicio_cortes")
    @Temporal(TemporalType.DATE)
    private Date fechaInicioCortes;
    @Basic(optional = false)
    @Column(name = "fecha_fin_cortes")
    @Temporal(TemporalType.DATE)
    private Date fechaFinCortes;
    @Basic(optional = false)
    @Column(name = "fecha_inicio_ciclo")
    @Temporal(TemporalType.DATE)
    private Date fechaInicioCiclo;
    @Basic(optional = false)
    @Column(name = "fecha_fin_ciclo")
    @Temporal(TemporalType.DATE)
    private Date fechaFinCiclo;
    @Basic(optional = false)
    @Column(name = "fecha_acuerdo")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAcuerdo;
    @Basic(optional = false)
    @Column(name = "flag_pendiente")
    private boolean flagPendiente;
    @Basic(optional = false)
    @Column(name = "fecha_vencimiento_recibos")
    @Temporal(TemporalType.DATE)
    private Date fechaVencimientoRecibos;
    @Basic(optional = false)
    @Column(name = "fecha_vencimiento_recibos_convenio")
    @Temporal(TemporalType.DATE)
    private Date fechaVencimientoRecibosConvenio;//Guardara la fecha de vencimiento de los recibos de 02 meses
    @Basic(optional = false)
    @Column(name = "fecha_inicio_emision_recibos")
    @Temporal(TemporalType.DATE)
    private Date fechaInicioEmisionRecibos;
    @Basic(optional = false)
    @Column(name = "fecha_fin_emision_recibos")
    @Temporal(TemporalType.DATE)
    private Date fechaFinEmisionRecibos;
    @Column(name = "fecha_calculo_interes")
    @Temporal(TemporalType.DATE)
    private Date fechaCalculoInteres;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;

    public TbCronogramaFacturacion() {
    }

    public TbCronogramaFacturacion(TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        this.tbCronogramaFacturacionPK = tbCronogramaFacturacionPK;
    }

    public TbCronogramaFacturacion(TbCronogramaFacturacionPK tbCronogramaFacturacionPK, Date fechaInicioTomaLecturas, Date fechaFinTomaLecturas, Date fechaFacturacion, Date fechaInicioCortes, Date fechaFinCortes, Date fechaAcuerdo, Date fechaInicioCiclo, Date fechaFinCiclo, boolean flagPendiente, Date fechaVencimientoRecibos, Date fechaVencimientoRecibosConvenio) {
        this.tbCronogramaFacturacionPK = tbCronogramaFacturacionPK;
        this.fechaInicioTomaLecturas = fechaInicioTomaLecturas;
        this.fechaFinTomaLecturas = fechaFinTomaLecturas;
        this.fechaFacturacion = fechaFacturacion;
        this.fechaInicioCortes = fechaInicioCortes;
        this.fechaFinCortes = fechaFinCortes;
        this.fechaAcuerdo = fechaAcuerdo;
        this.fechaInicioCiclo = fechaInicioCiclo;
        this.fechaFinCiclo = fechaFinCiclo;
        this.flagPendiente = flagPendiente;
        this.fechaVencimientoRecibos = fechaVencimientoRecibos;
        this.fechaVencimientoRecibosConvenio = fechaVencimientoRecibosConvenio;
    }

    public Date getFechaFinEmisionRecibos() {
        return fechaFinEmisionRecibos;
    }

    public void setFechaFinEmisionRecibos(Date fechaFinEmisionRecibos) {
        this.fechaFinEmisionRecibos = fechaFinEmisionRecibos;
    }

    public Date getFechaInicioEmisionRecibos() {
        return fechaInicioEmisionRecibos;
    }

    public void setFechaInicioEmisionRecibos(Date fechaInicioEmisionRecibos) {
        this.fechaInicioEmisionRecibos = fechaInicioEmisionRecibos;
    }

    public TbCronogramaFacturacion(int anio, int mes, int idProvincia, int idDistrito, int ciclo) {
        this.tbCronogramaFacturacionPK = new TbCronogramaFacturacionPK(anio, mes, idProvincia, idDistrito, ciclo);
    }

    public TbCronogramaFacturacionPK getTbCronogramaFacturacionPK() {
        return tbCronogramaFacturacionPK;
    }

    public void setTbCronogramaFacturacionPK(TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        this.tbCronogramaFacturacionPK = tbCronogramaFacturacionPK;
    }

    public Date getFechaInicioTomaLecturas() {
        return fechaInicioTomaLecturas;
    }

    public void setFechaInicioTomaLecturas(Date fechaInicioTomaLecturas) {
        this.fechaInicioTomaLecturas = fechaInicioTomaLecturas;
    }

    public Date getFechaFinTomaLecturas() {
        return fechaFinTomaLecturas;
    }

    public void setFechaFinTomaLecturas(Date fechaFinTomaLecturas) {
        this.fechaFinTomaLecturas = fechaFinTomaLecturas;
    }

    public Date getFechaFacturacion() {
        return fechaFacturacion;
    }

    public void setFechaFacturacion(Date fechaFacturacion) {
        this.fechaFacturacion = fechaFacturacion;
    }

    public Date getFechaInicioCortes() {
        return fechaInicioCortes;
    }

    public void setFechaInicioCortes(Date fechaInicioCortes) {
        this.fechaInicioCortes = fechaInicioCortes;
    }

    public Date getFechaFinCortes() {
        return fechaFinCortes;
    }

    public void setFechaFinCortes(Date fechaFinCortes) {
        this.fechaFinCortes = fechaFinCortes;
    }

    public Date getFechaAcuerdo() {
        return fechaAcuerdo;
    }

    public void setFechaAcuerdo(Date fechaAcuerdo) {
        this.fechaAcuerdo = fechaAcuerdo;
    }

    public Date getFechaFinCiclo() {
        return fechaFinCiclo;
    }

    public void setFechaFinCiclo(Date fechaFinCiclo) {
        this.fechaFinCiclo = fechaFinCiclo;
    }

    public Date getFechaInicioCiclo() {
        return fechaInicioCiclo;
    }

    public void setFechaInicioCiclo(Date fechaInicioCiclo) {
        this.fechaInicioCiclo = fechaInicioCiclo;
    }

    public Date getFechaVencimientoRecibos() {
        return fechaVencimientoRecibos;
    }

    public void setFechaVencimientoRecibos(Date fechaVencimientoRecibos) {
        this.fechaVencimientoRecibos = fechaVencimientoRecibos;
    }

    public Date getFechaVencimientoRecibosConvenio() {
        return fechaVencimientoRecibosConvenio;
    }

    public void setFechaVencimientoRecibosConvenio(Date fechaVencimientoRecibosConvenio) {
        this.fechaVencimientoRecibosConvenio = fechaVencimientoRecibosConvenio;
    }

    public boolean isFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }
    
    public Date getFechaCalculoInteres() {
        return fechaCalculoInteres;
    }

    public void setFechaCalculoInteres(Date fechaCalculoInteres) {
        this.fechaCalculoInteres = fechaCalculoInteres;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbCronogramaFacturacionPK != null ? tbCronogramaFacturacionPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCronogramaFacturacion)) {
            return false;
        }
        TbCronogramaFacturacion other = (TbCronogramaFacturacion) object;
        if ((this.tbCronogramaFacturacionPK == null && other.tbCronogramaFacturacionPK != null) || (this.tbCronogramaFacturacionPK != null && !this.tbCronogramaFacturacionPK.equals(other.tbCronogramaFacturacionPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "javaapplication6.TbCronogramaFacturacion[ tbCronogramaFacturacionPK=" + tbCronogramaFacturacionPK + " ]";
    }
}
