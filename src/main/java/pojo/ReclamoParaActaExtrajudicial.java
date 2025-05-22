/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;
import java.util.List;
import to.TO_ReciboFacturacion;
/**
 *
 * @author USUARIO
 */
public class ReclamoParaActaExtrajudicial {
    
    private Long numReclamo;//
    private Long numNegociacion;//
    private Long numReconsideracion;//
    private Long numApelacion;//
    private Long numResolucionInpugnacion;
    private String fundamentoReclamo;
    private String fechaHora;
    private String idEstadoReclamo;//
    private String descEstadoReclamo;//
    private Long numInscripcion;//
    private String numDocSolicitante;//
    private String idTipoDocSolicitante;//
    private String descTipoDocSolicitante;//
    private String idTipoSolicitanteReclamoT;//
    private String descTipoSolicitanteReclamoT;//
    private String nombreSolicitante;//
    private long idTipoReclamoProblema;//
    private String descTipoReclamoProblema;//
    private String idTipoReclamoT;//
    private String descTipoReclamoT;//
    private String fechaNotificacion;//
    private String fechaMaxNotificaResol;//
    private boolean solContrastacion;
    private List<String> listaPruebasReclamo;
    private List<String> listaPruebasReconsideracion;    
    private List<TO_ReciboFacturacion> listaReciboDeReclamo;
    private Integer numDiasTranscToApelacion;
    private Boolean esExtemporaneo;
    private Integer numDiasExtemporaneo;    
    private String articuloPrimero;
    private String articuloSegundo;
    private int idProvincia;
    private int idDistrito;
    private String cartaDesistimiento;    
    //lblTitularRepresentanteSA_Mac

    public ReclamoParaActaExtrajudicial() {
    }

    public String getDescEstadoReclamo() {
        return descEstadoReclamo;
    }

    public void setDescEstadoReclamo(String descEstadoReclamo) {
        this.descEstadoReclamo = descEstadoReclamo;
    }

    public String getDescTipoDocSolicitante() {
        return descTipoDocSolicitante;
    }

    public void setDescTipoDocSolicitante(String descTipoDocSolicitante) {
        this.descTipoDocSolicitante = descTipoDocSolicitante;
    }

    public String getDescTipoReclamoProblema() {
        return descTipoReclamoProblema;
    }

    public void setDescTipoReclamoProblema(String descTipoReclamoProblema) {
        this.descTipoReclamoProblema = descTipoReclamoProblema;
    }

    public String getDescTipoReclamoT() {
        return descTipoReclamoT;
    }

    public void setDescTipoReclamoT(String descTipoReclamoT) {
        this.descTipoReclamoT = descTipoReclamoT;
    }

    public String getDescTipoSolicitanteReclamoT() {
        return descTipoSolicitanteReclamoT;
    }

    public void setDescTipoSolicitanteReclamoT(String descTipoSolicitanteReclamoT) {
        this.descTipoSolicitanteReclamoT = descTipoSolicitanteReclamoT;
    }

    public Boolean isEsExtemporaneo() {
        return esExtemporaneo;
    }

    public void setEsExtemporaneo(Boolean esExtemporaneo) {
        this.esExtemporaneo = esExtemporaneo;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getFechaMaxNotificaResol() {
        return fechaMaxNotificaResol;
    }

    public void setFechaMaxNotificaResol(String fechaMaxNotificaResol) {
        this.fechaMaxNotificaResol = fechaMaxNotificaResol;
    }

    public String getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(String fechaNotifica) {
        this.fechaNotificacion = fechaNotifica;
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

    public String getIdTipoDocSolicitante() {
        return idTipoDocSolicitante;
    }

    public void setIdTipoDocSolicitante(String idTipoDocSolicitante) {
        this.idTipoDocSolicitante = idTipoDocSolicitante;
    }

    public long getIdTipoReclamoProblema() {
        return idTipoReclamoProblema;
    }

    public void setIdTipoReclamoProblema(long idTipoReclamoProblema) {
        this.idTipoReclamoProblema = idTipoReclamoProblema;
    }

    public String getIdTipoReclamoT() {
        return idTipoReclamoT;
    }

    public void setIdTipoReclamoT(String idTipoReclamoT) {
        this.idTipoReclamoT = idTipoReclamoT;
    }

    public String getIdTipoSolicitanteReclamoT() {
        return idTipoSolicitanteReclamoT;
    }

    public void setIdTipoSolicitanteReclamoT(String idTipoSolicitanteReclamoT) {
        this.idTipoSolicitanteReclamoT = idTipoSolicitanteReclamoT;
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

    public List<TO_ReciboFacturacion> getListaReciboDeReclamo() {
        return listaReciboDeReclamo;
    }

    public void setListaReciboDeReclamo(List<TO_ReciboFacturacion> listaReciboDeReclamo) {
        this.listaReciboDeReclamo = listaReciboDeReclamo;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public Long getNumApelacion() {
        return numApelacion;
    }

    public void setNumApelacion(Long numApelacion) {
        this.numApelacion = numApelacion;
    }

    public Integer getNumDiasExtemporaneo() {
        return numDiasExtemporaneo;
    }

    public void setNumDiasExtemporaneo(Integer numDiasExtemporaneo) {
        this.numDiasExtemporaneo = numDiasExtemporaneo;
    }

    public Integer getNumDiasTranscToApelacion() {
        return numDiasTranscToApelacion;
    }

    public void setNumDiasTranscToApelacion(Integer numDiasTranscToApelacion) {
        this.numDiasTranscToApelacion = numDiasTranscToApelacion;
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

    public Long getNumNegociacion() {
        return numNegociacion;
    }

    public void setNumNegociacion(Long numNegociacion) {
        this.numNegociacion = numNegociacion;
    }

    public Long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(Long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public Long getNumResolucionInpugnacion() {
        return numResolucionInpugnacion;
    }

    public void setNumResolucionInpugnacion(Long numResolucionInpugnacion) {
        this.numResolucionInpugnacion = numResolucionInpugnacion;
    }

    public boolean isSolContrastacion() {
        return solContrastacion;
    }

    public void setSolContrastacion(boolean solContrastacion) {
        this.solContrastacion = solContrastacion;
    }

    public String getArticuloPrimero() {
        return articuloPrimero;
    }

    public void setArticuloPrimero(String articuloPrimero) {
        this.articuloPrimero = articuloPrimero;
    }

    public String getArticuloSegundo() {
        return articuloSegundo;
    }

    public void setArticuloSegundo(String articuloSegundo) {
        this.articuloSegundo = articuloSegundo;
    }

    public Long getNumReconsideracion() {
        return numReconsideracion;
    }

    public void setNumReconsideracion(Long numReconsideracion) {
        this.numReconsideracion = numReconsideracion;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getCartaDesestimiento() {
        return cartaDesistimiento;
    }

    public void setCartaDesestimiento(String cartaDesistimiento) {
        this.cartaDesistimiento = cartaDesistimiento;
    }    
}
