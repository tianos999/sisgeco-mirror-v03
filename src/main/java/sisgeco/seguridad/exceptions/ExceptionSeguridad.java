/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.exceptions;

/**
 *
 * @author cristina
 */
public class ExceptionSeguridad extends RuntimeException {

    /**
     * Creates a new instance of <code>ExceptionComercial</code> without detail message.
     */
    public ExceptionSeguridad() {
    }

    /**
     * Constructs an instance of <code>ExceptionComercial</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ExceptionSeguridad(String msg) {
        super(msg);
    }

    @Override
    public String toString() {
        String message = getMessage();
        return message==null? "":message;
    }
}

