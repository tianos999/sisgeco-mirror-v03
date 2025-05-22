/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author pablojesus
 */
public class ExceptionAdministrarPagos extends ExceptionComercial {

    /**
     * Creates a new instance of <code>ExceptionAdministrarCliente</code> without detail message.
     */
    public ExceptionAdministrarPagos() {
    }

    /**
     * Constructs an instance of <code>ExceptionAdministrarCliente</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ExceptionAdministrarPagos(String msg) {
        super(msg);
    }
}
