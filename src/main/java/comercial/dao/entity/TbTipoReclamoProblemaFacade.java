/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbTipoReclamoProblema;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbTipoReclamoProblemaFacade extends AbstractFacade<TbTipoReclamoProblema> implements TbTipoReclamoProblemaFacadeLocal {
    
    public TbTipoReclamoProblemaFacade() {
        super(TbTipoReclamoProblema.class);
    }
    
    @Override //OPERACIONAL PARTICULAR(3 old form)(1 new)
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularOperacional(Session s) throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        try {
            //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema=? and  tpr.idTipoReclamoT= ?").setParameter(0, true).setParameter(1, Parametro.IdTipoProblemaReclamo_OPERACIONALPARTICULAR.getVal());
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarSolicitudesDao, getListaTipoReclamoProblemaParticular-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override //COMERCIAL-PARTICULAR NRF(1 old form)(2 new)
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularComercialNRF(Session s) throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        try {
            //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema=? and  tpr.idTipoReclamoT =?").setParameter(0, true).setParameter(1, Parametro.IdTipoProblemaReclamo_COMERCIAL_PARTICULAR_NRF.getVal());
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarSolicitudesDao, getListaTipoReclamoProblemaParticular-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override //OPERACIONAL-GENERAL(4 old form)(3 new)
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaOperacionalGeneral(Session s) throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        try {
            //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema=? and  tpr.idTipoReclamoT =?").setParameter(0, true).setParameter(1, Parametro.IdTipoProblemaReclamo_OPERACIONALGENERAL.getVal());
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarSolicitudesDao, getListaTipoReclamoProblemaOperacionalGeneral-------->" + e.getMessage());
            throw e;
        }
        return lista;
    } 
    
    @Override //COMERCIAL-GENERAL NRF(2 old form)(4 new)
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaGeneralComercialNRF(Session s) throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        try {
            //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema=? and  tpr.idTipoReclamoT =?").setParameter(0, true).setParameter(1, Parametro.IdTipoProblemaReclamo_COMERCIAL_GENERAL_NRF.getVal());
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarSolicitudesDao, getListaTipoReclamoProblemaParticular-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaProblema(Session s) throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        try {            
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema=? order by tpr.idCorrTipoReclamoProblema").setParameter(0, true);
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("getListaTipoProblema->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaProblemasGenerales(Session s) throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        try {            
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema=? and  tpr.idTipoProblemaT in (?,?,?)").setParameter(0, true).setParameter(1, Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getVal()).setParameter(2, Parametro.IdTipoProblema_GENERAL_COMERCIAL_NRF.getVal()).setParameter(3, Parametro.IdTipoProblema_GENERAL_COMERCIAL_RF.getVal());
            if (consulta.list() != null) lista = consulta.list();            
        } catch (Exception e) {
            verlog.warn("getListaProblemasGenerales-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaProblemasParticulares(Session s) throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        try {            
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema=? and  tpr.idTipoProblemaT in (?,?)").setParameter(0, true).setParameter(1, Parametro.IdTipoProblema_PARTICULAR_OPERACIONAL.getVal()).setParameter(2, Parametro.IdTipoProblema_PARTICULAR_COMERCIAL_NRF.getVal());
            if (consulta.list() != null) lista = consulta.list();            
        } catch (Exception e) {
            verlog.warn("getListaProblemasGenerales-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override //
    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialRelativoFacturacion(Session s) throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        try {
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsReclamo=? and  tpr.idTipoReclamoT =?").setParameter(0, true).setParameter(1, Parametro.IdTipoProblemaReclamo_COMERCIAL_RF.getVal());
//            System.out.println("consulta.list(): " + consulta.list().size());
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarSolicitudesDao, getListaTipoReclamoComercialRelativoFacturacion-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialParticularNoRelativoFacturacion(Session s) throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        try {
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsReclamo=? and  tpr.idTipoReclamoT =?").setParameter(0, true).setParameter(1, Parametro.IdTipoProblemaReclamo_COMERCIAL_PARTICULAR_NRF.getVal());
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarSolicitudesDao, getListaTipoReclamoComercialRelativoFacturacion-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }          
        
     @Override
    public TbTipoReclamoProblema getTbTipoReclamoProblema(Session s, Long idCorrTipoReclamoProblema) throws Exception {
       //boolean requiereNumInscripcion = false;
        TbTipoReclamoProblema tbTipoReclamoProblema = null;
        try {
            //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.idCorrTipoReclamoProblema=?").setParameter(0, idCorrTipoReclamoProblema);
            if (consulta.uniqueResult() != null)
                tbTipoReclamoProblema =  (TbTipoReclamoProblema) consulta.uniqueResult();            
        } catch (Exception e) {
            verlog.warn("getTipoReclamoProblema-------->" + e.getMessage());
            throw e;
        }
        return tbTipoReclamoProblema;
    }
     
     @Override
     public List<TbTipoReclamoProblema> getListaTipoReclamoRelativoVMA(Session s) throws Exception {
         List<TbTipoReclamoProblema> lista = null;
        try {
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr.flagEsReclamo=? and  tpr.idTipoReclamoT =? order by tpr.abreviaturaSunass").setParameter(0, true).setParameter(1, Parametro.IdTipoProblemaReclamo_RELATIVO_VMA.getVal());
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarSolicitudesDao, getListaTipoReclamoRelativoVMA-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    /*METODOS CON NUEVA CLASIFICACION*/
    @Override
     public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo(Session s, int reclamoProblema, String idTipoReclamoProblema, String idTipoReclamoProblemaAdicional) throws Exception {
         List<TbTipoReclamoProblema> lista = null; //1: RECLAMO, 2: PROBLEMA 3: TODOS LOS RECLAMOS 4: TODOS LOS PROBLEMAS
         String flagEsReclamoProblema = "";
         String idTipoReclamoProblemaT = "";
         Query consulta;
        try {            
            flagEsReclamoProblema = (reclamoProblema==Parametro.ReclamoProblema_RECLAMO.getInt() || reclamoProblema==Parametro.ReclamoProblema_RECLAMO_TODOS.getInt())? "tpr.flagEsReclamo = true and tpr.flagHabilitado = true": ((reclamoProblema==Parametro.ReclamoProblema_PROBLEMA.getInt() || reclamoProblema==Parametro.ReclamoProblema_PROBLEMA_TODOS.getInt())?"tpr.flagEsProblema = true and tpr.flagHabilitado = true":"");            
            idTipoReclamoProblemaT = (reclamoProblema==Parametro.ReclamoProblema_RECLAMO.getInt())? "tpr.idTipoReclamoT": ((reclamoProblema==Parametro.ReclamoProblema_PROBLEMA.getInt())?"tpr.idTipoProblemaT":"");            
            if(reclamoProblema==Parametro.ReclamoProblema_RECLAMO_TODOS.getInt() || reclamoProblema==Parametro.ReclamoProblema_PROBLEMA_TODOS.getInt())
                consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where " + flagEsReclamoProblema +" order by tpr.idCorrTipoReclamoProblema");            
            else{
                idTipoReclamoProblemaAdicional = idTipoReclamoProblemaAdicional == null ? idTipoReclamoProblema : idTipoReclamoProblemaAdicional;
                consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where " + flagEsReclamoProblema +" and "+ idTipoReclamoProblemaT+" in (?, ?) order by tpr.idCorrTipoReclamoProblema").setParameter(0, idTipoReclamoProblema).setParameter(1, idTipoReclamoProblemaAdicional);
            }
            
            if (consulta.list() != null) {
                lista = consulta.list();    
            }
        } catch (Exception e) {
            verlog.warn("getListaReclamoProblemaPorTipo-------->" + e.getMessage());
            throw e;
        }
        
        return lista;
    }
     
     @Override
     public List<TbTipoReclamoProblema> getListaReclamoProblemaPorClase(Session s, int reclamoProblema, String idClaseReclamoProblema) throws Exception {
         List<TbTipoReclamoProblema> lista = null;
         String flagEsReclamoProblema = "";
         String idTipoReclamoProblemaT = "";
        try {
            flagEsReclamoProblema = (reclamoProblema==Parametro.ReclamoProblema_RECLAMO.getInt())? "flagEsReclamo": ((reclamoProblema==Parametro.ReclamoProblema_PROBLEMA.getInt())?"flagEsProblema":"");
            idTipoReclamoProblemaT = (reclamoProblema==Parametro.ReclamoProblema_RECLAMO.getInt())? "idClaseReclamoT": ((reclamoProblema==Parametro.ReclamoProblema_PROBLEMA.getInt())?"idClaseProblemaT":"");
            //if(idTipoReclamoProblemaT.isEmpty() || idTipoReclamoProblemaT.isEmpty()) throw new ExceptionComercial("PARAMETRO");
            Query consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where tpr." + flagEsReclamoProblema +" =? and  tpr."+ idTipoReclamoProblemaT+" =? order by tpr.idCorrTipoReclamoProblema").setParameter(0, true).setParameter(1, idClaseReclamoProblema);
            if (consulta.list() != null) {
                lista = consulta.list();    
            }
        } catch (Exception e) {
            verlog.warn("getListaReclamoProblemaPorClase-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

}
