package pojo;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author test
 */
public class TableBeanBinding_SuministroReciboFacturacionPK implements Serializable {

	private Long numInscripcion;
	private Long idCorrRecibo;

	public TableBeanBinding_SuministroReciboFacturacionPK() {
	}

	public Long getIdCorrRecibo() {
		return idCorrRecibo;
	}

	public void setIdCorrRecibo(Long idCorrRecibo) {
		this.idCorrRecibo = idCorrRecibo;
	}

	public Long getNumInscripcion() {
		return numInscripcion;
	}

	public void setNumInscripcion(Long numInscripcion) {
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

		TableBeanBinding_SuministroReciboFacturacionPK that = (TableBeanBinding_SuministroReciboFacturacionPK) o;

		boolean condition01 = Objects.equals(numInscripcion, that.numInscripcion);
		boolean condition02 = Objects.equals(idCorrRecibo, that.idCorrRecibo);

		return condition01 && condition02;
	}

	@Override
	public int hashCode() {
		return Objects.hash(numInscripcion, idCorrRecibo);
	}
}
