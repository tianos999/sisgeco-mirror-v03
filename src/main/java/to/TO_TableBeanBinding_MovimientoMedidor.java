/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Martin
 */
public class TO_TableBeanBinding_MovimientoMedidor implements Serializable {

    private int numMovimiento;
    private String idTipoMovimiento;
    private String fecha;
    private String idMotivo;
    private String proyecto;
    private Boolean descartado;
    private String descTipoMovimiento;

    public TO_TableBeanBinding_MovimientoMedidor() {
    }

    public TO_TableBeanBinding_MovimientoMedidor(int numMovimiento, String idTipoMovimiento, String fecha, String idMotivo, String proyecto) {
        this.numMovimiento = numMovimiento;
        this.idTipoMovimiento = idTipoMovimiento;
        this.fecha = fecha;
        this.idMotivo = idMotivo;
        this.proyecto = proyecto;
    }

    public TO_TableBeanBinding_MovimientoMedidor(int numMovimiento, String idTipoMovimiento, String fecha, String idMotivo, String proyecto, Boolean descartado, String descTipoMovimiento) {
        this.numMovimiento = numMovimiento;
        this.idTipoMovimiento = idTipoMovimiento;
        this.fecha = fecha;
        this.idMotivo = idMotivo;
        this.proyecto = proyecto;
        this.descartado = descartado;
        this.descTipoMovimiento = descTipoMovimiento;
    }
    
    

    public Boolean getDescartado() {
        return descartado;
    }

    public void setDescartado(Boolean descartado) {
        this.descartado = descartado;
    }

    public String getDescTipoMovimiento() {
        return descTipoMovimiento;
    }

    public void setDescTipoMovimiento(String descTipoMovimiento) {
        this.descTipoMovimiento = descTipoMovimiento;
    }
    
    
    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getIdMotivo() {
        return idMotivo;
    }

    public void setIdMotivo(String idMotivo) {
        this.idMotivo = idMotivo;
    }

    public String getIdTipoMovimiento() {
        return idTipoMovimiento;
    }

    public void setIdTipoMovimiento(String idTipoMovimiento) {
        this.idTipoMovimiento = idTipoMovimiento;
    }

    public int getNumMovimiento() {
        return numMovimiento;
    }

    public void setNumMovimiento(int numMovimiento) {
        this.numMovimiento = numMovimiento;
    }

    public String getProyecto() {
        return proyecto;
    }

    public void setProyecto(String proyecto) {
        this.proyecto = proyecto;
    }
}
