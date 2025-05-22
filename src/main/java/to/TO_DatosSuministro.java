/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author pablojesus
 */
public class TO_DatosSuministro {

    private TO_Direccion direccionPredio;
    private TO_Direccion direccionTitular;
    private TO_Cliente titular;
    private long numInscripcion;
    private String descripcionEstablecimientoCliente;
    private int idCategoria;
    private String idMedidor;

    public void setDireccionPredio(TO_Direccion direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public void setDireccionTitular(TO_Direccion direccionTitular) {
        this.direccionTitular = direccionTitular;
    }

    public void setTitular(TO_Cliente titular) {
        this.titular = titular;
    }

    public TO_Direccion getDireccionPredio() {
        return direccionPredio;
    }

    public TO_Direccion getDireccionTitular() {
        return direccionTitular;
    }

    public TO_Cliente getTitular() {
        return titular;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public String getDescripcionEstablecimientoCliente() {
        return descripcionEstablecimientoCliente;
    }

    public void setDescripcionEstablecimientoCliente(String descripcionEstablecimientoCliente) {
        this.descripcionEstablecimientoCliente = descripcionEstablecimientoCliente;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }
    
}