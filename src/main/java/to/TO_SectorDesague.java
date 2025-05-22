/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author christian
 */
public class TO_SectorDesague {
    
    private Integer numSectorDesague;
    private Integer idProvincia;
    private Integer idDistrito;
    private String descripcion;
    private Boolean habilitado;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getNumSectorDesague() {
        return numSectorDesague;
    }

    public void setNumSectorDesague(Integer numSectorDesague) {
        this.numSectorDesague = numSectorDesague;
    }
    
    
}
