/*
 * To change this license header, choose License Headers in Project Properties. To change this
 * template file, choose Tools | Templates and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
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
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_periodo_estado_distrito_simulador_facturacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPeriodoEstadoDistritoSimuladorFacturacion.findAll",
        query = "SELECT t FROM TbPeriodoEstadoDistritoSimuladorFacturacion t"),
    @NamedQuery(name = "TbPeriodoEstadoDistritoSimuladorFacturacion.findByIdPeriodoAnio",
        query = "SELECT t FROM TbPeriodoEstadoDistritoSimuladorFacturacion t WHERE t.tbPeriodoEstadoDistritoSimuladorFacturacionPK.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbPeriodoEstadoDistritoSimuladorFacturacion.findByIdPeriodoMes",
        query = "SELECT t FROM TbPeriodoEstadoDistritoSimuladorFacturacion t WHERE t.tbPeriodoEstadoDistritoSimuladorFacturacionPK.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbPeriodoEstadoDistritoSimuladorFacturacion.findByIdProvinciaCiclo",
        query = "SELECT t FROM TbPeriodoEstadoDistritoSimuladorFacturacion t WHERE t.tbPeriodoEstadoDistritoSimuladorFacturacionPK.idProvinciaCiclo = :idProvinciaCiclo"),
    @NamedQuery(name = "TbPeriodoEstadoDistritoSimuladorFacturacion.findByIdDistritoCiclo",
        query = "SELECT t FROM TbPeriodoEstadoDistritoSimuladorFacturacion t WHERE t.tbPeriodoEstadoDistritoSimuladorFacturacionPK.idDistritoCiclo = :idDistritoCiclo"),
    @NamedQuery(
        name = "TbPeriodoEstadoDistritoSimuladorFacturacion.findByIdEstadoSimulacionFacturacion",
        query = "SELECT t FROM TbPeriodoEstadoDistritoSimuladorFacturacion t WHERE t.idEstadoSimulacionFacturacion = :idEstadoSimulacionFacturacion"),
    @NamedQuery(name = "TbPeriodoEstadoDistritoSimuladorFacturacion.findByPorcentajeAvanceProceso",
        query = "SELECT t FROM TbPeriodoEstadoDistritoSimuladorFacturacion t WHERE t.porcentajeAvanceProceso = :porcentajeAvanceProceso"),
    @NamedQuery(
        name = "TbPeriodoEstadoDistritoSimuladorFacturacion.findByFechaGeneracionSimulacionFacturacion",
        query = "SELECT t FROM TbPeriodoEstadoDistritoSimuladorFacturacion t WHERE t.fechaGeneracionSimulacionFacturacion = :fechaGeneracionSimulacionFacturacion")})
public class TbPeriodoEstadoDistritoSimuladorFacturacion implements Serializable {

  private static final long serialVersionUID = 1L;
  @EmbeddedId
  protected TbPeriodoEstadoDistritoSimuladorFacturacionPK tbPeriodoEstadoDistritoSimuladorFacturacionPK;
  @Column(name = "id_estado_simulacion_facturacion")
  private Integer idEstadoSimulacionFacturacion;
  @Column(name = "porcentaje_avance_proceso")
  private Integer porcentajeAvanceProceso;
  @Column(name = "fecha_generacion_simulacion_facturacion")
  @Temporal(TemporalType.DATE)
  private Date fechaGeneracionSimulacionFacturacion;
  @JoinColumns({
      @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio",
          insertable = false, updatable = false),
      @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes",
          insertable = false, updatable = false)})
  @ManyToOne(optional = false)
  private TbPeriodo tbPeriodo;

  public TbPeriodoEstadoDistritoSimuladorFacturacion() {}

  public TbPeriodoEstadoDistritoSimuladorFacturacion(
      TbPeriodoEstadoDistritoSimuladorFacturacionPK tbPeriodoEstadoDistritoSimuladorFacturacionPK) {
    this.tbPeriodoEstadoDistritoSimuladorFacturacionPK =
        tbPeriodoEstadoDistritoSimuladorFacturacionPK;
  }

  public TbPeriodoEstadoDistritoSimuladorFacturacion(int idPeriodoAnio, int idPeriodoMes,
      int idProvinciaCiclo, int idDistritoCiclo) {
    this.tbPeriodoEstadoDistritoSimuladorFacturacionPK =
        new TbPeriodoEstadoDistritoSimuladorFacturacionPK(idPeriodoAnio, idPeriodoMes,
            idProvinciaCiclo, idDistritoCiclo);
  }

  public TbPeriodoEstadoDistritoSimuladorFacturacionPK getTbPeriodoEstadoDistritoSimuladorFacturacionPK() {
    return tbPeriodoEstadoDistritoSimuladorFacturacionPK;
  }

  public void setTbPeriodoEstadoDistritoSimuladorFacturacionPK(
      TbPeriodoEstadoDistritoSimuladorFacturacionPK tbPeriodoEstadoDistritoSimuladorFacturacionPK) {
    this.tbPeriodoEstadoDistritoSimuladorFacturacionPK =
        tbPeriodoEstadoDistritoSimuladorFacturacionPK;
  }

  public Integer getIdEstadoSimulacionFacturacion() {
    return idEstadoSimulacionFacturacion;
  }

  public void setIdEstadoSimulacionFacturacion(Integer idEstadoSimulacionFacturacion) {
    this.idEstadoSimulacionFacturacion = idEstadoSimulacionFacturacion;
  }

  public Integer getPorcentajeAvanceProceso() {
    return porcentajeAvanceProceso;
  }

  public void setPorcentajeAvanceProceso(Integer porcentajeAvanceProceso) {
    this.porcentajeAvanceProceso = porcentajeAvanceProceso;
  }

  public Date getFechaGeneracionSimulacionFacturacion() {
    return fechaGeneracionSimulacionFacturacion;
  }

  public void setFechaGeneracionSimulacionFacturacion(Date fechaGeneracionSimulacionFacturacion) {
    this.fechaGeneracionSimulacionFacturacion = fechaGeneracionSimulacionFacturacion;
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
    hash += (tbPeriodoEstadoDistritoSimuladorFacturacionPK != null
        ? tbPeriodoEstadoDistritoSimuladorFacturacionPK.hashCode()
        : 0);
    return hash;
  }

  @Override
  public boolean equals(Object object) {
    // TODO: Warning - this method won't work in the case the id fields are not set
    if (!(object instanceof TbPeriodoEstadoDistritoSimuladorFacturacion)) {
      return false;
    }
    TbPeriodoEstadoDistritoSimuladorFacturacion other =
        (TbPeriodoEstadoDistritoSimuladorFacturacion) object;
    if ((this.tbPeriodoEstadoDistritoSimuladorFacturacionPK == null
        && other.tbPeriodoEstadoDistritoSimuladorFacturacionPK != null)
        || (this.tbPeriodoEstadoDistritoSimuladorFacturacionPK != null
            && !this.tbPeriodoEstadoDistritoSimuladorFacturacionPK
                .equals(other.tbPeriodoEstadoDistritoSimuladorFacturacionPK))) {
      return false;
    }
    return true;
  }

  @Override
  public String toString() {
    return "entidades.TbPeriodoEstadoDistritoSimuladorFacturacion[ tbPeriodoEstadoDistritoSimuladorFacturacionPK="
        + tbPeriodoEstadoDistritoSimuladorFacturacionPK + " ]";
  }

}
