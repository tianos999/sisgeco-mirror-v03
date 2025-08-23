package pojo;

import java.io.Serializable;

import comercial.entity.TbServicio;

/**
 *
 * @author Luis Gabriel
 */
public class ServicioMontoAdicional implements Serializable {
	
  private TbServicio tbServicio;
  private Double montoAdicional;

  public ServicioMontoAdicional() {}

  public TbServicio getTbServicio() {
    return tbServicio;
  }

  public void setTbServicio(TbServicio tbServicio) {
    this.tbServicio = tbServicio;
  }

  public Double getMontoAdicional() {
    return montoAdicional;
  }

  public void setMontoAdicional(Double montoAdicional) {
    this.montoAdicional = montoAdicional;
  }

}
