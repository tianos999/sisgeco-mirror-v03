
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;



@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_ObjetoTipo.getSituacionConexion",
        query = "select * from f_getdescobjetos_desccampo(?)",
        resultSetMapping = "mappingObjetoTipo")
@SqlResultSetMapping(name = "mappingObjetoTipo", entities = {
	    @EntityResult(entityClass = ca_TableBeanBinding_ObjetoTipo.class, fields = {
	        @FieldResult(name = "idObjetoTipo", column = "id_objeto_tipo"),
                @FieldResult(name = "descripcion", column = "descripcion")
            }) })
public class ca_TableBeanBinding_ObjetoTipo implements Serializable {
    @Id
    private String idObjetoTipo;
    private String descripcion;

    public ca_TableBeanBinding_ObjetoTipo() {
    }

    public ca_TableBeanBinding_ObjetoTipo(String idObjetoTipo, String descripcion) {
        this.idObjetoTipo = idObjetoTipo;
        this.descripcion = descripcion;
    }

    public String getIdObjetoTipo() {
        return idObjetoTipo;
    }

    public void setObjetoTipo(String idObjetoTipo) {
        this.idObjetoTipo = idObjetoTipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}
