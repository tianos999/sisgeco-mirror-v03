/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import to.TO_Cliente;
import to.TO_ReciboFacturacion;
import to.TO_SuministroHeader;

/**
 *
 * @author pk
 */
public class DataSolicitudImpugnacion implements Serializable {

    private long idCorrReclamo;
    private Long idCorrRecursoReconsideracion;
//    private long numResolucionInpugnacion;
    private String fundamentoReclamo;
//    private String fechaHora;
    private String idEstadoReclamo;
    private String descEstadoReclamo;
    private Long numInscripcion;
    private String numDocSolicitante;
    private String idTipoDocSolicitante;
    private String descTipoDocSolicitante;
//    private boolean puedeRequerirInspeccion;
    private String nombreSolicitante;
    private long idTipoReclamoProblema;
    private String descTipoReclamoProblema;
    private String idTipoReclamoT;
    private String idTipoProblemaT;
//    private String fechaNotifica;
//    private String fechaMaxNotificaResol;
//    private boolean solContrastacion;
//    private List<String> listaPruebasReclamo;
    private List<TO_ReciboFacturacion> listaReciboDeReclamo;
//    private Integer numDiasTranscToReconsideracion;
//    private boolean esExtemporaneo;//usado en vista.
//    private String fechaProceso;//fecha de emision de la resolucion = registro de la negociacion
//    private long numNegociacion;
    private String dniNegociador;
//    private int numDiasExtemporaneo;
    private Integer idCorrCategoria;
    private String descCategoria;    
    private String idTipoDocTitular;
    
    private String idTipoDocumentoNegociacionUltima;
    private Long idCorrNegociacionUltima;
    private Long idCorrReclamoResolucionUltima;
//    private Date fechaResolucionUltima; // Error al deserializar el date enviado de sisgeco y recibido en ws
    private String fechaResolucionUltima;
    private String mensajeResolucionUltima;
    
    private int maximoTamanoArchivoSubirMB;
    private String mensaje;
    private TO_Cliente cliente;
    //PARA WS AL CONFIRMAR SOLICITUD
    private TO_SuministroHeader suministroHeader;
    private Long numSolicitud;
    private String emailEPS;
    private String documentosAdjuntosParaEmail;
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
    
        
    public DataSolicitudImpugnacion() {
    }

    public String getDescEstadoReclamo() {
        return descEstadoReclamo;
    }

    public void setDescEstadoReclamo(String descEstadoReclamo) {
        this.descEstadoReclamo = descEstadoReclamo;
    }

    public String getDescTipoReclamoProblema() {
        return descTipoReclamoProblema;
    }

    public void setDescTipoReclamoProblema(String descTipoReclamoProblema) {
        this.descTipoReclamoProblema = descTipoReclamoProblema;
    }

    public String getDescTipoDocSolicitante() {
        return descTipoDocSolicitante;
    }

    public void setDescTipoDocSolicitante(String descTipoDocSolicitante) {
        this.descTipoDocSolicitante = descTipoDocSolicitante;
    }

//    public String getFechaHora() {
//        return fechaHora;
//    }
//
//    public void setFechaHora(String fechaHora) {
//        this.fechaHora = fechaHora;
//    }

    public String getFundamentoReclamo() {
        return fundamentoReclamo;
    }

    public void setFundamentoReclamo(String fundamentoReclamo) {
        this.fundamentoReclamo = fundamentoReclamo;
    }

    public String getIdEstadoReclamo() {
        return idEstadoReclamo;
    }

    public void setIdEstadoReclamo(String idEstadoReclamo) {
        this.idEstadoReclamo = idEstadoReclamo;
    }

    public long getIdTipoReclamoProblema() {
        return idTipoReclamoProblema;
    }

    public void setIdTipoReclamoProblema(long idTipoReclamoProblema) {
        this.idTipoReclamoProblema = idTipoReclamoProblema;
    }

    public String getIdTipoDocSolicitante() {
        return idTipoDocSolicitante;
    }

