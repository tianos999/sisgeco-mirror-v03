/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.ws.unicasesion;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 *
 * @author Cmop
 */
@Service
public class SesionesWs_old {

    private Map<String, SesionWsObject> sesionesActivas = new HashMap<String, SesionWsObject>();
    private Logger verlog = LoggerFactory.getLogger(SesionesWs_old.class);

    private SesionesWs_old() {
    }

    public void agregarSession(SesionWsObject s) {
        verlog.debug("Session Agregada -->" + s.getHttpSessionId());
        sesionesActivas.put(s.getHttpSessionId(), s);
    }

    public void quitarSession(String s) {
        verlog.debug("session destruir --> " + s);
        if (sesionesActivas.get(s) != null) {
            sesionesActivas.get(s).destruirSesion();
            sesionesActivas.remove(s);
        }
    }

    public Map<String, SesionWsObject> getSesionesActivas() {
        return sesionesActivas;
    }

    public static SesionesWs_old getInstance() {
        return SesionesWsHolder.INSTANCE;
    }

    private static class SesionesWsHolder {

        private static final SesionesWs_old INSTANCE = new SesionesWs_old();
    }
}
