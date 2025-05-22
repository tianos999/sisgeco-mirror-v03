/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author test
 */
public class ResolucionParaNegociacion {
    
    String visto;
    String materiaControvertida;
    String analisis;
    String resolucion;
    String articuloBase1;
    String articuloBase2;

    public ResolucionParaNegociacion() {
    }

    public ResolucionParaNegociacion(String visto, String materiaControvertida, String analisis, String resolucion, String articuloBase1, String articuloBase2) {
        this.visto = visto;
        this.materiaControvertida = materiaControvertida;
        this.analisis = analisis;
        this.resolucion = resolucion;
        this.articuloBase1 = articuloBase1;
        this.articuloBase2 = articuloBase2;
    }

    public ResolucionParaNegociacion(String visto, String materiaControvertida, String analisis, String resolucion) {
        this.visto = visto;
        this.materiaControvertida = materiaControvertida;
        this.analisis = analisis;
        this.resolucion = resolucion;        
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }

    public String getMateriaControvertida() {
        return materiaControvertida;
    }

    public void setMateriaControvertida(String materiaControvertida) {
        this.materiaControvertida = materiaControvertida;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public String getVisto() {
        return visto;
    }

    public void setVisto(String visto) {
        this.visto = visto;
    }

    public String getArticuloBase1() {
        return articuloBase1;
    }

    public void setArticuloBase1(String articuloBase1) {
        this.articuloBase1 = articuloBase1;
    }

    public String getArticuloBase2() {
        return articuloBase2;
    }

    public void setArticuloBase2(String articuloBase2) {
        this.articuloBase2 = articuloBase2;
    }
              
}
