/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author Martin
 */
public class TO_TableBeanBinding_PruebaCMedidor {

    private int numPrueba;
    private String idTipoPruebaT;
    private String idResultadoT;
    private String idOperador;
    private Boolean flagManipulado;
    private String fecha;
    private Boolean flagSegundaPrueba;

    public TO_TableBeanBinding_PruebaCMedidor(int numPrueba, String idTipoPruebaT, String idResultadoT, String idOperador, Boolean flagManipulado, String fecha, Boolean flagSegundaPrueba) {
        this.numPrueba = numPrueba;
        this.idTipoPruebaT = idTipoPruebaT;
        this.idResultadoT = idResultadoT;
        this.idOperador = idOperador;
        this.flagManipulado = flagManipulado;
        this.fecha = fecha;
        this.flagSegundaPrueba = flagSegundaPrueba;
    }

    public Boolean getFlagSegundaPrueba() {
        return flagSegundaPrueba;
    }

    public void setFlagSegundaPrueba(Boolean flagSegundaPrueba) {
        this.flagSegundaPrueba = flagSegundaPrueba;
    }
    
    

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Boolean getFlagManipulado() {
        return flagManipulado;
    }

    public void setFlagManipulado(Boolean flagManipulado) {
        this.flagManipulado = flagManipulado;
    }

    public String getIdOperador() {
        return idOperador;
    }

    public void setIdOperador(String idOperador) {
        this.idOperador = idOperador;
    }

    public String getIdResultadoT() {
        return idResultadoT;
    }

    public void setIdResultadoT(String idResultadoT) {
        this.idResultadoT = idResultadoT;
    }

    public String getIdTipoPruebaT() {
        return idTipoPruebaT;
    }

    public void setIdTipoPruebaT(String idTipoPruebaT) {
        this.idTipoPruebaT = idTipoPruebaT;
    }

    public int getNumPrueba() {
        return numPrueba;
    }

    public void setNumPrueba(int numPrueba) {
        this.numPrueba = numPrueba;
    }
}
