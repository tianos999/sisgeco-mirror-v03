package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK;

/**
 *
 * @author martin
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(
        name = "fac_TableBeanBinding_Baja_Recibos_SectoresComerciales.bajarSectoresComerciales",
        query = "select * from a_cmop_baja_sectores_comerciales_sector(:id_provincia,:id_distrito,:idSector);",
        resultSetMapping = "mapping_ReciboSectoresComerciales"),
    @NamedNativeQuery(
        name = "fac_TableBeanBinding_Baja_Recibos_SectoresComerciales.bajarSectoresComercialesTodos",
        query = "select * from a_cmop_baja_sectores_comerciales();",
        resultSetMapping = "mapping_ReciboSectoresComerciales")})
@SqlResultSetMapping(name = "mapping_ReciboSectoresComerciales",
    entities = {
        @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibos_SectoresComerciales.class,
            fields = {@FieldResult(name = "id.idProvincia", column = "id_provincia"),
                @FieldResult(name = "id.idDistrito", column = "id_distrito"),
                @FieldResult(name = "id.idSectorComercial", column = "id_sector_comercial"),
                @FieldResult(name = "descripcionSector", column = "descripcion_sector")})})
public class fac_TableBeanBinding_Baja_Recibos_SectoresComerciales implements Serializable {
	
  private static final long serialVersionUID = 1L;
  
  @EmbeddedId
  private fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK id;
  @Column(name = "descripcion_sector", length = 100)
  private String descripcionSector;

  public fac_TableBeanBinding_Baja_Recibos_SectoresComerciales() {}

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
