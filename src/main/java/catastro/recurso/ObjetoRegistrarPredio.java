/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package catastro.recurso;

import comercial.entity.TbPredio;
import comercial.entity.TbPredioComplementario;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import java.io.Serializable;

/**
 *
 * @author cesar
 */
public class ObjetoRegistrarPredio implements Serializable{
    private TbPredio tbPredio;
    private TbPredioComplementario tbPredioComplementario;
    private TbPredioDireccion tbPredioDireccion;
    private TbPredioTitular tbPredioTitular;
    private long numPredio;
    
    public ObjetoRegistrarPredio() {
    }

    public ObjetoRegistrarPredio(TbPredio tbPredio, TbPredioComplementario tbPredioComplementario, TbPredioDireccion tbPredioDireccion, TbPredioTitular tbPredioTitular) {
        this.tbPredio = tbPredio;
        this.tbPredioComplementario = tbPredioComplementario;
        this.tbPredioDireccion = tbPredioDireccion;
        this.tbPredioTitular = tbPredioTitular;
    }

    public void setNumPredio(long numPredio) {
        this.numPredio = numPredio;
    }

    public long getNumPredio() {
        return numPredio;
    }

    
    public TbPredio getTbPredio() {
        return tbPredio;
    }

    public void setTbPredio(TbPredio tbPredio) {
        this.tbPredio = tbPredio;
    }

    public TbPredioComplementario getTbPredioComplementario() {
        return tbPredioComplementario;
    }

    public void setTbPredioComplementario(TbPredioComplementario tbPredioComplementario) {
        this.tbPredioComplementario = tbPredioComplementario;
    }

    public TbPredioDireccion getTbPredioDireccion() {
        return tbPredioDireccion;
    }

    public void setTbPredioDireccion(TbPredioDireccion tbPredioDireccion) {
        this.tbPredioDireccion = tbPredioDireccion;
    }

    public TbPredioTitular getTbPredioTitular() {
        return tbPredioTitular;
    }

    public void setTbPredioTitular(TbPredioTitular tbPredioTitular) {
        this.tbPredioTitular = tbPredioTitular;
    }
}
