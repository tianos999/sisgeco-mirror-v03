package comercial.dao.entity;

import comercial.entity.TbSuministroTitular;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import pojo.entity.ca_TableBeanBinding_Suministros_x_CodCastastral;
import to.TO_TableBeanBinding_SumiUsuario;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbSuministroUsuarioFacade extends AbstractFacade<TbSuministroTitular> implements TbSuministroUsuarioFacadeLocal {

    public TbSuministroUsuarioFacade() {
        super(TbSuministroTitular.class);
    }

    @Override
    public List<TbSuministroTitular> findSumiTitularByNumInscripcion(Session s, Long numInscripcion) throws RuntimeException {
        List<TbSuministroTitular> lista = null;
        
        String hql = """
			from TbSuministroTitular t
			where t.tbSuministro.numInscripcion = :s.numInscripcion
		""";
        
        lista = s.createNamedQuery(hql, TbSuministroTitular.class)
    		.setParameter("s.numInscripcion", numInscripcion)
    		.list();
        
        return lista;
    }

    @Override
    public List<TbSuministroTitular> findSumiTitularByNumInscripcionByNativeSQL(Session s, Long numInscripcion) throws Exception {
        List<TbSuministroTitular> lista = null;
        try {
            lista = s.createNativeQuery("select o.* from tb_suministro_titular as o where o.num_inscripcion =?")
        		.addEntity(TbSuministroTitular.class)
        		.setParameter(0, numInscripcion)
        		.list();
            
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }
    
    @Override
    public String findSumiTitularByNumInscripcionIdCliente(Session s, String numInscripcion, String idCliente) throws Exception {
        String tipoResponsable = null;
        try {
            tipoResponsable = (String) (s.createNativeQuery(
        		"select o.id_tipo_responsable_t from Tb_Suministro_Titular as o where o.num_inscripcion =" + Long.parseLong(numInscripcion.trim()) + " and o.id_cliente='" + idCliente + "' and o.habilitado"
    		).uniqueResult());
            
            tipoResponsable = (String) (s.createNativeQuery(
        		"select descripcion from tb_objeto_tipo where id_objeto_tipo ='" + tipoResponsable + "' and id_tabla_tipo='3010'"
    		).uniqueResult());
            
        } catch (Exception e) {
            tipoResponsable = null;
            throw e;
        }
        return tipoResponsable;
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(Session s, String idCliente) throws Exception {
        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = null;
        try {
            String sql = "select tst.num_inscripcion,func_cod_catastral_recreate (ts.id_provincia, ts.id_distrito, ts.id_sector, ts.id_manzana, ts.lote, ts.sublote) as cod_catastral,"
                    + "ts.nombre_titular_suministro as nom_completo, ts.direccion_titular_suministro as direccion, ts.id_ciclo, f_getdescobjeto_idtabla(ts.id_tipo_suministro_t,'3005') as tipo_suministro"
                    + "  from tb_suministro_titular as tst inner join tb_suministro as ts on tst.num_inscripcion = ts.num_inscripcion"
                    + " where ts.habilitado and tst.id_cliente like ?";
            lista = s.createNativeQuery(sql).setParameter(0, idCliente).setResultTransformer(Transformers.aliasToBean(ca_TableBeanBinding_Suministros_x_CodCastastral.class)).list();
        } catch (Exception ex) {
            throw ex;
        }
        return lista;
    }

    @Override
    public List<TO_TableBeanBinding_SumiUsuario> findSumiTitularByNumInscripcionByQuerySQL(Session s, Long numInscripcion) throws Exception {
        List<TO_TableBeanBinding_SumiUsuario> lista = null;
        try {
            String sql;
            sql = "select * from sp_cat_clientes_suministro_titular(?)";
            lista = s.createNativeQuery(sql).setParameter(0, numInscripcion).setResultTransformer(Transformers.aliasToBean(TO_TableBeanBinding_SumiUsuario.class)).list();
        } catch (RuntimeException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public void guardarOrUpdate(Session s, TbSuministroTitular tbSuministroUsuario) throws Exception {
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            s.saveOrUpdate(tbSuministroUsuario);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public TbSuministroTitular buscarTbSuministroTitularDeSuministro(Session s, long numInscripcion) throws RuntimeException {
        TbSuministroTitular tbSuministroTitular = null;
        
        String hql = """
			from TbSuministroTitular t
			where t.tbSuministro.numInscripcion = :tbSuministro.numInscripcion
		""";
        
        Query<TbSuministroTitular> criteria = s.createNamedQuery(hql, TbSuministroTitular.class);
        criteria.setParameter("tbSuministro.numInscripcion", numInscripcion);
        
        List<TbSuministroTitular> tbSuministroTitularList = criteria.list();
        if(tbSuministroTitularList.isEmpty())
            throw  new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
        else {
            List<TbSuministroTitular> tbSuministroTitularListAux = new ArrayList<TbSuministroTitular>();
            for (TbSuministroTitular tbSuministroTitularAux : tbSuministroTitularList)
                if(tbSuministroTitularAux.getHabilitado()) tbSuministroTitularListAux.add(tbSuministroTitularAux);
            if(tbSuministroTitularListAux.isEmpty())
                throw  new ExceptionComercial("SUMINISTRO NO TIENE TITULAR HABILITADO");
            else if (tbSuministroTitularListAux.size()>1)
                throw  new ExceptionComercial("SUMINISTRO TIENE MAS DE UN TITULAR HABILITADO");
            else if (tbSuministroTitularListAux.size()==1)
                tbSuministroTitular = tbSuministroTitularListAux.get(0);
                if (!tbSuministroTitular.getIdTipoResponsableT().equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {
                    Parametro tipoResponsableT = Parametro.getTipoResponsable(tbSuministroTitular.getIdTipoResponsableT());
                    throw  new ExceptionComercial("EL TITULAR DEL SUMINISTRO ES DE TIPO \""+tipoResponsableT.getDescripcion()+"\", DEBE SER PROPIETARIO.");                                       
                }
        }
        
        return tbSuministroTitular;
    }

	@Override
	public List<TbSuministroTitular> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
