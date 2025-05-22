/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author test
 */
public class ReclamoAtencion implements Serializable {

    private Long numReclamo;
    private Long numInscripcion;
    private String nombreCliente;
    private String codCatastral;
    private String direccion;
    private String desReclamo;
    private String idAreaActualT;

    public ReclamoAtencion() {
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getDesReclamo() {
        return desReclamo;
    }

    public void setDesReclamo(String desReclamo) {
        this.desReclamo = desReclamo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(Long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdAreaActualT() {
        return idAreaActualT;
    }

    public void setIdAreaActualT(String idAreaActualT) {
        this.idAreaActualT = idAreaActualT;
    }
    
    @Override
    public String toString() {
        return "ReclamoAtencion{" + "numReclamo=" + numReclamo + ", numInscripcion=" + numInscripcion + ", nombreCliente=" + nombreCliente + ", codCatastral=" + codCatastral + ", direccion=" + direccion + ", desReclamo=" + desReclamo + '}';
    }    
}
