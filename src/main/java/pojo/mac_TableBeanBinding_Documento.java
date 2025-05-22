/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosApelacion",
    query = "select * from sp_mac_buscar_documentos_apelacion(?,?,?,?,?,?,?,?);", resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosAplicacion",
    query = "select * from sp_mac_buscar_documentos_aplicacion(?,?,?,?,?,?,?,?);", resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosNegociacion",
    query = "select * from sp_mac_buscar_documentos_negociacion(?,?,?,?,?,?,?,?);", resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosReclamo",
    query = "select * from sp_mac_buscar_documentos_reclamo(?,?,?,?,?,?,?,?);", resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosReconsideracion",
    query = "select * from sp_mac_buscar_documentos_reconsideracion(?,?,?,?,?,?,?,?);", resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosSolicitud",
    query = "select * from sp_mac_buscar_documentos_solicitud(?,?,?,?,?,?,?,?);", resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosSolicitudDniSolicitante",
    query = "select * from sp_mac_buscar_documentos_solicituddnisolicitante(?,?,?,?);", resultSetMapping = "mappingMac_BuscaDocumentos"),
    @NamedNativeQuery(name = "mac_TableBeanBinding_Documento.getDocumentosProblema",
    query = "select * from sp_mac_buscar_documentos_problema(?,?,?,?,?,?,?,?);", resultSetMapping = "mappingMac_BuscaDocumentos")
})
@SqlResultSetMapping(name = "mappingMac_BuscaDocumentos", entities = {
    @EntityResult(entityClass = mac_TableBeanBinding_Documento.class, fields = {
        @FieldResult(name = "numDocumento", column = "num_documento"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "nombreSolicitante", column = "nombre_solicitante"),
        @FieldResult(name = "numDocumentoSolicitante", column = "num_documento_solicitante"),
        @FieldResult(name = "idEstadoDocumento", column = "id_estado_documento"),
        @FieldResult(name = "descEstadoDocumento", column = "desc_estado_documento")
    })})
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
