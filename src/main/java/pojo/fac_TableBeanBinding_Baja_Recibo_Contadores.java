/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

/**
 *
 * @author martin
 */
@Entity
public class fac_TableBeanBinding_Baja_Recibo_Contadores implements Serializable {

    protected static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue
    protected BigInteger contador;

    public void setContador(BigInteger contador) {
        this.contador = contador;
    }

    public BigInteger getContador() {
        return contador;
    }

}
