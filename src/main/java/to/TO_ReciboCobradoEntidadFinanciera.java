/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author Administrador
 */
public class TO_ReciboCobradoEntidadFinanciera extends TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado{
    
    private String periodo;
    private Long idCorrRecFac;
    private String codRecibo;

    public TO_ReciboCobradoEntidadFinanciera() {
    }

    public String getCodRecibo() {
        return codRecibo;
    }

    public void setCodRecibo(String codRecibo) {
        this.codRecibo = codRecibo;
    }

    public Long getIdCorrRecFac() {
        return idCorrRecFac;
    }

    public void setIdCorrRecFac(Long idCorrRecFac) {
        this.idCorrRecFac = idCorrRecFac;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
    
}
