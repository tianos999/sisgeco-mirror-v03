/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
import org.hibernate.FetchMode;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.TableBeanBinding_Suministro;
import seguridad.servicios.ServicioUsuario;
import to.TO_Cliente_Nombre_Direccion;

public class ConsultaTipoDAO implements ConsultaTipoDAOLocal {

    @Autowired
    private ServicioUsuario servicioUsuario;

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
        Query consulta = session.createQuery("from TbObjetoTipo where tbObjetoTipoPK.idTablaTipo=? order By tbObjetoTipoPK.idObjetoTipo  ").setString(0, idTabla);
        lista = consulta.list();
        return lista;
    }

    @Override
    public TbObjetoTipo buscarObjetoTipo(Session session, String idTabla, String idObjeto) throws Exception {
        TbObjetoTipo tbObjetoTipo = null;
        tbObjetoTipo = (TbObjetoTipo) session.createQuery("from TbObjetoTipo where tbObjetoTipoPK.idTablaTipo=? and tbObjetoTipoPK.idObjetoTipo=?").setString(0, idTabla).setString(1, idObjeto).uniqueResult();
        return tbObjetoTipo;
    }

    @Override
    public List<TbDistrito> buscarDistritos_sp(Session session, int regcod) throws Exception {
        List<TbDistrito> lista = null;
        Query consulta = session.createQuery("from TbDistrito where tbDistritoPK.idProvincia=?").setInteger(0, regcod);
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TbModeloMarca> buscarListaTbModeloMarca(Session session, TbMarca tbMarca) throws Exception {
        List<TbModeloMarca> lista = null;
        Query consulta = session.createQuery("from TbModeloMarca where tbModeloMarcaPK.idMarca=?").setString(0, tbMarca.getIdMarca().trim());
        lista = consulta.list();
        return lista;
    }

    @Override
    public String buscarIdTabla(Session session, String descCampo) throws Exception {
        String idTabla = null;
        String queryString = "SELECT  id_tabla_tipo FROM tb_tabla_tipo "
                + " WHERE desc_campo ='" + descCampo + "' limit 1";
        Query consulta = session.createSQLQuery(queryString);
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
        Query consulta = session.getNamedQuery("TableBeanBinding_Suministro.sp_cmed_getclientemedidor").setString(0, idMedidor.trim()).setInteger(1, region);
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
                Query consulta = session.createSQLQuery(cadenita);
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
            tbSuministro = (TbSuministro) session.createCriteria(TbSuministro.class).setFetchMode("tbPredio", FetchMode.JOIN).setFetchMode("tbGrupo", FetchMode.JOIN).setFetchMode("tbCiclo", FetchMode.JOIN).add(Expression.eq("numInscripcion", num_inscripcion)).uniqueResult();
            if (tbSuministro != null) {
                servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            }
            
        }
        return tbSuministro;
    }

    @Override
    public void actualizarSecuenciaLecturaHabilitada(Session s, long numInscripcion, boolean habilitada) throws ExceptionComercial, Exception {
        try {
            Query query = s.createSQLQuery("update tb_secuencia_lectura set habilitada = ? where num_inscripcion = ?").setBoolean(0, habilitada).setLong(1, numInscripcion);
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
        lista = session.createQuery("from TbMedidoresInoperativos a where a.tbMedidor.idMedidor=? order by a.idCorrMedidorInoperativo desc").setString(0, idMedidor).list();
        return lista;
    }
    
    @Override
    public List<TO_Cliente_Nombre_Direccion> buscarClienteByNombreDireccion(Session session, int tipoBusqueda, String nombreCliente, String direccion) throws Exception {
        List<TO_Cliente_Nombre_Direccion> lista = new ArrayList<TO_Cliente_Nombre_Direccion>();
        try {
            String sql;
            sql = "select * from sp_getcliente(?,?,?)";
            Query q = session.createSQLQuery(sql).setInteger(0, tipoBusqueda).setString(1, nombreCliente).setString(2, direccion).setResultTransformer(Transformers.aliasToBean(TO_Cliente_Nombre_Direccion.class));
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
        ultimo = (TbDetalleClienteMedidorHistorico) session.createCriteria(TbDetalleClienteMedidorHistorico.class).add(Expression.eq("numInscripcion", numInscripcion)).add(Expression.eq("idMedidor", idMedidor)).addOrder(Order.desc("numDetalle")).setMaxResults(1).uniqueResult();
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
    TbMovimientoMedidorFacadeLocal tbMovimientoMedidorFacadeLocal;
    TbClienteFacadeLocal tbClienteFacadeLocal;
    TbSuministroFacadeLocal tbSuministroFacadeLocal;
    TbPlanMantenimientoFacadeLocal tbPlanMantenimientoFacadeLocal;
    TbParametrosFacadeLocal tbParametrosFacadeLocal;
}
