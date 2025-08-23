package to;

import java.util.List;

/**
 *
 * @author root
 */
public class TO_SuministroFichaCatastral {
    
    private TO_SuministroHeader toSuministro;
    private List<TO_FichaCatastral> listFichas;

    public TO_SuministroHeader getToSuministro() {
        return toSuministro;
    }

    public void setToSuministro(TO_SuministroHeader toSuministro) {
        this.toSuministro = toSuministro;
    }
    
    public List<TO_FichaCatastral> getListFichas() {
        return listFichas;
    }

    public void setListFichas(List<TO_FichaCatastral> listFichas) {
        this.listFichas = listFichas;
    }
        
}
