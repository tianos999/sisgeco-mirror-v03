/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author luico
 */
public class TO_CategoriasACriticar {
    
    int cod_categoria;
    int porcentaje;

    public int getCod_categoria() {
        return cod_categoria;
    }

    public void setCod_categoria(int cod_categoria) {
        this.cod_categoria = cod_categoria;
    }

    public int getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(int porcentaje) {
        this.porcentaje = porcentaje;
    }

    public TO_CategoriasACriticar() {
    }

    public TO_CategoriasACriticar(int cod_categoria, int porcentaje) {
        this.cod_categoria = cod_categoria;
        this.porcentaje = porcentaje;
    }
    
    
}
