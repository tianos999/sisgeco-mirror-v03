package pojo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RegistroRehabilitacionesDTO {
	
	
	@NotNull(message = "El numero de lectura no puede ser nulo")
    @Min(value = 1, message = "El número de histórico de rehabilitacione debe ser mayor a 0")
    private Long id_accion;
	  
	 @NotNull(message = "Ingrese una fecha valida")
	 private LocalDate fecha_ejecucion;		 				
					
	 @NotNull(message = "Ingresa una tipo observacion valida")
	  private Integer cod_tipo_Observacion;
	 
	 @NotNull(message = "Ingresa una observacion valida")
	  private Integer observacion;
	 
	 @NotNull(message = "Ingresa el usuario valida")
	  private Integer id_usuario;	 
	 
	 
	 public Long getId_accion() {
			return id_accion;
		}
	 public void setId_accion(Long id_accion) {
			this.id_accion = id_accion;
		}
	 
		 
	 public LocalDate getFecha_ejecucion() {
			return fecha_ejecucion;
		}
	 public void setFecha_ejecucion(LocalDate fecha_ejecucion) {
			this.fecha_ejecucion = fecha_ejecucion;
		}
	
	 public Integer getCod_tipo_Observacion() {
			return cod_tipo_Observacion;
		}
	 public void setCod_tipo_Observacion(Integer cod_tipo_Observacion) {
			this.cod_tipo_Observacion = cod_tipo_Observacion;
		}
	
	 public Integer getObservacion() {
			return observacion;
		}
	 public void setObservacion(Integer observacion) {
			this.observacion = observacion;
		}
	 
	 public Integer getId_usuario() {
			return id_usuario;
		}
	 public void setId_usuario(Integer id_usuario) {
			this.id_usuario = id_usuario;
		}
	
	

}
