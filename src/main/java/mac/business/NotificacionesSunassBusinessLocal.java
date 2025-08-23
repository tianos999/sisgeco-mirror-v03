package mac.business;

/**
 *
 * @author jacos
 */
public interface NotificacionesSunassBusinessLocal {
	public String enviarNotificacionSunassCorreo(String idUsuario, String correoElectronicoDestinatario,
			String asuntoEmail, String mensajeMail, String rutaArchivoEnviarAdjunto) throws Exception;
}