    public void setIdTipoDocSolicitante(String idTipoDocSolicitante) {
        this.idTipoDocSolicitante = idTipoDocSolicitante;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getNumDocSolicitante() {
        return numDocSolicitante;
    }

    public void setNumDocSolicitante(String numDocSolicitante) {
        this.numDocSolicitante = numDocSolicitante;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public Long getIdCorrRecursoReconsideracion() {
        return idCorrRecursoReconsideracion;
    }

    public void setIdCorrRecursoReconsideracion(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
    }
    
    
//    public String getFechaMaxNotificaResol() {
//        return fechaMaxNotificaResol;
//    }
//
//    public void setFechaMaxNotificaResol(String fechaMaxNotificaResol) {
//        this.fechaMaxNotificaResol = fechaMaxNotificaResol;
//    }
//
//    public String getFechaNotifica() {
//        return fechaNotifica;
//    }
//
//    public void setFechaNotifica(String fechaNotifica) {
//        this.fechaNotifica = fechaNotifica;
//    }
//
//    public boolean isSolContrastacion() {
//        return solContrastacion;
//    }
//
//    public void setSolContrastacion(boolean solContrastacion) {
//        this.solContrastacion = solContrastacion;
//    }

    public void setIdTipoReclamoT(String idTipoReclamoT) {
        this.idTipoReclamoT = idTipoReclamoT;
    }

    public String getIdTipoReclamoT() {
        return idTipoReclamoT;
    }

    public String getIdTipoProblemaT() {
        return idTipoProblemaT;
    }

    public void setIdTipoProblemaT(String idTipoProblemaT) {
        this.idTipoProblemaT = idTipoProblemaT;
    }
    
//    public long getNumResolucionInpugnacion() {
//        return numResolucionInpugnacion;
//    }
//
//    public void setNumResolucionInpugnacion(long numResolucionInpugnacion) {
//        this.numResolucionInpugnacion = numResolucionInpugnacion;
//    }

//    public boolean isEsExtemporaneo() {
//        return esExtemporaneo;
//    }
//
//    public void setEsExtemporaneo(boolean esExtemporaneo) {
//        this.esExtemporaneo = esExtemporaneo;
//    }

//    public String getFechaProceso() {
//        return fechaProceso;
//    }
//
//    public void setFechaProceso(String fechaProceso) {
//        this.fechaProceso = fechaProceso;
//    }
//
//    public long getNumNegociacion() {
//        return numNegociacion;
//    }
//
//    public void setNumNegociacion(long numNegociacion) {
//        this.numNegociacion = numNegociacion;
//    }
    
    public String getDniNegociador() {
        return dniNegociador;
    }

    public void setDniNegociador(String dniNegociador) {
        this.dniNegociador = dniNegociador;
    }

    public Integer getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Integer idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }
    
    public String getIdTipoDocTitular() {
        return idTipoDocTitular;
    }

    public void setIdTipoDocTitular(String idTipoDocTitular) {
        this.idTipoDocTitular = idTipoDocTitular;
    }
    
    public List<TO_ReciboFacturacion> getListaReciboDeReclamo() {
        return listaReciboDeReclamo;
    }

    public void setListaReciboDeReclamo(List<TO_ReciboFacturacion> listaReciboDeReclamo) {
        this.listaReciboDeReclamo = listaReciboDeReclamo;
    }

//    public List<String> getListaPruebasReclamo() {
//        return listaPruebasReclamo;
//    }
//
//    public void setListaPruebasReclamo(List<String> listaPruebasReclamo) {
//        this.listaPruebasReclamo = listaPruebasReclamo;
//    }
//
//    public boolean isPuedeRequerirInspeccion() {
//        return puedeRequerirInspeccion;
//    }
//
//    public void setPuedeRequerirInspeccion(boolean puedeRequerirInspeccion) {
//        this.puedeRequerirInspeccion = puedeRequerirInspeccion;
//    }
//
//    public Integer getNumDiasTranscToReconsideracion() {
//        return numDiasTranscToReconsideracion;
//    }
//
//    public void setNumDiasTranscToReconsideracion(Integer numDiasTranscToReconsideracion) {
//        this.numDiasTranscToReconsideracion = numDiasTranscToReconsideracion;
//    }
//
//    public int getNumDiasExtemporaneo() {
//        return numDiasExtemporaneo;
//    }
//
//    public void setNumDiasExtemporaneo(int numDiasExtemporaneo) {
//        this.numDiasExtemporaneo = numDiasExtemporaneo;
//    }

    public int getMaximoTamanoArchivoSubirMB() {
        return maximoTamanoArchivoSubirMB;
    }

    public void setMaximoTamanoArchivoSubirMB(int maximoTamanoArchivoSubirMB) {
        this.maximoTamanoArchivoSubirMB = maximoTamanoArchivoSubirMB;
    }

    public String getIdTipoDocumentoNegociacionUltima() {
        return idTipoDocumentoNegociacionUltima;
    }

    public void setIdTipoDocumentoNegociacionUltima(String idTipoDocumentoNegociacionUltima) {
        this.idTipoDocumentoNegociacionUltima = idTipoDocumentoNegociacionUltima;
    }
    
    public Long getIdCorrNegociacionUltima() {
        return idCorrNegociacionUltima;
    }

    public void setIdCorrNegociacionUltima(Long idCorrNegociacionUltima) {
        this.idCorrNegociacionUltima = idCorrNegociacionUltima;
    }

    public Long getIdCorrReclamoResolucionUltima() {
        return idCorrReclamoResolucionUltima;
    }

    public void setIdCorrReclamoResolucionUltima(Long idCorrReclamoResolucionUltima) {
        this.idCorrReclamoResolucionUltima = idCorrReclamoResolucionUltima;
    }

    public String getFechaResolucionUltima() {
        return fechaResolucionUltima;
    }

    public void setFechaResolucionUltima(String fechaResolucionUltima) {
        this.fechaResolucionUltima = fechaResolucionUltima;
    }
//    
//    public Date getFechaResolucionUltima() {
//        return fechaResolucionUltima;
//    }
//
//    public void setFechaResolucionUltima(Date fechaResolucionUltima) {
//        this.fechaResolucionUltima = fechaResolucionUltima;
//    }   

    public String getMensajeResolucionUltima() {
        return mensajeResolucionUltima;
    }

    public void setMensajeResolucionUltima(String mensajeResolucionUltima) {
        this.mensajeResolucionUltima = mensajeResolucionUltima;
    }
    
    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public TO_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(TO_Cliente cliente) {
        this.cliente = cliente;
    }

    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {
        this.suministroHeader = suministroHeader;
    }
    
    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getEmailEPS() {
        return emailEPS;
    }

    public void setEmailEPS(String emailEPS) {
        this.emailEPS = emailEPS;
    }

    public String getDocumentosAdjuntosParaEmail() {
        return documentosAdjuntosParaEmail;
    }

    public void setDocumentosAdjuntosParaEmail(String documentosAdjuntosParaEmail) {
        this.documentosAdjuntosParaEmail = documentosAdjuntosParaEmail;
    }

    public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }
    
}
