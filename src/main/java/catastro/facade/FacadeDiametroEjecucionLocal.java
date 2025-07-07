/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.facade;

import jakarta.ejb.Local;

/**
 *
 * @author luico
 */
@Local
public interface FacadeDiametroEjecucionLocal {

    public void insertarDiametroEjecucion(comercial.entity.TbDiametroEjecutor diametroEjecutor) throws Exception;

    public void actualizarDiametroEjecucion(comercial.entity.TbDiametroEjecutor diametroEjecutor) throws Exception;

    public void darBajaDiametroEjecucion(comercial.entity.TbDiametroEjecutor diametroEjecutor) throws Exception;

    public java.util.List<comercial.entity.TbDiametroEjecutor> getListaDiametroEjecutor();

    public java.util.List<comercial.entity.TbDiametroEjecutor> getListaDiametroEjecutor_ProvDist(int id_provincia, int id_distrito) throws java.lang.Exception;

    public comercial.entity.TbDiametroEjecutor buscarDiametroEjecutor(long idDiametroEjecutor);

    public java.util.List<pojo.ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor(int id_provincia, int id_distrito, long id_diamEjec) throws java.lang.Exception;

    public java.util.List<pojo.ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor() throws java.lang.Exception;
    
}
