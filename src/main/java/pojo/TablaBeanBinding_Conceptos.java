/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQuery(name = "TablaBeanBinding_Conceptos.getConceptosNoTienenAsientoInterfaceByMomento", query = "select * from sp_fa_conceptos_no_tienen_asiento_interface_by_momento(?) ", resultSetMapping = "mappingTablaBeanBinding_Conceptos")
@SqlResultSetMapping(name = "mappingTablaBeanBinding_Conceptos", entities = {
		@EntityResult(entityClass = TablaBeanBinding_Conceptos.class, fields = {
				@FieldResult(name = "idConcepto", column = "v_id_concepto"),
				@FieldResult(name = "descripcion", column = "v_descripcion") }) })
public class TablaBeanBinding_Conceptos implements Serializable {
	@Id
	private Integer idConcepto;
	private String descripcion;

	public Integer getIdConcepto() {
		return idConcepto;
	}

	public void setIdConcepto(Integer idConcepto) {
		this.idConcepto = idConcepto;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
