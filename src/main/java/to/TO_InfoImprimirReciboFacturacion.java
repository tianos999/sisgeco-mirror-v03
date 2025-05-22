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
 * @author jacostap
 */
public class TO_InfoImprimirReciboFacturacion implements Serializable{
    private TO_ReciboFacturacionCabecera tO_ReciboFacturacionCabecera;
    private List<TO_ReciboFacturacionCargos> listaTOReciboFacturacionCargos;
    private TO_RecibosFacturacionDatos1 tO_RecibosFacturacionDatos1;
    private TO_RecibosFacturacionDatos2 tO_RecibosFacturacionDatos2;
    private List<TO_RecibosFacturacionDatos3> listaTOReciboFacturacionDatos3;
    private TO_RecibosFacturacionDatos4 tO_RecibosFacturacionDatos4;
    
    public TO_InfoImprimirReciboFacturacion() {
    }

    public TO_ReciboFacturacionCabecera gettO_ReciboFacturacionCabecera() {
        return tO_ReciboFacturacionCabecera;
    }

    public void settO_ReciboFacturacionCabecera(TO_ReciboFacturacionCabecera tO_ReciboFacturacionCabecera) {
        this.tO_ReciboFacturacionCabecera = tO_ReciboFacturacionCabecera;
    }

    public List<TO_ReciboFacturacionCargos> getListaTOReciboFacturacionCargos() {
        return listaTOReciboFacturacionCargos;
    }

    public void setListaTOReciboFacturacionCargos(List<TO_ReciboFacturacionCargos> listaTOReciboFacturacionCargos) {
        this.listaTOReciboFacturacionCargos = listaTOReciboFacturacionCargos;
    }

    public TO_RecibosFacturacionDatos1 gettO_RecibosFacturacionDatos1() {
        return tO_RecibosFacturacionDatos1;
    }

    public void settO_RecibosFacturacionDatos1(TO_RecibosFacturacionDatos1 tO_RecibosFacturacionDatos1) {
        this.tO_RecibosFacturacionDatos1 = tO_RecibosFacturacionDatos1;
    }

    public TO_RecibosFacturacionDatos2 gettO_RecibosFacturacionDatos2() {
        return tO_RecibosFacturacionDatos2;
    }

    public void settO_RecibosFacturacionDatos2(TO_RecibosFacturacionDatos2 tO_RecibosFacturacionDatos2) {
        this.tO_RecibosFacturacionDatos2 = tO_RecibosFacturacionDatos2;
    }

    public List<TO_RecibosFacturacionDatos3> getListaTOReciboFacturacionDatos3() {
        return listaTOReciboFacturacionDatos3;
    }

    public void setListaTOReciboFacturacionDatos3(List<TO_RecibosFacturacionDatos3> listaTOReciboFacturacionDatos3) {
        this.listaTOReciboFacturacionDatos3 = listaTOReciboFacturacionDatos3;
    }

    public TO_RecibosFacturacionDatos4 gettO_RecibosFacturacionDatos4() {
        return tO_RecibosFacturacionDatos4;
    }

    public void settO_RecibosFacturacionDatos4(TO_RecibosFacturacionDatos4 tO_RecibosFacturacionDatos4) {
        this.tO_RecibosFacturacionDatos4 = tO_RecibosFacturacionDatos4;
    }
    
}
