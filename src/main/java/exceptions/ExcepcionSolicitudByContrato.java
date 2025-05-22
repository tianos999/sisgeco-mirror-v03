/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author pablojesus
 */
public class ExcepcionSolicitudByContrato extends ExceptionComercial {

    /**
     * Creates a new instance of <code>ExcepcionSolicitudByContrato</code> without detail message.
     */
    public ExcepcionSolicitudByContrato() {
    }

    /**
     * Constructs an instance of <code>ExcepcionSolicitudByContrato</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ExcepcionSolicitudByContrato(String msg) {
        super(msg);
    }
}
