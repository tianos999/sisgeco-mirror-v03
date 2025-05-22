/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;
import pojo.TableBeanBinding_ConexionAgua;
import pojo.TableBeanBinding_ConexionDesague;

/**
 *
 * @author pablojesus
 */
public class TO_DatosRegSum implements Serializable {

    private TO_Factibilidad to_factibilidad;
    private TO_Predio to_predio;
    private TO_Cliente to_cliente;
    private TO_Predio to_predioPadre;
    private TO_Direccion to_predioDireccion;
    private TO_Direccion to_clienteDireccion;
    private List<TO_FactibilidadUnidUso> arrayUnidUsoFact;
    private TableBeanBinding_ConexionAgua tbConexionAgua;
    private TableBeanBinding_ConexionDesague tbConexionDesague;
    private String tipoServicio;
    private String descTipoServicio;
    private String mensaje = null;
    private boolean exito;
    private int tipoSuministro;
    private int idProvincia;
    private int idDistrito;
    private int numContrato;
    private String provincia;
    private String distrito;
    private String descTipoSuministro;
    private long numInscripcionPadre;
    private long numPredioPadre;
    private String nombreCompletoTitularPadre;
    private String origenConexionPadre;
    // DIRECCION PADRE
    private int pisoPadre;
    private String departamentoPadre;
    private int subLotePadre;
    private String direccionPadre;

    public TO_DatosRegSum() {
    }

    public TO_DatosRegSum(TO_Predio to_predio, TO_Cliente to_cliente, TO_Direccion to_predioDireccion, TO_Direccion to_clienteDireccion, List<TO_FactibilidadUnidUso> arrayUnidUsoFact) {
        this.to_predio = to_predio;
        this.to_cliente = to_cliente;
        this.to_predioDireccion = to_predioDireccion;
        this.to_clienteDireccion = to_clienteDireccion;
        this.arrayUnidUsoFact = arrayUnidUsoFact;
    }

    public String getDescTipoServicio() {
        return descTipoServicio;
    }

    public void setDescTipoServicio(String descTipoServicio) {
        this.descTipoServicio = descTipoServicio;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public TO_Factibilidad getTo_factibilidad() {
        return to_factibilidad;
    }

    public void setTo_factibilidad(TO_Factibilidad to_factibilidad) {
        this.to_factibilidad = to_factibilidad;
    }

    public String getOrigenConexionPadre() {
        return origenConexionPadre;
    }

    public void setOrigenConexionPadre(String origenConexionPadre) {
        this.origenConexionPadre = origenConexionPadre;
    }

    public String getNombreCompletoTitularPadre() {
        return nombreCompletoTitularPadre;
    }

    public void setNombreCompletoTitularPadre(String nombreCompletoTitularPadre) {
        this.nombreCompletoTitularPadre = nombreCompletoTitularPadre;
    }

    public String getDireccionPadre() {
        return direccionPadre;
    }

    public void setDireccionPadre(String direccionPadre) {
        this.direccionPadre = direccionPadre;
    }

    public TableBeanBinding_ConexionAgua getTbConexionAgua() {
        return tbConexionAgua;
    }

    public void setTbConexionAgua(TableBeanBinding_ConexionAgua tbConexionAgua) {
        this.tbConexionAgua = tbConexionAgua;
    }

    public TableBeanBinding_ConexionDesague getTbConexionDesague() {
        return tbConexionDesague;
    }

    public void setTbConexionDesague(TableBeanBinding_ConexionDesague tbConexionDesague) {
        this.tbConexionDesague = tbConexionDesague;
    }

    public String getDepartamentoPadre() {
        return departamentoPadre;
    }

    public void setDepartamentoPadre(String departamentoPadre) {
        this.departamentoPadre = departamentoPadre;
    }

    public long getNumPredioPadre() {
        return numPredioPadre;
    }

    public void setNumPredioPadre(long numPredioPadre) {
        this.numPredioPadre = numPredioPadre;
    }

    public int getPisoPadre() {
        return pisoPadre;
    }

    public void setPisoPadre(int pisoPadre) {
        this.pisoPadre = pisoPadre;
    }

    public int getSubLotePadre() {
        return subLotePadre;
    }

    public void setSubLotePadre(int subLotePadre) {
        this.subLotePadre = subLotePadre;
    }

    public long getNumInscripcionPadre() {
        return numInscripcionPadre;
    }

    public void setNumInscripcionPadre(long numInscripcionPadre) {
        this.numInscripcionPadre = numInscripcionPadre;
    }

    public TO_Predio getTo_predioPadre() {
        return to_predioPadre;
    }

    public void setTo_predioPadre(TO_Predio to_predioPadre) {
        this.to_predioPadre = to_predioPadre;
    }

    public String getDescTipoSuministro() {
        return descTipoSuministro;
    }

    public void setDescTipoSuministro(String descTipoSuministro) {
        this.descTipoSuministro = descTipoSuministro;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public void setTipoSuministro(int tipoSuministro) {
        this.tipoSuministro = tipoSuministro;
    }

    public int getTipoSuministro() {
        return tipoSuministro;
    }

    public boolean isExito() {
        return exito;
    }

    public void setExito(boolean exito) {
        this.exito = exito;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return mensaje;
    }

    public List<TO_FactibilidadUnidUso> getArrayUnidUsoFact() {
        return arrayUnidUsoFact;
    }

    public void setArrayUnidUsoFact(List<TO_FactibilidadUnidUso> arrayUnidUsoFact) {
        this.arrayUnidUsoFact = arrayUnidUsoFact;
    }

    public TO_Cliente getTo_cliente() {
        return to_cliente;
    }

    public void setTo_cliente(TO_Cliente to_cliente) {
        this.to_cliente = to_cliente;
    }

    public TO_Direccion getTo_clienteDireccion() {
        return to_clienteDireccion;
    }

    public void setTo_clienteDireccion(TO_Direccion to_clienteDireccion) {
        this.to_clienteDireccion = to_clienteDireccion;
    }

    public TO_Predio getTo_predio() {
        return to_predio;
    }

    public void setTo_predio(TO_Predio to_predio) {
        this.to_predio = to_predio;
    }

    public TO_Direccion getTo_predioDireccion() {
        return to_predioDireccion;
    }

    public void setTo_predioDireccion(TO_Direccion to_predioDireccion) {
        this.to_predioDireccion = to_predioDireccion;
    }

    public void setNumContrato(int numContrato) {
        this.numContrato = numContrato;
    }

    public int getNumContrato() {
        return numContrato;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public String getProvincia() {
        return provincia;
    }
}
