package comercial.dao.entity;

import comercial.entity.TbSuministroTitular;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import helper.Ses;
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
public class TbSuministroUsuarioFacade extends AbstractFacade<TbSuministroTitular>
    implements TbSuministroUsuarioFacadeLocal {

  public TbSuministroUsuarioFacade() {
    super(TbSuministroTitular.class);
  }

  @Override
  public List<TbSuministroTitular> findSumiTitularByNumInscripcion(Session s, Long numInscripcion)
      throws RuntimeException {
    List<TbSuministroTitular> lista = null;

    String hql = """
    	from TbSuministroTitular t
    	where t.tbSuministro.numInscripcion = :numInscripcion""";

    lista = s.createNamedQuery(hql, TbSuministroTitular.class)
        .setParameter("numInscripcion", numInscripcion).list();

    return lista;
  }

  @Override
  public List<TbSuministroTitular> findSumiTitularByNumInscripcionByNativeSQL(Session s,
      Long numInscripcion) throws Exception {
    List<TbSuministroTitular> lista = null;
    try {
      lista = s
          .createNativeQuery(
              "select o.* from tb_suministro_titular as o where o.num_inscripcion = :numInscripcion", TbSuministroTitular.class)
          .addEntity(TbSuministroTitular.class).setParameter("numInscripcion", numInscripcion).list();

    } catch (Exception e) {
      throw e;
    }
    return lista;
  }

  @Override
  public String findSumiTitularByNumInscripcionIdCliente(Session s, String numInscripcion,
      String idCliente) throws Exception {
    
    String tipoResponsable = null;
    
    try {
      
      String sql01 = """
          select o.id_tipo_responsable_t 
          from tb_suministro_titular o 
          where CAST(o.num_inscripcion AS CHAR(50)) = :numInscripcion 
          and CAST(o.id_cliente AS CHAR(50)) = :idCliente 
          and o.habilitado 
          order by id_corr_detalle_suministro_usuario desc 
          limit 1""";
      
      tipoResponsable = s.createNativeQuery(sql01, String.class)
          .setParameter("idCliente", idCliente.trim())
          .setParameter("numInscripcion", numInscripcion.trim())
          .uniqueResult();

      String sql02 = """
        select descripcion 
        from tb_objeto_tipo 
        where id_objeto_tipo = :tipoResponsable 
        and id_tabla_tipo = '3010'""";
      
      tipoResponsable = s.createNativeQuery(sql02, String.class)
          .setParameter("tipoResponsable", tipoResponsable)
          .uniqueResult();

    } catch (Exception e) {
      tipoResponsable = null;
      throw e;
    }
    return tipoResponsable;
  }

  @Override
  public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(
      Session s, String idCliente) throws Exception {
    List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = null;
    try {
      String sql = """
          select 
          tst.num_inscripcion, 
          func_cod_catastral_recreate (ts.id_provincia, ts.id_distrito, ts.id_sector, ts.id_manzana, ts.lote, ts.sublote) as cod_catastral, 
          ts.nombre_titular_suministro as nom_completo, 
          ts.direccion_titular_suministro as direccion, 
          ts.id_ciclo, f_getdescobjeto_idtabla(ts.id_tipo_suministro_t,'3005') as tipo_suministro 
          from tb_suministro_titular as tst 
          inner join tb_suministro as ts on tst.num_inscripcion = ts.num_inscripcion 
          where ts.habilitado 
          and tst.id_cliente like :idCliente""";
      
      lista = s.createNativeQuery(sql, ca_TableBeanBinding_Suministros_x_CodCastastral.class)
          .setParameter("idCliente", idCliente)
          .setResultTransformer(
              Transformers.aliasToBean(ca_TableBeanBinding_Suministros_x_CodCastastral.class))
          .list();
    } catch (Exception ex) {
      throw ex;
    }
    return lista;
  }

  @Override
  public List<TO_TableBeanBinding_SumiUsuario> findSumiTitularByNumInscripcionByQuerySQL(Session s,
      Long numInscripcion) throws Exception {
    
    List<TO_TableBeanBinding_SumiUsuario> out = new ArrayList<TO_TableBeanBinding_SumiUsuario>();
    
    try {
      String sql = """
          select * from sp_cat_clientes_suministro_titular(:numInscripcion)
          """;
      
      List<Object[]> rows = s.createNativeQuery(sql, Object[].class)
          .setParameter("numInscripcion", numInscripcion)
          .getResultList();

      if (rows == null || rows.isEmpty()) {
        return out;
      }
      
      for (Object[] row : rows) {
        TO_TableBeanBinding_SumiUsuario o = new TO_TableBeanBinding_SumiUsuario();
        o.setNumAuto(Ses.rowInt(row, 0));
        o.setIdCliente(Ses.rowStr(row, 1));
        o.setNumDocu(Ses.rowStr(row, 2));
        o.setIdProvi(Ses.rowInt(row, 3));
        o.setIdDistri(Ses.rowInt(row, 4));
        o.setIdTipoResponsable(Ses.rowStr(row, 5));
        o.setHabilitado(Ses.rowBool(row, 6));
        o.setFechaAlta(Ses.rowStr(row, 7));
        o.setFechaBaja(Ses.rowStr(row, 8));
        o.setNombreRes(Ses.rowStr(row, 9));
        o.setDirResp(Ses.rowStr(row, 10));
        o.setTipoDocu(Ses.rowStr(row, 11));
        o.setEmail(Ses.rowStr(row, 12));
        o.setTelefono(Ses.rowStr(row, 13));
        o.setNumIncrip(Ses.rowLongToBigInt(row, 14));
        out.add(o);
      }

    } catch (RuntimeException e) {
      throw e;
    } catch (Exception e) {
      throw e;
    }
    
    return out;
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
  public TbSuministroTitular buscarTbSuministroTitularDeSuministro(Session s, long numInscripcion)
      throws RuntimeException {
    TbSuministroTitular tbSuministroTitular = null;

    String hql = """
        	from TbSuministroTitular t
        	where t.tbSuministro.numInscripcion = :numInscripcion""";

    Query<TbSuministroTitular> criteria = s.createQuery(hql, TbSuministroTitular.class);
    criteria.setParameter("numInscripcion", numInscripcion);

    List<TbSuministroTitular> tbSuministroTitularList = criteria.list();
    
    if (tbSuministroTitularList.isEmpty())
      throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
    else {
      List<TbSuministroTitular> tbSuministroTitularListAux = new ArrayList<TbSuministroTitular>();
      for (TbSuministroTitular tbSuministroTitularAux : tbSuministroTitularList)
        if (tbSuministroTitularAux.getHabilitado())
          tbSuministroTitularListAux.add(tbSuministroTitularAux);
      if (tbSuministroTitularListAux.isEmpty())
        throw new ExceptionComercial("SUMINISTRO NO TIENE TITULAR HABILITADO");
      else if (tbSuministroTitularListAux.size() > 1)
        throw new ExceptionComercial("SUMINISTRO TIENE MAS DE UN TITULAR HABILITADO");
      else if (tbSuministroTitularListAux.size() == 1)
        tbSuministroTitular = tbSuministroTitularListAux.get(0);
      if (!tbSuministroTitular.getIdTipoResponsableT()
          .equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {
        Parametro tipoResponsableT =
            Parametro.getTipoResponsable(tbSuministroTitular.getIdTipoResponsableT());
        throw new ExceptionComercial("EL TITULAR DEL SUMINISTRO ES DE TIPO \""
            + tipoResponsableT.getDescripcion() + "\", DEBE SER PROPIETARIO.");
      }
    }

    return tbSuministroTitular;
  }

  @Override
  public List<TbSuministroTitular> findRange(int[] range) {
    return null;
  }
}
