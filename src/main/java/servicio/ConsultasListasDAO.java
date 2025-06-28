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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.type.IntegerType;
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
			lista = s.createCriteria(TbCategoria.class)
				.setFetchMode("tbCategoriaVolumenMinimo", FetchMode.JOIN)
				.setFetchMode("tbCategoriaVolumenesAsignadosCollection", FetchMode.JOIN)
				.addOrder(Order.asc("idCorrCategoria"))
				.list();
			
			HashSet hashset = new HashSet();
			hashset.addAll(lista);
			lista.clear();
			lista.addAll(hashset);
            HashSet hashset = new HashSet();
            hashset.addAll(lista);
            lista.clear();
            lista.addAll(hashset);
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
            .setParameterList("idClaseActividadT", listaTipoActividad, IntegerType.INSTANCE)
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
        List<TbSectorComercial> lista = null;
        try {
            Criteria cq = s.createCriteria(TbSectorComercial.class);
            Order orderIdSector = Order.asc("tbSectorComercialPK.idSectorComercial");
            Order orderIdProvincia = Order.asc("tbSectorComercialPK.idProvincia");
            Order orderIdDistrito = Order.asc("tbSectorComercialPK.idDistrito");
            if (idProvincia != 0) {
                cq = cq.add(Expression.eq("tbSectorComercialPK.idProvincia", idProvincia));
                if (idDistrito != 0) {
                    cq = cq.add(Expression.eq("tbSectorComercialPK.idDistrito", idDistrito));
                }
            }
            cq.addOrder(orderIdProvincia).addOrder(orderIdDistrito).addOrder(orderIdSector);
            lista = cq.list();
        } catch (Exception he) {
            verlog.warn("obtenerSectoresComerciales --- ", he);
            throw he;
        }
        return lista;
    }

    @Override
    public List<TbPozo> obtenerPozosAgua(Session s, int idProvincia, int idDistrito) throws Exception {
        List<TbPozo> lista = null;
        try {
            if (idProvincia != 0) {

                if (idDistrito != 0) {
                    lista = s.createQuery("from TbPozo as o where o.idProvincia=? and idDistrito=? ").setInteger(0, idProvincia).setInteger(1, idDistrito).list();
                } else {
                    lista = s.createQuery("from TbPozo as o where o.idProvincia=?  ").setInteger(0, idProvincia).list();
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
                    lista = s.createQuery(sql).setString("dniDespachador", dniDespachador).setInteger("idProv", idProvincia).setInteger("idDist", idDistrito).list();
                } else {
                    sql += " and tp.idProvincia=:idProv ";
                    lista = s.createQuery(sql).setString("dniDespachador", dniDespachador).setInteger("idProv", idProvincia).list();
                }
            } else lista = s.createQuery(sql).setString("dniDespachador", dniDespachador).list();            
            
        } catch (Exception e) {
            verlog.warn("obtenerPozosAguaPorDespachador", e);
        }
        return lista;
    }

    @Override
    public List<TbAmbitoTarifario> obtenerListaAmbitosTarifarios(Session s) throws Exception {
        List<TbAmbitoTarifario> lista = null;
        try {
            lista = s.createCriteria(TbAmbitoTarifario.class).setFetchMode("tbAmbitoTarifarioCategoriaCollection", FetchMode.SELECT).add(Expression.eq("habilitado", true)).addOrder(Order.asc("idAmbitoTarifario")).list();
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
            Criteria cq = s.createCriteria(TbAvanceCicloConsumoImporte.class);
            HashMap<String, Object> map = new HashMap<String, Object>();
            map.put("tbAvanceCicloConsumoImportePK.periodoAnio", (long) tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio());
            map.put("tbAvanceCicloConsumoImportePK.periodoMes", (long) tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
            if (idProvincia != 0) {
                map.put("tbAvanceCicloConsumoImportePK.idProvincia", idProvincia);
                if (idDistrito != 0) {
                    map.put("tbAvanceCicloConsumoImportePK.idDistrito", idDistrito);
                    map.put("tbAvanceCicloConsumoImportePK.idCiclo", 1);
                    cq = cq.add(Expression.allEq(map));
                    TbAvanceCicloConsumoImporte tbAvanceCicloConsumoImporte = (TbAvanceCicloConsumoImporte) cq.uniqueResult();
                    if (tbAvanceCicloConsumoImporte != null) {
                        lista.add(tbAvanceCicloConsumoImporte);
                    }
                } else {
                    cq = cq.add(Expression.allEq(map));
                    lista = cq.list();
                }
            }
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
            tbPeriodo = (TbPeriodo) s.createCriteria(TbPeriodo.class).add(Expression.eq("flagCerrado", false)).setMaxResults(1).uniqueResult();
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
            listaTbJefesZonales = s.createCriteria(TbZonalJefe.class).list();
        } catch (Exception ex) {
            verlog.warn("obtenerListaJefesZonales: " + ex);
        }
        return listaTbJefesZonales;
    }

    @Override
    public List<TbZonal> obtenerListaZonales(Session s) throws Exception {
        List<TbZonal> listaTbZonal = null;
        try {
            listaTbZonal = s.createCriteria(TbZonal.class).addOrder(Order.asc("idCorrZonal")).list();
        } catch (Exception ex) {
            verlog.warn("obtenerListaJefesZonales: " + ex);
        }
        return listaTbZonal;
    }

    @Override
    public List<TbZonalCoordinadorComercial> obtenerCoordinadoresComercialesZonales(Session s) throws Exception {
        List<TbZonalCoordinadorComercial> listaTbZonalCoordinadorComercial = null;
        try {
            listaTbZonalCoordinadorComercial = s.createCriteria(TbZonalCoordinadorComercial.class).addOrder(Order.asc("idCorrTbZonalCoordinadorComercial")).list();
        } catch (Exception ex) {
            verlog.warn("obtenerCoordinadoresComercialesZonales: " + ex);
        }
        return listaTbZonalCoordinadorComercial;
    }
    
    @Override
    public List<TbReclamoMedioProbatorio> obtenerListaMediosProbatorios(Session s) throws Exception {
        List<TbReclamoMedioProbatorio> lista = new ArrayList<TbReclamoMedioProbatorio>();
        try {
            
            lista = s.createSQLQuery("SELECT * FROM tb_reclamo_medio_probatorio o ORDER BY o.id_Medio_Probatorio ASC")
            .addEntity(TbReclamoMedioProbatorio.class)
                    .list();
        } catch (Exception he) {
            verlog.warn("obtenerListaMediosProbatorios --- ", he);
        }
        return lista;
    }
    
    @Override
    public List<TbRecaudador> obtenerRecaudadores(Session s) throws Exception {
        List<TbRecaudador> lista = null;
        try {
            lista = s.createQuery("from TbRecaudador r where r.flagHabilitado = ?").setBoolean(0, Boolean.TRUE).list();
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
            lista = s.createQuery("FROM TbSuministroSubsidiado t WHERE t.subsidioVigente = ?").setBoolean(0, Boolean.TRUE).list();
        } catch (Exception he) {
            verlog.warn("obtenerSuministrosSubsidiados --- ", he);
            throw he;
        }
        return lista;
    }
    
}
