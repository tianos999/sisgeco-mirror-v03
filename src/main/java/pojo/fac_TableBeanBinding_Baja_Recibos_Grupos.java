/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author martin
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_Grupos.bajarGrupos",
    query = "select * from a_cmop_baja_grupos();",
    resultSetMapping = "mapping_ReciboGrupos")
})
@SqlResultSetMapping(name = "mapping_ReciboGrupos", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibos_Grupos.class, fields = {
        @FieldResult( name = "numGrupo", column = "num_grupo"),
        @FieldResult( name = "descripcionGrupo", column = "descripcion_grupo")})})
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
