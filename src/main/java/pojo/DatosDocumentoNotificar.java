/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author Roberto Carlos
 */
public class DatosDocumentoNotificar {
        
    ObjetoNegociacion objetoNegociacion;

    public DatosDocumentoNotificar() {
    }

    public DatosDocumentoNotificar(ObjetoNegociacion objetoNegociacion) {
        this.objetoNegociacion = objetoNegociacion;
    }

    public ObjetoNegociacion getObjetoNegociacion() {
        return objetoNegociacion;
    }

    public void setObjetoNegociacion(ObjetoNegociacion objetoNegociacion) {
        this.objetoNegociacion = objetoNegociacion;
    }        
}
