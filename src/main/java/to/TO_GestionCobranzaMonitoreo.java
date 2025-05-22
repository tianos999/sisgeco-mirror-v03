/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbGestionCobranza;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;


/**
 *
 * @author Roberto Carlos
 */
public class TO_GestionCobranzaMonitoreo {
    
    List<TO_GestionCobranzaSeguimiento> to_GestionCobranzaSeguimientoLista;
    TbGestionCobranza tbGestionCobranza; 

    public List<TO_GestionCobranzaSeguimiento> getTo_GestionCobranzaSeguimientoLista() {
        return to_GestionCobranzaSeguimientoLista;
    }

    public void setTo_GestionCobranzaSeguimientoLista(List<TO_GestionCobranzaSeguimiento> to_GestionCobranzaSeguimientoLista) {
        this.to_GestionCobranzaSeguimientoLista = to_GestionCobranzaSeguimientoLista;
    }
    
    public TbGestionCobranza getTbGestionCobranza() {
        return tbGestionCobranza;
    }

    public void setTbGestionCobranza(TbGestionCobranza tbGestionCobranza) {
        this.tbGestionCobranza = tbGestionCobranza;
    }        

}
