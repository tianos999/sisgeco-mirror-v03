package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

/**
 *
 * @author jacosta
 */

@Entity
@NamedNativeQueries({@NamedNativeQuery(
    name = "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistro",
    query = "select * from sp_cas_getAccionesBySistemaAndFechaRegistro(?,?,?,?,?,?);",
    resultSetMapping = "miMappingGetAccionesBySistemaAndFechaRegistro"),
    @NamedNativeQuery(
        name = "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroPaginado",
        query = "select * from sp_cas_getAccionesBySistemaAndFechaRegistroPaginado (:sistema,:fechaRegistro,:pagTamanno,:pagActual);",
        resultSetMapping = "miMappingGetAccionesBySistemaAndFechaRegistro"),
    @NamedNativeQuery(
        name = "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroAccion",
        query = "select * from sp_cas_getAccionesBySistemaFechaRegistroAccion (:sistema,:fechaRegistro,:codTipoAccion,:idProvincia,:idDistrito,:idCiclo,:idTipoService);",
        resultSetMapping = "miMappingGetAccionesBySistemaAndFechaRegistro"),
    @NamedNativeQuery(
        name = "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroAccionPaginado",
        query = "select * from sp_cas_getAccionesBySistemaFechaRegistroAccionPaginado (:sistema,:fechaRegistro,:codTipoAccion,:pagTamanno,:pagActual);",
        resultSetMapping = "miMappingGetAccionesBySistemaAndFechaRegistro"),
    @NamedNativeQuery(
        name = "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroNoEnviadas",
        query = "select * from sp_cas_getaccionesbysistemaandfecharegistro_no_enviadas(:sistema,:fechaRegistro,:idProvincia,:idDistrito,:idCiclo,:idTipoService);",
        resultSetMapping = "miMappingGetAccionesBySistemaAndFechaRegistro"),
    @NamedNativeQuery(
        name = "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getAccionesBySistemaFechaRegistroAccionNoEnviadas",
        query = "select * from sp_cas_getaccionesbysistemafecharegistroaccion_no_enviadas (:sistema,:fechaRegistro,:codTipoAccion,:idProvincia,:idDistrito,:idCiclo,:idTipoService);",
        resultSetMapping = "miMappingGetAccionesBySistemaAndFechaRegistro"),
    @NamedNativeQuery(
        name = "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.getDetalleAccionesEnviar",
        query = "select * from sp_cas_getdetalle_acciones(:idAccionesEnviar);",
        resultSetMapping = "miMappingGetAccionesBySistemaAndFechaRegistro")})
@SqlResultSetMapping(name = "miMappingGetAccionesBySistemaAndFechaRegistro",
    entities = {
        @EntityResult(entityClass = CAS_TableBeanBinding_AccionesBySistemaFechaRegistro.class,
            fields = {@FieldResult(name = "idAccion", column = "idaccion"),
                @FieldResult(name = "numInscripcion", column = "numinscripcion"),
                @FieldResult(name = "nombreCliente", column = "nombrecliente"),
                @FieldResult(name = "direccionCliente", column = "direccioncliente"),
                @FieldResult(name = "codTipoAccion", column = "codtipoaccion"),
                @FieldResult(name = "descTipoAccion", column = "desctipoaccion"),
                @FieldResult(name = "fechaRegistro", column = "fecharegistro"),
                @FieldResult(name = "fechaEnvio", column = "fechaenvio"),
                @FieldResult(name = "codMedidor", column = "codmedidor"),
                @FieldResult(name = "numProgramaCorte", column = "numprogcorte"),
                @FieldResult(name = "enviada", column = "enviada"),
                @FieldResult(name = "idUsuarioEnvio", column = "idusuarioenvio"),
                @FieldResult(name = "usuarioEnvio", column = "usuarioenvio")})})
public class CAS_TableBeanBinding_AccionesBySistemaFechaRegistro implements Serializable {

  public CAS_TableBeanBinding_AccionesBySistemaFechaRegistro() {}

  public int getCodTipoAccion() {
    return codTipoAccion;
  }

  public void setCodTipoAccion(int codTipoAccion) {
    this.codTipoAccion = codTipoAccion;
  }

  public String getDescTipoAccion() {
    return descTipoAccion;
  }

  public void setDescTipoAccion(String descTipoAccion) {
    this.descTipoAccion = descTipoAccion;
  }

  public String getDireccionCliente() {
    return direccionCliente;
  }

  public void setDireccionCliente(String direccionCliente) {
    this.direccionCliente = direccionCliente;
  }

  public Boolean getEnviada() {
    return enviada;
  }

  public void setEnviada(Boolean enviada) {
    this.enviada = enviada;
  }

  public String getFechaEnvio() {
    return fechaEnvio;
  }

  public void setFechaEnvio(String fechaEnvio) {
    this.fechaEnvio = fechaEnvio;
  }

  public String getFechaRegistro() {
    return fechaRegistro;
  }

  public void setFechaRegistro(String fechaRegistro) {
    this.fechaRegistro = fechaRegistro;
  }

  public Long getIdAccion() {
    return idAccion;
  }

  public void setIdAccion(Long idAccion) {
    this.idAccion = idAccion;
  }

  public String getNombreCliente() {
    return nombreCliente;
  }

  public void setNombreCliente(String nombreCliente) {
    this.nombreCliente = nombreCliente;
  }

  public Long getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(Long numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  public String getNumProgramaCorte() {
    return numProgramaCorte;
  }

  public void setNumProgramaCorte(String numProgramaCorte) {
    this.numProgramaCorte = numProgramaCorte;
  }

  public String getIdUsuarioEnvio() {
    return idUsuarioEnvio;
  }

  public void setIdUsuarioEnvio(String idUsuarioEnvio) {
    this.idUsuarioEnvio = idUsuarioEnvio;
  }

  public String getUsuarioEnvio() {
    return usuarioEnvio;
  }

  public void setUsuarioEnvio(String usuarioEnvio) {
    this.usuarioEnvio = usuarioEnvio;
  }

  public String getCodMedidor() {
    return codMedidor;
  }

  public void setCodMedidor(String codMedidor) {
    this.codMedidor = codMedidor;
  }

  @Override
  public String toString() {
    return "CAS_TableBeanBinding_AccionesBySistemaFechaRegistro{" + "idAccion=" + idAccion
        + ", numInscripcion=" + numInscripcion + ", nombreCliente=" + nombreCliente
        + ", direccionCliente=" + direccionCliente + ", codTipoAccion=" + codTipoAccion
        + ", descTipoAccion=" + descTipoAccion + ", fechaRegistro=" + fechaRegistro
        + ", fechaEnvio=" + fechaEnvio + ", numProgramaCorte=" + numProgramaCorte + ", enviada="
        + enviada + '}';
  }

  @Id
  @GeneratedValue
  private Long idAccion;
  private Long numInscripcion;
  private String nombreCliente;
  private String direccionCliente;
  private int codTipoAccion;
  private String descTipoAccion;
  private String fechaRegistro;
  private String fechaEnvio;
  private String codMedidor;
  private String numProgramaCorte;
  private Boolean enviada;
  private String idUsuarioEnvio;
  private String usuarioEnvio;
}
