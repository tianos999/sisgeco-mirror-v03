package pojo;

import java.io.Serializable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Objects;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacostap
 */
@Embeddable
public class fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK implements Serializable {
	
  private static Logger verlog =
      LoggerFactory.getLogger(fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK.class);
  
  @Column(name = "id_provincia")
  private Integer idProvincia;
  @Column(name = "id_distrito")
  private Integer idDistrito;
  @Column(name = "id_sector_comercial")
  private Integer idSectorComercial;

  public fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK() {}

  public Integer getIdProvincia() {
    return idProvincia;
  }

  public void setIdProvincia(Integer idProvincia) {
    this.idProvincia = idProvincia;
  }

  public Integer getIdDistrito() {
    return idDistrito;
  }

  public void setIdDistrito(Integer idDistrito) {
    this.idDistrito = idDistrito;
  }

  public Integer getIdSectorComercial() {
    return idSectorComercial;
  }

  public void setIdSectorComercial(Integer idSectorComercial) {
    this.idSectorComercial = idSectorComercial;
  }

  @Override
  public boolean equals(Object o) {
  	if (this == o) {
  		return true;
  	}
  	
  	if (o == null || getClass() != o.getClass()) {
  		return false;
  	}
  	
  	fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK that = (fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK) o;
  	
  	boolean condition01 = Objects.equals(idProvincia, that.idProvincia);
  	boolean condition02 = Objects.equals(idDistrito, that.idDistrito);
  	boolean condition03 = Objects.equals(idSectorComercial, that.idSectorComercial);
  	
  	return condition01 && condition02 && condition03;
  }

  @Override
  public int hashCode() {
  	return Objects.hash(idProvincia, idDistrito, idSectorComercial);
  }
}
