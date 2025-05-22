/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "me_TableBeanBinding_CicloMedicionAbiertos.getDataCicloMed",
query = "select * from sp_me_cicloMedicion_Abrir(?,?)",
resultSetMapping = "mappingMedidcionCicloMed")
@SqlResultSetMapping(name = "mappingMedidcionCicloMed", entities = {
    @EntityResult(entityClass = me_TableBeanBinding_CicloMedicionAbiertos.class, fields = {
        @FieldResult(name = "id", column = "id"),
        @FieldResult(name = "distrito", column = "distrito"),
        @FieldResult(name = "ciclo", column = "ciclo"),
        @FieldResult(name = "descrip", column = "descrip"),
        @FieldResult(name = "isabierto", column = "isabierto")
    })})
public class me_TableBeanBinding_CicloMedicionAbiertos implements Serializable {

    @Id
    String id;
    String distrito;
    Integer ciclo;
    String descrip;
    Boolean isabierto;

    public me_TableBeanBinding_CicloMedicionAbiertos() {
    }

    public me_TableBeanBinding_CicloMedicionAbiertos(String id, String distrito, Integer ciclo, String descrip, Boolean isabierto) {
        this.id = id;
        this.distrito = distrito;
        this.ciclo = ciclo;
        this.descrip = descrip;
        this.isabierto = isabierto;
    }

    public Integer getCiclo() {
        return ciclo;
    }

    public void setCiclo(Integer ciclo) {
        this.ciclo = ciclo;
    }

    public String getDescrip() {
        return descrip;
    }

    public void setDescrip(String descrip) {
        this.descrip = descrip;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Boolean getIsabierto() {
        return isabierto;
    }

    public void setIsabierto(Boolean isabierto) {
        this.isabierto = isabierto;
    }
}
