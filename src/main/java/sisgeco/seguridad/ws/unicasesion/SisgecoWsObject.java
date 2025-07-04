/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.ws.unicasesion;

import jakarta.websocket.Session;

/**
 *
 * @author cmop
 */
public class SisgecoWsObject {

    private Session sessionWs;
    private String httpSessionId;
    private String usuarioId;
    private String sisgecoWsId;
    private int USUARIO_LOGUEADO = 1;
}
