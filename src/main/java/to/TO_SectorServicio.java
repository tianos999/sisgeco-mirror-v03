/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TO_SectorServicio implements Serializable, Comparable<TO_SectorServicio> {

    private int numSector;
    private int idProvincia;
    private int idDistrito;
    private String descripcionSector;
    private String descripcionProvincia;
    private String descripcionDistrito;
    private boolean habilitado;
    private boolean habilitadoSunass;
    private int numeroSunass;

    public TO_SectorServicio() {
    }

    public String getDescripcionSector() {
        return descripcionSector;
    }

    public void setDescripcionSector(String descripcionSector) {
        this.descripcionSector = descripcionSector;
    }

    public String getDescripcionDistrito() {
        return descripcionDistrito;
    }

    public void setDescripcionDistrito(String descripcionDistrito) {
        this.descripcionDistrito = descripcionDistrito;
    }

    public String getDescripcionProvincia() {
        return descripcionProvincia;
    }

    public void setDescripcionProvincia(String descripcionProvincia) {
        this.descripcionProvincia = descripcionProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getNumSector() {
        return numSector;
    }

    public void setNumSector(int numSector) {
        this.numSector = numSector;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public boolean isHabilitadoSunass() {
        return habilitadoSunass;
    }

    public void setHabilitadoSunass(boolean habilitadoSunass) {
        this.habilitadoSunass = habilitadoSunass;
    }

    public int getNumeroSunass() {
        return numeroSunass;
    }

    public void setNumeroSunass(int numeroSunass) {
        this.numeroSunass = numeroSunass;
    }

    @Override
    public int compareTo(TO_SectorServicio o) {
        int hab1 = this.habilitado? 1 : 100;
        int hab2 = o.habilitado? 1 : 100;
        return (this.getIdProvincia() * 10000 + this.getIdDistrito() * 1000 + this.getNumSector()*hab1) - (o.getIdProvincia() * 10000 + o.getIdDistrito() * 1000 + o.getNumSector()*hab2);
    }
}
