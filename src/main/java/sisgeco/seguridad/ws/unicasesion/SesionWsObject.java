package sisgeco.seguridad.ws.unicasesion;

import jakarta.servlet.http.HttpSession;

/**
 *
 * @author Cmop
 */
public class SesionWsObject {

    private HttpSession sesion;
    private String httpSessionId;

    public SesionWsObject(HttpSession sesion) {
        this.sesion = sesion;
        this.httpSessionId = sesion.getId();
    }

    public SesionWsObject(String httpSessionId) {
        this.httpSessionId = httpSessionId;
    }

    public HttpSession getSesion() {
        return sesion;
    }

    public void setSesion(HttpSession sesion) {
        this.sesion = sesion;
    }

    public String getHttpSessionId() {
        return httpSessionId;
    }

    public void setHttpSessionId(String httpSessionId) {
        this.httpSessionId = httpSessionId;
    }

    public boolean destruirSesion() {
        boolean rpta = true;
        try {
            sesion.invalidate();
        } catch (Exception e) {
            
        }
        return rpta;
    }
}
