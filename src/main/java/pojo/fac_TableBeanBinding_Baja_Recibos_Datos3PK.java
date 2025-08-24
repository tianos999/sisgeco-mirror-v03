package pojo;

/**
 *
 * @author martin
 */

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class fac_TableBeanBinding_Baja_Recibos_Datos3PK implements Serializable {

	private static Logger verlog = LoggerFactory.getLogger(fac_TableBeanBinding_Baja_Recibos_Datos3PK.class);

	public fac_TableBeanBinding_Baja_Recibos_Datos3PK() {
	}

	@Column(name = "id_periodo_anio")
	private Integer idPeriodoAnio;
	@Column(name = "id_periodo_mes")
	private Integer idPeriodoMes;
	@Column(name = "num_inscripcion")
	private BigInteger numInscripcion;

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

	public BigInteger getNumInscripcion() {
		return numInscripcion;
	}

	public void setNumInscripcion(BigInteger numInscripcion) {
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

		fac_TableBeanBinding_Baja_Recibos_Datos3PK that = (fac_TableBeanBinding_Baja_Recibos_Datos3PK) o;

		boolean condition01 = Objects.equals(idPeriodoAnio, that.idPeriodoAnio);
		boolean condition02 = Objects.equals(idPeriodoMes, that.idPeriodoMes);
		boolean condition03 = Objects.equals(numInscripcion, that.numInscripcion);

		return condition01 && condition02 && condition03;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idPeriodoAnio, idPeriodoMes, numInscripcion);
	}
}
