/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author pjatoche
 */
public class TO_Consulta_Contrato implements Serializable{
    
    private int numeroContrato;
    private String nombreSolicitante;
    private String descTipoDocumentoT;
    private String numDocumento;
    
    public TO_Consulta_Contrato(){}

    public int getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(int numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getDescTipoDocumentoT() {
        return descTipoDocumentoT;
    }

    public void setDescTipoDocumentoT(String descTipoDocumentoT) {
        this.descTipoDocumentoT = descTipoDocumentoT;
    }

    public String getNumDocumento() {
        return numDocumento;
    }

    public void setNumDocumento(String numDocumento) {
        this.numDocumento = numDocumento;
    }
    
}
