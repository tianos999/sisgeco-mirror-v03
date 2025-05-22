/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.beans;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author test
 */
public class FactibilidadCroquis implements Serializable{
    
    private BigInteger num_factibilidad;
    private String imagen_croquis;

    public FactibilidadCroquis() {
    }

    public String getImagen_croquis() {
        return imagen_croquis;
    }

    public void setImagen_croquis(String imagen_croquis) {
        this.imagen_croquis = imagen_croquis;
    }

    public BigInteger getNum_factibilidad() {
        return num_factibilidad;
    }

    public void setNum_factibilidad(BigInteger num_factibilidad) {
        this.num_factibilidad = num_factibilidad;
    }
}
