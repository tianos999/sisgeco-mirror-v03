/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

/**
 *
 * @author martin
 */

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Embeddable
public class fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK implements Serializable{
    private static Logger verlog = LoggerFactory.getLogger(fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK.class);
    public fac_TableBeanBinding_Baja_Recibos_RutasRepartoPK(){}

    @Column(name = "id_sector_comercial")
    private Integer idSectorComercial;
    @Column(name = "num_ruta_reparto")
    private Integer numRutaReparto;

    public Integer getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(Integer idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }

    public Integer getNumRutaReparto() {
        return numRutaReparto;
    }

    public void setNumRutaReparto(Integer numRutaReparto) {
        this.numRutaReparto = numRutaReparto;
    }

}
