package comercial.dao.entity;

import comercial.entity.TbClienteMedidorHistorico;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidoresRobados;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

@Repository
public class TbMedidorFacade extends AbstractFacade<TbMedidor> implements TbMedidorFacadeLocal {
    
    public TbMedidorFacade() {
        super(TbMedidor.class);
    }

    @Override
    public Long buscarSuministroAsignado(Session s,String id_medidor) throws Exception {
        Long num_inscripcion = null;
        try {
            
          String hql = """
                  FROM TbClienteMedidorHistorico 
                  where tbMedidor.idMedidor = :id_medidor 
                  order by numDetalle desc""";
          
            boolean vigente = false;
            Query<TbClienteMedidorHistorico> q = s.createQuery(hql, TbClienteMedidorHistorico.class)
        		.setParameter("id_medidor", id_medidor)
        		.setMaxResults(1);
            
            TbClienteMedidorHistorico tbClienteMedidorHistorico = q.uniqueResult();
            
            if (tbClienteMedidorHistorico!=null) {
                 vigente = tbClienteMedidorHistorico.getVigente();
                if(vigente){
                    num_inscripcion =tbClienteMedidorHistorico.getTbSuministro().getNumInscripcion();
                }
            }
        } catch (Exception e) {
            throw e;
        }
        return num_inscripcion;

    }
      @Override
    public int is_Medidor_en_PlanPreventivo_SinEjecutar(Session s,String cod_medidor) throws Exception {
        int ban = 0;
        
        String sql = """
                select num_plan_mantenimiento 
                from tb_detalle_plan_mantenimiento 
                where id_medidor = :cod_medidor 
                and ejecutado = false""";
        
        Query<Integer> q=s.createNativeQuery(sql, Integer.class)
    		.setParameter("cod_medidor", cod_medidor);
        
        if(q.list().size() > 0)
            ban = Integer.parseInt(q.uniqueResult().toString());
        
        return ban;
    }
      
      @Override
      public boolean esMedidorRobado(Session s, String codMedidor) throws Exception{
          try{
              
			String hql = "FROM TbMedidoresRobados WHERE idMedidor = :idMedidor";
        	
        	TbMedidoresRobados tbMedidor = (TbMedidoresRobados) s.createQuery(hql, TbMedidoresRobados.class)
        		.setParameter("idMedidor", codMedidor)
        		.uniqueResult();
        		
              return tbMedidor!=null;
          }catch(Exception e){
              verlog.warn("esMedidorRobado", e);
          }
          
          return true;
      }
      
    @Override
    public String buscarMedidorAsignadoSuministro(Session s,Long numSuministro) throws Exception {
        String numMedidor = null;
        try {
            boolean vigente = Boolean.FALSE;
            
            String hql = """
                    FROM TbClienteMedidorHistorico 
                    where tbSuministro.numInscripcion = :numSuministro 
                    order by numDetalle desc""";
            
            Query q=s.createQuery(hql, TbClienteMedidorHistorico.class)
        		.setParameter("numSuministro", numSuministro)
        		.setMaxResults(1);
            
            TbClienteMedidorHistorico tbClienteMedidorHistorico = (TbClienteMedidorHistorico)q.uniqueResult();
            if (tbClienteMedidorHistorico!=null) {
                 vigente = tbClienteMedidorHistorico.getVigente();
                if(vigente){
                    numMedidor =tbClienteMedidorHistorico.getTbMedidor().getIdMedidor();
                }
            }
        } catch (Exception e) {
            throw e;
        }
        return numMedidor;

    }
}
