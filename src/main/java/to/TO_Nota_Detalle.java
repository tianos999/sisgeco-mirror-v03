/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author JACOSTA
 */
public class TO_Nota_Detalle implements Serializable {

    public TO_Nota_Detalle(Integer num_cuota, Double monto) {
        this.num_cuota = num_cuota;
        this.monto = monto;
    }

    public TO_Nota_Detalle() {
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public Integer getNum_cuota() {
        return num_cuota;
    }

    public void setNum_cuota(Integer num_cuota) {
        this.num_cuota = num_cuota;
    }

    @Override
    public String toString() {
        return "NUM CUOTA: " + num_cuota + " MONTO:" + monto;
    }
    private Integer num_cuota;
    private Double monto;
}
