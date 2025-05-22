/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbTipoReclamoProblema;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbTipoReclamoProblemaFacadeLocal {

    public void create(Session s, TbTipoReclamoProblema tbTipoReclamoProblema) throws RuntimeException;

    public void edit(Session s, TbTipoReclamoProblema tbTipoReclamoProblema) throws RuntimeException;

    public void remove(Session s, TbTipoReclamoProblema tbTipoReclamoProblema) throws RuntimeException;

    public TbTipoReclamoProblema find(Session s, Object id) throws RuntimeException;

    public List<TbTipoReclamoProblema> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialRelativoFacturacion(Session s) throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialParticularNoRelativoFacturacion(Session s) throws Exception;

//    public List<TbTipoReclamoProblema> getListaTipoReclamoOperacional(Session s) throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaOperacionalGeneral(Session s) throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularComercialNRF(Session s) throws Exception;
    
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularOperacional(Session s) throws Exception;
    
    public TbTipoReclamoProblema getTbTipoReclamoProblema(Session s, Long idCorrTipoReclamoProblema) throws Exception;
    
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaGeneralComercialNRF(Session s) throws Exception;
    
    public List<TbTipoReclamoProblema> getListaProblema(Session s) throws Exception;
    
    public List<TbTipoReclamoProblema> getListaProblemasGenerales(Session s) throws Exception;
    
    public List<TbTipoReclamoProblema> getListaProblemasParticulares(Session s) throws Exception;
    
    public List<TbTipoReclamoProblema> getListaTipoReclamoRelativoVMA(Session s) throws Exception ;
    
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo(Session s, int reclamoProblema, String idTipoReclamoProblema, String idTipoReclamoProblemaAdicional) throws Exception ;
    
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorClase(Session s, int reclamoProblema, String idClaseReclamoProblema) throws Exception ;
}
