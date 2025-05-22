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
import java.math.BigInteger;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Embeddable
public class fac_TableBeanBinding_Baja_Recibos_Datos3PK implements Serializable{
    private static Logger verlog = LoggerFactory.getLogger(fac_TableBeanBinding_Baja_Recibos_Datos3PK.class);
    public fac_TableBeanBinding_Baja_Recibos_Datos3PK(){}
    @Column(name = "id_periodo_anio")
    private Integer idPeriodoAnio;
    @Column(name = "id_periodo_mes")
    private Integer idPeriodoMes;
    @Column(name = "num_inscripcion")
    private BigInteger numInscripcion;

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
}
