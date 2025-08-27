package pojo;

import java.io.Serializable;

/**
 *
 * @author EPS SEDACUSCO - OFIN
 */
public class ServicioSolicitadoTipoUso implements Serializable {
	
  private Integer idTipoUso;
  private Integer cantidad;

  public ServicioSolicitadoTipoUso() {}

  public Integer getIdTipoUso() {
    return idTipoUso;
  }

  public void setIdTipoUso(Integer idTipoUso) {
    this.idTipoUso = idTipoUso;
  }

  public Integer getCantidad() {
    return cantidad;
  }

  public void setCantidad(Integer cantidad) {
    this.cantidad = cantidad;
  }

  @Override
  public String toString() {
    return "ServicioSolicitadoTipoUso{" + "idTipoUso=" + idTipoUso + ", cantidad=" + cantidad + '}';
  }
}
