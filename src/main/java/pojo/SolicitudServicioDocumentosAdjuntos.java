/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author Pk
 */
public class SolicitudServicioDocumentosAdjuntos implements Serializable {
    
    private String desTipoDocumentoAdjuntoT;
    private String nombreArchivo;
    private String url;
    
    public SolicitudServicioDocumentosAdjuntos() {
    }            

    public String getDesTipoDocumentoAdjuntoT() {
        return desTipoDocumentoAdjuntoT;
    }

    public void setDesTipoDocumentoAdjuntoT(String desTipoDocumentoAdjuntoT) {
        this.desTipoDocumentoAdjuntoT = desTipoDocumentoAdjuntoT;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }        
}
