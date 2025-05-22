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
 * @author Matrix
 */
public class TO_MetasZonales implements Serializable{
    
    private Long idCorrZonal;
    private BigDecimal metaCobranzaPMO;
    private BigDecimal metaCobranzaPlanOperativo;

    public Long getIdCorrZonal() {
        return idCorrZonal;
    }

    public void setIdCorrZonal(Long idCorrZonal) {
        this.idCorrZonal = idCorrZonal;
    }

    public BigDecimal getMetaCobranzaPMO() {
        return metaCobranzaPMO;
    }

    public void setMetaCobranzaPMO(BigDecimal metaCobranzaPMO) {
        this.metaCobranzaPMO = metaCobranzaPMO;
    }

    public BigDecimal getMetaCobranzaPlanOperativo() {
        return metaCobranzaPlanOperativo;
    }

    public void setMetaCobranzaPlanOperativo(BigDecimal metaCobranzaPlanOperativo) {
        this.metaCobranzaPlanOperativo = metaCobranzaPlanOperativo;
    }
    
    
}
