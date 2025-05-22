/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;

/**
 *
 * @author Vanessa Velarde Silva
 */
public class CategoriaBean implements Serializable{

    public CategoriaBean() {
    }

    public CategoriaBean(int codCat, String descripcionCat) {
        this.codCat = codCat;
        this.descripcionCat = descripcionCat;
    }



    public int getCodCat() {
        return codCat;
    }

    public void setCodCat(int codCat) {
        this.codCat = codCat;
    }


    
   
    public String getDescripcionCat() {
        return descripcionCat;
    }

    public void setDescripcionCat(String descripcionCat) {
        this.descripcionCat = descripcionCat;
    }

    @Override
    public String toString(){
        return this.codCat + " - " + this.descripcionCat;
    }




    private int codCat;
    private String descripcionCat;

}
