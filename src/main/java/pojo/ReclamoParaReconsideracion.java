/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbClienteOficinaVirtual;
import java.io.Serializable;
import java.util.List;
import to.TO_Cliente;
import to.TO_ReciboFacturacion;

/**
 *
 * @author pablojesus
 */
public class ReclamoParaReconsideracion implements Serializable {

    private long numReclamo;
    private Long numResolucionInpugnacion;
    private String fundamentoReclamo;
    private String fechaHora;
    private String idEstadoReclamo;
    private String descEstadoReclamo;
    private Long numInscripcion;
    private String numDocSolicitante;
    private String idTipoDocSolicitante;
    private String descTipoDocSolicitante;
    private boolean puedeRequerirInspeccion;
    private String nombreCliente;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreSolicitante; // NOMBRE COMPLETO CLIENTE
    private String telefonoCliente;
    private String emailCliente;
    private long idTipoReclamoProblema;
    private String descTipoReclamoProblema;
    private String idTipoReclamoT;
    private String idTipoProblemaT;
    private String fechaNotifica;
    private String fechaMaxNotificaResol;
    private boolean solContrastacion;
    private List<String> listaPruebasReclamo;
    private List<TO_ReciboFacturacion> listaReciboDeReclamo;
    private Integer numDiasTranscToReconsideracion;
    private Boolean esExtemporaneo;//usado en vista.
    private String fechaProceso;//fecha de emision de la resolucion = registro de la negociacion
    private long numNegociacion;
    private String dniNegociador;
    private int numDiasExtemporaneo;
    private int maximoTamanoArchivoSubirMB;
    private String fechaHoraInicioAtencion;
    private String mensaje;     
    private TO_Cliente cliente; //DATOS DEL CLIENTE DE OFICINA VIRTUAL PARA LLENAR EN FORMULARIO
            
    public ReclamoParaReconsideracion() {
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

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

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

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    } 

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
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

    public long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public String getFechaMaxNotificaResol() {
        return fechaMaxNotificaResol;
    }

    public void setFechaMaxNotificaResol(String fechaMaxNotificaResol) {
        this.fechaMaxNotificaResol = fechaMaxNotificaResol;
    }

    public String getFechaNotifica() {
        return fechaNotifica;
    }

    public void setFechaNotifica(String fechaNotifica) {
        this.fechaNotifica = fechaNotifica;
    }

    public boolean isSolContrastacion() {
        return solContrastacion;
    }

    public void setSolContrastacion(boolean solContrastacion) {
        this.solContrastacion = solContrastacion;
    }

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
    
    public Long getNumResolucionInpugnacion() {
        return numResolucionInpugnacion;
    }

    public void setNumResolucionInpugnacion(Long numResolucionInpugnacion) {
        this.numResolucionInpugnacion = numResolucionInpugnacion;
    }

    public Boolean getEsExtemporaneo() {
        return esExtemporaneo;
    }

    public void setEsExtemporaneo(Boolean esExtemporaneo) {
        this.esExtemporaneo = esExtemporaneo;
    }

    public String getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(String fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public long getNumNegociacion() {
        return numNegociacion;
    }

    public void setNumNegociacion(long numNegociacion) {
        this.numNegociacion = numNegociacion;
    }

    public String getDniNegociador() {
        return dniNegociador;
    }

    public void setDniNegociador(String dniNegociador) {
        this.dniNegociador = dniNegociador;
    }
    
    public List<TO_ReciboFacturacion> getListaReciboDeReclamo() {
        return listaReciboDeReclamo;
    }

    public void setListaReciboDeReclamo(List<TO_ReciboFacturacion> listaReciboDeReclamo) {
        this.listaReciboDeReclamo = listaReciboDeReclamo;
    }

    public List<String> getListaPruebasReclamo() {
        return listaPruebasReclamo;
    }

    public void setListaPruebasReclamo(List<String> listaPruebasReclamo) {
        this.listaPruebasReclamo = listaPruebasReclamo;
    }

    public boolean isPuedeRequerirInspeccion() {
        return puedeRequerirInspeccion;
    }

    public void setPuedeRequerirInspeccion(boolean puedeRequerirInspeccion) {
        this.puedeRequerirInspeccion = puedeRequerirInspeccion;
    }

    public Integer getNumDiasTranscToReconsideracion() {
        return numDiasTranscToReconsideracion;
    }

    public void setNumDiasTranscToReconsideracion(Integer numDiasTranscToReconsideracion) {
        this.numDiasTranscToReconsideracion = numDiasTranscToReconsideracion;
    }

    public int getNumDiasExtemporaneo() {
        return numDiasExtemporaneo;
    }

    public void setNumDiasExtemporaneo(int numDiasExtemporaneo) {
        this.numDiasExtemporaneo = numDiasExtemporaneo;
    }

    public int getMaximoTamanoArchivoSubirMB() {
        return maximoTamanoArchivoSubirMB;
    }

    public void setMaximoTamanoArchivoSubirMB(int maximoTamanoArchivoSubirMB) {
        this.maximoTamanoArchivoSubirMB = maximoTamanoArchivoSubirMB;
    }
    
    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }    

    public String getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(String fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }

    public TO_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(TO_Cliente cliente) {
        this.cliente = cliente;
    }        
}
