/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author martin
 */
@Entity
@NamedNativeQueries({
		@NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Grupos.bajarGrupos", query = "select * from a_cmop_baja_grupos();", resultSetMapping = "mapping_ReciboGrupos") })
@SqlResultSetMapping(name = "mapping_ReciboGrupos", entities = {
		@EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibos_Grupos.class, fields = {
				@FieldResult(name = "numGrupo", column = "num_grupo"),
				@FieldResult(name = "descripcionGrupo", column = "descripcion_grupo") }) })
public class fac_TableBeanBinding_Baja_Recibos_Grupos implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@Column(name = "num_grupo")
	private Integer numGrupo;
	@Column(name = "descripcion_grupo", length = 200)
	private String descripcionGrupo;

	public fac_TableBeanBinding_Baja_Recibos_Grupos() {
	}

	public Integer getNumGrupo() {
		return numGrupo;
	}

	public void setNumGrupo(Integer numGrupo) {
		this.numGrupo = numGrupo;
	}

	public String getDescripcionGrupo() {
		return descripcionGrupo;
	}

	public void setDescripcionGrupo(String descripcionGrupo) {
		this.descripcionGrupo = descripcionGrupo;
	}
}
