package otass.pojo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author Pk
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Personal.sp_ota_personal",
        query = "select * from sp_ota_personal()",
        resultSetMapping = "Ota_TableBeanBinding_getPersonal"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Personal.sp_ota_persona",
        query = "select * from sp_ota_persona(:idPersona)",
        resultSetMapping = "Ota_TableBeanBinding_getPersonal"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Personal.sp_ota_personal_habilitado",
        query = "select * from sp_ota_personal_habilitado(?)",
        resultSetMapping = "Ota_TableBeanBinding_getPersonal"),
    @NamedNativeQuery(name = "Ota_TableBeanBinding_Personal.sp_ota_personal_gasfitero_localidad",
        query = "select * from sp_ota_personal_gasfitero_localidad(:idProyectoOtass,:idPersona)",
        resultSetMapping = "Ota_TableBeanBinding_getPersonal")})
@SqlResultSetMapping(name = "Ota_TableBeanBinding_getPersonal",
    entities = {@EntityResult(entityClass = Ota_TableBeanBinding_Personal.class)})
public class Ota_TableBeanBinding_Personal implements Serializable {

  private static final long serialVersionUID = 5138603051237234715L;

  @Id
  private Long idProyectoOtassPersonal;
  private String id;
  private String idPersona;
  private String nombreCompleto;
  private String desTipoPersonalT;
  private String idSuperior;
  private String nombreProyectoOtass;
  private String desProvincia;
  private String desDistrito;
  private Boolean flagHabilitado;

  public Ota_TableBeanBinding_Personal() {

  }

  public Long getIdProyectoOtassPersonal() {
    return idProyectoOtassPersonal;
  }

  public void setIdProyectoOtassPersonal(Long idProyectoOtassPersonal) {
    this.idProyectoOtassPersonal = idProyectoOtassPersonal;
  }

  public String getIdPersona() {
    return idPersona;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public void setIdPersona(String idPersona) {
    this.idPersona = idPersona;
  }

  public String getNombreCompleto() {
    return nombreCompleto;
  }

  public void setNombreCompleto(String nombreCompleto) {
    this.nombreCompleto = nombreCompleto;
  }

  public String getDesTipoPersonalT() {
    return desTipoPersonalT;
  }

  public void setDesTipoPersonalT(String desTipoPersonalT) {
    this.desTipoPersonalT = desTipoPersonalT;
  }

  public String getNombreProyectoOtass() {
    return nombreProyectoOtass;
  }

  public void setNombreProyectoOtass(String nombreProyectoOtass) {
    this.nombreProyectoOtass = nombreProyectoOtass;
  }

  public String getDesProvincia() {
    return desProvincia;
  }

  public void setDesProvincia(String desProvincia) {
    this.desProvincia = desProvincia;
  }

  public String getDesDistrito() {
    return desDistrito;
  }

  public void setDesDistrito(String desDistrito) {
    this.desDistrito = desDistrito;
  }

  public String getIdSuperior() {
    return idSuperior;
  }

  public void setIdSuperior(String idSuperior) {
    this.idSuperior = idSuperior;
  }

  public Boolean getFlagHabilitado() {
    return flagHabilitado;
  }

  public void setFlagHabilitado(Boolean flagHabilitado) {
    this.flagHabilitado = flagHabilitado;
  }
}
