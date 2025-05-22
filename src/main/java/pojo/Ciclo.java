/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;


public class Ciclo implements Serializable{
    private int idciclo;
    private int idprovincia;
    private int iddistrito;
    private String descripcion;

    public Ciclo(int idciclo, int idprovincia, int iddistrito, String descripcion) {
        this.idciclo = idciclo;
        this.idprovincia = idprovincia;
        this.iddistrito = iddistrito;
        this.descripcion = descripcion;
    }

    public Ciclo() {
    }   
    

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setIdciclo(int idciclo) {
        this.idciclo = idciclo;
    }

    public void setIddistrito(int iddistrito) {
        this.iddistrito = iddistrito;
    }

    public void setIdprovincia(int idprovincia) {
        this.idprovincia = idprovincia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getIdciclo() {
        return idciclo;
    }

    public int getIddistrito() {
        return iddistrito;
    }

    public int getIdprovincia() {
        return idprovincia;
    }
    
    
            
}
