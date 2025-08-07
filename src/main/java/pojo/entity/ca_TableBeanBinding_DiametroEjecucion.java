package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQuery(name = "ca_TableBeanBinding_DiametroEjecucion.getDiameEjec",
    query = "select * from sp_ca_buscar_diametro_ejecucion(:id_provincia,:id_distrito,:id_diamEjec)",
    resultSetMapping = "mappingDiametroEjec")
@SqlResultSetMapping(name = "mappingDiametroEjec",
    entities = {@EntityResult(entityClass = ca_TableBeanBinding_DiametroEjecucion.class,
        fields = {@FieldResult(name = "num_diam_ejec", column = "num_diam_ejec"),
            @FieldResult(name = "provincia", column = "provincia"),
            @FieldResult(name = "distrito", column = "distrito"),
            @FieldResult(name = "tipo_conex", column = "tipo_conex"),
            @FieldResult(name = "diametro", column = "diametro"),
            @FieldResult(name = "fecha_desig", column = "fecha_desig"),
            @FieldResult(name = "responsable", column = "responsable"),
            @FieldResult(name = "estad", column = "estad"),
            @FieldResult(name = "fechacese", column = "fechacese")})})
public class ca_TableBeanBinding_DiametroEjecucion implements Serializable {

  @Id
  private long num_diam_ejec;
  private String provincia;
  private String distrito;
  private String tipo_conex;
  private String diametro;
  private String fecha_desig;
  private String responsable;
  private String estad;
  private String fechacese;

  public ca_TableBeanBinding_DiametroEjecucion(long num_diam_ejec, String provincia,
      String distrito, String tipo_conex, String diametro, String fecha_desig, String responsable,
      String estad, String fechacese) {
    this.num_diam_ejec = num_diam_ejec;
    this.provincia = provincia;
    this.distrito = distrito;
    this.tipo_conex = tipo_conex;
    this.diametro = diametro;
    this.fecha_desig = fecha_desig;
    this.responsable = responsable;
    this.estad = estad;
    this.fechacese = fechacese;
  }

  public ca_TableBeanBinding_DiametroEjecucion() {}

  public String getDiametro() {
    return diametro;
  }

  public void setDiametro(String diametro) {
    this.diametro = diametro;
  }

  public String getDistrito() {
    return distrito;
  }

  public void setDistrito(String distrito) {
    this.distrito = distrito;
  }

  public String getEstad() {
    return estad;
  }

  public void setEstad(String estad) {
    this.estad = estad;
  }

  public String getFecha_desig() {
    return fecha_desig;
  }

  public void setFecha_desig(String fecha_desig) {
    this.fecha_desig = fecha_desig;
  }

  public String getFechacese() {
    return fechacese;
  }

  public void setFechacese(String fechacese) {
    this.fechacese = fechacese;
  }

  public long getNum_diam_ejec() {
    return num_diam_ejec;
  }

  public void setNum_diam_ejec(long num_diam_ejec) {
    this.num_diam_ejec = num_diam_ejec;
  }

  public String getProvincia() {
    return provincia;
  }

  public void setProvincia(String provincia) {
    this.provincia = provincia;
  }

  public String getResponsable() {
    return responsable;
  }

  public void setResponsable(String responsable) {
    this.responsable = responsable;
  }

  public String getTipo_conex() {
    return tipo_conex;
  }

  public void setTipo_conex(String tipo_conex) {
    this.tipo_conex = tipo_conex;
  }

}
