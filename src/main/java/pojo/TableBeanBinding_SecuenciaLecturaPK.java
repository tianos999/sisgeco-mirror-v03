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
public class TableBeanBinding_SecuenciaLecturaPK implements Serializable{
    private Integer numSecLectura;
    private long numInscripcion;

    public TableBeanBinding_SecuenciaLecturaPK() {
    }

    public Integer getNumSecLectura() {
        return numSecLectura;
    }

    public void setNumSecLectura(Integer numSecLectura) {
        this.numSecLectura = numSecLectura;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
    
}
