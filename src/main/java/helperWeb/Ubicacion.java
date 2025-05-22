/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package helperWeb;

//import com.sun.webui.jsf.model.Option;

/**
 *
 * 
 */
    public class Ubicacion {//extends Option{

        private int codigo;
        private String nombre;
        private String codigoPais;
        private String codigoPostal;

    public Ubicacion(int codigo, String nombre, String codigoPais, String codigoPostal) {

        this.codigo = codigo;
        //super.setValue(codigo);
        this.nombre = nombre;
        //super.setLabel(nombre);
        this.codigoPais = codigoPais;
        this.codigoPostal = codigoPostal;

    }
}