/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import org.springframework.beans.factory.annotation.Autowired;

import exceptions.ExceptionComercial;
import seguridad.servicios.ServicioUsuario;
import sisgeco.mail.EnviaMailNotificacionesSunass;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author jacos
 */
public class NotificacionesSunassBusiness implements NotificacionesSunassBusinessLocal {
    
    @Autowired
    private EnviaMailNotificacionesSunass mensajeroNotificacionesSunass;
    @Autowired
    private ServicioUsuario servicioUsuario;

    public NotificacionesSunassBusiness() {
    }
    
    public EnviaMailNotificacionesSunass getMensajeroNotificacionesSunass() {
        return mensajeroNotificacionesSunass;
    }

    public void setMensajeroNotificacionesSunass(EnviaMailNotificacionesSunass mensajeroNotificacionesSunass) {
        this.mensajeroNotificacionesSunass = mensajeroNotificacionesSunass;
    }
    
    @Override
    public String enviarNotificacionSunassCorreo(String idUsuario, String correoElectronicoDestinatario, String asuntoEmail, String mensajeMail, String rutaArchivoEnviarAdjunto) throws Exception {
        TbUsuario tbUsuario = this.servicioUsuario.getUsuario(idUsuario);
        Boolean seEnvioCorreo = Boolean.FALSE;
        String mensajeEnvioCorreo = null;
        if(tbUsuario == null) {
            throw new ExceptionComercial("USUARIO NO ENCONTRADO");
        }
        if(!tbUsuario.getFlagHabilitado()) {
            throw new ExceptionComercial("USUARIO ANULADO");
        }        
        if (this.mensajeroNotificacionesSunass.conectarServidorDeCorreo()) {
            if(this.mensajeroNotificacionesSunass.completaDatosParaEnvio(correoElectronicoDestinatario, asuntoEmail, mensajeMail, rutaArchivoEnviarAdjunto)){
                seEnvioCorreo = this.mensajeroNotificacionesSunass.enviarCorreo();
            } else {
                throw new ExceptionComercial("ERROR AL COMPLETAR DATOS PARA ENVÍO.");
            }
        } else {
            throw new ExceptionComercial("NO SE PUDO CONECTAR A SERVIDOR SMTP.");
        }
        if(!seEnvioCorreo) {
            throw new ExceptionComercial("NO SE PUDO ENVIAR CORREO.");
        } 
        mensajeEnvioCorreo = "SE ENVIÓ CORREO SATISFACTORIAMENTE.";
        return mensajeEnvioCorreo;
    }
}
