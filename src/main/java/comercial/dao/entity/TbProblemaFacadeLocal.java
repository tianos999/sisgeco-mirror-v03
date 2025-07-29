/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProblema;
import java.util.List;
import org.hibernate.Session;
import pojo.entity.TableBeanBinding_Problemas_Para_Finalizar;


/**
 *
 * @author test
 */
public interface  TbProblemaFacadeLocal {
    
    void create(Session s,TbProblema tbProblema) throws RuntimeException;

    void edit(Session s,TbProblema tbProblema) throws RuntimeException;

    void remove(Session s,TbProblema tbProblema) throws RuntimeException;

    TbProblema find(Session s,Object id);

    List<TbProblema> findAll(Session s);

    List<TbProblema> findRange(int[] range);

    int count(Session s);
    
    public String finalizarProcesoProblemaAutomatico(Session s) throws Exception;
    
    public List<TableBeanBinding_Problemas_Para_Finalizar> buscarProblemasParaFinalizar(Session s) throws Exception; 
    
    public void finalizarProcesoProblema(Session s, TbProblema tbProblema, Integer diasTrancurridosDesdeUltimaNotificacionResolucion) throws Exception;
    
    public void verificarTieneQueja(TbProblema tbProblema);
    
}
