/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

/**
 *
 * @author jacos
 */
public interface NotificacionesSunassBusinessLocal {
	public String enviarNotificacionSunassCorreo(String idUsuario, String correoElectronicoDestinatario,
			String asuntoEmail, String mensajeMail, String rutaArchivoEnviarAdjunto) throws Exception;
}
