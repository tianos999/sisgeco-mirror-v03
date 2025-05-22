/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.business;

import comercial.entity.TbGrupo;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbPeriodo;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbVia;
import comercial.entity.TbZona;

public interface ConsumosConsultaTipoLocal {

    public TbPeriodo buscarPeriodo(java.lang.String periodo)throws Exception;

    public java.util.List<TbZona> getZonas(int regcod, int locacod)throws Exception;

    public java.util.List<TbVia> getVias(int regcod, int zoncod)throws Exception;

    public java.util.List<TbSectorComercial> getSectores(int regcod, int zoncod)throws Exception;

    public java.util.List<TbGrupo> getGrupos(int regcod)throws Exception;

    public java.util.List<TbObjetoTipo> getTipoAnalisis()throws Exception;
    
    public TbPeriodo buscarPeriodoActual() throws Exception;
}
