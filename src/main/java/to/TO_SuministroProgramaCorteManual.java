/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class TO_SuministroProgramaCorteManual implements Serializable{
    private Long numInscripcion;
    private String idTipoService;
    private Integer codTipoAccion;

    public TO_SuministroProgramaCorteManual() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdTipoService() {
        return idTipoService;
    }

    public void setIdTipoService(String idTipoService) {
        this.idTipoService = idTipoService;
    }

    public Integer getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(Integer codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }
    
}
