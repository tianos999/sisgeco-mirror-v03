
package to;

import java.math.BigDecimal;

/**
 *
 * @author cesar
 */
public class TO_DetalleReciboFacturacion {

    long servicio;
    String descripcion;
    BigDecimal noimponible;
    BigDecimal importe;


    public TO_DetalleReciboFacturacion() {
    }

    public TO_DetalleReciboFacturacion(long servicio, String descripcion, BigDecimal noimponible, BigDecimal importe) {
        this.servicio = servicio;
        this.descripcion = descripcion;
        this.noimponible = noimponible;
        this.importe = importe;
    }

    public TO_DetalleReciboFacturacion(long servicio, String descripcion, BigDecimal importe){
        this.servicio = servicio;
        this.descripcion = descripcion;
        this.importe = importe;
    }

    public void setServicio(long servicio) {
        this.servicio = servicio;
    }

    public long getServicio() {
        return servicio;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setNoimponible(BigDecimal noimponible) {
        this.noimponible = noimponible;
    }

    public BigDecimal getNoimponible() {
        return noimponible;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    
    
    
            
            
}
