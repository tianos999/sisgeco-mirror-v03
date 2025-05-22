/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
public class DataUsuariosEmpresaPK implements Serializable{
    private String numSuministro;
    private Long numPredio;

    public DataUsuariosEmpresaPK() {
    }
    
    public String getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(String numSuministro) {
        this.numSuministro = numSuministro;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }
    
}
