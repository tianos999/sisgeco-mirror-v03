/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.dao;

import comercial.dao.entity.TbGrupoFacadeLocal;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbSecuenciaLectura;
import java.util.HashMap;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.TablaBeanBinding_SeisUltimosConsumos;
import pojo.TableBeanBinding_SuministrosSinMedidoresCateNoDomestica;
import pojo.me_TableBeanBinding_CicloMedicionAbiertos;
import pojo.me_TableBeanBinding_notificaciones_consumos_altos;
import to.TO_Grupo;

/**
 *
 * @author JACOSTA
 */
public class BeanBindingMedicionDAO implements BeanBindingMedicionDAOLocal {

    @Override
    public List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> getListaSuministroSinMedidorCateNoDomestica(Session s, Integer idProvincia, Integer idDistrito,int id_ciclo) throws Exception {
        List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> lista = null;
        try { 

            Query consulta = s.getNamedQuery("TableBeanBinding_SuministrosSinMedidoresCateNoDomestica.getSuministroSinMedidorCateNoDomestica").setInteger(0, idProvincia).setInteger(1, idDistrito).setInteger(2, id_ciclo);
            lista = consulta.list();
        } catch (Exception e) {
            throw e;
        } finally {
        }
        return lista;
    }

    @Override
    public List<TO_Grupo> listarTbGrupoByProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception {
        List<TO_Grupo> lista = null;
        try {
            if (idProvincia != 0 && idDistrito != 0) {
                lista = s.createSQLQuery("select num_grupo as numgrupo,descripcion_grupo as descripciongrupo,num_grupo_antes as numgrupoantes"
                        + " from tb_grupo  where id_provincia =" + idProvincia + " and id_distrito =" + idDistrito).setResultTransformer(Transformers.aliasToBean(TO_Grupo.class)).list();
            } else if (idProvincia != 0 && idDistrito == 0) {
                lista = s.createSQLQuery("select num_grupo as numgrupo,descripcion_grupo as descripciongrupo,num_grupo_antes as numgrupoantes"
                        + " from tb_grupo where id_provincia =" + idProvincia).setResultTransformer(Transformers.aliasToBean(TO_Grupo.class)).list();
            } else {
                lista = s.createSQLQuery("select num_grupo as numgrupo,descripcion_grupo as descripciongrupo,num_grupo_antes as numgrupoantes"
                        + " from tb_grupo ").setResultTransformer(Transformers.aliasToBean(TO_Grupo.class)).list();
            }
        } catch (Exception e) {
            throw e; // or display error message
        } finally {
        }
        return lista;
    }

    @Override
    public List<TbRutaLectura> listaRutasLecturas(Session s, int idProvincia, int idDistrito) throws Exception {
        List<TbRutaLectura> lista = null;
        try {
            lista = s.createQuery("from TbRutaLectura as o where o.tbDistrito.tbDistritoPK.idProvincia=? and o.tbDistrito.tbDistritoPK.idDistrito=? ").setInteger(0, idProvincia).setInteger(1, idDistrito).list();
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            throw e;
        } finally {
        }
        return lista;
    }

    @Override
    public List<me_TableBeanBinding_CicloMedicionAbiertos> listaCiclosMedicionAbiertos(Session s, int idProvincia, int idDistrito) throws Exception {
        List<me_TableBeanBinding_CicloMedicionAbiertos> lista = null;
        try {

            lista = s.getNamedQuery("me_TableBeanBinding_CicloMedicionAbiertos.getDataCicloMed").list();


        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            throw e;
        } finally {
        }
        return lista;
    }

    @Override
    public List<me_TableBeanBinding_notificaciones_consumos_altos> listaNotificaciones_Consumos_Altos(Session s, String fecha, int idProvincia, int idDistrito, int idCiclo,int idSector, int idManzana) throws Exception {
        List<me_TableBeanBinding_notificaciones_consumos_altos> lista = null;
        try {

            Query q = s.getNamedQuery("me_TableBeanBinding_notificaciones_consumos_altos.getnotificaciones_consumos")
                    .setString(0, fecha)
                    .setInteger(1, idProvincia)
                    .setInteger(2, idDistrito)
                    .setInteger(3, idCiclo)
                    .setInteger(4, idSector)
                    .setInteger(5, idManzana);
            lista = q.list();

        } catch (Exception e) {
            verlog.warn(e.toString(),e);
            //   verlog.warn("EXCEPTION",e);
            throw e;
        } finally {
        }
        return lista;
    }

