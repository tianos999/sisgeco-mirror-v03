/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author luico
 */
public class TO_Suministro_Prin_AreaCom {
    
    Long num_inscripcion;
    Integer consumo_Area_Comun;

    public TO_Suministro_Prin_AreaCom() {
    }

    public TO_Suministro_Prin_AreaCom(Long num_inscripcion, Integer consumo_Area_Comun) {
        this.num_inscripcion = num_inscripcion;
        this.consumo_Area_Comun = consumo_Area_Comun;
    }

    public Integer getConsumo_Area_Comun() {
        return consumo_Area_Comun;
    }

    public void setConsumo_Area_Comun(Integer consumo_Area_Comun) {
        this.consumo_Area_Comun = consumo_Area_Comun;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }
    
    
}
