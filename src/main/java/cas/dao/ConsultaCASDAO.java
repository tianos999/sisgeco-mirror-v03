package cas.dao;

import comercial.dao.entity.TbTipoClasificacionAccionAreaFacadeLocal;
import comercial.entity.TbTipoClasificacionAccionArea;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Session;
import org.hibernate.jdbc.Work;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;
import pojo.entity.TableBeanBinding_ImpedimentosPermanentesSuministro;


/**
 *
 * @author JACOSTA
 */
@Repository
public class ConsultaCASDAO implements ConsultaCASDAOLocal {
	
    @Autowired
    @Qualifier("comercialDs")
    private DataSource dsComercial;
    private DataSourceTransactionManager traComercial;
    @Autowired
    private TbTipoClasificacionAccionAreaFacadeLocal tbTipoClasificacionAccionAreaFacadeLocal;
	
    @Override
    public Boolean  verificarExisteAccion(Session session, final Long numInscri, final int cod_tipo_accion ) throws Exception{
        final Boolean[] ban = {null};
        try {
            session.doWork(new Work() {
            @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement pc = cn.prepareCall("{call sp_cas_existeaccioncliente(?,?,?)}");
                    if(numInscri != null){
                        pc.setLong(1, numInscri);
                    }else{
                        pc.setNull(1, Types.BIGINT);
                    }
                    pc.setInt(2, cod_tipo_accion);
                    pc.registerOutParameter(3 , java.sql.Types.BOOLEAN );
                    pc.execute();
                    ban[0]  = pc.getBoolean(3);
                    pc.close();
                }    
            });
        } catch (Exception ex) {            
            throw ex;
        }
        return ban[0];
    }
    @Override
    public Integer  getNumRegistrosAccionesBySistemaFechaRegistro( int codSistema, String fechaRegistro ) throws Exception{
        Integer numRegi = null;
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cas_getNumRegistrosAccionesBySistemaFechaRegistro(?,?,?) }");
            cs.setInt(1, codSistema);
            cs.setString(2, fechaRegistro);
            cs.registerOutParameter(3 , java.sql.Types.INTEGER );
            cs.execute();
            numRegi = cs.getInt(3);
            cs.close();
        } catch (Exception ex) {            
            throw ex;
        }finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return numRegi;
    }
    @Override
    public TbTipoClasificacionAccionArea getTipoAccionBySistemaIndividuales(Session s, int codSistema, int codTipoAccion )throws Exception{
            return this.tbTipoClasificacionAccionAreaFacadeLocal.getTipoAccionBySistemaIndividuales( s,codSistema, codTipoAccion);
        
    }
    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistemaIndividuales(Session s, int codSistema )throws Exception{
        return this.tbTipoClasificacionAccionAreaFacadeLocal.getTipoAccionBySistemaIndividuales(s,codSistema);
    }
    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionNotificacionesBySistema(Session s, int codSistema )throws Exception{
        return this.tbTipoClasificacionAccionAreaFacadeLocal.getTipoAccionNotificacionesBySistema(s,codSistema);
    }
    
    @Override
    public List<String> getTiposClasificacionAccion(Session s )throws Exception{
        return this.tbTipoClasificacionAccionAreaFacadeLocal.getTiposClasificacionAccion(s);
    }
    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistema(Session s, int codSistema )throws Exception{
        return this.tbTipoClasificacionAccionAreaFacadeLocal.getTipoAccionBySistema(s,codSistema);
    }
    
    @Override
    public List<TableBeanBinding_ImpedimentosPermanentesSuministro> getListaImpedimentosPermanentesSuministro(Session s,Long numInscripcion) throws Exception {
        List<TableBeanBinding_ImpedimentosPermanentesSuministro> lista = null;
        lista = s.createNamedQuery(
                "TableBeanBinding_ImpedimentosPermanentesSuministro.getImpedimentosPermanentesSuministro", TableBeanBinding_ImpedimentosPermanentesSuministro.class)
            .setParameter("numInscripcion", numInscripcion)
            .getResultList();
        return lista;
    }
    //**************************************************************************
    public TbTipoClasificacionAccionAreaFacadeLocal getTbTipoClasificacionAccionAreaFacadeLocal() {
        return tbTipoClasificacionAccionAreaFacadeLocal;
    }

    public void setTbTipoClasificacionAccionAreaFacadeLocal(TbTipoClasificacionAccionAreaFacadeLocal tbTipoClasificacionAccionAreaFacadeLocal) {
        this.tbTipoClasificacionAccionAreaFacadeLocal = tbTipoClasificacionAccionAreaFacadeLocal;
    }
    
    
    public DataSource getDsComercial() {
        return dsComercial;
    }

    public void setDsComercial(DataSource dsComercial) {
        this.dsComercial = dsComercial;
    }

    public DataSourceTransactionManager getTraComercial() {
        return traComercial;
    }

    public void setTraComercial(DataSourceTransactionManager traComercial) {
        this.traComercial = traComercial;
        dsComercial=traComercial.getDataSource();
    }
    
    @Override
    public Boolean verificarExisteProgramaCortesMesCurso(Session session, Long numInscripcion, Integer mes, Integer anio, Boolean corteDrastico, String tipoServicio) throws Exception {
        Boolean existePrograma = Boolean.FALSE;
        try {
        	
        	String sql = """
    			select * from f_suministro_esta_programa_mes_curso(
    			:numInscripcion,
    			:mes,
    			:anio,
    			:corteDrastico,
    			:tipoServicio
    			)
			""";
        	
            existePrograma = session.createNativeQuery(sql, Boolean.class)
				.setParameter("numInscripcion", numInscripcion)
				.setParameter("mes", mes)
				.setParameter("anio", anio)
				.setParameter("corteDrastico", corteDrastico)
				.setParameter("tipoServicio", tipoServicio).uniqueResult();
        } catch (Exception ex) {
            throw ex;
        }
        return existePrograma;
    }
}
