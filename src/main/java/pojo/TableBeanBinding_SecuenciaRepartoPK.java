package pojo;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacostap
 */
@Embeddable
public class TableBeanBinding_SecuenciaRepartoPK implements Serializable {

	private Integer numSecReparto;
	private long numInscripcion;

	public TableBeanBinding_SecuenciaRepartoPK() {
	}

	public Integer getNumSecReparto() {
		return numSecReparto;
	}

	public void setNumSecReparto(Integer numSecReparto) {
		this.numSecReparto = numSecReparto;
	}

	public long getNumInscripcion() {
		return numInscripcion;
	}

	public void setNumInscripcion(long numInscripcion) {
		this.numInscripcion = numInscripcion;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}

		if (o == null || getClass() != o.getClass()) {
			return false;
		}

		TableBeanBinding_SecuenciaRepartoPK that = (TableBeanBinding_SecuenciaRepartoPK) o;

		boolean condition01 = Objects.equals(numSecReparto, that.numSecReparto);
		boolean condition02 = Objects.equals(numInscripcion, that.numInscripcion);

		return condition01 && condition02;
	}

	@Override
	public int hashCode() {
		return Objects.hash(numSecReparto, numInscripcion);
	}
}
