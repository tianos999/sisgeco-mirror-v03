package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author EPS SEDACUSCO
 */
public class TO_HistoricoInspeccionesUnd implements Serializable {

    public Long numInscripcion;
    private String nombreTitularSuministro;
    private String direccionPredio;
    private String categoria;
    List<TO_InspeccionUnd> listaTOInspeccionUnd;

    public TO_HistoricoInspeccionesUnd() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    

    public List<TO_InspeccionUnd> getListaTOInspeccionUnd() {
        return listaTOInspeccionUnd;
    }

    public void setListaTOInspeccionUnd(List<TO_InspeccionUnd> listaTOInspeccionUnd) {
        this.listaTOInspeccionUnd = listaTOInspeccionUnd;
    }

  

    

}
