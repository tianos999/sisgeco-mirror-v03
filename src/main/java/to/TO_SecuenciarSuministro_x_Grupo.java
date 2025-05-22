/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author luico
 */
public class TO_SecuenciarSuministro_x_Grupo {
    Long num_inscripcion;
    int num_ruta;
    int secuencia;

    public TO_SecuenciarSuministro_x_Grupo(Long num_inscripcion, int num_ruta, int secuencia) {
        this.num_inscripcion = num_inscripcion;
        this.num_ruta = num_ruta;
        this.secuencia = secuencia;
    }

    public TO_SecuenciarSuministro_x_Grupo() {
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public int getNum_ruta() {
        return num_ruta;
    }

    public void setNum_ruta(int num_ruta) {
        this.num_ruta = num_ruta;
    }

    public int getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(int secuencia) {
        this.secuencia = secuencia;
    }
    
            
}
