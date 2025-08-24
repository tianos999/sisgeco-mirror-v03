package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.BeanSectoresComercialesPK;

/**
 *
 * @author jacos
 */
@Entity
@NamedNativeQuery(name = "BeanSectoresComerciales.getSectoresComercialesProvinciaDistritoCiclo",
    query = "select * from sp_cat_obtener_sectores_comerciales(:idProvincia,:idDistrito,:idCiclo);",
    resultSetMapping = "mappingBeanSectoresComerciales")
@SqlResultSetMapping(name = "mappingBeanSectoresComerciales",
    entities = {@EntityResult(entityClass = BeanSectoresComerciales.class,
        fields = {
            @FieldResult(name = "beanSectoresComercialesPK.idProvincia", column = "v_id_provincia"),
            @FieldResult(name = "beanSectoresComercialesPK.idDistrito", column = "v_id_distrito"),
            @FieldResult(name = "beanSectoresComercialesPK.idSectorComercial",
                column = "v_id_sector_comercial"),
            @FieldResult(name = "descripcionSector", column = "v_descripcion_sector")})})
public class BeanSectoresComerciales implements Serializable {

  @EmbeddedId
  private BeanSectoresComercialesPK beanSectoresComercialesPK;
  private String descripcionSector;

  public BeanSectoresComerciales() {}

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
