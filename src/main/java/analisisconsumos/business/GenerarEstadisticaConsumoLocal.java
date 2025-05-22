/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.business;

import comercial.entity.TbDistrito;
import comercial.entity.TbProvincia;
import pojo.CategoriaBean;

public interface GenerarEstadisticaConsumoLocal {

    public void procesarDatosConsumoAnio(java.lang.String anio);

    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, java.lang.String periodo_ini, java.lang.String periodo_fin) throws Exception;

    public java.util.List<TbDistrito> getDistritos(int regcod)throws Exception;

    public java.util.List<TbProvincia> getProvincias()throws Exception;

    public java.util.List<CategoriaBean> getCategorias()throws Exception;

    public int verificarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, java.lang.String periodo) throws Exception;

    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, java.lang.String periodo) throws Exception;
    
}
