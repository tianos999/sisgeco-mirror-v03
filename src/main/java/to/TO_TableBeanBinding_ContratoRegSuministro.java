/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author kelly
 */
public class TO_TableBeanBinding_ContratoRegSuministro implements Serializable {

    private int idProvincia;
    private int idDistrito;
    private int idServFactibles;
    private String descServFactibles;
    private long numFactibilidad;
    private double monto;
    private double montoInicial;
    private double montoPlazo;
    private int maxNroCuotas;
    private double cuotaInicial;
    private long numSolicitud;
    private long numSolicitudActual;
    private String servSolicitados;
    private String nombreCliente;
    private String direccionCliente;
    private String idCliente;
    private String descripcionEstablecimiento;
    private Integer idFormaPagoT;
    private boolean modificaInicial;
    private boolean modificaCuota;
    private List<TO_ObjetoTipo> listCategorias;
    
    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getDescServFactibles() {
        return descServFactibles;
    }

    public void setDescServFactibles(String descServFactibles) {
        this.descServFactibles = descServFactibles;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdServFactibles() {
        return idServFactibles;
    }

    public void setIdServFactibles(int idServFactibles) {
        this.idServFactibles = idServFactibles;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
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

    public boolean isModificaCuota() {
        return modificaCuota;
    }

    public void setModificaCuota(boolean modificaCuota) {
        this.modificaCuota = modificaCuota;
    }

    public boolean isModificaInicial() {
        return modificaInicial;
    }

    public void setModificaInicial(boolean modificaInicial) {
        this.modificaInicial = modificaInicial;
    }

    public String getServSolicitados() {
        return servSolicitados;
    }

    public void setServSolicitados(String servSolicitados) {
        this.servSolicitados = servSolicitados;
    }

    public long getNumSolicitudActual() {
        return numSolicitudActual;
    }

    public void setNumSolicitudActual(long numSolicitudActual) {
        this.numSolicitudActual = numSolicitudActual;
    }

    public String getDescripcionEstablecimiento() {
        return descripcionEstablecimiento;
    }

    public void setDescripcionEstablecimiento(String descripcionEstablecimiento) {
        this.descripcionEstablecimiento = descripcionEstablecimiento;
    }

    public Integer getIdFormaPagoT() {
        return idFormaPagoT;
    }

    public void setIdFormaPagoT(Integer idFormaPagoT) {
        this.idFormaPagoT = idFormaPagoT;
    }

    public double getMontoPlazo() {
        return montoPlazo;
    }

    public void setMontoPlazo(double montoPlazo) {
        this.montoPlazo = montoPlazo;
    }

    public double getMontoInicial() {
        return montoInicial;
    }

    public void setMontoInicial(double montoInicial) {
        this.montoInicial = montoInicial;
    }

    public int getMaxNroCuotas() {
        return maxNroCuotas;
    }

    public void setMaxNroCuotas(int maxNroCuotas) {
        this.maxNroCuotas = maxNroCuotas;
    }

    public void setCuotaInicial(double cuotaInicial) {
        this.cuotaInicial = cuotaInicial;
    }

    public double getCuotaInicial() {
        return cuotaInicial;
    }
    
    public List<TO_ObjetoTipo> getListCategorias() {
        return listCategorias;
    }

    public void setListCategorias(List<TO_ObjetoTipo> listCategorias) {
        this.listCategorias = listCategorias;
    }
}
