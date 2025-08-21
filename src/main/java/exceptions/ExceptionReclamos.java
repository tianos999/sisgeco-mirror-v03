package exceptions;

/**
 *
 * @author pk
 */
public class ExceptionReclamos extends ExceptionComercial{

    /**
     * Crea una nueva instancia de <code>ExceptionReclamos</code> sin detallar mensaje
     */
    public ExceptionReclamos() {
    }
    /**
     * Crea una nueva instancia de <code>ExceptionReclamos</code> detallando el mensaje
     */
    public ExceptionReclamos(String msg) {
        super(msg);
    }

}
