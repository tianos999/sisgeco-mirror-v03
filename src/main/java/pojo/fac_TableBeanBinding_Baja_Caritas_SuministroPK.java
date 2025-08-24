package pojo;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

/**
 *
 * @author jacostap
 */

@Embeddable
public class fac_TableBeanBinding_Baja_Caritas_SuministroPK implements Serializable {

	private Long numInscripcion;
	private Integer idPeriodoAnio;
	private Integer idPeriodoMes;

	public fac_TableBeanBinding_Baja_Caritas_SuministroPK() {
	}

	public Long getNumInscripcion() {
		return numInscripcion;
	}

	public void setNumInscripcion(Long numInscripcion) {
		this.numInscripcion = numInscripcion;
	}

	public Integer getIdPeriodoAnio() {
		return idPeriodoAnio;
	}

	public void setIdPeriodoAnio(Integer idPeriodoAnio) {
		this.idPeriodoAnio = idPeriodoAnio;
	}

	public Integer getIdPeriodoMes() {
		return idPeriodoMes;
	}

	public void setIdPeriodoMes(Integer idPeriodoMes) {
		this.idPeriodoMes = idPeriodoMes;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}

		if (o == null || getClass() != o.getClass()) {
			return false;
		}

		fac_TableBeanBinding_Baja_Caritas_SuministroPK that = (fac_TableBeanBinding_Baja_Caritas_SuministroPK) o;

		boolean condition01 = Objects.equals(numInscripcion, that.numInscripcion);
		boolean condition02 = Objects.equals(idPeriodoAnio, that.idPeriodoAnio);
		boolean condition03 = Objects.equals(idPeriodoMes, that.idPeriodoMes);

		return condition01 && condition02 && condition03;
	}

	@Override
	public int hashCode() {
		return Objects.hash(numInscripcion, idPeriodoAnio, idPeriodoMes);
	}
}
