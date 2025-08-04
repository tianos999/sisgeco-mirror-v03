package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(
        name = "me_TableBeanBinding_Previo_Muestreo.getPrevioMuestraRepartoRecibosMuestreo",
        query = "select * from sp_cas_obtener_muestra_reparto_recibos_muestreo(?,?,?,?,?,?);",
        resultSetMapping = "mappingMe_TableBeanBinding_Previo_Muestreo"),
    @NamedNativeQuery(
        name = "me_TableBeanBinding_Previo_Muestreo.getPrevioMuestraPadronLecturasMuestreo",
        query = "select * from sp_cas_obtener_muestra_padron_lecturas(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo,:poblacion);",
        resultSetMapping = "mappingMe_TableBeanBinding_Previo_Muestreo")})
@SqlResultSetMapping(name = "mappingMe_TableBeanBinding_Previo_Muestreo",
    entities = {@EntityResult(entityClass = me_TableBeanBinding_Previo_Muestreo.class,
        fields = {@FieldResult(name = "numInscripcion", column = "v_num_inscripcion"),
            @FieldResult(name = "codCatastral", column = "v_cod_catastral"),
            @FieldResult(name = "nombreCliente", column = "v_nombre_cliente"),
            @FieldResult(name = "direccion", column = "v_direccion"),
            @FieldResult(name = "idMedidor", column = "v_medidor")})})
public class me_TableBeanBinding_Previo_Muestreo implements Serializable {
  @Id
  private Long numInscripcion;
  private String codCatastral;
  private String nombreCliente;
  private String direccion;
  private String idMedidor;

  public Long getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(Long numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  public String getCodCatastral() {
    return codCatastral;
  }

  public void setCodCatastral(String codCatastral) {
    this.codCatastral = codCatastral;
  }

  public String getNombreCliente() {
    return nombreCliente;
  }

  public void setNombreCliente(String nombreCliente) {
    this.nombreCliente = nombreCliente;
  }

  public String getDireccion() {
    return direccion;
  }

  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }

  public String getIdMedidor() {
    return idMedidor;
  }

  public void setIdMedidor(String idMedidor) {
    this.idMedidor = idMedidor;
  }

}
