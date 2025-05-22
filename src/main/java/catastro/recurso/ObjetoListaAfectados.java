/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.recurso;

import java.io.Serializable;

/**
 *
 * @author USUARIO
 */
public class ObjetoListaAfectados implements Serializable{
    
    private int num_inscripcion;
    private String motivo;

    public ObjetoListaAfectados(int num_inscripcion, String motivo) {
        this.num_inscripcion = num_inscripcion;
        this.motivo = motivo;
    }
    
    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(int num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }
    
}
