/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author pjatoche
 */
public class TO_Consulta_By_DNI_Nombre_Solicitud implements Serializable {
    
    private String oficioNumero;
    private String nombreSolicitante;
    private String numCodigoCliente;
    private BigInteger idCorrZonal;
    private String descripcionZonal;
    
    public TO_Consulta_By_DNI_Nombre_Solicitud(){}
    
    public void setOficioNumero(String oficioNumero){
        this.oficioNumero = oficioNumero;
    }
    public String getOficioNumero(){
        return oficioNumero;
    }
    
    public void setNombreSolicitante(String nombreSolicitante){
        this.nombreSolicitante = nombreSolicitante;
    }
    public String getNombreSolicitante(){
        return nombreSolicitante;
    }
    
    public void setNumCodigoCliente(String numCodigoCliente){
        this.numCodigoCliente = numCodigoCliente;
    }
    public String getNumCodigoCliente(){
        return numCodigoCliente;
    }

    public String getDescripcionZonal() {
        return descripcionZonal;
    }

    public void setDescripcionZonal(String descripcionZonal) {
        this.descripcionZonal = descripcionZonal;
    }

    public BigInteger getIdCorrZonal() {
        return idCorrZonal;
    }

    public void setIdCorrZonal(BigInteger idCorrZonal) {
        this.idCorrZonal = idCorrZonal;
    }
    }
