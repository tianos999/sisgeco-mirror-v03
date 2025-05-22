/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author jacostap
 */
public class DatosParaPagoEspecialSinSesion {
    private Long numSuministro;
    private String dniRecaudadorElectronico;
    private BigDecimal montoDeudaAPagar;
    private String tipoPagoElectronicoRecibo;
    private String idTransaccion;
    private List<Long> arrayIdsRecibosFacturacion;
    private String idCanal;

    public DatosParaPagoEspecialSinSesion() {
    }
    
    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getDniRecaudadorElectronico() {
        return dniRecaudadorElectronico;
    }

    public void setDniRecaudadorElectronico(String dniRecaudadorElectronico) {
        this.dniRecaudadorElectronico = dniRecaudadorElectronico;
    }

    public BigDecimal getMontoDeudaAPagar() {
        return montoDeudaAPagar;
    }

    public void setMontoDeudaAPagar(BigDecimal montoDeudaAPagar) {
        this.montoDeudaAPagar = montoDeudaAPagar;
    }

    public String getTipoPagoElectronicoRecibo() {
        return tipoPagoElectronicoRecibo;
    }

    public void setTipoPagoElectronicoRecibo(String tipoPagoElectronicoRecibo) {
        this.tipoPagoElectronicoRecibo = tipoPagoElectronicoRecibo;
    }

    public String getIdTransaccion() {
        return idTransaccion;
    }

    public void setIdTransaccion(String idTransaccion) {
        this.idTransaccion = idTransaccion;
    }

    public List<Long> getArrayIdsRecibosFacturacion() {
        return arrayIdsRecibosFacturacion;
    }

    public void setArrayIdsRecibosFacturacion(List<Long> arrayIdsRecibosFacturacion) {
        this.arrayIdsRecibosFacturacion = arrayIdsRecibosFacturacion;
    }

    public String getIdCanal() {
        return idCanal;
    }

    public void setIdCanal(String idCanal) {
        this.idCanal = idCanal;
    }
    
}
