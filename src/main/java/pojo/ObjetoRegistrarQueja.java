/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.util.List;

/**
 *
 * @author EYLER CRUZ
 */
public class ObjetoRegistrarQueja {

    private PojoQueja pojoQueja;
    private DatosQuejaSolicitante datoSolicitanteQueja;
    private List<String> relacionPruebasEntregadas;
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;    
    
    public ObjetoRegistrarQueja() {
    }

    public DatosQuejaSolicitante getDatoSolicitanteQueja() {
        return datoSolicitanteQueja;
    }

    public void setDatoSolicitanteQueja(DatosQuejaSolicitante datoSolicitanteQueja) {
        this.datoSolicitanteQueja = datoSolicitanteQueja;
    }

    public List<String> getRelacionPruebasEntregadas() {
        return relacionPruebasEntregadas;
    }

    public void setRelacionPruebasEntregadas(List<String> relacionPruebasEntregadas) {
        this.relacionPruebasEntregadas = relacionPruebasEntregadas;
    }

    public PojoQueja getPojoQueja() {
        return pojoQueja;
    }

    public void setPojoQueja(PojoQueja pojoQueja) {
        this.pojoQueja = pojoQueja;
    }

    public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }
    
}
