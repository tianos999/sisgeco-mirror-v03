
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Pk
 */
public class DatosRegistroRecursoReconsideracion implements Serializable{    
        
    long numReclamo;
    long idTipoReclamoProblema;
    String idTipoDocSol;
    String numDocSol;
    String nombresSol;
    String apellidoPaternoSol;
    String apellidoMaternoSol;
    String razSocialSol;
    String telefono;
    String email;
    String fundamento;    
    long resImpug;
    Boolean solContrst;
    Boolean solInspeccion;
    Boolean flagSolicituDePuroDerecho;
    Boolean flagAceptaNotificadoEmail;
    Boolean esExtemporaneo;
    int numDiasExtemporaneo;
    Date fechaNotifica;
    Date fechaMaxNotifica;
    Date fechaHoraInicioAtencion;
    String spruebas;
    private int numDocumentosAdjuntos;
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos; // PRUEBAS

    public long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public long getIdTipoReclamoProblema() {
        return idTipoReclamoProblema;
    }

    public void setIdTipoReclamoProblema(long idTipoReclamoProblema) {
        this.idTipoReclamoProblema = idTipoReclamoProblema;
    }

    public String getIdTipoDocSol() {
        return idTipoDocSol;
    }

    public void setIdTipoDocSol(String idTipoDocSol) {
        this.idTipoDocSol = idTipoDocSol;
    }

    public String getNumDocSol() {
        return numDocSol;
    }

    public void setNumDocSol(String numDocSol) {
        this.numDocSol = numDocSol;
    }

    public String getNombresSol() {
        return nombresSol;
    }

    public void setNombresSol(String nombresSol) {
        this.nombresSol = nombresSol;
    }

    public String getApellidoPaternoSol() {
        return apellidoPaternoSol;
    }

    public void setApellidoPaternoSol(String apellidoPaternoSol) {
        this.apellidoPaternoSol = apellidoPaternoSol;
    }

    public String getApellidoMaternoSol() {
        return apellidoMaternoSol;
    }

    public void setApellidoMaternoSol(String apellidoMaternoSol) {
        this.apellidoMaternoSol = apellidoMaternoSol;
    }

    public String getRazSocialSol() {
        return razSocialSol;
    }

    public void setRazSocialSol(String razSocialSol) {
        this.razSocialSol = razSocialSol;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFundamento() {
        return fundamento;
    }

    public void setFundamento(String fundamento) {
        this.fundamento = fundamento;
    }

    public long getResImpug() {
        return resImpug;
    }

    public void setResImpug(long resImpug) {
        this.resImpug = resImpug;
    }

    public Boolean getSolContrst() {
        return solContrst;
    }

    public void setSolContrst(Boolean solContrst) {
        this.solContrst = solContrst;
    }

    public Boolean getSolInspeccion() {
        return solInspeccion;
    }

    public void setSolInspeccion(Boolean solInspeccion) {
        this.solInspeccion = solInspeccion;
    }

    public Boolean getFlagSolicituDePuroDerecho() {
        return flagSolicituDePuroDerecho;
    }

    public void setFlagSolicituDePuroDerecho(Boolean flagSolicituDePuroDerecho) {
        this.flagSolicituDePuroDerecho = flagSolicituDePuroDerecho;
    }

    public Boolean getFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(Boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }

    public Boolean getEsExtemporaneo() {
        return esExtemporaneo;
    }

    public void setEsExtemporaneo(Boolean esExtemporaneo) {
        this.esExtemporaneo = esExtemporaneo;
    }

    public int getNumDiasExtemporaneo() {
        return numDiasExtemporaneo;
    }

    public void setNumDiasExtemporaneo(int numDiasExtemporaneo) {
        this.numDiasExtemporaneo = numDiasExtemporaneo;
    }

    public Date getFechaNotifica() {
        return fechaNotifica;
    }

    public void setFechaNotifica(Date fechaNotifica) {
        this.fechaNotifica = fechaNotifica;
    }

    public Date getFechaMaxNotifica() {
        return fechaMaxNotifica;
    }

    public void setFechaMaxNotifica(Date fechaMaxNotifica) {
        this.fechaMaxNotifica = fechaMaxNotifica;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }

    public String getSpruebas() {
        return spruebas;
    }

    public void setSpruebas(String spruebas) {
        this.spruebas = spruebas;
    }

    public int getNumDocumentosAdjuntos() {
        return numDocumentosAdjuntos;
    }

    public void setNumDocumentosAdjuntos(int numDocumentosAdjuntos) {
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
    }
    
    public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }

    @Override
    public String toString() {
        return "DatosSolicitudRecursoReconsideracion{" + "numReclamo=" + numReclamo + ", idTipoReclamoProblema=" + idTipoReclamoProblema + ", idTipoDocSol=" + idTipoDocSol + ", numDocSol=" + numDocSol + ", nombresSol=" + nombresSol + ", apellidoPaternoSol=" + apellidoPaternoSol + ", apellidoMaternoSol=" + apellidoMaternoSol + ", razSocialSol=" + razSocialSol + ", telefono=" + telefono + ", email=" + email + ", fundamento=" + fundamento + ", resImpug=" + resImpug + ", solContrst=" + solContrst + ", solInspeccion=" + solInspeccion + ", flagSolicituDePuroDerecho=" + flagSolicituDePuroDerecho + ", flagAceptaNotificadoEmail=" + flagAceptaNotificadoEmail + ", esExtemporaneo=" + esExtemporaneo + ", numDiasExtemporaneo=" + numDiasExtemporaneo + ", fechaNotifica=" + fechaNotifica + ", fechaMaxNotifica=" + fechaMaxNotifica + ", fechaHoraInicioAtencion=" + fechaHoraInicioAtencion + ", spruebas=" + spruebas + ", listaDocumentosAdjuntos=" + listaDocumentosAdjuntos + '}';
    }
}
