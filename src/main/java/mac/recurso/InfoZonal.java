
package mac.recurso;

import java.io.Serializable;


public class InfoZonal implements Serializable{
    
    private int id_corr_zonal;
    private String descripcion_zonal;
    
    public InfoZonal(){}

    public int getId_corr_zonal() {
        return id_corr_zonal;
    }

    public void setId_corr_zonal(int id_corr_zonal) {
        this.id_corr_zonal = id_corr_zonal;
    }

    public String getDescripcion_zonal() {
        return descripcion_zonal;
    }

    public void setDescripcion_zonal(String descripcion_zonal) {
        this.descripcion_zonal = descripcion_zonal;
    }
    
    
    
}
