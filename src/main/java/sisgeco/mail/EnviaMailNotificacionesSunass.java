/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.mail;

/**
 *
 * @author jacostap
 */
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.activation.DataHandler;
import jakarta.activation.FileDataSource;
import jakarta.mail.Authenticator;
import jakarta.mail.BodyPart;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.NoSuchProviderException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

@Component
public class EnviaMailNotificacionesSunass {
    private static Logger verlog = LoggerFactory.getLogger(EnviaMailNotificacionesSunass.class);
    private Session session;
    private MimeMessage message;
    private MimeMultipart multipartes;
    private final Properties props;
    
    /*
    private final String usuario;
    private final String password;
    
    public EnviaMailNotificacionesSunass(String usuario, String password) {
        props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.socketFactory.port", "465");
        props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.port", "465");
        this.usuario = usuario;
        this.password = password;
    }
    */
    
    public EnviaMailNotificacionesSunass() {
        props = new Properties();
    }

    public boolean conectarServidorDeCorreo(){
        try {
            if (session != null && (session.getStore() != null && session.getStore().isConnected())) {
                return true;
            }
            this.session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    //return new PasswordAuthentication(usuario, password); // JAFETH
                	
                	return null;
                }
            });
            verlog.info("EnviaMailNotificacionesSunass.conectarServidorDeCorreo: CONECTADO A SERVIDOR SMTP");
        } catch (NoSuchProviderException e) {
            verlog.warn("EnviaMailNotificacionesSunass.conectarServidorDeCorreo:****PROVEEDOR NO ENCONTRADO: ", e.toString());
        } catch (Exception e) {
            verlog.warn("EnviaMailNotificacionesSunass.conectarServidorDeCorreo:****EXCEPTION GENERAL: ", e);
        }
        return session != null;
    }

    public boolean completaDatosParaEnvio(String destinatario, String asunto, String mensaje, String rutaArchivo) {
        String args[] = new String[4];
        args[0] = destinatario;
        args[1] = asunto;
        args[2] = mensaje;
        args[3] = rutaArchivo;
        try {
            this.message = new MimeMessage(this.session);
            this.message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(args[0]));
            this.message.setSubject(args[1]);
            this.multipartes = new MimeMultipart();

            BodyPart bdp_texto = new MimeBodyPart();
            bdp_texto.setContent(args[2],"text/html; charset=utf-8");
            this.multipartes.addBodyPart(bdp_texto);
            try {
                if ((args[3] != null) && (!args[3].isEmpty())) {
                    BodyPart bdp_fichero = new MimeBodyPart();
                    bdp_fichero.setDataHandler(new DataHandler(new FileDataSource(args[3])));
                    bdp_fichero.setFileName(args[3]);
                    this.multipartes.addBodyPart(bdp_fichero);
                }
            } catch (ArrayIndexOutOfBoundsException e) {
            } catch (Exception ex) {
                BodyPart bdp_textoError = new MimeBodyPart();
                bdp_textoError.setText("ERROR AL ADJUNTAR ARCHIVO" + ex);
                this.multipartes.addBodyPart(bdp_textoError);
                verlog.warn("EnviaMailNotificacionesSunass.completaDatosParaEnvio",ex);
            }
            this.message.setContent(this.multipartes);
        } catch (MessagingException e) {
            return false;
        }
        return true;
    }

    public boolean enviarCorreo() {
        try {
            Transport.send(this.message);
        } catch (MessagingException ex) {
            verlog.warn("EnviaMailNotificacionesSunass.enviarCorreo",ex);
            return false;
        }
        return true;
    }
    
    public String obtenerCorreoElectronicoEmisor(){
        //return this.usuario; // TODO: JAFETH
    	
    	return null;
    }
}
