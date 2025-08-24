package pojo;

/**
 *
 * @author martin
 */

import java.io.Serializable;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK implements Serializable {

	private static Logger verlog = LoggerFactory.getLogger(fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK.class);

	public fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK() {
	}

	@Column(name = "id_sector_comercial")
	private Integer idSectorComercial;
	@Column(name = "num_ruta_reparto")
	private Integer numRutaReparto;

	public Integer getIdSectorComercial() {
		return idSectorComercial;
	}

	public void setIdSectorComercial(Integer idSectorComercial) {
		this.idSectorComercial = idSectorComercial;
	}

	public Integer getNumRutaReparto() {
		return numRutaReparto;
	}

	public void setNumRutaReparto(Integer numRutaReparto) {
		this.numRutaReparto = numRutaReparto;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}

		if (o == null || getClass() != o.getClass()) {
			return false;
		}

		fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK that = (fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK) o;

		boolean condition01 = Objects.equals(idSectorComercial, that.idSectorComercial);
		boolean condition02 = Objects.equals(numRutaReparto, that.numRutaReparto);

		return condition01 && condition02;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idSectorComercial, numRutaReparto);
	}
}
