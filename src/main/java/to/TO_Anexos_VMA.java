/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author jacos
 */
public class TO_Anexos_VMA implements Serializable {
    private List<TO_Desague_Industrial> listaAnexo1;
    private List<TO_Desague_Industrial> listaAnexo2;
    private List<TO_Desague_Industrial_Rangos> listaRangos;
    public TO_Anexos_VMA() {
    }
    
    public List<TO_Desague_Industrial> getListaAnexo1() {
        return listaAnexo1;
    }

    public void setListaAnexo1(List<TO_Desague_Industrial> listaAnexo1) {
        this.listaAnexo1 = listaAnexo1;
    }

    public List<TO_Desague_Industrial> getListaAnexo2() {
        return listaAnexo2;
    }

    public void setListaAnexo2(List<TO_Desague_Industrial> listaAnexo2) {
        this.listaAnexo2 = listaAnexo2;
    }

    public List<TO_Desague_Industrial_Rangos> getListaRangos() {
        return listaRangos;
    }

    public void setListaRangos(List<TO_Desague_Industrial_Rangos> listaRangos) {
        this.listaRangos = listaRangos;
    }
}
