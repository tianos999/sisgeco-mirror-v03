/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;
import pojo.Ciclo;

/**
 *
 * @author cesar
 */
public class TO_SuministroCiclos implements Serializable {

    private Long numInscripcion;
    private Integer numCiclo;
    private List<Ciclo> listaCiclos;
    private Integer idProvincia;
    private Integer idDistrito;

    public TO_SuministroCiclos(Long numInscripcion, Integer numCiclo, List<Ciclo> listaCiclos) {
        this.numInscripcion = numInscripcion;
        this.numCiclo = numCiclo;
        this.listaCiclos = listaCiclos;
    }

    public TO_SuministroCiclos() {
    }

    public void setListaCiclos(List<Ciclo> listaCiclos) {
        this.listaCiclos = listaCiclos;
    }

    public void setNumCiclo(Integer numCiclo) {
        this.numCiclo = numCiclo;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public List<Ciclo> getListaCiclos() {
        return listaCiclos;
    }

    public Integer getNumCiclo() {
        return numCiclo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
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
    
}
