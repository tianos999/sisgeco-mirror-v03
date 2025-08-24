package pojo;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacostap
 */
@Embeddable
public class SuministroParaEnvioReciboPorSMSPK implements Serializable {
	
  private Long idReciboFacturacion;
  private String celularCliente;

  public SuministroParaEnvioReciboPorSMSPK() {}

  public Long getIdReciboFacturacion() {
    return idReciboFacturacion;
  }

  public void setIdReciboFacturacion(Long idReciboFacturacion) {
    this.idReciboFacturacion = idReciboFacturacion;
  }

  public String getCelularCliente() {
    return celularCliente;
  }

  public void setCelularCliente(String celularCliente) {
    this.celularCliente = celularCliente;
  }
  
  @Override
  public boolean equals(Object o) {
  	if (this == o) {
  		return true;
  	}
  	
  	if (o == null || getClass() != o.getClass()) {
  		return false;
  	}
  	
  	SuministroParaEnvioReciboPorSMSPK that = (SuministroParaEnvioReciboPorSMSPK) o;
  	
  	boolean condition01 = Objects.equals(idReciboFacturacion, that.idReciboFacturacion);
  	boolean condition02 = Objects.equals(celularCliente, that.celularCliente);
  	
  	return condition01 && condition02;
  }

  @Override
  public int hashCode() {
  	return Objects.hash(idReciboFacturacion, celularCliente);
  }
}
