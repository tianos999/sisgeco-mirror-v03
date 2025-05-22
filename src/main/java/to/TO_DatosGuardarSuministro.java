/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import java.util.List;
import net.sf.json.JSONArray;

/**
 *
 * @author kelly
 */
public class TO_DatosGuardarSuministro {

    private Long numPredio;
    private int opTitularDireccion;
    private int opTitular;
    private String tipoSuministro;
    private TbConexionAgua tbConexionAgua;
    private TbConexionDesague tbConexionDesague;
    private TbCliente tbCliente;
    private TbClienteDireccion tbClienteDireccion;
    private Integer numContrato;
    private int opDireccionReparto;
    private String tipoServicio;
    private List<TO_TableBeanBinding_UnidadUso> ListUnidUso;
    private JSONArray arrayUnidUso;
    private Long numInscripcionPadre;
    private int solicitudServ;
    private String tipoResponsable;
    private int idCiclo;
    private int idCorrRutaLectura;
    private int numSecuenciaLectura;
    private int idCorrRutaReparto;
    private int numSecuenciaReparto;
    private String observacionRutaLectura;
    private String observacionRutaReparto;
    private Boolean secuenciarLecturaAutomatico;
    private Boolean secuenciarRepartoAutomatico;
    public TbCliente getTbCliente() {
        return tbCliente;
    }

    public String getTipoResponsable() {
        return tipoResponsable;
    }

    public void setTipoResponsable(String tipoResponsable) {
        this.tipoResponsable = tipoResponsable;
    }

    public void setTbCliente(TbCliente tbCliente) {
        this.tbCliente = tbCliente;
    }

    public int getSolicitudServ() {
        return solicitudServ;
    }

    public void setSolicitudServ(int solicitudServ) {
        this.solicitudServ = solicitudServ;
    }

    public Long getNumInscripcionPadre() {
        return numInscripcionPadre;
    }

    public void setNumInscripcionPadre(Long numInscripcionPadre) {
        this.numInscripcionPadre = numInscripcionPadre;
    }

    public JSONArray getArrayUnidUso() {
        return arrayUnidUso;
    }

    public void setArrayUnidUso(JSONArray arrayUnidUso) {
        this.arrayUnidUso = arrayUnidUso;
    }

    public List<TO_TableBeanBinding_UnidadUso> getListUnidUso() {
        return ListUnidUso;
    }

    public void setListUnidUso(List<TO_TableBeanBinding_UnidadUso> ListUnidUso) {
        this.ListUnidUso = ListUnidUso;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public int getOpDireccionReparto() {
        return opDireccionReparto;
    }

    public void setOpDireccionReparto(int opDireccionReparto) {
        this.opDireccionReparto = opDireccionReparto;
    }

    public TbClienteDireccion getTbClienteDireccion() {
        return tbClienteDireccion;
    }

    public void setTbClienteDireccion(TbClienteDireccion tbClienteDireccion) {
        this.tbClienteDireccion = tbClienteDireccion;
    }

    public Integer getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(Integer numContrato) {
        this.numContrato = numContrato;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public int getOpTitular() {
        return opTitular;
    }

    public void setOpTitular(int opTitular) {
        this.opTitular = opTitular;
    }

    public int getOpTitularDireccion() {
        return opTitularDireccion;
    }

    public void setOpTitularDireccion(int opTitularDireccion) {
        this.opTitularDireccion = opTitularDireccion;
    }

    public TbConexionAgua getTbConexionAgua() {
        return tbConexionAgua;
    }

    public void setTbConexionAgua(TbConexionAgua tbConexionAgua) {
        this.tbConexionAgua = tbConexionAgua;
    }

    public TbConexionDesague getTbConexionDesague() {
        return tbConexionDesague;
    }

    public void setTbConexionDesague(TbConexionDesague tbConexionDesague) {
        this.tbConexionDesague = tbConexionDesague;
    }

    public String getTipoSuministro() {
        return tipoSuministro;
    }

    public void setTipoSuministro(String tipoSuministro) {
        this.tipoSuministro = tipoSuministro;
    }

    public int getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(int idCiclo) {
        this.idCiclo = idCiclo;
    }

    public int getIdCorrRutaLectura() {
        return idCorrRutaLectura;
    }

    public void setIdCorrRutaLectura(int idCorrRutaLectura) {
        this.idCorrRutaLectura = idCorrRutaLectura;
    }

    public int getIdCorrRutaReparto() {
        return idCorrRutaReparto;
    }

    public void setIdCorrRutaReparto(int idCorrRutaReparto) {
        this.idCorrRutaReparto = idCorrRutaReparto;
    }

    public int getNumSecuenciaLectura() {
        return numSecuenciaLectura;
    }

    public void setNumSecuenciaLectura(int numSecuenciaLectura) {
        this.numSecuenciaLectura = numSecuenciaLectura;
    }

    public int getNumSecuenciaReparto() {
        return numSecuenciaReparto;
    }

    public void setNumSecuenciaReparto(int numSecuenciaReparto) {
        this.numSecuenciaReparto = numSecuenciaReparto;
    }

    public void setObservacionRutaLectura(String observacionRutaLectura) {
        this.observacionRutaLectura = observacionRutaLectura;
    }

    public String getObservacionRutaLectura() {
        return observacionRutaLectura;
    }

    public String getObservacionRutaReparto() {
        return observacionRutaReparto;
    }

    public void setObservacionRutaReparto(String observacionRutaReparto) {
        this.observacionRutaReparto = observacionRutaReparto;
    }

    public Boolean getSecuenciarLecturaAutomatico() {
        return secuenciarLecturaAutomatico;
    }

    public void setSecuenciarLecturaAutomatico(Boolean secuenciarLecturaAutomatico) {
        this.secuenciarLecturaAutomatico = secuenciarLecturaAutomatico;
    }

    public Boolean getSecuenciarRepartoAutomatico() {
        return secuenciarRepartoAutomatico;
    }

    public void setSecuenciarRepartoAutomatico(Boolean secuenciarRepartoAutomatico) {
        this.secuenciarRepartoAutomatico = secuenciarRepartoAutomatico;
    }
    
}
