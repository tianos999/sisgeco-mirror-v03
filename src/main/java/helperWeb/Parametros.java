/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package helperWeb;

import jakarta.faces.context.FacesContext;

/**
 *
 * 
 */
public class Parametros {

    public static void logueo(){
        try{
                FacesContext facesContext = FacesContext.getCurrentInstance();
                facesContext.getExternalContext().redirect("VSF_SinLogueo.jsp");
            }catch( Exception e ){
                
                
            }
    }
    public static void goTbMarca(){
        try{
                FacesContext facesContext = FacesContext.getCurrentInstance();
                facesContext.getExternalContext().redirect("VJSF_ListaTbMarca.jsp");
            }catch( Exception e ){
                
                
            }
    }
    public static void goTbModelo(){
        try{
                FacesContext facesContext = FacesContext.getCurrentInstance();
                facesContext.getExternalContext().redirect("VJSF_ListaTbModelo.jsp");
            }catch( Exception e ){
                
                
            }
    }
}
