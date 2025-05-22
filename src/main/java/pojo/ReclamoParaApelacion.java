package pojo;

import java.io.Serializable;
import java.util.List;
import to.TO_Cliente;
import to.TO_OficioRemisionParametros;
import to.TO_ReciboFacturacion;

/**
 *
 * @author pablojesus
 */
public class ReclamoParaApelacion implements Serializable {

    private long numReclamo;
    private String fundamentoReclamo;
    private String fechaReclamo;
    private String horaReclamo;
    private String idEstadoReclamo;
    private String descEstadoReclamo;
    private Long numInscripcion;
    private String numDocSolicitante;
    private String idTipoDocSolicitante;
    private String descTipoDocSolicitante;
    private String nombreSolicitante;
    private String apellidoPaternoSolicitante;
    private String apellidoMaternoSolicitante;
    private String nombresSolicitante;
    private long idTipoReclamoProblema;
    private String descTipoReclamoProblema;    
    private String idTipoReclamoT;
    private String idTipoProblemaT;
    private String fechaNotifica;
    private String fechaMaxNotificaResol;
    private boolean solContrastacion;
    private List<String> listaPruebasReclamo;
    private List<String> listaPruebasReconsideracion;
    private long numResolucionInpugnacion;
    private List<TO_ReciboFacturacion> listaReciboDeReclamo;
    private Integer numDiasTranscToApelacion;
    private Boolean esExtemporaneo;
    private int numDiasExtemporaneo;    
    private TO_OficioRemisionParametros toOficioRemisionParametros;
    private Long numRecursoReconsideracion;
    private Long numNegociacion;
    private Long numApelacion;
    private String fechaHoraInicioAtencion;
    private TO_Cliente cliente; //DATOS DEL CLIENTE DE OFICINA VIRTUAL PARA LLENAR EN FORMULARIO

    public ReclamoParaApelacion() {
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

    public String getFechaReclamo() {
        return fechaReclamo;
    }

    public void setFechaReclamo(String fechaReclamo) {
        this.fechaReclamo = fechaReclamo;
    }

    public String getHoraReclamo() {
        return horaReclamo;
    }

    public void setHoraReclamo(String horaReclamo) {
        this.horaReclamo = horaReclamo;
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

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getApellidoPaternoSolicitante() {
        return apellidoPaternoSolicitante;
    }

    public void setApellidoPaternoSolicitante(String apellidoPaternoSolicitante) {
        this.apellidoPaternoSolicitante = apellidoPaternoSolicitante;
    }

    public String getApellidoMaternoSolicitante() {
        return apellidoMaternoSolicitante;
    }

    public void setApellidoMaternoSolicitante(String apellidoMaternoSolicitante) {
        this.apellidoMaternoSolicitante = apellidoMaternoSolicitante;
    }

    public String getNombresSolicitante() {
        return nombresSolicitante;
    }

    public void setNombresSolicitante(String nombresSolicitante) {
        this.nombresSolicitante = nombresSolicitante;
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
    
    public List<String> getListaPruebasReclamo() {
        return listaPruebasReclamo;
    }

    public void setListaPruebasReclamo(List<String> listaPruebasReclamo) {
        this.listaPruebasReclamo = listaPruebasReclamo;
    }

    public List<String> getListaPruebasReconsideracion() {
        return listaPruebasReconsideracion;
    }

    public void setListaPruebasReconsideracion(List<String> listaPruebasReconsideracion) {
        this.listaPruebasReconsideracion = listaPruebasReconsideracion;
    }

    public long getNumResolucionInpugnacion() {
        return numResolucionInpugnacion;
    }

    public void setNumResolucionInpugnacion(long numResolucionInpugnacion) {
        this.numResolucionInpugnacion = numResolucionInpugnacion;
    }

    public List<TO_ReciboFacturacion> getListaReciboDeReclamo() {
        return listaReciboDeReclamo;
    }

    public void setListaReciboDeReclamo(List<TO_ReciboFacturacion> listaReciboDeReclamo) {
        this.listaReciboDeReclamo = listaReciboDeReclamo;
    }

    public Integer getNumDiasTranscToApelacion() {
        return numDiasTranscToApelacion;
    }

    public void setNumDiasTranscToApelacion(Integer numDiasTranscToApelacion) {
        this.numDiasTranscToApelacion = numDiasTranscToApelacion;
    }

    public int getNumDiasExtemporaneo() {
        return numDiasExtemporaneo;
    }

    public void setNumDiasExtemporaneo(int numDiasExtemporaneo) {
        this.numDiasExtemporaneo = numDiasExtemporaneo;
    }

    public Boolean getEsExtemporaneo() {
        return esExtemporaneo;
    }

    public void setEsExtemporaneo(Boolean esExtemporaneo) {
        this.esExtemporaneo = esExtemporaneo;
    }

    public TO_OficioRemisionParametros getToOficioRemisionParametros() {
        return toOficioRemisionParametros;
    }

    public void setToOficioRemisionParametros(TO_OficioRemisionParametros toOficioRemisionParametros) {
        this.toOficioRemisionParametros = toOficioRemisionParametros;
    }

    public Long getNumRecursoReconsideracion() {
        return numRecursoReconsideracion;
    }

    public void setNumRecursoReconsideracion(Long numRecursoReconsideracion) {
        this.numRecursoReconsideracion = numRecursoReconsideracion;
    }

    public Long getNumNegociacion() {
        return numNegociacion;
    }

    public void setNumNegociacion(Long numNegociacion) {
        this.numNegociacion = numNegociacion;
    }

    public Long getNumApelacion() {
        return numApelacion;
    }

    public void setNumApelacion(Long numApelacion) {
        this.numApelacion = numApelacion;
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
