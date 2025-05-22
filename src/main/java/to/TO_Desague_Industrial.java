/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author jacos
 */
public class TO_Desague_Industrial implements Serializable {
    private Long idCorrDesagueIndustrial;
    private String abreviatura;
    private String descripcion;
    private BigDecimal valorMaximoTolerable;
    private String nameColumn;
    
    public TO_Desague_Industrial() {
    }

    public Long getIdCorrDesagueIndustrial() {
        return idCorrDesagueIndustrial;
    }

    public void setIdCorrDesagueIndustrial(Long idCorrDesagueIndustrial) {
        this.idCorrDesagueIndustrial = idCorrDesagueIndustrial;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getValorMaximoTolerable() {
        return valorMaximoTolerable;
    }

    public void setValorMaximoTolerable(BigDecimal valorMaximoTolerable) {
        this.valorMaximoTolerable = valorMaximoTolerable;
    }

    public String getNameColumn() {
        return nameColumn;
    }

    public void setNameColumn(String nameColumn) {
        this.nameColumn = nameColumn;
    }
}
