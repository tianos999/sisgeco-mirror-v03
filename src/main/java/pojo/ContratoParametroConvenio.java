/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author pjatoche
 */
public class ContratoParametroConvenio {

    private long numeroContrato;
    private String nombreCliente;
    private boolean autorizaInicial;
    private boolean autorizaCuotas;

    public ContratoParametroConvenio() {
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public long getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(long numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public boolean isAutorizaCuotas() {
        return autorizaCuotas;
    }

    public void setAutorizaCuotas(boolean autorizaCuotas) {
        this.autorizaCuotas = autorizaCuotas;
    }

    public boolean isAutorizaInicial() {
        return autorizaInicial;
    }

    public void setAutorizaInicial(boolean autorizaInicial) {
        this.autorizaInicial = autorizaInicial;
    }
}
