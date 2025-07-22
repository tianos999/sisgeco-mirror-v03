package exceptions;

/**
 *
 * @author pablojesus
 */
public class ExceptionAdministrarPredio extends ExceptionComercial {

    /**
	 * 
	 */
	private static final long serialVersionUID = -7349713867745843405L;

	/**
     * Creates a new instance of <code>ExceptionRegistrarSolicitud</code> without detail message.
     */
    public ExceptionAdministrarPredio() {
    }

    /**
     * Constructs an instance of <code>ExceptionRegistrarSolicitud</code> with the specified detail message.
     * @param msg the detail message.
     */
    public ExceptionAdministrarPredio(String msg) {
        super(msg);
    }
}