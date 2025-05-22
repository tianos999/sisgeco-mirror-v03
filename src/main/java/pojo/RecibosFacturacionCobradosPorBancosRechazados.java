/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author jacosta
 */
public class RecibosFacturacionCobradosPorBancosRechazados extends RecibosFacturacionCobradosPorBancos{

    public RecibosFacturacionCobradosPorBancosRechazados() {
    }

    public String getMotivoObservacion() {
        return motivoObservacion;
    }

    public void setMotivoObservacion(String motivoObservacion) {
        this.motivoObservacion = motivoObservacion;
    }
    
    private String motivoObservacion;
}
