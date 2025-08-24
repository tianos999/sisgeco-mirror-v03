package pojo;

import java.util.Objects;
import java.io.Serializable;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacostap
 */
@Embeddable
public class DataUsuariosEmpresaPK implements Serializable {

	private String numSuministro;
	private Long numPredio;

	public DataUsuariosEmpresaPK() {
	}

	public String getNumSuministro() {
		return numSuministro;
	}

	public void setNumSuministro(String numSuministro) {
		this.numSuministro = numSuministro;
	}

	public Long getNumPredio() {
		return numPredio;
	}

	public void setNumPredio(Long numPredio) {
		this.numPredio = numPredio;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		
		DataUsuariosEmpresaPK that = (DataUsuariosEmpresaPK) o;
		
		boolean condition01 = Objects.equals(numSuministro, that.numSuministro);
		boolean condition02 = Objects.equals(numPredio, that.numPredio);
		
		return condition01 && condition02;
	}

	@Override
	public int hashCode() {
		return Objects.hash(numSuministro, numPredio);
	}
}
