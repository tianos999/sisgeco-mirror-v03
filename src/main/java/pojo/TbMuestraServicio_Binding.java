/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author cristina
 */
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "TbMuestraServicio_Binding.getSP",
query = "select descripcion as servicio from tb_servicio where num_servicio in    (select num_servicio from tb_solicitud_servicios_solicitados where num_solicitud=?)", resultSetMapping = "rsmapping_1365804932147")
@SqlResultSetMapping(name = "rsmapping_1365804932147", entities = {
    @EntityResult(entityClass = TbMuestraServicio_Binding.class, fields = {
        @FieldResult(name = "servicio", column = "servicio")
    })})
public class TbMuestraServicio_Binding implements Serializable {

    @Id
    private java.lang.String servicio;

    public java.lang.String getServicio() {
        return servicio;
    }

    public void setServicio(java.lang.String servicio) {
        this.servicio = servicio;
    }
}
