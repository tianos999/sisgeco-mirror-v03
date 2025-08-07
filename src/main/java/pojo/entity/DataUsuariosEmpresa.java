package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import pojo.DataUsuariosEmpresaPK;

/**
 *
 * @author jacostap
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "DataUsuariosEmpresa.getDataUsuariosEmpresabySuministro",
        query = "select * from sp_cat_buscar_usuario_para_notifi_recupero_by_inscripcion(:numSuministro);",
        resultSetMapping = "miMappingDataUsuariosEmpresa"),
    @NamedNativeQuery(name = "DataUsuariosEmpresa.getDataUsuariosEmpresabyCodCatastral",
        query = "select * from sp_cat_buscar_usuario_para_notifi_recupero_by_codcatrastral (:idProvincia,:idDistrito,:idSector,:idManzana,:lote,:sublote);",
        resultSetMapping = "miMappingDataUsuariosEmpresa")})
@SqlResultSetMapping(name = "miMappingDataUsuariosEmpresa", entities = {@EntityResult(
    entityClass = DataUsuariosEmpresa.class,
    fields = {@FieldResult(name = "dataUsuariosEmpresaPK.numSuministro", column = "v_suministro"),
        @FieldResult(name = "dataUsuariosEmpresaPK.numPredio", column = "v_predio"),
        @FieldResult(name = "estadoPredio", column = "v_estado_predio"),
        @FieldResult(name = "codCatrastral", column = "v_cod_catastral"),
        @FieldResult(name = "nombreCompletoUsuario", column = "v_nombre_titular_suministro"),
        @FieldResult(name = "direccionPredio", column = "v_direccion_predio"),
        @FieldResult(name = "apPaterno", column = "v_ap_paterno"),
        @FieldResult(name = "apMaterno", column = "v_ap_materno"),
        @FieldResult(name = "nombreUsuario", column = "v_nombre")})})
public class DataUsuariosEmpresa implements Serializable {
  
  @EmbeddedId
  private DataUsuariosEmpresaPK dataUsuariosEmpresaPK;
  private String codCatrastral;
  private String estadoPredio;
  private String nombreCompletoUsuario;
  private String direccionPredio;
  private String nombreUsuario;
  private String apPaterno;
  private String apMaterno;

  public DataUsuariosEmpresa() {}

  public DataUsuariosEmpresaPK getDataUsuariosEmpresaPK() {
    return dataUsuariosEmpresaPK;
  }

  public void setDataUsuariosEmpresaPK(DataUsuariosEmpresaPK dataUsuariosEmpresaPK) {
    this.dataUsuariosEmpresaPK = dataUsuariosEmpresaPK;
  }

  public String getEstadoPredio() {
    return estadoPredio;
  }

  public void setEstadoPredio(String estadoPredio) {
    this.estadoPredio = estadoPredio;
  }

  public String getNombreCompletoUsuario() {
    return nombreCompletoUsuario;
  }

  public void setNombreCompletoUsuario(String nombreCompletoUsuario) {
    this.nombreCompletoUsuario = nombreCompletoUsuario;
  }

  public String getDireccionPredio() {
    return direccionPredio;
  }

  public void setDireccionPredio(String direccionPredio) {
    this.direccionPredio = direccionPredio;
  }

  public String getCodCatrastral() {
    return codCatrastral;
  }

  public void setCodCatrastral(String codCatrastral) {
    this.codCatrastral = codCatrastral;
  }

  public String getNombreUsuario() {
    return nombreUsuario;
  }

  public void setNombreUsuario(String nombreUsuario) {
    this.nombreUsuario = nombreUsuario;
  }

  public String getApPaterno() {
    return apPaterno;
  }

  public void setApPaterno(String apPaterno) {
    this.apPaterno = apPaterno;
  }

  public String getApMaterno() {
    return apMaterno;
  }

  public void setApMaterno(String apMaterno) {
    this.apMaterno = apMaterno;
  }

}
