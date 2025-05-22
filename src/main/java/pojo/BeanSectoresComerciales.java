/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author jacos
 */
@Entity
@NamedNativeQuery(name = "BeanSectoresComerciales.getSectoresComercialesProvinciaDistritoCiclo",
query = "select * from sp_cat_obtener_sectores_comerciales(?,?,?);",
resultSetMapping = "mappingBeanSectoresComerciales")
@SqlResultSetMapping(name = "mappingBeanSectoresComerciales", entities = {
    @EntityResult(entityClass = BeanSectoresComerciales.class, fields = {
        @FieldResult(name = "beanSectoresComercialesPK.idProvincia", column = "v_id_provincia"),
        @FieldResult(name = "beanSectoresComercialesPK.idDistrito", column = "v_id_distrito"),
        @FieldResult(name = "beanSectoresComercialesPK.idSectorComercial", column = "v_id_sector_comercial"),
        @FieldResult(name = "descripcionSector", column = "v_descripcion_sector")
    })})
public class BeanSectoresComerciales implements Serializable{
    @EmbeddedId
    private BeanSectoresComercialesPK beanSectoresComercialesPK;
    private String descripcionSector;

    public BeanSectoresComerciales() {
    }

    public BeanSectoresComercialesPK getBeanSectoresComercialesPK() {
        return beanSectoresComercialesPK;
    }

    public void setBeanSectoresComercialesPK(BeanSectoresComercialesPK beanSectoresComercialesPK) {
        this.beanSectoresComercialesPK = beanSectoresComercialesPK;
    }

    public String getDescripcionSector() {
        return descripcionSector;
    }

    public void setDescripcionSector(String descripcionSector) {
        this.descripcionSector = descripcionSector;
    }
}
