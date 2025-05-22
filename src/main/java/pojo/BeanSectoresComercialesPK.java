/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Embeddable;

/**
 *
 * @author jacos
 */
@Embeddable
public class BeanSectoresComercialesPK implements Serializable{
    private int idProvincia;
    private int idDistrito;
    private int idSectorComercial;

    public BeanSectoresComercialesPK() {
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(int idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }
}
