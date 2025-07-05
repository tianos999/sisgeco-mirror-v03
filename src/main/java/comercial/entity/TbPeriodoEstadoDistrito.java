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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_periodo_estado_distrito")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findAll", query = "SELECT t FROM TbPeriodoEstadoDistrito t"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdPeriodoAnio", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.tbPeriodoEstadoDistritoPK.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdPeriodoMes", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.tbPeriodoEstadoDistritoPK.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdProvinciaCiclo", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.tbPeriodoEstadoDistritoPK.idProvinciaCiclo = :idProvinciaCiclo"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdDistritoCiclo", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.tbPeriodoEstadoDistritoPK.idDistritoCiclo = :idDistritoCiclo"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdCiclo", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.tbPeriodoEstadoDistritoPK.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByFlagIniciado", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.flagIniciado = :flagIniciado"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByFlagTerminado", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.flagTerminado = :flagTerminado"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdEstadoTomaLecturas", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.idEstadoTomaLecturas = :idEstadoTomaLecturas"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdEstadoConsumos", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.idEstadoConsumos = :idEstadoConsumos"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdEstadoPrefacturacion", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.idEstadoPrefacturacion = :idEstadoPrefacturacion"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdEstadoFacturacion", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.idEstadoFacturacion = :idEstadoFacturacion"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByIdEstadoCortes", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.idEstadoCortes = :idEstadoCortes"),
    @NamedQuery(name = "TbPeriodoEstadoDistrito.findByMesAnioProvinciaIdEstadoFacturacion", query = "SELECT t FROM TbPeriodoEstadoDistrito t WHERE t.tbPeriodoEstadoDistritoPK.idPeriodoMes = :idPeriodoMes and t.tbPeriodoEstadoDistritoPK.idPeriodoAnio = :idPeriodoAnio and t.tbPeriodoEstadoDistritoPK.idProvinciaCiclo = :idProvinciaCiclo and t.idEstadoFacturacion = :idEstadoFacturacion")   
})
public class TbPeriodoEstadoDistrito implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbPeriodoEstadoDistritoPK tbPeriodoEstadoDistritoPK;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_iniciado")
    private boolean flagIniciado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_terminado")
    private boolean flagTerminado;
    @Column(name = "id_estado_toma_lecturas")
    private Integer idEstadoTomaLecturas;
    @Column(name = "id_estado_consumos")
    private Integer idEstadoConsumos;
    @Column(name = "id_estado_prefacturacion")
    private Integer idEstadoPrefacturacion;
    @Column(name = "id_estado_facturacion")
    private Integer idEstadoFacturacion;
    @Column(name = "id_estado_cortes")
    private Integer idEstadoCortes;
    @Column(name = "porcentaje_avance_proceso")
    private Integer porcentajeAvanceProceso;
    @Column(name = "fecha_generacion_consumos")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracionConsumos;
    @Column(name = "fecha_generacion_prefacturacion")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracionPrefacturacion;
    @Column(name = "fecha_generacion_facturacion")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracionFacturacion;
    @Column(name = "fecha_generacion_preconsumos")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracionPreconsumos;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumns({
        @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio", insertable = false, updatable = false),
        @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes", insertable = false, updatable = false)})
    @ManyToOne(optional = false)
    private TbPeriodo tbPeriodo;

    public TbPeriodoEstadoDistrito() {
    }

    public TbPeriodoEstadoDistrito(TbPeriodoEstadoDistritoPK tbPeriodoEstadoDistritoPK) {
        this.tbPeriodoEstadoDistritoPK = tbPeriodoEstadoDistritoPK;
    }

    public TbPeriodoEstadoDistrito(TbPeriodoEstadoDistritoPK tbPeriodoEstadoDistritoPK, boolean flagIniciado, boolean flagTerminado) {
        this.tbPeriodoEstadoDistritoPK = tbPeriodoEstadoDistritoPK;
        this.flagIniciado = flagIniciado;
        this.flagTerminado = flagTerminado;
    }

    public Integer getPorcentajeAvanceProceso() {
        return porcentajeAvanceProceso;
    }

    public void setPorcentajeAvanceProceso(Integer porcentajeAvanceProceso) {
        this.porcentajeAvanceProceso = porcentajeAvanceProceso;
    }
    
    public Date getFechaGeneracionConsumos() {
        return fechaGeneracionConsumos;
    }

    public void setFechaGeneracionConsumos(Date fechaGeneracionConsumos) {
        this.fechaGeneracionConsumos = fechaGeneracionConsumos;
    }

    public Date getFechaGeneracionPrefacturacion() {
        return fechaGeneracionPrefacturacion;
    }

    public void setFechaGeneracionPrefacturacion(Date fechaGeneracionPrefacturacion) {
        this.fechaGeneracionPrefacturacion = fechaGeneracionPrefacturacion;
    }
    
    public Date getFechaGeneracionFacturacion() {
        return fechaGeneracionFacturacion;
    }

    public void setFechaGeneracionFacturacion(Date fechaGeneracionFacturacion) {
        this.fechaGeneracionFacturacion = fechaGeneracionFacturacion;
    }
    
    public Date getFechaGeneracionPreconsumos() {
        return fechaGeneracionPreconsumos;
    }

    public void setFechaGeneracionPreconsumos(Date fechaGeneracionPreconsumos) {
        this.fechaGeneracionPreconsumos = fechaGeneracionPreconsumos;
    }
    
    public TbPeriodoEstadoDistrito(int idPeriodoAnio, int idPeriodoMes, int idProvinciaCiclo, int idDistritoCiclo, int idCiclo) {
        this.tbPeriodoEstadoDistritoPK = new TbPeriodoEstadoDistritoPK(idPeriodoAnio, idPeriodoMes, idProvinciaCiclo, idDistritoCiclo, idCiclo);
    }

    public TbPeriodoEstadoDistritoPK getTbPeriodoEstadoDistritoPK() {
        return tbPeriodoEstadoDistritoPK;
    }

    public void setTbPeriodoEstadoDistritoPK(TbPeriodoEstadoDistritoPK tbPeriodoEstadoDistritoPK) {
        this.tbPeriodoEstadoDistritoPK = tbPeriodoEstadoDistritoPK;
    }

    public boolean getFlagIniciado() {
        return flagIniciado;
    }

    public void setFlagIniciado(boolean flagIniciado) {
        this.flagIniciado = flagIniciado;
    }

    public boolean getFlagTerminado() {
        return flagTerminado;
    }

    public void setFlagTerminado(boolean flagTerminado) {
        this.flagTerminado = flagTerminado;
    }

    public Integer getIdEstadoTomaLecturas() {
        return idEstadoTomaLecturas;
    }

    public void setIdEstadoTomaLecturas(Integer idEstadoTomaLecturas) {
        this.idEstadoTomaLecturas = idEstadoTomaLecturas;
    }

    public Integer getIdEstadoConsumos() {
        return idEstadoConsumos;
    }

    public void setIdEstadoConsumos(Integer idEstadoConsumos) {
        this.idEstadoConsumos = idEstadoConsumos;
    }

    public Integer getIdEstadoPrefacturacion() {
        return idEstadoPrefacturacion;
    }

    public void setIdEstadoPrefacturacion(Integer idEstadoPrefacturacion) {
        this.idEstadoPrefacturacion = idEstadoPrefacturacion;
    }

    public Integer getIdEstadoFacturacion() {
        return idEstadoFacturacion;
    }

    public void setIdEstadoFacturacion(Integer idEstadoFacturacion) {
        this.idEstadoFacturacion = idEstadoFacturacion;
    }

    public Integer getIdEstadoCortes() {
        return idEstadoCortes;
    }

    public void setIdEstadoCortes(Integer idEstadoCortes) {
        this.idEstadoCortes = idEstadoCortes;
    }
    
    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }
    
    public TbPeriodo getTbPeriodo() {
        return tbPeriodo;
    }

    public void setTbPeriodo(TbPeriodo tbPeriodo) {
        this.tbPeriodo = tbPeriodo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbPeriodoEstadoDistritoPK != null ? tbPeriodoEstadoDistritoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPeriodoEstadoDistrito)) {
            return false;
        }
        TbPeriodoEstadoDistrito other = (TbPeriodoEstadoDistrito) object;
        if ((this.tbPeriodoEstadoDistritoPK == null && other.tbPeriodoEstadoDistritoPK != null) || (this.tbPeriodoEstadoDistritoPK != null && !this.tbPeriodoEstadoDistritoPK.equals(other.tbPeriodoEstadoDistritoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "d.TbPeriodoEstadoDistrito[ tbPeriodoEstadoDistritoPK=" + tbPeriodoEstadoDistritoPK + " ]";
    }
    
}
