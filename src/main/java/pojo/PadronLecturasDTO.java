package pojo;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// ADRIAN: Comentado lombok para generar los getters y setters manualmente
/*
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
*/
public class PadronLecturasDTO implements Serializable {
	
    private Long num_historico_lecturas;
    private String periodo_id;
    private String nombre_lectura;
    private Integer num_grupo;
    private Integer cod;
    private Long num_inscripcion;
    private String num_medidor;
    private String nombre_titular_suministro;
    private String direccion;
    private Integer lectura_minima;
    private Integer lectura_maxima;
    private Integer lectura_registrada;
    
	public PadronLecturasDTO(Long num_historico_lecturas, String periodo_id, String nombre_lectura, Integer num_grupo,
			Integer cod, Long num_inscripcion, String num_medidor, String nombre_titular_suministro, String direccion,
			Integer lectura_minima, Integer lectura_maxima, Integer lectura_registrada) {
		super();
		this.num_historico_lecturas = num_historico_lecturas;
		this.periodo_id = periodo_id;
		this.nombre_lectura = nombre_lectura;
		this.num_grupo = num_grupo;
		this.cod = cod;
		this.num_inscripcion = num_inscripcion;
		this.num_medidor = num_medidor;
		this.nombre_titular_suministro = nombre_titular_suministro;
		this.direccion = direccion;
		this.lectura_minima = lectura_minima;
		this.lectura_maxima = lectura_maxima;
		this.lectura_registrada = lectura_registrada;
	}

	public Long getNum_historico_lecturas() {
		return num_historico_lecturas;
	}

	public void setNum_historico_lecturas(Long num_historico_lecturas) {
		this.num_historico_lecturas = num_historico_lecturas;
	}

	public String getPeriodo_id() {
		return periodo_id;
	}

	public void setPeriodo_id(String periodo_id) {
		this.periodo_id = periodo_id;
	}

	public String getNombre_lectura() {
		return nombre_lectura;
	}

	public void setNombre_lectura(String nombre_lectura) {
		this.nombre_lectura = nombre_lectura;
	}

	public Integer getNum_grupo() {
		return num_grupo;
	}

	public void setNum_grupo(Integer num_grupo) {
		this.num_grupo = num_grupo;
	}

	public Integer getCod() {
		return cod;
	}

	public void setCod(Integer cod) {
		this.cod = cod;
	}

	public Long getNum_inscripcion() {
		return num_inscripcion;
	}

	public void setNum_inscripcion(Long num_inscripcion) {
		this.num_inscripcion = num_inscripcion;
	}

	public String getNum_medidor() {
		return num_medidor;
	}

	public void setNum_medidor(String num_medidor) {
		this.num_medidor = num_medidor;
	}

	public String getNombre_titular_suministro() {
		return nombre_titular_suministro;
	}

	public void setNombre_titular_suministro(String nombre_titular_suministro) {
		this.nombre_titular_suministro = nombre_titular_suministro;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Integer getLectura_minima() {
		return lectura_minima;
	}

	public void setLectura_minima(Integer lectura_minima) {
		this.lectura_minima = lectura_minima;
	}

	public Integer getLectura_maxima() {
		return lectura_maxima;
	}

	public void setLectura_maxima(Integer lectura_maxima) {
		this.lectura_maxima = lectura_maxima;
	}

	public Integer getLectura_registrada() {
		return lectura_registrada;
	}

	public void setLectura_registrada(Integer lectura_registrada) {
		this.lectura_registrada = lectura_registrada;
	}
    
}
