/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.bancos.modelo.archivos;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author Administrador
 */
public class ArchivoInterpretado<T> {
    
    /**
     * Cuenta Bancaria de la EPS
     */
    private Long cuentaEPS;
    /**
     * Fecha en que se ejecuta el proceso
     */
    private Date fechaProceso = new Date();
    /**
     * Para el archivo Continental indica el día de cobranza
     */

    private List<T> registros = new ArrayList<T> ();
    
    public Long getCuentaEPS() {
        return cuentaEPS;
    }

    public void setCuentaEPS(Long cuentaEPS) {
        this.cuentaEPS = cuentaEPS;
    }

    public int size() {
        return registros.size();
    }

    public boolean isEmpty() {
        return registros.isEmpty();
    }

    public boolean add(T e) {
        return registros.add(e);
    }

    public T get(int index) {
        return registros.get(index);
    }

    public Date getFechaProceso() {
        return fechaProceso;
    }
}
