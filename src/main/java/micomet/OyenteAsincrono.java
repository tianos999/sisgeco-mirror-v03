/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package micomet;

import java.io.IOException;
import java.util.Queue;
import javax.servlet.AsyncEvent;
import javax.servlet.AsyncListener;

/**
 *
 * @author martin
 */
public class OyenteAsincrono implements AsyncListener {

    private Cliente ac;
    private Queue<Cliente> qc;

    public OyenteAsincrono(Queue<Cliente> qc, Cliente ac) {
        this.qc = qc;
        this.ac = ac;
    }

    @Override
    public void onComplete(AsyncEvent event) throws IOException {
        qc.remove(ac);
    }

    @Override
    public void onTimeout(AsyncEvent event) throws IOException {
        qc.remove(ac);
    }

    @Override
    public void onError(AsyncEvent event) throws IOException {
        qc.remove(ac);
    }

    @Override
    public void onStartAsync(AsyncEvent event) throws IOException {
    }
}