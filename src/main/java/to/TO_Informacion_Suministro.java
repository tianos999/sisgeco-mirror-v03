/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;
import pojo.Table_ConsumoSuministro;
import pojo.Table_FacturacionSuministro;
import pojo.entity.Table_FichaCatastralSISGECO;
import pojo.entity.Table_LecturasSuministro;

/**
 *
 * @author jacostap
 */
public class TO_Informacion_Suministro implements Serializable{
    private Table_FichaCatastralSISGECO table_FichaCatastralSISGECO;
    private List<Table_LecturasSuministro> listaLecturasSuministro;
    private List<Table_ConsumoSuministro> listaConsumosSuministro;
    private List<Table_FacturacionSuministro> listaFacturacionesSuministro;

    public TO_Informacion_Suministro() {
    }

    public Table_FichaCatastralSISGECO getTable_FichaCatastralSISGECO() {
        return table_FichaCatastralSISGECO;
    }

    public void setTable_FichaCatastralSISGECO(Table_FichaCatastralSISGECO table_FichaCatastralSISGECO) {
        this.table_FichaCatastralSISGECO = table_FichaCatastralSISGECO;
    }

    public List<Table_LecturasSuministro> getListaLecturasSuministro() {
        return listaLecturasSuministro;
    }

    public void setListaLecturasSuministro(List<Table_LecturasSuministro> listaLecturasSuministro) {
        this.listaLecturasSuministro = listaLecturasSuministro;
    }

    public List<Table_ConsumoSuministro> getListaConsumosSuministro() {
        return listaConsumosSuministro;
    }

    public void setListaConsumosSuministro(List<Table_ConsumoSuministro> listaConsumosSuministro) {
        this.listaConsumosSuministro = listaConsumosSuministro;
    }

    public List<Table_FacturacionSuministro> getListaFacturacionesSuministro() {
        return listaFacturacionesSuministro;
    }

    public void setListaFacturacionesSuministro(List<Table_FacturacionSuministro> listaFacturacionesSuministro) {
        this.listaFacturacionesSuministro = listaFacturacionesSuministro;
    }
}
