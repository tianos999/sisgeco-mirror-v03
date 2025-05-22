/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package seguridad.pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "se_TableBeanBinding_UsuariosPorSistema.getSP",
    query = "select * from sp_get_usuario_x_sistema(?)", resultSetMapping = "rsmapping_1371763930893"),
    @NamedNativeQuery(name = "se_TableBeanBinding_UsuariosPorSistema.getPorNumSistemaAndNumRol",
    query = "select * from sp_get_usuario_x_sistema_and_rol(?,?)", resultSetMapping = "rsmapping_1371763930893")
})
@SqlResultSetMapping(name = "rsmapping_1371763930893", entities = {
    @EntityResult(entityClass = se_TableBeanBinding_UsuariosPorSistema.class, fields = {
        @FieldResult(name = "id_usuario", column = "id_usuario"),
        @FieldResult(name = "provincia", column = "provincia"),
        @FieldResult(name = "distrito", column = "distrito")
    })})
public class se_TableBeanBinding_UsuariosPorSistema implements Serializable {

    @Id
    private java.lang.String id_usuario;
    private java.lang.Integer provincia;
    private java.lang.Integer distrito;

    public java.lang.String getId_usuario() {
        return id_usuario;
    }

    public java.lang.Integer getProvincia() {
        return provincia;
    }

    public java.lang.Integer getDistrito() {
        return distrito;
    }

    public void setId_usuario(java.lang.String id_usuario) {
        this.id_usuario = id_usuario;
    }

    public void setProvincia(java.lang.Integer provincia) {
        this.provincia = provincia;
    }

    public void setDistrito(java.lang.Integer distrito) {
        this.distrito = distrito;
    }
}