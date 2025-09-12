package pojo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RegistroLecturasDTO {

    @NotNull(message = "El numero de lectura no puede ser nulo")
    @Min(value = 1, message = "El número de histórico de lecturas debe ser mayor a 0")
    private Long numHistoricoLecturas;

    @NotNull(message = "Ingresa una lectura valida")
    private Integer lectura;

    @NotNull(message = "Ingrese una fecha valida")
    private LocalDate fechaLectura;

	public Long getNumHistoricoLecturas() {
		return numHistoricoLecturas;
	}

	public void setNumHistoricoLecturas(Long numHistoricoLecturas) {
		this.numHistoricoLecturas = numHistoricoLecturas;
	}

	public Integer getLectura() {
		return lectura;
	}

	public void setLectura(Integer lectura) {
		this.lectura = lectura;
	}

	public LocalDate getFechaLectura() {
		return fechaLectura;
	}

	public void setFechaLectura(LocalDate fechaLectura) {
		this.fechaLectura = fechaLectura;
	}
}