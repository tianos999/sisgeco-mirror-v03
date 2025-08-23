package pojo;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Pk
 */
public class DatosQueja implements Serializable {
	
  private Integer idProvincia;
  private Integer idDistrito;
  private Long numInscripcion;
  private Long idCorrProblemaReclamo;
  private String fundamentoProblemaReclamo;
  private String fundamento;
  private String idTipoDocumentoQuejaT;
  private Integer idCorrTipoReclamoProblema;
  private String idEstadoProblemaReclamo;
  DatosQuejaSolicitante datosQuejaSolicitante;
  private int numDocumentosAdjuntos;
  private Integer idTipoPlataformaT;
  private boolean flagAceptaNotificadoEmail;
  private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;

  public Integer getIdProvincia() {
    return idProvincia;
  }

  public void setIdProvincia(Integer idProvincia) {
    this.idProvincia = idProvincia;
  }

  public Integer getIdDistrito() {
    return idDistrito;
  }

  public void setIdDistrito(Integer idDistrito) {
    this.idDistrito = idDistrito;
  }

  public Long getNumInscripcion() {
    return numInscripcion;
  }

  public void setNumInscripcion(Long numInscripcion) {
    this.numInscripcion = numInscripcion;
  }

  public String getFundamentoProblemaReclamo() {
    return fundamentoProblemaReclamo;
  }

  public void setFundamentoProblemaReclamo(String fundamentoProblemaReclamo) {
    this.fundamentoProblemaReclamo = fundamentoProblemaReclamo;
  }

  public String getFundamento() {
    return fundamento;
  }

  public void setFundamento(String fundamento) {
    this.fundamento = fundamento;
  }

  public String getIdTipoDocumentoQuejaT() {
    return idTipoDocumentoQuejaT;
  }

  public void setIdTipoDocumentoQuejaT(String idTipoDocumentoQuejaT) {
    this.idTipoDocumentoQuejaT = idTipoDocumentoQuejaT;
  }

  public Long getIdCorrProblemaReclamo() {
    return idCorrProblemaReclamo;
  }

  public void setIdCorrProblemaReclamo(Long idCorrProblemaReclamo) {
    this.idCorrProblemaReclamo = idCorrProblemaReclamo;
  }

  public Integer getIdCorrTipoReclamoProblema() {
    return idCorrTipoReclamoProblema;
  }

  public void setIdCorrTipoReclamoProblema(Integer idCorrTipoReclamoProblema) {
    this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
  }

  public String getIdEstadoProblemaReclamo() {
    return idEstadoProblemaReclamo;
  }

  public void setIdEstadoProblemaReclamo(String idEstadoProblemaReclamo) {
    this.idEstadoProblemaReclamo = idEstadoProblemaReclamo;
  }

  public DatosQuejaSolicitante getDatosQuejaSolicitante() {
    return datosQuejaSolicitante;
  }

  public void setDatosQuejaSolicitante(DatosQuejaSolicitante datosQuejaSolicitante) {
    this.datosQuejaSolicitante = datosQuejaSolicitante;
  }

  public int getNumDocumentosAdjuntos() {
    return numDocumentosAdjuntos;
  }

  public void setNumDocumentosAdjuntos(int numDocumentosAdjuntos) {
    this.numDocumentosAdjuntos = numDocumentosAdjuntos;
  }

  public Integer getIdTipoPlataformaT() {
    return idTipoPlataformaT;
  }

  public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
    this.idTipoPlataformaT = idTipoPlataformaT;
  }

  public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
    return listaDocumentosAdjuntos;
  }

  public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
    this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
  }

  public boolean isFlagAceptaNotificadoEmail() {
    return flagAceptaNotificadoEmail;
  }

  public void setFlagAceptaNotificadoEmail(boolean flagAceptaNotificadoEmail) {
    this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
  }
}
