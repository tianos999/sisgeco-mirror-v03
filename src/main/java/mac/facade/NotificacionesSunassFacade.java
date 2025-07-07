/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import org.springframework.stereotype.Service;

import mac.business.NotificacionesSunassBusinessLocal;

/**
 *
 * @author jacos
 */

@Service
public class NotificacionesSunassFacade implements NotificacionesSunassFacadeLocal {

	private NotificacionesSunassBusinessLocal notificacionesSunassBusinessLocal;

	public NotificacionesSunassFacade() {
	}

	public NotificacionesSunassBusinessLocal getNotificacionesSunassBusinessLocal() {
		return notificacionesSunassBusinessLocal;
	}

	public void setNotificacionesSunassBusinessLocal(
			NotificacionesSunassBusinessLocal notificacionesSunassBusinessLocal) {
		this.notificacionesSunassBusinessLocal = notificacionesSunassBusinessLocal;
	}

	@Override
	public String enviarNotificacionSunassCorreo(String idUsuario, String correoElectronicoDestinatario,
			String asuntoEmail, String mensajeMail, String rutaArchivoEnviarAdjunto) throws Exception {
		return this.notificacionesSunassBusinessLocal.enviarNotificacionSunassCorreo(idUsuario,
				correoElectronicoDestinatario, asuntoEmail, mensajeMail, rutaArchivoEnviarAdjunto);
	}
}
