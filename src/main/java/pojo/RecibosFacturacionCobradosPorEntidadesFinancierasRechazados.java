/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author Administrador
 */
public class RecibosFacturacionCobradosPorEntidadesFinancierasRechazados extends RecibosFacturacionCobradosPorEntidadesFinancieras{
    
    private String motivoObservacion;

    public RecibosFacturacionCobradosPorEntidadesFinancierasRechazados() {
    }

    public String getMotivoObservacion() {
        return motivoObservacion;
    }

    public void setMotivoObservacion(String motivoObservacion) {
        this.motivoObservacion = motivoObservacion;
    }    
    
}
