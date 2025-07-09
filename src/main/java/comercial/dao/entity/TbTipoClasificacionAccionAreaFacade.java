/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbTipoClasificacionAccionArea;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbTipoClasificacionAccionAreaFacade extends AbstractFacade<TbTipoClasificacionAccionArea> implements TbTipoClasificacionAccionAreaFacadeLocal{
    
    public TbTipoClasificacionAccionAreaFacade(){
        super(TbTipoClasificacionAccionArea.class);
    }
    @Override
    public TbTipoClasificacionAccionArea getTipoAccionBySistemaIndividuales(Session s, int codSistema, int codTipoAccion )throws Exception {
        TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = null;
        try {
                        
            tbTipoClasificacionAccionArea=(TbTipoClasificacionAccionArea)s.createQuery("from TbTipoClasificacionAccionArea as o "
                    + "where o.tbTipoClasificacionAccionAreaPK.idAreaT =? and o.tbTipoClasificacionAccionAreaPK.codTipoAccion =? "
                    + "and o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT ='I' and o.tbTipoAccion.flagVigente=true")
                    .setParameter(0, codSistema)
                    .setParameter(1, codTipoAccion)
                    .uniqueResult();            
        } catch (Exception e) {
            throw e;
        }
        
        return tbTipoClasificacionAccionArea;

    }
    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistemaIndividuales(Session s, int codSistema )throws Exception{
        List<TbTipoClasificacionAccionArea> lista = null;
        try {
            
            String sql ="from TbTipoClasificacionAccionArea as o where o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT ='I' and o.tbTipoAccion.flagVigente=true";
            if(codSistema!=-1){
                sql= sql+" and o.tbTipoClasificacionAccionAreaPK.idAreaT =? order by o.tbTipoClasificacionAccionAreaPK.codTipoAccion";
                lista = s.createQuery(sql).setParameter(0, codSistema).list();
            }else{
                sql= sql+" order by o.tbTipoClasificacionAccionAreaPK.codTipoAccion";
                lista = s.createQuery(sql).list();
            }
                        
        } catch (Exception e) {                        
            throw e;
        }
        
        return lista;
    }
    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionNotificacionesBySistema(Session s, int codSistema )throws Exception{
        List<TbTipoClasificacionAccionArea> lista = null;
        try {
            
            String sql = "from TbTipoClasificacionAccionArea as o where o.tbTipoClasificacionAccionAreaPK.codTipoAccion in(1140,1141)";
            if(codSistema!=-1){
                lista = s.createQuery(" and o.tbTipoClasificacionAccionAreaPK.idAreaT =? ").setParameter(0, codSistema).list();
            }else{
                lista = s.createQuery(sql).list();
            }
                        
        } catch (Exception e) {
            throw e;
        }
        
        return lista;
    }
    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistema(Session s, int codSistema )throws Exception{
        List<TbTipoClasificacionAccionArea> lista = null;
        try {
            
            String sql ="from TbTipoClasificacionAccionArea as o ";
            if(codSistema!=-1){
                sql= sql+" where o.tbTipoClasificacionAccionAreaPK.idAreaT =? and o.tbTipoAccion.flagVigente=true";
                lista = s.createQuery(sql).setParameter(0, codSistema).list();
            }else{
                lista = s.createQuery(sql).list();
            }
                        
        } catch (Exception e) {
            throw e;
        }
        
        return lista;
    }
    @Override
    public List<String> getTiposClasificacionAccion( Session s)throws Exception{
        List<String> lista = null;
        try {
            
            String sql ="select id_clasificacion_accion_t from tb_tipo_clasificacion_accion_area group by id_clasificacion_accion_t ";
            lista = s.createNativeQuery(sql).list();                        
        } catch (Exception e) {
            throw e;
        } 
        
        return lista;
    }
	@Override
	public List<TbTipoClasificacionAccionArea> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
