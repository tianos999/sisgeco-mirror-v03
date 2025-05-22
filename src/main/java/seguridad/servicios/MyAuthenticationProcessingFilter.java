/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package seguridad.servicios;



import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;



/**
 *
 * @author USUARIO
 */

public class MyAuthenticationProcessingFilter extends UsernamePasswordAuthenticationFilter {
    private UserDetailsService usrServ;


    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, Authentication authResult) throws IOException, ServletException  {
        super.successfulAuthentication(request,response,authResult) ;
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest hsr, HttpServletResponse hsr1, AuthenticationException ae) throws IOException, ServletException
    {
        super.unsuccessfulAuthentication(hsr,hsr1,ae);
    }

    public UserDetailsService getUsrServ() {
       return usrServ;
    }

    public void setUsrServ(UserDetailsService usrServ) {
        this.usrServ = usrServ;
    }
}