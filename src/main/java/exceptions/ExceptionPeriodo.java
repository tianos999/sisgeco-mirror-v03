/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author pablojesus
 */
public class ExceptionPeriodo extends ExceptionComercial {
    
    /**
     * Constructs an instance of <code>ExceptionPeriodo</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ExceptionPeriodo() {
        super("PERIODO NO HA SIDO ABIERTO");
    }
}
