/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbGrupo;
import comercial.entity.TbSuministro;
import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author pablojesus
 */
public class Suministro extends TbSuministro implements Serializable {

    private BigInteger numInscripcion;
    private BigInteger numInscripcionPadre;
    private Integer numGrupo;

    public Suministro() {
    }

    public Suministro(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        super.setNumInscripcion(numInscripcion.longValue());
        this.numInscripcion = numInscripcion;
    }

    @Override
    public Long getNumInscripcion() {
        return numInscripcion.longValue();
    }

    @Override
    public Long getNumInscripcionPadre() {
        if (numInscripcionPadre != null) {
            return numInscripcionPadre.longValue();
        }
        return null;
    }

    public void setNumInscripcionPadre(BigInteger numInscripcionPadre) {
        if (numInscripcionPadre != null) {
            super.setNumInscripcionPadre(numInscripcionPadre.longValue());
            this.numInscripcionPadre = numInscripcionPadre;
        } else {
            super.setNumInscripcionPadre(null);
            this.numInscripcionPadre = null;
        }
    }

    public void setNumGrupo(Integer numGrupo) {
        this.numGrupo = numGrupo;
        if (numGrupo != null) {
            setTbGrupo(new TbGrupo(this.numGrupo));
        }
    }

    public Integer getNumGrupo() {
        return numGrupo;
    }
}
