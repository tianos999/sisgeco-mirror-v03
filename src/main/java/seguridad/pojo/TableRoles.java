/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package seguridad.pojo;

import java.io.Serializable;

/**
 *
 * @author JACOSTA
 */
public class TableRoles implements Serializable{

    public TableRoles() {
    }

    public String getDescrol() {
        return descrol;
    }

    public void setDescrol(String descrol) {
        this.descrol = descrol;
    }

    public String getDescrolpadre() {
        return descrolpadre;
    }

    public void setDescrolpadre(String descrolpadre) {
        this.descrolpadre = descrolpadre;
    }

    public Integer getNumrol() {
        return numrol;
    }

    public void setNumrol(Integer numrol) {
        this.numrol = numrol;
    }

    public Integer getNumrolpadre() {
        return numrolpadre;
    }

    public void setNumrolpadre(Integer numrolpadre) {
        this.numrolpadre = numrolpadre;
    }    

    private Integer numrol;
    private String descrol;
    private Integer numrolpadre;
    private String descrolpadre;  
}
