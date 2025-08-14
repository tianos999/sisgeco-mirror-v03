/*
 * To change this template, choose Tools | Templates and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_historico_facturacion_temporales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoFacturacionTemporales.findAll",
        query = "SELECT t FROM TbHistoricoFacturacionTemporales t"),
    @NamedQuery(name = "TbHistoricoFacturacionTemporales.findByIdPeriodoAnio",
        query = "SELECT t FROM TbHistoricoFacturacionTemporales t WHERE t.tbHistoricoFacturacionTemporalesPK.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbHistoricoFacturacionTemporales.findByIdPeriodoMes",
        query = "SELECT t FROM TbHistoricoFacturacionTemporales t WHERE t.tbHistoricoFacturacionTemporalesPK.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbHistoricoFacturacionTemporales.findByIdProvincia",
        query = "SELECT t FROM TbHistoricoFacturacionTemporales t WHERE t.tbHistoricoFacturacionTemporalesPK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbHistoricoFacturacionTemporales.findByIdDistrito",
        query = "SELECT t FROM TbHistoricoFacturacionTemporales t WHERE t.tbHistoricoFacturacionTemporalesPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbHistoricoFacturacionTemporales.findByIdCiclo",
        query = "SELECT t FROM TbHistoricoFacturacionTemporales t WHERE t.tbHistoricoFacturacionTemporalesPK.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbHistoricoFacturacionTemporales.findByNombreTabla",
        query = "SELECT t FROM TbHistoricoFacturacionTemporales t WHERE t.nombreTabla = :nombreTabla")})
public class TbHistoricoFacturacionTemporales implements Serializable {
  private static final long serialVersionUID = 1L;
  @EmbeddedId
  protected TbHistoricoFacturacionTemporalesPK tbHistoricoFacturacionTemporalesPK;
  @Size(max = 2147483647)
  @Column(name = "nombre_tabla")
  private String nombreTabla;

  public TbHistoricoFacturacionTemporales() {}

  public TbHistoricoFacturacionTemporales(
      TbHistoricoFacturacionTemporalesPK tbHistoricoFacturacionTemporalesPK) {
    this.tbHistoricoFacturacionTemporalesPK = tbHistoricoFacturacionTemporalesPK;
  }

  public TbHistoricoFacturacionTemporales(int idPeriodoAnio, int idPeriodoMes, int idProvincia,
      int idDistrito, int idCiclo) {
    this.tbHistoricoFacturacionTemporalesPK = new TbHistoricoFacturacionTemporalesPK(idPeriodoAnio,
        idPeriodoMes, idProvincia, idDistrito, idCiclo);
  }

  public TbHistoricoFacturacionTemporalesPK getTbHistoricoFacturacionTemporalesPK() {
    return tbHistoricoFacturacionTemporalesPK;
  }

  public void setTbHistoricoFacturacionTemporalesPK(
      TbHistoricoFacturacionTemporalesPK tbHistoricoFacturacionTemporalesPK) {
    this.tbHistoricoFacturacionTemporalesPK = tbHistoricoFacturacionTemporalesPK;
  }

  public String getNombreTabla() {
    return nombreTabla;
  }

  public void setNombreTabla(String nombreTabla) {
    this.nombreTabla = nombreTabla;
  }

  @Override
  public int hashCode() {
    int hash = 0;
    hash +=
        (tbHistoricoFacturacionTemporalesPK != null ? tbHistoricoFacturacionTemporalesPK.hashCode()
            : 0);
    return hash;
  }

  @Override
  public boolean equals(Object object) {
    // TODO: Warning - this method won't work in the case the id fields are not set
    if (!(object instanceof TbHistoricoFacturacionTemporales)) {
      return false;
    }
    TbHistoricoFacturacionTemporales other = (TbHistoricoFacturacionTemporales) object;
    if ((this.tbHistoricoFacturacionTemporalesPK == null
        && other.tbHistoricoFacturacionTemporalesPK != null)
        || (this.tbHistoricoFacturacionTemporalesPK != null
            && !this.tbHistoricoFacturacionTemporalesPK
                .equals(other.tbHistoricoFacturacionTemporalesPK))) {
      return false;
    }
    return true;
  }

  @Override
  public String toString() {
    return "de.TbHistoricoFacturacionTemporales[ tbHistoricoFacturacionTemporalesPK="
        + tbHistoricoFacturacionTemporalesPK + " ]";
  }

}
