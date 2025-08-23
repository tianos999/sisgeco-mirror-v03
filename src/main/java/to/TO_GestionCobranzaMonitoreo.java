package to;

import comercial.entity.TbGestionCobranza;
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
