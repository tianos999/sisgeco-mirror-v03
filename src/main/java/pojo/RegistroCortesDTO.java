package pojo;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

//import java.time.LocalDate;
import java.sql.Date;

@Getter
@Setter
public class RegistroCortesDTO {		
	
	@NotNull(message = "El numero de corte no puede ser nulo")
    @Min(value = 1, message = "El número de histórico de cortes debe ser mayor a 0")
    private Long accion;
	
	@NotNull(message = "Ingresa una tipo observacion valida")
	private Integer tipoobservacion;
	 
	@NotNull(message = "Ingresa una observacion valida")
	private Integer observacion;
	 
	@NotNull(message = "Ingresa el usuario valida")
	private Integer usuario;	 
	
	/*
	 //@NotNull(message = "Ingrese una fecha valida")
	 private LocalDate fechaejecucion;	
	*/
	
	
	 public Long getAccion() {
			return accion;
		}
	 public void setAccion(Long accion) {
			this.accion = accion;
		}
	 
	 public Integer getTipoobservacion() {
			return tipoobservacion;
		}
	 public void setTipoobservacion(Integer tipoobservacion) {
			this.tipoobservacion = tipoobservacion;
		}
	 public Integer getObservacion() {
			return observacion;
		}
	 public void setObservacion(Integer observacion) {
			this.observacion = observacion;
		}
	 
	 public Integer getUsuario() {
			return usuario;
		}
	 public void setUsuario(Integer usuario) {
			this.usuario = usuario;
		}
	 
	 /*
	 public LocalDate getFechaejecucion() {
			return fechaejecucion;
		}
	 public void setFechaejecucion(LocalDate fechaejecucion) {
			this.fechaejecucion = fechaejecucion;
		}
	*/
	 
}
