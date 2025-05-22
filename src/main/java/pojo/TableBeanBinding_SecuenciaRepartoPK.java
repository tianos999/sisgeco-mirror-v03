/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Embeddable;

/**
 *
 * @author jacostap
 */
@Embeddable
public class TableBeanBinding_SecuenciaRepartoPK implements Serializable{
    private Integer numSecReparto;
    private long numInscripcion;

    public TableBeanBinding_SecuenciaRepartoPK() {
    }

    public Integer getNumSecReparto() {
        return numSecReparto;
    }

    public void setNumSecReparto(Integer numSecReparto) {
        this.numSecReparto = numSecReparto;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
    
}
