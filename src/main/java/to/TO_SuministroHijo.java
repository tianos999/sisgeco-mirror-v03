/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbSuministroTitular;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class TO_SuministroHijo {

    private Long numInscripcionPadre;
    private String idTipoSuministroT;
    private String direccionRepartoRecibo;
    private String direccionTitularSuministro;
    private String idClienteUlt;
    private String nombreTitularSuministro;
    private int numUnidades;
    //PREDIO
    private int sublotePredio;
    private String direccionPredio;
    //PREDIO DIRECCION
    private int pisoPredioDireccion;
    private String referenciaPredioDireccion;
    private String numApartamentoPredioDireccion;
    //DATOS DEL TITULAR DEL PREDIO
    private String apellidoPaternoPredioTitular;
    private String apellidoMaternoPredioTitular;
    private String nombrePredioTitular;
    private String idTipoDocumentoTPredioTitular;
    private String idClientePredioTitular;
    private int idProvinciaPredioTitular;
    private int idDistritoPredioTitular;
    //CONEXION DE AGUA Y DESAGUE
    private TbConexionAgua tbConexionAgua;
    private TbConexionDesague tbConexionDesague;
    //SUMINISTRO TITULAR
    private List<TbSuministroTitular> tbSuministroTitulars;
    private TO_TableBeanBinding_UnidadUso unidadUso;

    public TO_SuministroHijo() {
    }

    public String getApellidoMaternoPredioTitular() {
        return apellidoMaternoPredioTitular;
    }

    public void setApellidoMaternoPredioTitular(String apellidoMaternoPredioTitular) {
        this.apellidoMaternoPredioTitular = apellidoMaternoPredioTitular;
    }

    public String getApellidoPaternoPredioTitular() {
        return apellidoPaternoPredioTitular;
    }

    public void setApellidoPaternoPredioTitular(String apellidoPaternoPredioTitular) {
        this.apellidoPaternoPredioTitular = apellidoPaternoPredioTitular;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getDireccionRepartoRecibo() {
        return direccionRepartoRecibo;
    }

    public void setDireccionRepartoRecibo(String direccionRepartoRecibo) {
        this.direccionRepartoRecibo = direccionRepartoRecibo;
    }

    public String getDireccionTitularSuministro() {
        return direccionTitularSuministro;
    }

    public void setDireccionTitularSuministro(String direccionTitularSuministro) {
        this.direccionTitularSuministro = direccionTitularSuministro;
    }

    public String getIdClientePredioTitular() {
        return idClientePredioTitular;
    }

    public void setIdClientePredioTitular(String idClientePredioTitular) {
        this.idClientePredioTitular = idClientePredioTitular;
    }

    public String getIdClienteUlt() {
        return idClienteUlt;
    }

    public void setIdClienteUlt(String idClienteUlt) {
        this.idClienteUlt = idClienteUlt;
    }

    public String getIdTipoDocumentoTPredioTitular() {
        return idTipoDocumentoTPredioTitular;
    }

    public void setIdTipoDocumentoTPredioTitular(String idTipoDocumentoTPredioTitular) {
        this.idTipoDocumentoTPredioTitular = idTipoDocumentoTPredioTitular;
    }

    public String getIdTipoSuministroT() {
        return idTipoSuministroT;
    }

    public void setIdTipoSuministroT(String idTipoSuministroT) {
        this.idTipoSuministroT = idTipoSuministroT;
    }

    public String getNombrePredioTitular() {
        return nombrePredioTitular;
    }

    public void setNombrePredioTitular(String nombrePredioTitular) {
        this.nombrePredioTitular = nombrePredioTitular;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getNumApartamentoPredioDireccion() {
        return numApartamentoPredioDireccion;
    }

    public void setNumApartamentoPredioDireccion(String numApartamentoPredioDireccion) {
        this.numApartamentoPredioDireccion = numApartamentoPredioDireccion;
    }

    public int getNumUnidades() {
        return numUnidades;
    }

    public void setNumUnidades(int numUnidades) {
        this.numUnidades = numUnidades;
    }

    public int getPisoPredioDireccion() {
        return pisoPredioDireccion;
    }

    public void setPisoPredioDireccion(int pisoPredioDireccion) {
        this.pisoPredioDireccion = pisoPredioDireccion;
    }

    public String getReferenciaPredioDireccion() {
        return referenciaPredioDireccion;
    }

    public void setReferenciaPredioDireccion(String referenciaPredioDireccion) {
        this.referenciaPredioDireccion = referenciaPredioDireccion;
    }

    public int getSublotePredio() {
        return sublotePredio;
    }

    public void setSublotePredio(int sublotePredio) {
        this.sublotePredio = sublotePredio;
    }

    public int getIdDistritoPredioTitular() {
        return idDistritoPredioTitular;
    }

    public int getIdProvinciaPredioTitular() {
        return idProvinciaPredioTitular;
    }

    public void setIdDistritoPredioTitular(int idDistritoPredioTitular) {
        this.idDistritoPredioTitular = idDistritoPredioTitular;
    }

    public void setIdProvinciaPredioTitular(int idProvinciaPredioTitular) {
        this.idProvinciaPredioTitular = idProvinciaPredioTitular;
    }

    public TbConexionAgua getTbConexionAgua() {
        return tbConexionAgua;
    }

    public TbConexionDesague getTbConexionDesague() {
        return tbConexionDesague;
    }

    public void setTbConexionAgua(TbConexionAgua tbConexionAgua) {
        this.tbConexionAgua = tbConexionAgua;
    }

    public void setTbConexionDesague(TbConexionDesague tbConexionDesague) {
        this.tbConexionDesague = tbConexionDesague;
    }

    public List<TbSuministroTitular> getTbSuministroTitulars() {
        return tbSuministroTitulars;
    }

    public void setTbSuministroTitulars(List<TbSuministroTitular> tbSuministroTitulars) {
        this.tbSuministroTitulars = tbSuministroTitulars;
    }

    public void setUnidadUso(TO_TableBeanBinding_UnidadUso unidadUso) {
        this.unidadUso = unidadUso;
    }

    public TO_TableBeanBinding_UnidadUso getUnidadUso() {
        return unidadUso;
    }

    public Long getNumInscripcionPadre() {
        return numInscripcionPadre;
    }

    public void setNumInscripcionPadre(Long numInscripcionPadre) {
        this.numInscripcionPadre = numInscripcionPadre;
    }
}
