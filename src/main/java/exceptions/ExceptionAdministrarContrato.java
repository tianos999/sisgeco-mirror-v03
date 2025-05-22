/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author kelly
 */
public class ExceptionAdministrarContrato extends ExceptionComercial{
            /**
     * Creates a new instance of <code>ExceptionRegistrarSolicitud</code> without detail message.
     */
    public ExceptionAdministrarContrato() {
    }

    /**
     * Constructs an instance of <code>ExceptionRegistrarSolicitud</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ExceptionAdministrarContrato(String msg) {
        super(msg);
    }

}
