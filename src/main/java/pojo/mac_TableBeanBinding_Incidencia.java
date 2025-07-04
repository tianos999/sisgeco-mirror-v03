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
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author Pk
 */
@Entity
@NamedNativeQuery(name = "mac_TableBeanBinding_Incidencia.getIncidencia", query = "select * from sp_mac_incidencia(?,?,?)", resultSetMapping = "mac_TableBeanBinding_getIncidencia")
@SqlResultSetMapping(name = "mac_TableBeanBinding_getIncidencia", entities = {
		@EntityResult(entityClass = mac_TableBeanBinding_Incidencia.class) })

public class mac_TableBeanBinding_Incidencia implements Serializable {

	@Id
	private Long numIncidencia;
	private String descripcion;
	private String fecha;
//    private Long numInscripcion;        
	private String foto;
	private String mapa;
//    private String telefonoCelular;    
//    private String email;

	public mac_TableBeanBinding_Incidencia() {
	}

	public Long getNumIncidencia() {
		return numIncidencia;
	}

	public void setNumIncidencia(Long numIncidencia) {
		this.numIncidencia = numIncidencia;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public String getMapa() {
		return mapa;
	}

	public void setMapa(String mapa) {
		this.mapa = mapa;
	}
}
