/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author Luis Gabriel
 */
public class TO_RecibosMastercardDepositosComerciales {
 
    private BigInteger id_recaudacion_diaria;
    private BigInteger id_recaudacion_diaria_sustento;
    private String recibo;
    private BigInteger suministro;
    private BigDecimal monto;
    private String hora;
    private String id_tarjeta_adicional;

    public TO_RecibosMastercardDepositosComerciales() {
    }
    
    

    public BigInteger getId_recaudacion_diaria() {
        return id_recaudacion_diaria;
    }

    public void setId_recaudacion_diaria(BigInteger id_recaudacion_diaria) {
        this.id_recaudacion_diaria = id_recaudacion_diaria;
    }

    public BigInteger getId_recaudacion_diaria_sustento() {
        return id_recaudacion_diaria_sustento;
    }

    public void setId_recaudacion_diaria_sustento(BigInteger id_recaudacion_diaria_sustento) {
        this.id_recaudacion_diaria_sustento = id_recaudacion_diaria_sustento;
    }

    public String getRecibo() {
        return recibo;
    }

    public void setRecibo(String recibo) {
        this.recibo = recibo;
    }

    public BigInteger getSuministro() {
        return suministro;
    }

    public void setSuministro(BigInteger suministro) {
        this.suministro = suministro;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getId_tarjeta_adicional() {
        return id_tarjeta_adicional;
    }

    public void setId_tarjeta_adicional(String id_tarjeta_adicional) {
        this.id_tarjeta_adicional = id_tarjeta_adicional;
    }
    
}
