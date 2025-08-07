package controlmedidores.dao;

import comercial.dao.entity.TbClienteFacadeLocal;
import comercial.dao.entity.TbMovimientoMedidorFacadeLocal;
import comercial.dao.entity.TbParametrosFacadeLocal;
import comercial.dao.entity.TbPlanMantenimientoFacadeLocal;
import comercial.dao.entity.TbSuministroFacadeLocal;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDistrito;
import comercial.entity.TbMarca;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbParametros;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbSuministro;
import exceptions.ExceptionComercial;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import pojo.entity.TableBeanBinding_Suministro;
import seguridad.servicios.ServicioUsuario;
import to.TO_Cliente_Nombre_Direccion;

@Repository
public class ConsultaTipoDAO implements ConsultaTipoDAOLocal {

    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    TbMovimientoMedidorFacadeLocal tbMovimientoMedidorFacadeLocal;
    @Autowired
    TbClienteFacadeLocal tbClienteFacadeLocal;
    @Autowired
    TbSuministroFacadeLocal tbSuministroFacadeLocal;
    @Autowired
    TbPlanMantenimientoFacadeLocal tbPlanMantenimientoFacadeLocal;
    @Autowired
    TbParametrosFacadeLocal tbParametrosFacadeLocal;

    @Override
    public List<TbObjetoTipo> buscarAllObjetoTipo(Session session) throws Exception {
        List<TbObjetoTipo> lista = null;
        Query consulta = session.createQuery("from TbObjetoTipo");
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TbObjetoTipo> buscarObjetoTipo(Session session, String idTabla) throws Exception {
        List<TbObjetoTipo> lista = null;

      String hql = """
        from TbObjetoTipo
        where tbObjetoTipoPK.idTablaTipo = :idTabla
        order by tbObjetoTipoPK.idObjetoTipo
    """;
        
        Query<TbObjetoTipo> consulta = session.createQuery(hql, TbObjetoTipo.class)
			/*
			.setFetchMode("tbObjetoTipoPK", FetchMode.JOIN)
			.setFetchMode("tbTablaTipo", FetchMode.JOIN)
			.setFetchMode("tbTablaTipo.tbTablaTipoPK", FetchMode.JOIN)
			.setFetchMode("tbTablaTipo.tbTablaTipoPK.idTablaTipo", FetchMode.JOIN)
			*/
    		.setParameter("idTabla", idTabla);

        //lista = consulta.list();
        return consulta.getResultList();
    }

    @Override
    public TbObjetoTipo buscarObjetoTipo(Session session, String idTabla, String idObjeto) throws Exception {
        TbObjetoTipo tbObjetoTipo = null;
        tbObjetoTipo = (TbObjetoTipo) session.createQuery("from TbObjetoTipo where tbObjetoTipoPK.idTablaTipo=? and tbObjetoTipoPK.idObjetoTipo=?")
    		.setParameter(0, idTabla)
    		.setParameter(1, idObjeto)
    		.uniqueResult();
        return tbObjetoTipo;
    }

    @Override
    public List<TbDistrito> buscarDistritos_sp(Session session, int regcod) throws Exception {
        List<TbDistrito> lista = null;
        Query consulta = session.createQuery("from TbDistrito where tbDistritoPK.idProvincia=?")
    		.setParameter(0, regcod);
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TbModeloMarca> buscarListaTbModeloMarca(Session session, TbMarca tbMarca) throws Exception {
        List<TbModeloMarca> lista = null;
        Query consulta = session.createQuery("from TbModeloMarca where tbModeloMarcaPK.idMarca=?")
    		.setParameter(0, tbMarca.getIdMarca().trim());
        lista = consulta.list();
        return lista;
    }

    @Override
    public String buscarIdTabla(Session session, String descCampo) throws Exception {
        String idTabla = null;
        String queryString = "SELECT  id_tabla_tipo FROM tb_tabla_tipo "
                + " WHERE desc_campo ='" + descCampo + "' limit 1";
        Query consulta = session.createNativeQuery(queryString);
        if (consulta.uniqueResult() != null) {
            idTabla = consulta.uniqueResult().toString();//.list().get(0).toString();//.getQueryString();
        }
        return idTabla;
    }

    @Override
    public TbSuministro buscarClienteActualMedidor(Session session, TbMedidor tbMedidor) throws Exception {
        TbSuministro tbSuministro = null;
        String idMedidor = "";
        int region = 0;
        if (tbMedidor != null) {
            idMedidor = tbMedidor.getIdMedidor();
            region = tbMedidor.getIdProvincia() == null ? 0 : tbMedidor.getIdProvincia();
        }
        Query consulta = session.createNamedQuery("TableBeanBinding_Suministro.sp_cmed_getclientemedidor")
    		.setParameter(0, idMedidor.trim())
    		.setParameter(1, region);
        
        TableBeanBinding_Suministro tbdetalle = (TableBeanBinding_Suministro) consulta.uniqueResult();
        if (tbdetalle != null) {

            long numInscripcion = tbdetalle.getNum_inscripcion().longValue();
            tbSuministro = (TbSuministro) session.get(TbSuministro.class, numInscripcion);
            if (tbSuministro != null) {
                //System.out.println("Suministro Encontrado");
            } else {
                //System.out.println("Suministro No Encontrado");
            }
        } else {
        }
        return tbSuministro;
    }

    @Override
    public TbMovimientoMedidor buscarUltimoMovimientoMedidor(Session session, TbMedidor tbMedidor) throws Exception {
        TbMovimientoMedidor tbMovimientoMedidor = null;
        String idMedidor = "";

        if (tbMedidor != null) {
            idMedidor = tbMedidor.getIdMedidor();
//            String queryString = "exec sp_cmed_getultimomovimiento '" + idMedidor + "'";
            String cadenita = "select num_movimiento from tb_movimiento_medidor"
                    + " where id_medidor = '" + idMedidor + "' "
                    + " order by num_movimiento desc  limit 1";
            try {
                Query consulta = session.createNativeQuery(cadenita);
                if (consulta.uniqueResult() != null) {
                    Integer numMovi = Integer.parseInt(consulta.uniqueResult().toString());
                    tbMovimientoMedidor = tbMovimientoMedidorFacadeLocal.find(session, numMovi);
                }
            } catch (Exception e) {
                throw e;
            } 
            
        }
        return tbMovimientoMedidor;
    }

    @Override
    public TbSuministro buscarSuministro(Session session, String numInscripcion) throws ExceptionComercial, Exception {
        TbSuministro tbSuministro = null;
        Long num_inscripcion = Long.parseLong(numInscripcion);
        if (num_inscripcion != null) {
            
        	String hql = """
    			from TbSuministro 
    			where numInscripcion = :numInscripcion
    			inner join fetch tbPredio
    			inner join fetch tbGrupo
    			inner join fetch tbCiclo
			""";
        	
        	tbSuministro = (TbSuministro) session.createNamedQuery(hql, TbSuministro.class)
    			//.setFetchMode("tbPredio", FetchMode.JOIN) // TODO JAFETH
    			//.setFetchMode("tbGrupo", FetchMode.JOIN)
    			//.setFetchMode("tbCiclo", FetchMode.JOIN)
    			.setParameter("numInscripcion", num_inscripcion)
    			.uniqueResult();
        	
            if (tbSuministro != null) {
                servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            }
            
        }
        return tbSuministro;
    }

    @Override
    public void actualizarSecuenciaLecturaHabilitada(Session s, long numInscripcion, boolean habilitada) throws ExceptionComercial, Exception {
        try {
            
        	String sql = """
    			update tb_secuencia_lectura set habilitada = :habilitada 
    			where num_inscripcion = :numInscripcion
    			""";
        	
        	Query query = s.createNativeQuery(sql)
        		.setParameter("habilitada", habilitada)
        		.setParameter("numInscripcion", numInscripcion);
            
            int executeUpdate = query.executeUpdate();
        } catch (Exception ec) {
            throw new Exception("NO SE PUDO MODIFICAR SECUENCIA DE LECTURA " + ec.getMessage());
        }

    }

    @Override
    public TbPlanMantenimiento buscarTbPlanMantenimiento(Session session, Object id) throws Exception {
        return tbPlanMantenimientoFacadeLocal.find(session, id);
    }

    @Override
    public List<TbMedidoresInoperativos> buscarMedidoresInoperativos(Session session, String idMedidor) throws Exception {
        List<TbMedidoresInoperativos> lista = null;
        
        String hql = """
        		from TbMedidoresInoperativos a 
        		where a.tbMedidor.idMedidor= :idMedidor 
        		order by a.idCorrMedidorInoperativo desc
        		""";
        
        lista = session.createQuery(hql)
    		.setParameter("idMedidor", idMedidor)
    		.list();
        
        return lista;
    }
    
    @Override
    public List<TO_Cliente_Nombre_Direccion> buscarClienteByNombreDireccion(Session session, int tipoBusqueda, String nombreCliente, String direccion) throws Exception {
        List<TO_Cliente_Nombre_Direccion> lista = new ArrayList<TO_Cliente_Nombre_Direccion>();
        try {
            String sql = """
        		select * from sp_getcliente(:tipoBusqueda, :nombreCliente, :direccion)
        		""";
            
            Query q = session.createNativeQuery(sql)
        		.setParameter("tipoBusqueda", tipoBusqueda)
        		.setParameter("nombreCliente", nombreCliente)
        		.setParameter("direccion", direccion)
        		.setResultTransformer(Transformers.aliasToBean(TO_Cliente_Nombre_Direccion.class));
            if (q.list() != null) {
                lista = q.list();
            }
        } catch (Exception e) {
            throw e;
        }
        
        return lista;
    }

    @Override
    public TbParametros buscarParametro(Session session, String idParametro) throws Exception {
        return tbParametrosFacadeLocal.buscarParametro(session, idParametro);
    }

    @Override
    public TbDetalleClienteMedidorHistorico buscarUltimoDetalleClienteMedidor(Session session, long numInscripcion, String idMedidor) throws Exception {
        TbDetalleClienteMedidorHistorico ultimo = null;
        
        String hql = """
			from TbDetalleClienteMedidorHistorico 
			where numInscripcion = :numInscripcion 
			and idMedidor = :idMedidor
			order by numDetalle desc
		""";
        
        ultimo = (TbDetalleClienteMedidorHistorico) session.createNamedQuery(hql, TbDetalleClienteMedidorHistorico.class)
    		.setParameter("numInscripcion", numInscripcion)
    		.setParameter("idMedidor", idMedidor)
    		.setMaxResults(1)
    		.uniqueResult();
        
        return ultimo;
    }
    //**************************************************************************

    public TbPlanMantenimientoFacadeLocal buscarTbPlanMantenimientoFacadeLocal() {
        return tbPlanMantenimientoFacadeLocal;
    }

    public void setTbPlanMantenimientoFacadeLocal(TbPlanMantenimientoFacadeLocal tbPlanMantenimientoFacadeLocal) {
        this.tbPlanMantenimientoFacadeLocal = tbPlanMantenimientoFacadeLocal;
    }

    public TbMovimientoMedidorFacadeLocal buscarTbMovimientoMedidorFacadeLocal() {
        return tbMovimientoMedidorFacadeLocal;
    }

    public void setTbMovimientoMedidorFacadeLocal(TbMovimientoMedidorFacadeLocal tbMovimientoMedidorFacadeLocal) {
        this.tbMovimientoMedidorFacadeLocal = tbMovimientoMedidorFacadeLocal;
    }

    public TbSuministroFacadeLocal buscarTbSuministroFacadeLocal() {
        return tbSuministroFacadeLocal;
    }

    public void setTbSuministroFacadeLocal(TbSuministroFacadeLocal tbSuministroFacadeLocal) {
        this.tbSuministroFacadeLocal = tbSuministroFacadeLocal;
    }

    public TbParametrosFacadeLocal buscarTbParametrosFacadeLocal() {
        return tbParametrosFacadeLocal;
    }

    public void setTbParametrosFacadeLocal(TbParametrosFacadeLocal tbParametrosFacadeLocal) {
        this.tbParametrosFacadeLocal = tbParametrosFacadeLocal;
    }
}