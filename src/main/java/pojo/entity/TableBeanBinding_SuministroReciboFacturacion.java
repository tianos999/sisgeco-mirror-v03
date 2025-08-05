package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.TableBeanBinding_SuministroReciboFacturacionPK;

/**
 * 
 * @author pk
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "TableBeanBinding_SuministroReciboFacturacion.getReciboNumInscripcion",
        query = "select * from sp_rec_buscarrecibofacnumins(:inscripcionOgrupo,:tipoBusqueda);",
        resultSetMapping = "mapping_SumReciboFacturacion")})
@SqlResultSetMapping(name = "mapping_SumReciboFacturacion", entities = {@EntityResult(
    entityClass = TableBeanBinding_SuministroReciboFacturacion.class,
    fields = {
        @FieldResult(name = "tableBeanBinding_SuministroReciboFacturacionPK.numInscripcion",
            column = "num_inscrip"),
        @FieldResult(name = "nombreUsuario", column = "nom_usuario"),
        @FieldResult(name = "id", column = "num_recibo"),
        @FieldResult(name = "importeTotalRecibo", column = "total_recibo"),
        @FieldResult(name = "tableBeanBinding_SuministroReciboFacturacionPK.idCorrRecibo",
            column = "id_corr_recibo")})})
public class TableBeanBinding_SuministroReciboFacturacion implements Serializable {
  // @Id
  @EmbeddedId
  TableBeanBinding_SuministroReciboFacturacionPK tableBeanBinding_SuministroReciboFacturacionPK;
  // private Long numInscripcion;
  private String nombreUsuario;
  private String id;// numero de recibo
  private Double importeTotalRecibo;

  // private Long idCorrRecibo;
  public TableBeanBinding_SuministroReciboFacturacion() {}

  public Double getImporteTotalRecibo() {
    return importeTotalRecibo;
  }

  public void setImporteTotalRecibo(Double importeTotalRecibo) {
    this.importeTotalRecibo = importeTotalRecibo;
  }

  public String getNombreUsuario() {
    return nombreUsuario;
  }

  public void setNombreUsuario(String nombreUsuario) {
    this.nombreUsuario = nombreUsuario;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }
}
