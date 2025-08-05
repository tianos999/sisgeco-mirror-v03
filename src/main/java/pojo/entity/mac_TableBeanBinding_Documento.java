package pojo.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosApelacion",
        query = "select * from sp_mac_buscar_documentos_apelacion(:tipoBusqueda,:nombre,:tipoDocumento,:numeroDocumento,:fechaMenor,:fechaMayor,:limite,:anulados);",
        resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosAplicacion",
        query = "select * from sp_mac_buscar_documentos_aplicacion(:tipoBusqueda,:nombre,:tipoDocumento,:numeroDocumento,:fechaMenor,:fechaMayor,:limite,:anulados);",
        resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosNegociacion",
        query = "select * from sp_mac_buscar_documentos_negociacion(:tipoBusqueda,.nombre,:tipoDocumento,:numeroDocumento,:fechaMenor,:fechaMayor,:limite,:anulados);",
        resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosReclamo",
        query = "select * from sp_mac_buscar_documentos_reclamo(:tipoBusqueda,:nombre,:tipoDocumento,:numeroDocumento,:fechaMenor,:fechaMayor,:limite,:anulados);",
        resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosReconsideracion",
        query = "select * from sp_mac_buscar_documentos_reconsideracion(:tipoBusqueda,:nombre,:tipoDocumento,:numeroDocumento,:fechaMenor,:fechaMayor,:limite,:anulados);",
        resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosSolicitud",
        query = "select * from sp_mac_buscar_documentos_solicitud(:tipoBusqueda,:nombre,:tipoDocumento,:numeroDocumento,:fechaMenor,:fechaMayor,:limite,:anulados);",
        resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosSolicitudDniSolicitante",
        query = "select * from sp_mac_buscar_documentos_solicituddnisolicitante(?,?,?,?);",
        resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosProblema",
        query = "select * from sp_mac_buscar_documentos_problema(:tipoBusqueda,:nombre,:tipoDocumento,:numeroDocumento,:fechaMenor,:fechaMayor,:limite,:anulados);",
        resultSetMapping = "mappingMac_BuscaDocumentos")})
@SqlResultSetMapping(name = "mappingMac_BuscaDocumentos",
    entities = {@EntityResult(entityClass = mac_TableBeanBinding_Documento.class,
        fields = {@FieldResult(name = "numDocumento", column = "num_documento"),
            @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
            @FieldResult(name = "nombreSolicitante", column = "nombre_solicitante"),
            @FieldResult(name = "numDocumentoSolicitante", column = "num_documento_solicitante"),
            @FieldResult(name = "idEstadoDocumento", column = "id_estado_documento"),
            @FieldResult(name = "descEstadoDocumento", column = "desc_estado_documento")})})
public class mac_TableBeanBinding_Documento implements Serializable {

  @Id
  private Long numDocumento;
  private Long numInscripcion;
  private String nombreSolicitante;
  private String numDocumentoSolicitante;
  private String idEstadoDocumento;
  private String descEstadoDocumento;

  public String getDescEstadoDocumento() {
    return descEstadoDocumento;
  }

  public void setDescEstadoDocumento(String descEstadoDocumento) {
    this.descEstadoDocumento = descEstadoDocumento;
  }

  public String getIdEstadoDocumento() {
    return idEstadoDocumento;
  }

  public void setIdEstadoDocumento(String idEstadoDocumento) {
    this.idEstadoDocumento = idEstadoDocumento;
  }

  public String getNombreSolicitante() {
    return nombreSolicitante;
  }

  public void setNombreSolicitante(String nombreSolicitante) {
    this.nombreSolicitante = nombreSolicitante;
  }

  public Long getNumDocumento() {
    return numDocumento;
  }

  public void setNumDocumento(Long numDocumento) {
    this.numDocumento = numDocumento;
  }

  public String getNumDocumentoSolicitante() {
    return numDocumentoSolicitante;
  }

  public void setNumDocumentoSolicitante(String numDocumentoSolicitante) {
    this.numDocumentoSolicitante = numDocumentoSolicitante;
  }

  public Long getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(Long numInscripcion) {
    this.numInscripcion = numInscripcion;
  }
}
