/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author jacostap
 */
@Embeddable
public class fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK implements Serializable{
    private static Logger verlog = LoggerFactory.getLogger(fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK.class);
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_sector_comercial")
    private Integer idSectorComercial;
    
    public fac_TableBeanBinding_Baja_Recibos_SectoresComercialesPK() {
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(Integer idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }
    
}
