/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author Pk
 */
@Entity
@NamedNativeQueries({
		@NamedNativeQuery(name = "TableBeanBinding_Padron_Suministros_Toma_Lectura.sp_med_padrones_suministros_toma_lectura", query = "select * from sp_med_padrones_suministros_toma_lectura(?,?)", resultSetMapping = "TableBeanBinding_Padron_Suministros_Toma_Lectura_getPadron"),
		@NamedNativeQuery(name = "TableBeanBinding_Padron_Suministros_Toma_Lectura.sp_med_padron_suministros_toma_lectura", query = "select * from sp_med_padron_suministros_toma_lectura(?)", resultSetMapping = "TableBeanBinding_Padron_Suministros_Toma_Lectura_getPadron") })
@SqlResultSetMapping(name = "TableBeanBinding_Padron_Suministros_Toma_Lectura_getPadron", entities = {
		@EntityResult(entityClass = TableBeanBinding_Padron_Suministros_Toma_Lectura.class) })

public class TableBeanBinding_Padron_Suministros_Toma_Lectura implements Serializable {

	@Id
	private Long idPadron;
	private String idPadronAux;
	private String provincia;
	private String distrito;
	private String personaAsignada;
	private String nombrePadron;
	private String fechaRegistro;
	private Integer totalSuministros;

	public TableBeanBinding_Padron_Suministros_Toma_Lectura() {
	}

	public Long getIdPadron() {
		return idPadron;
	}

	public void setIdPadron(Long idPadron) {
		this.idPadron = idPadron;
	}

	public String getIdPadronAux() {
		return idPadronAux;
	}

	public void setIdPadronAux(String idPadronAux) {
		this.idPadronAux = idPadronAux;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getDistrito() {
		return distrito;
	}

	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}

	public String getPersonaAsignada() {
		return personaAsignada;
	}

	public void setPersonaAsignada(String personaAsignada) {
		this.personaAsignada = personaAsignada;
	}

	public String getNombrePadron() {
		return nombrePadron;
	}

	public void setNombrePadron(String nombrePadron) {
		this.nombrePadron = nombrePadron;
	}

	public String getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(String fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public Integer getTotalSuministros() {
		return totalSuministros;
	}

	public void setTotalSuministros(Integer totalSuministros) {
		this.totalSuministros = totalSuministros;
	}

}
