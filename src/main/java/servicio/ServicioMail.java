package servicio;

import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

@Service
public class ServicioMail {

    private MailSender mailSender;
    private SimpleMailMessage simpleMailMessage;

    public void setSimpleMailMessage(SimpleMailMessage simpleMailMessage) {
        this.simpleMailMessage = simpleMailMessage;
    }

    public void setMailSender(MailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendMail(String usuario, String content,String destino) {
        SimpleMailMessage message = new SimpleMailMessage(simpleMailMessage);
        message.setTo(destino);
        message.setText(String.format(simpleMailMessage.getText(), usuario, content));
        mailSender.send(message);
    }
}
