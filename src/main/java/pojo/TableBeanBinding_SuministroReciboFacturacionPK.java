/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author test
 */
public class TableBeanBinding_SuministroReciboFacturacionPK implements Serializable{
    
    private Long numInscripcion;
    private Long idCorrRecibo;

    public TableBeanBinding_SuministroReciboFacturacionPK() {
    }

    public Long getIdCorrRecibo() {
        return idCorrRecibo;
    }

    public void setIdCorrRecibo(Long idCorrRecibo) {
        this.idCorrRecibo = idCorrRecibo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
        
}
