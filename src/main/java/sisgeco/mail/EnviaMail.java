package sisgeco.mail;

import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import jakarta.activation.DataHandler;
import jakarta.activation.FileDataSource;
import jakarta.mail.Authenticator;
import jakarta.mail.BodyPart;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.internet.MimeUtility;
import jakarta.mail.util.ByteArrayDataSource;

@Component
public class EnviaMail {

    private static Logger verlog = LoggerFactory.getLogger(EnviaMail.class);
    private Session session;
    private MimeMessage message;
    private MimeMultipart multipartes;
    private final Properties props;
    
    
    /*
    @Value("${mail.usuario}") // JAFETH
    private String usuario;
    @Value("${mail.password}") // JAFETH
    private String password;
    */
    
    public EnviaMail() {
		this.props = new Properties();
    	
    }

    /*
    public EnviaMail(String usuario, String password) {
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

    public boolean conectarServidorMail() {
        try {
            //if (session != null && (session.getStore() != null && session.getStore().isConnected())) return true;            
            this.session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    //return new PasswordAuthentication(usuario, password); // JAFETH
                	return null;
                }  
            });           
            //verlog.info("correo autenticacion: " + usuario);
        /*}catch (NoSuchProviderException e) {
            verlog.warn("conectarServidorMail:****PROVEEDOR NO ENCONTRADO: ", e.toString());*/
        } catch (Exception e) {
            verlog.warn("conectarServidorMail:****EXCEPTION GENERAL: ", e);
        }
        return session != null;
    }
    
    public boolean conectarServidorMailDesdeNuevoCorreo(final String correo, final String clave) {
        try { 
            
            Properties props2 = new Properties();
            props2.put("mail.smtp.host", "smtp.office365.com");
            props2.put("mail.smtp.port", "587");
            props2.put("mail.smtp.auth", "true");
            props2.put("mail.smtp.starttls.enable", "true");
            props2.put("mail.smtp.ssl.protocols", "TLSv1.2");             
            
            this.session = Session.getInstance(props2, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {  
                    return new PasswordAuthentication(correo, clave);
                }
            });
            verlog.info("correo autenticacion: " + correo);            
        } catch (Exception e) {
            verlog.warn("conectarServidorMail:****EXCEPTION GENERAL: ", e);
        }
        return session != null;                
    }
    
    //public boolean completaDatos(String destinatario, String asunto, String mensaje, String rutaArchivo, String nombreArchivo, byte[] archivo) {
    public boolean completaDatos(String remitente, String destinatario, String asunto, String mensaje, String rutaArchivo, String nombreArchivo, byte[] archivo, Map archivosAdjuntos) {
        String[] args = {destinatario, asunto, mensaje, rutaArchivo, nombreArchivo}; //args[0] = destinatario; args[1] = asunto; args[2] = mensaje; args[3] = rutaArchivo;
        try {
            //System.setProperty("mail.mime.charset","Cp1252");
            this.message = new MimeMessage(this.session);
            this.message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(args[0]));
            //this.message.setSubject(args[1]);            
        //    MimeMessageHelper helper = new MimeMessageHelper(message, true);
            System.out.println("remitente_FROM: " + remitente);
            //this.message.setFrom(new InternetAddress("nilson.barrios@epsgrau.com.pe"));
            // helper.setFrom("nilson.barrios@epsgrau.com.pe");
         //   helper.setFrom(remitente);
            
            this.message.setSubject(args[1], "utf-8");  
            this.multipartes = new MimeMultipart();
            BodyPart bdp_texto = new MimeBodyPart();
            bdp_texto.setContent(args[2],"text/html; charset=utf-8");//agregado 17/01/2020 //bdp_texto.setText(args[2]);
            this.multipartes.addBodyPart(bdp_texto);
            try {
                if ((args[3] != null) && (!args[3].isEmpty())) {                    
                    BodyPart bdp_fichero = new MimeBodyPart();
                    bdp_fichero.setDataHandler(new DataHandler(new FileDataSource(args[3])));
                    bdp_fichero.setFileName(args[3]);
                    this.multipartes.addBodyPart(bdp_fichero);
                }
                
                if (archivo != null) {
                    BodyPart bdp_fichero = new MimeBodyPart();
                    ByteArrayDataSource bds = new ByteArrayDataSource(archivo, "application/pdf");
                    bdp_fichero.setDataHandler(new DataHandler(bds));
                    bdp_fichero.setFileName(MimeUtility.encodeText(nombreArchivo, "UTF-8", null));
                    this.multipartes.addBodyPart(bdp_fichero);
                }
                
                if (archivosAdjuntos != null) {
                    Iterator it = archivosAdjuntos.keySet().iterator();
                    while (it.hasNext()) {
                        String nombre = it.next().toString();
                        byte[] file = (byte[]) archivosAdjuntos.get(nombre);

                        BodyPart bdp_fichero = new MimeBodyPart();
                        ByteArrayDataSource bds = new ByteArrayDataSource(file, "application/pdf");
                        bdp_fichero.setDataHandler(new DataHandler(bds));
                        bdp_fichero.setFileName(MimeUtility.encodeText(nombre, "UTF-8", null));
                        this.multipartes.addBodyPart(bdp_fichero);
                    }
                }
                
            } catch (ArrayIndexOutOfBoundsException e) {
            } catch (Exception ex) {
                BodyPart bdp_textoError = new MimeBodyPart();
                bdp_textoError.setText("ERROR AL ADJUNTAR ARCHIVO" + ex);
                this.multipartes.addBodyPart(bdp_textoError);
                verlog.warn("EnviaMail.ejecutaEnvio",ex);
            }
            this.message.setContent(this.multipartes);
        } catch (MessagingException e) {
            return false;
        }
        return true;
    }

    public boolean ejecutarEnvio() {
        try {
            Transport.send(this.message);
        } catch (MessagingException ex) {
            verlog.warn("EnviaMail.ejecutaEnvio",ex);                        
            return false;
        }
        return true;
    }
    
    public boolean sendEmail(String destinatario, String asunto, String mensaje, String rutaArchivo, String nombreArchivo, byte[] archivo, Map archivosAdjuntos) {
        if (conectarServidorMail()) {
            
        	// JAFETH
        	//completaDatos(usuario, destinatario, asunto, mensaje, rutaArchivo, nombreArchivo, archivo, archivosAdjuntos);
            return ejecutarEnvio();
        }
        return false;
    }
    
    public boolean sendEmailDesdeNuevoCorreo(String remitente, String clave, String destinatario, String asunto, String mensaje, String rutaArchivo, String nombreArchivo, byte[] archivo, Map archivosAdjuntos) {
        if (conectarServidorMailDesdeNuevoCorreo(remitente, clave)) {
            completaDatos(remitente, destinatario, asunto, mensaje, rutaArchivo, nombreArchivo, archivo, archivosAdjuntos);
            return ejecutarEnvio();
        }
        return false;
    }
    
    
    
    public String getUsuario() {
        //return usuario;
    	
    	return null; // | JAFETH
    }

    public void setUsuario(String usuario) {
        //this.usuario = usuario;
    	// | JAFETH
    }
    
    
}
