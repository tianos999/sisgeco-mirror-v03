/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import pojo.entity.TableBeanBinding_MovimientoMedidor;

/**
 *
 * @author christian
 */
public class TO_MedidorUltimoMovimiento {
    private String idMedidor;
    private Long numInscripcion;
    private String titular;
    private String direccion;    
    private TableBeanBinding_MovimientoMedidor ultimoMovimiento;
    private int cantMovimientos;
    private int cantPruebas;
    private String idEstadoMedidor;
    private String descEstadoMedidor;
    private Boolean tieneMovimientos;
    private String idDiametro;

    public TO_MedidorUltimoMovimiento() {
    }
    
    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TableBeanBinding_MovimientoMedidor getUltimoMovimiento() {
        return ultimoMovimiento;
    }

    public void setUltimoMovimiento(TableBeanBinding_MovimientoMedidor ultimoMovimiento) {
        this.ultimoMovimiento = ultimoMovimiento;
    }

    public int getCantMovimientos() {
        return cantMovimientos;
    }

    public void setCantMovimientos(int cantMovimientos) {
        this.cantMovimientos = cantMovimientos;
    }

    public int getCantPruebas() {
        return cantPruebas;
    }

    public void setCantPruebas(int cantPruebas) {
        this.cantPruebas = cantPruebas;
    }

    public String getDescEstadoMedidor() {
        return descEstadoMedidor;
    }

    public void setDescEstadoMedidor(String descEstadoMedidor) {
        this.descEstadoMedidor = descEstadoMedidor;
    }

    public String getIdEstadoMedidor() {
        return idEstadoMedidor;
    }

    public void setIdEstadoMedidor(String idEstadoMedidor) {
        this.idEstadoMedidor = idEstadoMedidor;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Boolean getTieneMovimientos() {
        return tieneMovimientos;
    }

    public void setTieneMovimientos(Boolean tieneMovimientos) {
        this.tieneMovimientos = tieneMovimientos;
    }

    public String getIdDiametro() {
        return idDiametro;
    }

    public void setIdDiametro(String idDiametro) {
        this.idDiametro = idDiametro;
    }
    
}
