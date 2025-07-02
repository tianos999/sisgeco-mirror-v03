/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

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
		@NamedNativeQuery(name = "Ota_TableBeanBinding_Padron_Base.sp_ota_padrones_base", query = "select * from sp_ota_padrones_base(?,?,?)", resultSetMapping = "Ota_TableBeanBinding_getPadronBase"),
		@NamedNativeQuery(name = "Ota_TableBeanBinding_Padron_Base.sp_ota_padron_base", query = "select * from sp_ota_padron_base(?)", resultSetMapping = "Ota_TableBeanBinding_getPadronBase") })
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getPadronBase", entities = {
		@EntityResult(entityClass = Ota_TableBeanBinding_Padron_Base.class) })

public class Ota_TableBeanBinding_Padron_Base implements Serializable {

	@Id
	private Long idPadronBase;
	private String idPadronBaseAux;
	private String proyectoOtass;
	private String proyectoOtassZonal;
	private String nombrePadronBase;
	private String personaAsignada;
	private String fechaRegistro;
	private Integer totalSuministros;

	public Ota_TableBeanBinding_Padron_Base() {
	}

	public Long getIdPadronBase() {
		return idPadronBase;
	}

	public void setIdPadronBase(Long idPadronBase) {
		this.idPadronBase = idPadronBase;
	}

	public String getIdPadronBaseAux() {
		return idPadronBaseAux;
	}

	public void setIdPadronBaseAux(String idPadronBaseAux) {
		this.idPadronBaseAux = idPadronBaseAux;
	}

	public String getProyectoOtass() {
		return proyectoOtass;
	}

	public void setProyectoOtass(String proyectoOtass) {
		this.proyectoOtass = proyectoOtass;
	}

	public String getProyectoOtassZonal() {
		return proyectoOtassZonal;
	}

	public void setProyectoOtassZonal(String proyectoOtassZonal) {
		this.proyectoOtassZonal = proyectoOtassZonal;
	}

	public String getNombrePadronBase() {
		return nombrePadronBase;
	}

	public void setNombrePadronBase(String nombrePadronBase) {
		this.nombrePadronBase = nombrePadronBase;
	}

	public String getPersonaAsignada() {
		return personaAsignada;
	}

	public void setPersonaAsignada(String personaAsignada) {
		this.personaAsignada = personaAsignada;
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