    @Override
    public TbRutaLectura buscarRutaLectura(Session s, int numCorrelRuta) throws RuntimeException {
        TbRutaLectura rutaLectura = null;
        try {


            rutaLectura = (TbRutaLectura) s.createCriteria(TbRutaLectura.class).setFetchMode("tbSecuenciaLecturaCollection", FetchMode.SELECT).setFetchMode("tbRutaAvanceMedicionCollection", FetchMode.SELECT).add(Expression.eq("numCorrRutaLectura", numCorrelRuta)).uniqueResult();

        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {

            return rutaLectura;
        }
    }

    @Override
    public TbCicloMedicion buscarCicloMedicion(Session s, TbCicloMedicionPK tbCicloMedicionPK) throws RuntimeException {
        TbCicloMedicion tbCicloMedicion = null;
        HashMap<String, Object> mapa = new HashMap<String, Object>();


        try {
            mapa.put("tbCicloMedicionPK.idProvinciaCiclo", tbCicloMedicionPK.getIdProvinciaCiclo());
            mapa.put("tbCicloMedicionPK.idDistritoCiclo", tbCicloMedicionPK.getIdDistritoCiclo());
            mapa.put("tbCicloMedicionPK.idCiclo", tbCicloMedicionPK.getIdCiclo());
            mapa.put("tbCicloMedicionPK.idPeriodoAnio", tbCicloMedicionPK.getIdPeriodoAnio());
            mapa.put("tbCicloMedicionPK.idPeriodoMes", tbCicloMedicionPK.getIdPeriodoMes());

            Criteria criteria = s.createCriteria(TbCicloMedicion.class).setFetchMode("tbCiclo", FetchMode.DEFAULT).setFetchMode("tbPeriodo", FetchMode.DEFAULT).setFetchSize(1).add(Expression.allEq(mapa));
            tbCicloMedicion = (TbCicloMedicion) criteria.uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {

            return tbCicloMedicion;
        }
    }

    @Override
    public Integer cantSecuencia_RutaLectura(Session s, int numCorre_RutLect) throws Exception {
        Integer cant = 0;
        try {

            Query q = s.createSQLQuery("select count(*) from tb_secuencia_lectura where num_corr_ruta_lectura=?").setInteger(0, numCorre_RutLect);
            if (q != null) {
                cant = Integer.parseInt(q.uniqueResult().toString());
            }
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            throw e;
        } finally {
        }
        return cant;
    }

    @Override
    public TbSecuenciaLectura buscar_TbSecuenciaLectura(Session s, long num_inscripcion) throws Exception {
        Integer cant = 0;
        TbSecuenciaLectura secuenciaLectura;
        try {

            secuenciaLectura = (TbSecuenciaLectura) s.createQuery(" from TbSecuenciaLectura as o where o.tbSuministro.numInscripcion=? and o.habilitada=true").setLong(0, num_inscripcion).uniqueResult();

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            throw e;
        } finally {
        }
        return secuenciaLectura;
    }
    @Override
    public List<TablaBeanBinding_SeisUltimosConsumos>  getSeisUltimosConsumos(Session s, long num_inscripcion) throws Exception {
        List<TablaBeanBinding_SeisUltimosConsumos> seisUltimosConsumos=null;
        try {

            seisUltimosConsumos = s.getNamedQuery("TablaBeanBinding_SeisUltimosConsumos.getseisultimosconsumos").setLong(0, num_inscripcion).list();

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            throw e;
        } finally {
        }
        return seisUltimosConsumos;
    }
    @Override
    public List<TbGrupo> listarTbGrupos(Session s) throws Exception {
        return this.tbGrupoFacadeLocal.findAll(s);
    }

    public TbGrupoFacadeLocal getTbGrupoFacadeLocal() {
        return tbGrupoFacadeLocal;
    }

    public void setTbGrupoFacadeLocal(TbGrupoFacadeLocal tbGrupoFacadeLocal) {
        this.tbGrupoFacadeLocal = tbGrupoFacadeLocal;
    }
    private Session s;
    private TbGrupoFacadeLocal tbGrupoFacadeLocal;
  private static Logger verlog = LoggerFactory.getLogger(BeanBindingMedicionDAO.class);
}
