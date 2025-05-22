/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbFactibilidad;
import helperWeb.HelperCadenas;
import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TO_Factibilidad implements Serializable {

    public TO_Factibilidad() {
    }

    public TO_Factibilidad(TbFactibilidad tbFactibilidad) {
        this.numFactibilidad = tbFactibilidad.getNumFactibilidad();
        this.idTipoFactibilidad = tbFactibilidad.getTipoFactibilidad();
        this.idCoaguaDiametro = tbFactibilidad.getIdCoaguaDiametroT();
        this.coaguaLongitud = tbFactibilidad.getCoaguaLongitud();
        this.coaguaLongitudSolicitante = tbFactibilidad.getCoaguaLongitudSolicitante();
        this.coaguaProfundidad = tbFactibilidad.getCoaguaProfundidad();
        this.idCoaguaTipoTerreno = tbFactibilidad.getIdCoaguaTipoTerrenoT();
        this.idCodesaDiametro = tbFactibilidad.getIdCodesaDiametroT();
        this.codesaLongitud = tbFactibilidad.getCodesaLongitud();
        this.codesaLongitudSolicitante = tbFactibilidad.getCodesaLongitudSolicitante();
        this.codesaProfundidad = tbFactibilidad.getCodesaProfundidad();
        this.idCodesaTipoTerreno = tbFactibilidad.getIdCodesaTipoTerrenoT();
        this.coaguaPresionAgua = tbFactibilidad.getCoaguaPresionAgua();
        this.coaguaResultadoFactibilidad = tbFactibilidad.getCoaguaResultadoFactibilidad();
        this.codesaResultadoFactibilidad = tbFactibilidad.getCodesaResultadoFactibilidad();
        this.razonFactibilidadNegativaAgua = tbFactibilidad.getRazonFactibilidadNegativaAgua();
        this.razonFactibilidadNegativaDesague = tbFactibilidad.getRazonFactibilidadNegativaDesague();
        this.obsFactibilidad = HelperCadenas.convierteComillasQuotHtml(tbFactibilidad.getObsFactibilidad());
        this.idCoaguaEstado = tbFactibilidad.getIdCoaguaEstadoT();
        this.idCodesaEstado = tbFactibilidad.getIdCodesaEstadoT();
        this.idOrigenConexionAgua = tbFactibilidad.getIdOrigenConexionAguaT();
        this.idOrigenConexionDesague = tbFactibilidad.getIdOrigenConexionDesaT();
        this.idTipoDesague = tbFactibilidad.getIdTipoDesaT();
        this.idDiametroRedConagua=tbFactibilidad.getIdDiametroRedConaguaT();
        this.idDiametroRedCondesa=tbFactibilidad.getIdDiametroRedCondesaT();
    }
    

    public Double getCoaguaLongitud() {
        return coaguaLongitud;
    }

    public void setCoaguaLongitud(Double coaguaLongitud) {
        this.coaguaLongitud = coaguaLongitud;
    }

    public Double getCoaguaLongitudSolicitante() {
        return coaguaLongitudSolicitante;
    }

    public void setCoaguaLongitudSolicitante(Double coaguaLongitudSolicitante) {
        this.coaguaLongitudSolicitante = coaguaLongitudSolicitante;
    }

    public Double getCoaguaPresionAgua() {
        return coaguaPresionAgua;
    }

    public void setCoaguaPresionAgua(Double coaguaPresionAgua) {
        this.coaguaPresionAgua = coaguaPresionAgua;
    }

    public Double getCoaguaProfundidad() {
        return coaguaProfundidad;
    }

    public void setCoaguaProfundidad(Double coaguaProfundidad) {
        this.coaguaProfundidad = coaguaProfundidad;
    }

    public boolean isCoaguaResultadoFactibilidad() {
        return coaguaResultadoFactibilidad;
    }

    public void setCoaguaResultadoFactibilidad(boolean coaguaResultadoFactibilidad) {
        this.coaguaResultadoFactibilidad = coaguaResultadoFactibilidad;
    }

    public Double getCodesaLongitud() {
        return codesaLongitud;
    }

    public void setCodesaLongitud(Double codesaLongitud) {
        this.codesaLongitud = codesaLongitud;
    }

    public Double getCodesaLongitudSolicitante() {
        return codesaLongitudSolicitante;
    }

    public void setCodesaLongitudSolicitante(Double codesaLongitudSolicitante) {
        this.codesaLongitudSolicitante = codesaLongitudSolicitante;
    }

    public Double getCodesaProfundidad() {
        return codesaProfundidad;
    }

    public void setCodesaProfundidad(Double codesaProfundidad) {
        this.codesaProfundidad = codesaProfundidad;
    }

    public boolean isCodesaResultadoFactibilidad() {
        return codesaResultadoFactibilidad;
    }

    public void setCodesaResultadoFactibilidad(boolean codesaResultadoFactibilidad) {
        this.codesaResultadoFactibilidad = codesaResultadoFactibilidad;
    }

    public String getIdCoaguaDiametro() {
        return idCoaguaDiametro;
    }

    public void setIdCoaguaDiametro(String idCoaguaDiametro) {
        this.idCoaguaDiametro = idCoaguaDiametro;
    }

    public String getIdCoaguaEstado() {
        return idCoaguaEstado;
    }

    public void setIdCoaguaEstado(String idCoaguaEstado) {
        this.idCoaguaEstado = idCoaguaEstado;
    }

    public String getIdCoaguaTipoTerreno() {
        return idCoaguaTipoTerreno;
    }

    public void setIdCoaguaTipoTerreno(String idCoaguaTipoTerreno) {
        this.idCoaguaTipoTerreno = idCoaguaTipoTerreno;
    }

    public String getIdCodesaDiametro() {
        return idCodesaDiametro;
    }

    public void setIdCodesaDiametro(String idCodesaDiametro) {
        this.idCodesaDiametro = idCodesaDiametro;
    }

    public String getIdCodesaEstado() {
        return idCodesaEstado;
    }

    public void setIdCodesaEstado(String idCodesaEstado) {
        this.idCodesaEstado = idCodesaEstado;
    }

    public String getIdCodesaTipoTerreno() {
        return idCodesaTipoTerreno;
    }

    public void setIdCodesaTipoTerreno(String idCodesaTipoTerreno) {
        this.idCodesaTipoTerreno = idCodesaTipoTerreno;
    }

    public int getIdTipoFactibilidad() {
        return idTipoFactibilidad;
    }

    public void setIdTipoFactibilidad(int idTipoFactibilidad) {
        this.idTipoFactibilidad = idTipoFactibilidad;
    }

    public long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getObsFactibilidad() {
        return obsFactibilidad;
    }

    public void setObsFactibilidad(String obsFactibilidad) {
        this.obsFactibilidad = obsFactibilidad;
    }

    public String getRazonFactibilidadNegativaAgua() {
        return razonFactibilidadNegativaAgua;
    }

    public void setRazonFactibilidadNegativaAgua(String razonFactibilidadNegativaAgua) {
        this.razonFactibilidadNegativaAgua = razonFactibilidadNegativaAgua;
    }

    public String getRazonFactibilidadNegativaDesague() {
        return razonFactibilidadNegativaDesague;
    }

    public void setRazonFactibilidadNegativaDesague(String razonFactibilidadNegativaDesague) {
        this.razonFactibilidadNegativaDesague = razonFactibilidadNegativaDesague;
    }

    public void setIdOrigenConexionAgua(String idOrigenConexionAgua) {
        this.idOrigenConexionAgua = idOrigenConexionAgua;
    }

    public void setIdOrigenConexionDesague(String idOrigenConexionDesague) {
        this.idOrigenConexionDesague = idOrigenConexionDesague;
    }

    public void setIdTipoDesague(String idTipoDesague) {
        this.idTipoDesague = idTipoDesague;
    }

    public String getIdOrigenConexionAgua() {
        return idOrigenConexionAgua;
    }

    public String getIdOrigenConexionDesague() {
        return idOrigenConexionDesague;
    }

    public String getIdTipoDesague() {
        return idTipoDesague;
    }

    public String getIdDiametroRedConagua() {
        return idDiametroRedConagua;
    }

    public void setIdDiametroRedConagua(String idDiametroRedConagua) {
        this.idDiametroRedConagua = idDiametroRedConagua;
    }

    public String getIdDiametroRedCondesa() {
        return idDiametroRedCondesa;
    }

    public void setIdDiametroRedCondesa(String idDiametroRedCondesa) {
        this.idDiametroRedCondesa = idDiametroRedCondesa;
    }
    
    
    private long numFactibilidad;
    private long numSolicitud;
    private int idTipoFactibilidad;
    private String idCoaguaDiametro;
    private Double coaguaLongitud;
    private Double coaguaLongitudSolicitante;
    private Double coaguaProfundidad;
    private String idCoaguaTipoTerreno;
    private String idCodesaDiametro;
    private Double codesaLongitud;
    private Double codesaLongitudSolicitante;
    private Double codesaProfundidad;
    private String idCodesaTipoTerreno;
    private Double coaguaPresionAgua;
    private boolean coaguaResultadoFactibilidad;
    private boolean codesaResultadoFactibilidad;
    private String razonFactibilidadNegativaAgua;
    private String razonFactibilidadNegativaDesague;
    private String obsFactibilidad;
    private String idCoaguaEstado;
    private String idCodesaEstado;
    private String idOrigenConexionAgua;
    private String idOrigenConexionDesague;
    private String idTipoDesague;
    private String idDiametroRedConagua;
    private String idDiametroRedCondesa;
}
