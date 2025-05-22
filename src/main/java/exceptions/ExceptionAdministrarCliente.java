/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author pablojesus
 */
public class ExceptionAdministrarCliente extends ExceptionComercial {

    /**
     * Creates a new instance of <code>ExceptionAdministrarCliente</code> without detail message.
     */
    public ExceptionAdministrarCliente() {
    }

    /**
     * Constructs an instance of <code>ExceptionAdministrarCliente</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ExceptionAdministrarCliente(String msg) {
        super(msg);
    }
}
