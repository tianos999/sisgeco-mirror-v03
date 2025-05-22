/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author Martin
 */
public class TO_TableBeanBinding_PlanMantenimientoMedidor {

    private Integer numPlanMantenimiento;
    private String idTipoPlanT;
    private String tipoPlanT;
    private String fecha;
    private int cantidad;
    private String numInscrip;
    private String nombre;
    private boolean ejecutado;

    public TO_TableBeanBinding_PlanMantenimientoMedidor(Integer numPlanMantenimiento, String idTipoPlanT, String tipoPlanT, String fecha, int cantidad, String numInscrip, String nombre, boolean ejecutado) {
        this.numPlanMantenimiento = numPlanMantenimiento;
        this.idTipoPlanT = idTipoPlanT;
        this.tipoPlanT = tipoPlanT;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.numInscrip = numInscrip;
        this.nombre = nombre;
        this.ejecutado = ejecutado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public boolean isEjecutado() {
        return ejecutado;
    }

    public void setEjecutado(boolean ejecutado) {
        this.ejecutado = ejecutado;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getIdTipoPlanT() {
        return idTipoPlanT;
    }

    public void setIdTipoPlanT(String idTipoPlanT) {
        this.idTipoPlanT = idTipoPlanT;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumInscrip() {
        return numInscrip;
    }

    public void setNumInscrip(String numInscrip) {
        this.numInscrip = numInscrip;
    }

    public Integer getNumPlanMantenimiento() {
        return numPlanMantenimiento;
    }

    public void setNumPlanMantenimiento(Integer numPlanMantenimiento) {
        this.numPlanMantenimiento = numPlanMantenimiento;
    }

    public String getTipoPlanT() {
        return tipoPlanT;
    }

    public void setTipoPlanT(String tipoPlanT) {
        this.tipoPlanT = tipoPlanT;
    }
    
    
}
