package servicio;

import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAvanceCicloConsumoImporte;
import comercial.entity.TbCategoria;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPozo;
import comercial.entity.TbRecaudador;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbResponsableReclamosProblemas;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbServicio;
import comercial.entity.TbSuministroSubsidiado;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import comercial.helper.Parametro;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class ConsultasListasDAO implements ConsultasListasDAOLocal {

    private static Logger verlog = LoggerFactory.getLogger(ConsultasListasDAO.class);

    @Override
    public List<TbCategoria> obtenerListaCategorias_E(Session s) throws Exception {
        List<TbCategoria> lista = new ArrayList<TbCategoria>();
        try {
            String hql = "select distinct c from TbCategoria c " +
                "left join fetch c.tbCategoriaVolumenMinimo " +
                "left join fetch c.tbCategoriaVolumenesAsignadosCollection " +
                "order by c.idCorrCategoria";

            lista = s.createQuery(hql, TbCategoria.class).getResultList();
        } catch (Exception he) {
            verlog.warn("obtenerListaCategorias_E --- ", he);
        }
        return lista;
    }

    @Override
    public List<TbServicio> obtenerListaServicioMantenimiento(Session s) throws Exception {
        List<TbServicio> lista = new ArrayList<TbServicio>();
        try {
            List<Integer> listaTipoActividad = new ArrayList<Integer>(1);
            listaTipoActividad.add(Parametro.IdClaseActividadServ_ACTIVIDAD.getInt());
//            listaTipoActividad.add(Parametro.IdClaseActividadServ_COLATERAL.getInt());
            lista = s.createQuery("FROM TbServicio s WHERE s.idClaseActividadT IN (:idClaseActividadT) ORDER BY s.numServicio ASC")
            .setParameterList("idClaseActividadT", listaTipoActividad)
            .list();
        } catch (Exception he) {
            verlog.warn("obtenerListaServicio_L --- ", he);
        }
        return lista;
    }
    
    @Override
    public List<TbResponsableReclamosProblemas> obtenerListasResponsablesReclamosProblemas(Session s) throws Exception {
        List<TbResponsableReclamosProblemas> lista = new ArrayList<TbResponsableReclamosProblemas>();
        try {
            List<Integer> listaProblemas = new ArrayList<Integer>(1);
            lista = s.createQuery("FROM TbResponsableReclamosProblemas")
            .list();
                } catch (Exception he) {
            verlog.warn("obtener problemas ", he);
        }
        return lista;
    }

    @Override
    public List<TbSectorComercial> obtenerSectoresComerciales(Session s, int idProvincia, int idDistrito) throws Exception {
        List<TbSectorComercial> lista;
        try {
            StringBuilder hql = new StringBuilder("FROM TbSectorComercial t WHERE 1=1");
            if (idProvincia != 0) {
                hql.append(" AND t.tbSectorComercialPK.idProvincia = :idProvincia");
                if (idDistrito != 0) {
                    hql.append(" AND t.tbSectorComercialPK.idDistrito = :idDistrito");
                }
            }
            hql.append(
                " ORDER BY t.tbSectorComercialPK.idProvincia, t.tbSectorComercialPK.idDistrito, t.tbSectorComercialPK.idSectorComercial");
            Query<TbSectorComercial> query = s.createQuery(hql.toString(), TbSectorComercial.class);
            if (idProvincia != 0) {
                query.setParameter( "idProvincia", idProvincia);
                if (idDistrito != 0) {
                    query.setParameter("idDistrito", idDistrito);
                }
            }
            lista = query.getResultList();
        } catch (Exception he) {
            verlog.warn("obtenerSectoresComerciales --- ", he);
            throw he;  }
        return lista;
    }

    @Override
    public List<TbPozo> obtenerPozosAgua(Session s, int idProvincia, int idDistrito) throws Exception {
        List<TbPozo> lista = null;
        try {
            if (idProvincia != 0) {

                if (idDistrito != 0) {
                    lista = s.createQuery("from TbPozo as o where o.idProvincia = :idProvincia and idDistrito = :idDistrito")
                		.setParameter("idProvincia", idProvincia)
                		.setParameter("idDistrito", idDistrito)
                		.list();
                } else {
                    lista = s.createQuery("from TbPozo as o where o.idProvincia = :idProvincia")
                		.setParameter("idProvincia", idProvincia)
                		.list();
                }
            } else {
                lista = s.createQuery("from TbPozo as o ").list();
            }


        } catch (Exception he) {
            verlog.warn("obtenerSectoresComerciales --- ", he);
            throw he;
        }
        return lista;
    }

    @Override
    public List<TbPozo> obtenerPozosAguaNoLiquidadosPorDespachador(Session s, String dniDespachador, int idProvincia, int idDistrito, String fechaDespacho) throws Exception {
        List<TbPozo> lista = null;
        String sql = "";
        try {
            sql = "select distinct tv.tbPozo from TbVale as tv inner join tv.tbPozo as tp where tv.despachadorDni =:dniDespachador and (tv.flagLiquidado is null or tv.flagLiquidado is false) and tp.habilitado is true and tv.idEstadoValeT = '" + Parametro.idEstadoVale_CANJEADO.getVal() + "'";
            if (!fechaDespacho.isEmpty())sql += " and tv.despachoFecha < '" + fechaDespacho + "'";            
            if (idProvincia > 0) {
                if (idDistrito > 0) {
                    sql += " and tp.idProvincia=:idProv and tp.idDistrito=:idDist";
                    lista = s.createQuery(sql).setParameter("dniDespachador", dniDespachador).setParameter("idProv", idProvincia).setParameter("idDist", idDistrito).list();
                } else {
                    sql += " and tp.idProvincia=:idProv ";
                    lista = s.createQuery(sql).setParameter("dniDespachador", dniDespachador).setParameter("idProv", idProvincia).list();
                }
            } else lista = s.createQuery(sql).setParameter("dniDespachador", dniDespachador).list();
            
        } catch (Exception e) {
            verlog.warn("obtenerPozosAguaPorDespachador", e);
        }
        return lista;
    }

    @Override
    public List<TbAmbitoTarifario> obtenerListaAmbitosTarifarios(Session s) throws Exception {
        List<TbAmbitoTarifario> lista = null;
        try {
            String hql = "select distinct c from TbAmbitoTarifario c " +
                "left join fetch c.tbAmbitoTarifarioCategoriaCollection " +
                "order by c.idAmbitoTarifario";
            lista = s.createQuery(hql,TbAmbitoTarifario.class).getResultList();
        } catch (Exception he) {
            verlog.warn("obtenerListaAmbitosTarifarios --- ", he);
            throw he;
        }
        return lista;
    }

    @Override
    public List<TbAvanceCicloConsumoImporte> obtenerListaAvanceCicloConsumoImportes(Session s, int idProvincia, int idDistrito, TbPeriodo tbPeriodo) throws Exception {
        List<TbAvanceCicloConsumoImporte> lista = new ArrayList<TbAvanceCicloConsumoImporte>();
        try {
            StringBuilder hql = new StringBuilder("FROM TbAvanceCicloConsumoImporte t WHERE t.tbAvanceCicloConsumoImportePK.periodoAnio and t.tbAvanceCicloConsumoImportePK.periodoMes ");
            if (idProvincia != 0) {
                hql.append("AND t.tbAvanceCicloConsumoImportePK.idProvincia = :idProvincia");
                if (idDistrito != 0) {
                    hql.append("AND t.tbAvanceCicloConsumoImportePK.idDistrito = :idDistrito" +
                        "AND t.tbAvanceCicloConsumoImportePK.idCiclo = 1");
                }
            }
            Query<TbAvanceCicloConsumoImporte> query = s.createQuery(hql.toString(), TbAvanceCicloConsumoImporte.class);
            if (idProvincia != 0) {
            query.setParameter("idProvincia", idProvincia);
            if (idDistrito != 0) {
            query.setParameter("idDistrito", idDistrito);
            query.setParameter("idCiclo", 1);
            }
             }
            lista = query.getResultList();
        } catch (Exception he) {
            verlog.warn("obtenerListaAvanceCicloConsumoImportes --- ", he);
            throw he;
        }
        return lista;
    }

    @Override
    public TbPeriodo obtenerPeriodoActual(Session s) throws Exception {
        TbPeriodo tbPeriodo = null;
        try {
            String hql = "select distinct p from TbPeriodo p ";
            tbPeriodo = (TbPeriodo) s.createQuery(hql,TbPeriodo.class).getResultList();
        } catch (Exception he) {
            verlog.warn("obtenerPeriodoActual --- ", he);
            throw he;
        }
        return tbPeriodo;
    }

    @Override
    public List<TbZonalJefe> obtenerListaJefesZonales(Session s) throws Exception {
        List<TbZonalJefe> listaTbJefesZonales = null;
        try {
            String hql = "select distinct c from TbZonalJefe c ";
            listaTbJefesZonales = s.createQuery(hql,TbZonalJefe.class).getResultList();
        } catch (Exception ex) {
            verlog.warn("obtenerListaJefesZonales: " + ex);
        }
        return listaTbJefesZonales;
    }

    @Override
    public List<TbZonal> obtenerListaZonales(Session s) throws Exception {
        List<TbZonal> listaTbZonal = null;
        try {
            String hql = "select distinct c from TbZonal c " +
                "order by c.idCorrZonal";
            listaTbZonal = s.createQuery(hql,TbZonal.class).getResultList();
        } catch (Exception ex) {
            verlog.warn("obtenerListaJefesZonales: " + ex);
        }
        return listaTbZonal;
    }

    @Override
    public List<TbZonalCoordinadorComercial> obtenerCoordinadoresComercialesZonales(Session s) throws Exception {
        List<TbZonalCoordinadorComercial> listaTbZonalCoordinadorComercial = null;
        try {
            String hql = "select distinct z from TbZonalCoordinadorComercial z " +
                "order by z.idCorrTbZonalCoordinadorComercial";
            listaTbZonalCoordinadorComercial = s.createQuery(hql,TbZonalCoordinadorComercial.class).getResultList();
        } catch (Exception ex) {
            verlog.warn("obtenerCoordinadoresComercialesZonales: " + ex);
        }
        return listaTbZonalCoordinadorComercial;
    }
    
    @Override
    public List<TbReclamoMedioProbatorio> obtenerListaMediosProbatorios(Session s) throws Exception {
        List<TbReclamoMedioProbatorio> lista = new ArrayList<TbReclamoMedioProbatorio>();
        try {
            String hql = "select distinct c from TbReclamoMedioProbatorio c " +
                "order by c.idMedioProbatorio";
            lista = s.createQuery(hql,TbReclamoMedioProbatorio.class).getResultList();
        } catch (Exception he) {
            verlog.warn("obtenerListaMediosProbatorios --- ", he);
        }
        return lista;
    }
    
    @Override
    public List<TbRecaudador> obtenerRecaudadores(Session s) throws Exception {
        List<TbRecaudador> lista = null;
        try {
          
          String hql = """
             from TbRecaudador r 
             where r.flagHabilitado = :param01""";
          
            lista = s.createQuery(hql, TbRecaudador.class)
                .setParameter("param01", Boolean.TRUE)
                .list();
        } catch (Exception he) {
            verlog.warn("obtenerRecaudadores --- ", he);
            throw he;
        }
        return lista;
    }
    
      @Override
    public List<TbSuministroSubsidiado> obtenerSuministrosSubsidiados(Session s) throws Exception {
        List<TbSuministroSubsidiado> lista = null;
        try {
          
          String hql = """
                  FROM TbSuministroSubsidiado t 
                  WHERE t.subsidioVigente = :param01""";
          
            lista = s.createQuery(hql, TbSuministroSubsidiado.class)
                .setParameter("param01", Boolean.TRUE)
                .list();
        } catch (Exception he) {
            verlog.warn("obtenerSuministrosSubsidiados --- ", he);
            throw he;
        }
        return lista;
    }
    
}