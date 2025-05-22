/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author pablojesus
 */
public class ExceptionAdministrarSuministro extends ExceptionComercial {

    /**
     * Creates a new instance of <code>ExceptionRegistrarSolicitud</code> without detail message.
     */
    public ExceptionAdministrarSuministro() {
    }

    /**
     * Constructs an instance of <code>ExceptionRegistrarSolicitud</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ExceptionAdministrarSuministro(String msg) {
        super(msg);
    }
}
