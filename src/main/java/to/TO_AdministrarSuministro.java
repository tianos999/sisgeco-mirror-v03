/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;
import pojo.entity.ca_TableBeanBinding_Suministros_Hijos;

/**
 *
 * @author jacosta
 */
public class TO_AdministrarSuministro implements Serializable {

    private Long numInscripcion;
    private Integer provincia;
    private Integer distrito;
    private String idOrigen;
    private String idTipoSumi;
    private String idTipoServ;
    private String dirReparto;
    private Long numInscripcionPadre;
    private Integer idSector;
    private Integer idMzn;
    private Integer lote;
    private Integer subLote;
    private Integer numUnidadesUso;
    private String dirPredio;
    private String fechaRegistro;
    private Boolean habilitado;
    private String idMedidor;
    private Integer numConexSecun;
    private String direClientUlt;
    private String nombClientUlt;
    private List<TO_TableBeanBinding_UnidadUso> listaUnidadUsos;
    private List<TO_TableBeanBinding_SumiUsuario> listaSumiUsu;
    private TO_ConexionAgua to_ConexAgua;
    private TO_ConexionDesague to_ConexDesague;
    private Long idPredio;
    private Integer numContrato;
    private List<TO_Predio> listaPredios;
    private String idClienteUlt;
    private String codCatastral = "";
    private String nombProvincia = "";
    private String nombDistrito = "";
    List<ca_TableBeanBinding_Suministros_Hijos> listaSumiSon;

    public TO_AdministrarSuministro() {
    }

    public String getDirPredio() {
        return dirPredio;
    }

    public void setDirPredio(String dirPredio) {
        this.dirPredio = dirPredio;
    }

    public String getDirReparto() {
        return dirReparto;
    }

    public void setDirReparto(String dirReparto) {
        this.dirReparto = dirReparto;
    }

    public String getDireClientUlt() {
        return direClientUlt;
    }

    public void setDireClientUlt(String direClientUlt) {
        this.direClientUlt = direClientUlt;
    }

    public Integer getDistrito() {
        return distrito;
    }

    public void setDistrito(Integer distrito) {
        this.distrito = distrito;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public Integer getIdMzn() {
        return idMzn;
    }

    public void setIdMzn(Integer idMzn) {
        this.idMzn = idMzn;
    }

    public String getIdOrigen() {
        return idOrigen;
    }

    public void setIdOrigen(String idOrigen) {
        this.idOrigen = idOrigen;
    }

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }

    public String getIdTipoServ() {
        return idTipoServ;
    }

    public void setIdTipoServ(String idTipoServ) {
        this.idTipoServ = idTipoServ;
    }

    public String getIdTipoSumi() {
        return idTipoSumi;
    }

    public void setIdTipoSumi(String idTipoSumi) {
        this.idTipoSumi = idTipoSumi;
    }

    public Integer getLote() {
        return lote;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public String getNombClientUlt() {
        return nombClientUlt;
    }

    public void setNombClientUlt(String nombClientUlt) {
        this.nombClientUlt = nombClientUlt;
    }

    public Integer getNumConexSecun() {
        return numConexSecun;
    }

    public void setNumConexSecun(Integer numConexSecun) {
        this.numConexSecun = numConexSecun;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumInscripcionPadre() {
        return numInscripcionPadre;
    }

    public void setNumInscripcionPadre(Long numInscripcionPadre) {
        this.numInscripcionPadre = numInscripcionPadre;
    }

    public Integer getNumUnidadesUso() {
        return numUnidadesUso;
    }

    public void setNumUnidadesUso(Integer numUnidadesUso) {
        this.numUnidadesUso = numUnidadesUso;
    }

    public Integer getProvincia() {
        return provincia;
    }

    public void setProvincia(Integer provincia) {
        this.provincia = provincia;
    }

    public Integer getSubLote() {
        return subLote;
    }

    public void setSubLote(Integer subLote) {
        this.subLote = subLote;
    }

    public List<TO_TableBeanBinding_UnidadUso> getListaUnidadUsos() {
        return listaUnidadUsos;
    }

    public void setListaUnidadUsos(List<TO_TableBeanBinding_UnidadUso> listaUnidadUsos) {
        this.listaUnidadUsos = listaUnidadUsos;
    }

    public List<TO_TableBeanBinding_SumiUsuario> getListaSumiUsu() {
        return listaSumiUsu;
    }

    public void setListaSumiUsu(List<TO_TableBeanBinding_SumiUsuario> listaSumiUsu) {
        this.listaSumiUsu = listaSumiUsu;
    }

    public TO_ConexionAgua getTo_ConexAgua() {
        return to_ConexAgua;
    }

    public void setTo_ConexAgua(TO_ConexionAgua to_ConexAgua) {
        this.to_ConexAgua = to_ConexAgua;
    }

    public TO_ConexionDesague getTo_ConexDesague() {
        return to_ConexDesague;
    }

    public void setTo_ConexDesague(TO_ConexionDesague to_ConexDesague) {
        this.to_ConexDesague = to_ConexDesague;
    }

    public Long getIdPredio() {
        return idPredio;
    }

    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }

    public Integer getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(Integer numContrato) {
        this.numContrato = numContrato;
    }

    public List<TO_Predio> getListaPredios() {
        return listaPredios;
    }

    public void setListaPredios(List<TO_Predio> listaPredios) {
        this.listaPredios = listaPredios;
    }

    public String getIdClienteUlt() {
        return idClienteUlt;
    }

    public void setIdClienteUlt(String idClienteUlt) {
        this.idClienteUlt = idClienteUlt;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getNombDistrito() {
        return nombDistrito;
    }

    public void setNombDistrito(String nombDistrito) {
        this.nombDistrito = nombDistrito;
    }

    public String getNombProvincia() {
        return nombProvincia;
    }

    public void setNombProvincia(String nombProvincia) {
        this.nombProvincia = nombProvincia;
    }

    public List<ca_TableBeanBinding_Suministros_Hijos> getListaSumiSon() {
        return listaSumiSon;
    }

    public void setListaSumiSon(List<ca_TableBeanBinding_Suministros_Hijos> listaSumiSon) {
        this.listaSumiSon = listaSumiSon;
    }
}
