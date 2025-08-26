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
            
          String hql = """
            from TbTipoClasificacionAccionArea as o
            where o.tbTipoClasificacionAccionAreaPK.idAreaT = :idAreaT
            and o.tbTipoClasificacionAccionAreaPK.codTipoAccion = :codTipoAccion
            and o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT ='I'
            and o.tbTipoAccion.flagVigente = true""";
          
            tbTipoClasificacionAccionArea = s.createQuery(hql, TbTipoClasificacionAccionArea.class)
                    .setParameter("idAreaT", codSistema)
                    .setParameter("codTipoAccion", codTipoAccion)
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
            
            String sql ="""
              from TbTipoClasificacionAccionArea as o
              where o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT = 'I'
              and o.tbTipoAccion.flagVigente = true""";
            
            if (codSistema!=-1) {

                sql= sql + " and o.tbTipoClasificacionAccionAreaPK.idAreaT = :idAreaT order by o.tbTipoClasificacionAccionAreaPK.codTipoAccion";
                lista = s.createQuery(sql, TbTipoClasificacionAccionArea.class).setParameter("idAreaT", codSistema).list();
            }else{
                sql= sql + " order by o.tbTipoClasificacionAccionAreaPK.codTipoAccion";
                lista = s.createQuery(sql, TbTipoClasificacionAccionArea.class).list();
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
            
            String sql = "from TbTipoClasificacionAccionArea as o where o.tbTipoClasificacionAccionAreaPK.codTipoAccion in (1140,1141)";
            
            if (codSistema!=-1) {
                sql += " and o.tbTipoClasificacionAccionAreaPK.idAreaT = :idAreaT";
                lista = s.createQuery(sql, TbTipoClasificacionAccionArea.class)
                    .setParameter("idAreaT", codSistema)
                    .list();
            }else{
                lista = s.createQuery(sql, TbTipoClasificacionAccionArea.class).list();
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
                sql= sql + " where o.tbTipoClasificacionAccionAreaPK.idAreaT = :idAreaT and o.tbTipoAccion.flagVigente = true";
                lista = s.createQuery(sql, TbTipoClasificacionAccionArea.class).setParameter("idAreaT", codSistema).list();
            }else{
                lista = s.createQuery(sql, TbTipoClasificacionAccionArea.class).list();
            }
                        
        } catch (Exception e) {
            throw e;
        }
        
        return lista;
    }

    @Override
    public List<String> getTiposClasificacionAccion(Session s)throws Exception{
        List<String> lista = null;
        try {
            
            String sql = "select id_clasificacion_accion_t from tb_tipo_clasificacion_accion_area group by id_clasificacion_accion_t ";
            lista = s.createNativeQuery(sql, String.class).list();
        } catch (Exception e) {
            throw e;
        } 
        
        return lista;
    }

	@Override
	public List<TbTipoClasificacionAccionArea> findRange(int[] range) {
		return null;
	}
}
