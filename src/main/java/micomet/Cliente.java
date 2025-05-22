/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package micomet;

import javax.servlet.AsyncContext;

/**
 *
 * @author martin
 */
public class Cliente {

    private int idProvincia;
    private int idDistrito;
    private AsyncContext contextoAsincrono;

    public Cliente(int idProvincia, int idDistrito, AsyncContext contextoAsincrono) {
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.contextoAsincrono = contextoAsincrono;
    }

    public AsyncContext getContextoAsincrono() {
        return contextoAsincrono;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }
}