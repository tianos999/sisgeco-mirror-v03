/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author Roberto Carlos
 */
public class TO_Suministro_Gestion_Cobranza {
    private Long numInscripcion;

    public TO_Suministro_Gestion_Cobranza(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
    
    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }        
}
