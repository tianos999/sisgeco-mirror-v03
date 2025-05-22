/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author jacosta
 */
public class ExceptionCronogramaFacturacion extends ExceptionComercial {

    public enum Error {

        NINGUNO,
        NO_EXISTE_CRONOGRAMA,
        CRONOGRAMA_YA_EXISTE,
        NO_EXISTE_CICLO
    }
    private final Error error;

    public ExceptionCronogramaFacturacion(String msg) {
        super(msg);
        error = Error.NINGUNO;
    }

    public ExceptionCronogramaFacturacion(String msg, Error error) {
        super(msg);
        this.error = error;
    }

    public Error getError() {
        return error;
    }
}
