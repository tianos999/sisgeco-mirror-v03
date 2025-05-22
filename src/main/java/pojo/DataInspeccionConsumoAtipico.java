/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author LuisGabriel
 */
public class DataInspeccionConsumoAtipico {
 
    private Long numInscripcion;
    private Integer idPeriodoAnio;
    private Integer idPeriodoMes;
    private DataInspeccionInternaConsumoAtipico dataInspeccionInternaConsumoAtipico;
    private DataInspeccionExternaConsumoAtipico dataInspeccionExternaConsumoAtipico;

    public DataInspeccionConsumoAtipico() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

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

    public DataInspeccionInternaConsumoAtipico getDataInspeccionInternaConsumoAtipico() {
        return dataInspeccionInternaConsumoAtipico;
    }

    public void setDataInspeccionInternaConsumoAtipico(DataInspeccionInternaConsumoAtipico dataInspeccionInternaConsumoAtipico) {
        this.dataInspeccionInternaConsumoAtipico = dataInspeccionInternaConsumoAtipico;
    }

    public DataInspeccionExternaConsumoAtipico getDataInspeccionExternaConsumoAtipico() {
        return dataInspeccionExternaConsumoAtipico;
    }

    public void setDataInspeccionExternaConsumoAtipico(DataInspeccionExternaConsumoAtipico dataInspeccionExternaConsumoAtipico) {
        this.dataInspeccionExternaConsumoAtipico = dataInspeccionExternaConsumoAtipico;
    }
    
}
