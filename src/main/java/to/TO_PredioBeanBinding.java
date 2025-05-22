/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import pojo.TableBeanBinding_Predio;
import pojo.TableBeanBinding_PredioComplementario;
import pojo.TableBeanBinding_PredioDireccion;
import pojo.TableBeanBinding_PredioTitular;

/**
 *
 * @author Propietario
 */
public class TO_PredioBeanBinding implements Serializable {

    private TableBeanBinding_Predio tbbPredio;
    private TableBeanBinding_PredioComplementario tbbPredioComplementario;
    private TableBeanBinding_PredioDireccion tbbPredioDireccion;
    private TableBeanBinding_PredioTitular tbbPredioTitular;

    public TO_PredioBeanBinding() {
    }

    public TO_PredioBeanBinding(TableBeanBinding_Predio tbbPredio, TableBeanBinding_PredioComplementario tbbPredioComplementario, TableBeanBinding_PredioDireccion tbbPredioDireccion, TableBeanBinding_PredioTitular tbbPredioTitular) {
        this.tbbPredio = tbbPredio;
        this.tbbPredioComplementario = tbbPredioComplementario;
        this.tbbPredioDireccion = tbbPredioDireccion;
        this.tbbPredioTitular = tbbPredioTitular;
    }

    public TableBeanBinding_Predio getTbbPredio() {
        return tbbPredio;
    }

    public void setTbbPredio(TableBeanBinding_Predio tbbPredio) {
        this.tbbPredio = tbbPredio;
    }

    public TableBeanBinding_PredioComplementario getTbbPredioComplementario() {
        return tbbPredioComplementario;
    }

    public void setTbbPredioComplementario(TableBeanBinding_PredioComplementario tbbPredioComplementario) {
        this.tbbPredioComplementario = tbbPredioComplementario;
    }

    public TableBeanBinding_PredioDireccion getTbbPredioDireccion() {
        return tbbPredioDireccion;
    }

    public void setTbbPredioDireccion(TableBeanBinding_PredioDireccion tbbPredioDireccion) {
        this.tbbPredioDireccion = tbbPredioDireccion;
    }

    public TableBeanBinding_PredioTitular getTbbPredioTitular() {
        return tbbPredioTitular;
    }

    public void setTbbPredioTitular(TableBeanBinding_PredioTitular tbbPredioTitular) {
        this.tbbPredioTitular = tbbPredioTitular;
    }
}
