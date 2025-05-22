/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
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
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_SectoresComerciales.bajarSectoresComerciales",
    query = "select * from a_cmop_baja_sectores_comerciales_sector(?,?,?);",
    resultSetMapping = "mapping_ReciboSectoresComerciales"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibos_SectoresComerciales.bajarSectoresComercialesTodos",
    query = "select * from a_cmop_baja_sectores_comerciales();",
    resultSetMapping = "mapping_ReciboSectoresComerciales")
})
@SqlResultSetMapping(name = "mapping_ReciboSectoresComerciales", entities = {@EntityResult(entityClass =fac_TableBeanBinding_Baja_Recibos_SectoresComerciales.class, fields = {
    @FieldResult( name = "id.idProvincia", column = "id_provincia"),
    @FieldResult( name = "id.idDistrito", column = "id_distrito"),
    @FieldResult( name = "id.idSectorComercial", column = "id_sector_comercial"),
    @FieldResult( name = "descripcionSector", column = "descripcion_sector")
}) })
public class fac_TableBeanBinding_Baja_Recibos_SectoresComerciales implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    private fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK id;
    @Column(name = "descripcion_sector", length = 100)
    private String descripcionSector;

    public fac_TableBeanBinding_Baja_Recibos_SectoresComerciales() {
    }

    public fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK getId() {
        return id;
    }

    public void setId(fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK id) {
        this.id = id;
    }
    
    public String getDescripcionSector() {
        return descripcionSector;
    }

    public void setDescripcionSector(String descripcionSector) {
        this.descripcionSector = descripcionSector;
    }

}
