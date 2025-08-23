package mac.facade;

/**
 *
 * @author jacos
 */
public interface NotificacionesSunassFacadeLocal {
	public String enviarNotificacionSunassCorreo(String idUsuario, String correoElectronicoDestinatario,
			String asuntoEmail, String mensajeMail, String rutaArchivoEnviarAdjunto) throws Exception;
}
