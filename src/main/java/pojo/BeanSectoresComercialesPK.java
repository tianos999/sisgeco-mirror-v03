package pojo;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacos
 */
@Embeddable
public class BeanSectoresComercialesPK implements Serializable {

	private int idProvincia;
	private int idDistrito;
	private int idSectorComercial;

	public BeanSectoresComercialesPK() {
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

	public int getIdSectorComercial() {
		return idSectorComercial;
	}

	public void setIdSectorComercial(int idSectorComercial) {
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

		BeanSectoresComercialesPK that = (BeanSectoresComercialesPK) o;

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
