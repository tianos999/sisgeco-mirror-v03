/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.dao.entity.TbCicloFacadeLocal;
import comercial.dao.entity.TbCicloMedicionFacadeLocal;
import comercial.dao.entity.TbCiiuFacadeLocal;
import comercial.dao.entity.TbClienteDireccionFacadeLocal;
import comercial.dao.entity.TbClienteFacadeLocal;
import comercial.dao.entity.TbGrupoFacadeLocal;
import comercial.dao.entity.TbManzanaFacadeLocal;
import comercial.dao.entity.TbObjetoFacadeLocal;
import comercial.dao.entity.TbRutaRepartoFacadeLocal;
import comercial.dao.entity.TbSectorAguaFacadeLocal;
import comercial.dao.entity.TbSectorCalidadAguaFacadeLocal;
import comercial.dao.entity.TbSectorComercialFacadeLocal;
import comercial.dao.entity.TbSectorDesagueFacadeLocal;
import comercial.dao.entity.TbSectorOperacionalFacadeLocal;
import comercial.dao.entity.TbSecuenciaRepartoFacadeLocal;
import comercial.dao.entity.TbServicioFacadeLocal;
import comercial.dao.entity.TbViaFacadeLocal;
import comercial.dao.entity.TbZonaFacadeLocal;
import comercial.entity.TbCiclo;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbCicloPK;
import comercial.entity.TbCiiu;
import comercial.entity.TbCiiuPK;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbClientePK;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbManzana;
import comercial.entity.TbManzanaPK;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorComercialPK;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSectorOperacional;
import comercial.entity.TbServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import exceptions.ExceptionAdministrarTablas;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.sql.DataSource;
import mac.business.BussinessSolicitudesLocal;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import pojo.Grupo;
import pojo.ca_TableBeanBinding_ObjetoTipo;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioParametros;
import to.TO_Ciclos;
import to.TO_Consulta;

/**
 *
 * @author pablojesus
 */
public class AdministrarTablasDAO implements AdministrarTablasDAOLocal {

    @Autowired
    private TbSectorAguaFacadeLocal tbSectorAguaFacadeLocal;
    @Autowired
    private TbSectorCalidadAguaFacadeLocal tbSectorCalidadAguaFacadeLocal;
    @Autowired
    private TbSectorDesagueFacadeLocal tbSectorDesagueFacadeLocal;
    @Autowired
    private TbObjetoFacadeLocal tbObjetoFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    private TbClienteFacadeLocal tbClienteFacadeLocal;
    private TbClienteDireccionFacadeLocal tbClienteDireccionFacadeLocal;
    private Transaction transaccion;
    private DataSourceTransactionManager traComercial;
    private DataSource dsComercial;
    private TbCicloFacadeLocal tbCicloFacadeLocal;
    private TbCicloMedicionFacadeLocal tbCicloMedicionFacadeLocal;
    private TbSectorComercialFacadeLocal tbSectorComercialFacadeLocal;
    @Autowired
    private TbSectorOperacionalFacadeLocal tbSectorOperacionalFacadeLocal;
    private TbGrupoFacadeLocal tbGrupoFacadeLocal;
    private TbServicioFacadeLocal tbServicioFacadeLocal;
    private TbManzanaFacadeLocal tbManzanaFacadeLocal;
    private TbViaFacadeLocal tbViaFacadeLocal;
    private TbZonaFacadeLocal tbZonaFacadeLocal;
    private TbCiiuFacadeLocal tbCiiuFacadeLocal;
    private TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal;
    private TbSecuenciaRepartoFacadeLocal tbSecuenciaRepartoFacadeLocal;
    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private BussinessSolicitudesLocal bussinessSolicitudesLocal;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarTablasDAO.class);
    
    @Override
    public String guardarCliente(Session sesion, TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws Exception {
        String mensaje = "";
        try {
            transaccion = sesion.beginTransaction();
            if (tbClienteDireccion != null) {
                sesion.persist(tbClienteDireccion);
                sesion.flush();

            }
            if (tbCliente != null) {
                Long idCorrCliente = Long.parseLong(sesion.createSQLQuery("SELECT nextval('tb_cliente_id_corr_cliente_seq')").uniqueResult().toString());
                tbCliente.setIdCorrCliente(idCorrCliente);
                tbCliente.setFechaRegistro(new Fecha().getDate());
                tbCliente.setIdUsuarioRegistro(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
                tbCliente.setNombreUsuarioRegistro(servicioUsuario.getUsuarioPlataforma().getNombreCalculado());
                tbCliente.setTbClienteDireccion(tbClienteDireccion);
                sesion.persist(tbCliente);
                sesion.flush();
                
                if (tbSuministro != null) {
                    tbSuministro.setIdCorrClienteReceptorNotificacion(idCorrCliente);                    
                    sesion.update(tbSuministro);                      
                    sesion.flush();
                }  
            }            
            transaccion.commit();
            mensaje = "Se guard&oacute; suministro correctamente";

        } catch (Exception e) {
            mensaje = "Error al guardar Suministro:\t" + e.getMessage();
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        }
        return mensaje;
    }

    @Override
    public void actualizarCliente(Session sesion, TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws Exception {
        String mensaje = "";
        try {
            transaccion = sesion.beginTransaction();
            if (tbClienteDireccion != null) {
                sesion.update(tbClienteDireccion);
                sesion.flush();

            }
            if (tbCliente != null) {
                Long idCorrCliente = tbCliente.getIdCorrCliente() == null ? Long.parseLong(sesion.createSQLQuery("SELECT nextval('tb_cliente_id_corr_cliente_seq')").uniqueResult().toString()) : tbCliente.getIdCorrCliente();
                tbCliente.setIdCorrCliente(idCorrCliente);
                tbCliente.setTbClienteDireccion(tbClienteDireccion);                                
                tbCliente.setFechaActualizacion(Calendar.getInstance().getTime());
                /*Actualizar el nombre del cliente en tbsuministro*/
                Collection<TbSuministroTitular> listSumTit = tbCliente.getTbSuministroTitularCollection();
                if(listSumTit != null && !listSumTit.isEmpty()){
                    for(TbSuministroTitular st:listSumTit){
                        if(Parametro.IdTipoResponsableT_PROPIETARIO.compare(st.getIdTipoResponsableT()) && st.getHabilitado()){
                            TbSuministro tbSuministro2 = st.getTbSuministro();
                            tbSuministro2.setNombreTitularSuministro(tbCliente.getNombreCompleto());
                            registrarComportamientoComercial(sesion, st, tbCliente); 
                            if(tbSuministro != null && tbSuministro2.getNumInscripcion().equals(tbSuministro.getNumInscripcion())) { // para evitar el: a different object with the same identifier value was already associated with the session: [comercial.entity.TbSuministro#10002898] 
                                System.out.println("AA");
                                tbSuministro2.setIdTipoActividadNoDomesticaT(tbSuministro.getIdTipoActividadNoDomesticaT());
                                tbSuministro2.setNombreActividadNoDomestica(tbSuministro.getNombreActividadNoDomestica());  
                                tbSuministro = tbSuministro2;      
                            }
                        }                        
                    }
                }
                sesion.update(tbCliente);
                sesion.flush();
                if (tbSuministro != null) {                    
                    tbSuministro.setIdCorrClienteReceptorNotificacion(idCorrCliente);                    
                    sesion.update(tbSuministro);                      
                    sesion.flush();
                }  
            }
            transaccion.commit();

            mensaje = "Se actualiz&oacute; Suministro Correctamente";


        } catch (Exception e) {
            mensaje = "Error al guardar Suministro:\t" + e.getMessage();
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            verlog.warn(e.toString(), e);
            throw e;
        }
    }

    @Override
    public TbCliente buscarCliente(Session sesion, TbClientePK tbClientePK) throws RuntimeException {
        TbCliente tbCliente = null;
        try {
            tbCliente = (TbCliente) sesion.createCriteria(TbCliente.class).
                    setFetchMode("tbClienteDireccion", FetchMode.JOIN).
                    add(Expression.eq("tbClientePK", tbClientePK)).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            throw e;
        }
        return tbCliente;
    }

    @Override
    public TbClienteDireccion buscarClienteDireccion(Session s, Long idDireccionCliente) {
        TbClienteDireccion find = tbClienteDireccionFacadeLocal.find(s, idDireccionCliente);
        return find;
    }

    @Override
    public TbClienteDireccion guardarClienteDireccion(Session s, TbClienteDireccion tbClienteDireccion) throws Exception {
        tbClienteDireccionFacadeLocal.create(s, tbClienteDireccion);
        return tbClienteDireccion;
    }

    @Override
    public TbClienteDireccion actualizaClienteDireccion(Session s, TbClienteDireccion tbClienteDireccion) throws Exception {
        tbClienteDireccionFacadeLocal.edit(s, tbClienteDireccion);
        return tbClienteDireccion;
    }

    @Override
    public List<TbCliente> buscarClientes(Session sesion, String nombre_cliente, String id_tipo_documento_t, String id_cliente) throws Exception {
        List<TbCliente> lista = new ArrayList();
        try {
            if (nombre_cliente.length() > 0) {
                Query q = sesion.createQuery("FROM TbCliente  as o  join fetch o.tbClienteDireccion as d  where CONCAT(o.nombreCliente,' ', case when o.apellidoPaterno is null then '' else o.apellidoPaterno end,' ',case when o.apellidoMaterno is null then '' else o.apellidoMaterno end) like UPPER( ?)").setString(0, "%" + nombre_cliente.trim() + "%");
                if (q.list().size() > 0) {
                    lista = q.list();

                }
            } else {
                Query q = sesion.createQuery("FROM TbCliente as o join fetch o.tbClienteDireccion as d where o.tbClientePK.idCliente like ? and o.tbClientePK.idTipoDocumentoT = ?").setString(0,id_cliente).setString(1, id_tipo_documento_t);
                if (q.list().size() > 0) {
                    lista = q.list();
                }
            }
        } catch (Exception e) {
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public void guardarServicio(Session s, TbServicio tbServicio) throws Exception {
        tbServicioFacadeLocal.create(s, tbServicio);
    }

    @Override
    public void actualizarServicio(Session s, TbServicio tbServicio) throws Exception {
        tbServicioFacadeLocal.edit(s, tbServicio);
    }

    @Override
    public TbServicio buscarServicio(Session s, int num_servicio) {
        return tbServicioFacadeLocal.find(s, num_servicio);
    }

    @Override
    public void eliminarServicio(Session s, TbServicio tbServicio) throws Exception {
        tbServicioFacadeLocal.remove(s, tbServicio);
    }

    @Override
    public List<TbServicio> obtenerTodosServicios(Session s) {
        return tbServicioFacadeLocal.findAll(s);
    }

    @Override
    public int buscarSiguienteIdCiclo(Session s, TbCicloPK tbCicloPK) throws Exception {
        int siguiente = 0;
        Object uniqueResult = s.createCriteria(TbCiclo.class).add(Expression.eq("tbCicloPK.idProvinciaCiclo", tbCicloPK.getIdProvinciaCiclo())).add(Expression.eq("tbCicloPK.idDistritoCiclo", tbCicloPK.getIdDistritoCiclo())).setProjection(Projections.projectionList().add(Projections.max("tbCicloPK.idCiclo"), "id")).uniqueResult();

        siguiente = Integer.parseInt(uniqueResult.toString());
        siguiente++;
        return siguiente;

    }

    @Override
    public boolean guardarTbCiclo(Session s, TbCiclo tbCiclo) throws Exception {
        boolean ban = false;
        try {
            this.tbCicloFacadeLocal.create(s, tbCiclo);
            ban = true;
        } catch (Exception e) {
            throw e;
        }
        return ban;
    }

    @Override
    public boolean actualizarTbCiclo(Session s, TbCiclo tbCiclo) throws Exception {
        boolean ban = false;
        try {
            this.tbCicloFacadeLocal.edit(s, tbCiclo);
            ban = true;
        } catch (Exception e) {
            throw e;
        }
        return ban;
    }

    @Override
    public boolean eliminarTbCiclo(Session s, TbCiclo tbCiclo) throws Exception {
        boolean ban = false;
        try {
            this.tbCicloFacadeLocal.remove(s, tbCiclo);
            ban = true;
        } catch (Exception e) {
            throw e;
        }
        return ban;
    }

    @Override
    public List<TbCiclo> listarCiclos(Session s) {
        return this.tbCicloFacadeLocal.findAll(s);
    }
    
    @Override
    public List<TbCiclo> listarCiclos(Session s, int provincia, int distrito) throws Exception {
        return this.tbCicloFacadeLocal.buscarCiclosVigentes(s, provincia, distrito);
    }

    @Override
    public List<TO_Ciclos> getCiclos(Session s, int provincia, int distrito) throws Exception {
        List<TO_Ciclos> lista = new ArrayList<TO_Ciclos>();
        try {
            
            String sql;
            sql = "select * from sp_cat_get_ciclos(?,?)";
            Query q = s.createSQLQuery(sql).setInteger(0, provincia).setInteger(1, distrito).setResultTransformer(Transformers.aliasToBean(TO_Ciclos.class));
            if (q.list() != null) {
                lista = q.list();
            }
            
        } catch (HibernateException e) {
            verlog.warn("getCiclosDAO-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbCicloMedicion> listarCiclosMedicion(Session s) {
        return this.tbCicloMedicionFacadeLocal.listarCiclosMedicion(s);
    }

    @Override
    public boolean guardarTbCicloMedicion(Session s, TbCicloMedicion tbCicloMedicion) throws Exception {
        boolean ban = false;
        try {
            this.tbCicloMedicionFacadeLocal.create(s, tbCicloMedicion);
            ban = true;
        } catch (Exception e) {
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            throw e;
        }
        return ban;
    }

    @Override
    public boolean actualizarTbCicloMedicion(Session s, TbCicloMedicion tbCicloMedicion) throws Exception {
        boolean ban = false;
        try {
            this.tbCicloMedicionFacadeLocal.edit(s, tbCicloMedicion);
            ban = true;
        } catch (Exception e) {
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            throw e;
        }
        return ban;
    }

    @Override
    public boolean eliminarTbCicloMedicion(Session s, TbCicloMedicion tbCicloMedicion) throws Exception {
        boolean ban = false;
        try {
            this.tbCicloMedicionFacadeLocal.remove(s, tbCicloMedicion);
            ban = true;
        } catch (Exception e) {
            throw e;
        }
        return ban;
    }

    @Override
    public List<TbCicloMedicion> buscarCiclosMedicionProvinciaDistrito(Session sesion, TbPeriodoPK tbPeriodoPK, int id_provincia, int id_distrito, int idCiclo) throws Exception {
        List<TbCicloMedicion> lista = null;
        try {
            HashMap<String, Object> mapa = new HashMap<String, Object>();
            mapa.put("tbCicloMedicionPK.idProvinciaCiclo", id_provincia);
            mapa.put("tbCicloMedicionPK.idDistritoCiclo", id_distrito);
            mapa.put("tbCicloMedicionPK.idCiclo", idCiclo);
            mapa.put("tbCicloMedicionPK.idPeriodoAnio", tbPeriodoPK.getIdPeriodoAnio());
            mapa.put("tbCicloMedicionPK.idPeriodoMes", tbPeriodoPK.getIdPeriodoMes());
            Criteria criteria = sesion.createCriteria(TbCicloMedicion.class).setFetchMode("tbCiclo", FetchMode.JOIN).setFetchMode("tbPeriodo", FetchMode.JOIN).add(Expression.allEq(mapa));
            lista = criteria.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }
    //**************************************************************************

    public void setTbClienteFacadeLocal(TbClienteFacadeLocal tbClienteFacadeLocal) {
        this.tbClienteFacadeLocal = tbClienteFacadeLocal;
    }

    public TbClienteFacadeLocal getTbClienteFacadeLocal() {
        return tbClienteFacadeLocal;
    }

    public void setTbClienteDireccionFacadeLocal(TbClienteDireccionFacadeLocal tbClienteDireccionFacadeLocal) {
        this.tbClienteDireccionFacadeLocal = tbClienteDireccionFacadeLocal;
    }

    public TbClienteDireccionFacadeLocal getTbClienteDireccionFacadeLocal() {
        return tbClienteDireccionFacadeLocal;
    }

    public TbCicloFacadeLocal getTbCicloFacadeLocal() {
        return tbCicloFacadeLocal;
    }

    public void setTbCicloFacadeLocal(TbCicloFacadeLocal tbCicloFacadeLocal) {
        this.tbCicloFacadeLocal = tbCicloFacadeLocal;
    }

    public TbCicloMedicionFacadeLocal getTbCicloMedicionFacadeLocal() {
        return tbCicloMedicionFacadeLocal;
    }

    public void setTbCicloMedicionFacadeLocal(TbCicloMedicionFacadeLocal tbCicloMedicionFacadeLocal) {
        this.tbCicloMedicionFacadeLocal = tbCicloMedicionFacadeLocal;
    }

    @Override
    public TbCiclo buscarTbCiclo(Session s, TbCicloPK tbCicloPK) {
        return this.tbCicloFacadeLocal.find(s, tbCicloPK);
    }

    @Override
    public TbCicloMedicion buscarTbCicloMedicion(Session s, TbCicloMedicionPK tbCicloMedicionPK) {
        return this.tbCicloMedicionFacadeLocal.find(s, tbCicloMedicionPK);
    }

    public TbServicioFacadeLocal getTbServicioFacadeLocal() {
        return tbServicioFacadeLocal;
    }

    public void setTbServicioFacadeLocal(TbServicioFacadeLocal tbServicioFacadeLocal) {
        this.tbServicioFacadeLocal = tbServicioFacadeLocal;
    }

    /***************/
    @Override
    public List<TbGrupo> listarTbGrupos(Session s) {
        List<TbGrupo> listaTbGrupos = s.createCriteria(TbGrupo.class).add(Restrictions.eq("flagHabilitado", true)).list();
        return listaTbGrupos;
    }

    @Override
    public List<Grupo> listarGrupos(Session sesion) throws Exception {
        List<Grupo> listGrupo = null;
        String sql = "SELECT t.num_grupo as \"numGrupo\", t.descripcion_grupo as \"descripcionGrupo\" , t.num_grupo_antes as \"numGrupoAntes\" FROM tb_grupo t ";
        listGrupo = sesion.createSQLQuery(sql).setResultTransformer(Transformers.aliasToBean(Grupo.class)).list();
        return listGrupo;
    }

    public void setTbGrupoFacadeLocal(TbGrupoFacadeLocal tbGrupoFacadeLocal) {
        this.tbGrupoFacadeLocal = tbGrupoFacadeLocal;
    }

    public TbGrupoFacadeLocal getTbGrupoFacadeLocal() {
        return tbGrupoFacadeLocal;
    }

    @Override
    public boolean guardarTbGrupo(Session s, TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        try {
            tbGrupoFacadeLocal.create(s, tbGrupo);
            return true;
        } catch (Exception e) {
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            throw new ExceptionAdministrarTablas(e.getMessage());
        }
    }

    @Override
    public TbGrupo buscarTbGrupo(Session s, int numGrupo) {
        return tbGrupoFacadeLocal.find(s, numGrupo);
    }

    @Override
    public boolean actualizarTbGrupo(Session s, TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        try {
            tbGrupoFacadeLocal.edit(s, tbGrupo);
            return true;
        } catch (Exception e) {
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            throw new ExceptionAdministrarTablas(e.getMessage());
        }
    }

    @Override
    public boolean eliminarTbGrupo(Session s, TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        try {            
            tbGrupoFacadeLocal.remove(s, tbGrupo);
            return true;
        } catch (Exception ex) {
            throw new ExceptionAdministrarTablas(ex.getMessage());
        }
    }

    @Override
    public String consultaDirectaSQL(Session sesion, String consulta, List<TO_Consulta> parametros) throws Exception {
        String rpta = null;
        try {
            for (TO_Consulta parametro : parametros) {
                consulta = consulta.replaceFirst("='XXX'", "='" + parametro.getValor() + "'");
            }

            Query q = sesion.createSQLQuery(consulta);
            if (q.uniqueResult() != null) {
                rpta = q.uniqueResult().toString();
            }

        } catch (Exception e) {
            verlog.warn("AdministrarTablasDAO-------->" + e.getMessage());
            throw e;
        }
        return rpta;

    }

    
    @Override
    public void guardarTbManzana(Session s, TbManzana tbManzana) throws Exception {
        tbManzanaFacadeLocal.create(s, tbManzana);
    }

    @Override
    public void actualizarTbManzana(Session s, TbManzana tbManzana) throws Exception {
        tbManzanaFacadeLocal.edit(s, tbManzana);
    }

    @Override
    public TbManzana buscarTbManzana(Session s, TbManzanaPK tbManzanaPK) {
        return tbManzanaFacadeLocal.find(s, tbManzanaPK);
    }

    @Override
    public List<TbSectorComercial> buscaSectoresComerciales(Session s, int idProvincia, int idDistrito) throws Exception {
        return this.tbSectorComercialFacadeLocal.buscaSectoresComerciales(s, idProvincia, idDistrito);

    }
    
    @Override
    public List<TbSectorOperacional> buscaSectoresOperacionales(Session s, int idProvincia, int idDistrito) throws Exception {
        return this.tbSectorOperacionalFacadeLocal.buscaSectoresOperacionales(s, idProvincia, idDistrito);

    }

    @Override
    public List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(Session s, String nombreColumna) throws Exception {
        return this.tbObjetoFacadeLocal.buscaSituacionConexion(s, nombreColumna);

    }

    @Override
    public TbSectorComercial buscaSectorComercial(Session s, TbSectorComercialPK tbSectorComercialPK) throws Exception {
        return this.tbSectorComercialFacadeLocal.find(s, tbSectorComercialPK);
    }
    
    @Override
    public boolean eliminaSectorComercial(Session s, TbSectorComercialPK tbSectorComercialPK) throws Exception {
        boolean ban = false;
        try {
            TbSectorComercial tbSectorComercial = new TbSectorComercial(tbSectorComercialPK);
            tbSectorComercial.setDescripcionSector("");
            this.tbSectorComercialFacadeLocal.remove(s, tbSectorComercial);
            ban = true;
        } catch (Exception e) {
            throw e;
        }
        return ban;
    }

    @Override
    public boolean guardaSectorComercial(Session s, TbSectorComercial tbSectorComercial) throws Exception {
        boolean ban = false;
        try {
            if (tbSectorComercial.getTbSectorComercialPK().getIdSectorComercial() == 0) {
                Integer maxSector = tbSectorComercialFacadeLocal.getMaxSector(s, tbSectorComercial.getTbSectorComercialPK().getIdProvincia(), tbSectorComercial.getTbSectorComercialPK().getIdDistrito());
                if (maxSector == null) {
                    maxSector = 1;
                } else {
                    maxSector++;
                }
                tbSectorComercial.getTbSectorComercialPK().setIdSectorComercial(maxSector);
                TbDistrito tbDistrito = new TbDistrito(new TbDistritoPK(tbSectorComercial.getTbSectorComercialPK().getIdProvincia(), tbSectorComercial.getTbSectorComercialPK().getIdDistrito()));
                tbSectorComercial.setTbDistrito(tbDistrito);
                tbSectorComercial.setHabilitado(Boolean.TRUE);
                tbSectorComercialFacadeLocal.create(s, tbSectorComercial);
            } else {
                tbSectorComercialFacadeLocal.edit(s, tbSectorComercial);
            }
            ban = true;
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            throw e;
        } finally {
            return ban;
        }
    }

    @Override
    public void guardarTbVia(Session s, TbVia tbVia) throws Exception {
        tbViaFacadeLocal.create(s, tbVia);
    }

    @Override
    public void actualizarTbVia(Session s, TbVia tbVia) throws Exception {
        tbViaFacadeLocal.edit(s, tbVia);
    }

    @Override
    public void guardarTbZona(Session s, TbZona tbZona) throws Exception {
        tbZonaFacadeLocal.create(s, tbZona);
    }

    @Override
    public void actualizarTbZona(Session s, TbZona tbZona) throws Exception {
        tbZonaFacadeLocal.edit(s, tbZona);
    }

    @Override
    public TbSectorAgua buscarSectorAgua(Session session, int id_provincia, int id_distrito, int numSectorAgua) throws RuntimeException {
        return tbSectorAguaFacadeLocal.buscarSectorAgua(session, id_provincia, id_distrito, numSectorAgua);
    }

    @Override
    public List<TbSectorAgua> buscarTodosSectorAgua(Session session) throws RuntimeException {
        return tbSectorAguaFacadeLocal.buscarSectorAgua(session);
    }

    @Override
    public List<TbSectorAgua> buscarTodosSectorAgua(Session session, int idProvincia) throws RuntimeException {
        return tbSectorAguaFacadeLocal.buscarSectorAgua(session, idProvincia);
    }

    @Override
    public List<TbSectorAgua> buscarTodosSectorAgua(Session session, int id_provincia, int id_distrito) throws RuntimeException {
        return tbSectorAguaFacadeLocal.buscarSectorAgua(session, id_provincia, id_distrito);
    }

    @Override
    public TbSectorDesague buscarSectorDesague(Session session, int id_provincia, int id_distrito, int numSectorDesague) throws RuntimeException {
        return tbSectorDesagueFacadeLocal.buscarSectorDesague(session, id_provincia, id_distrito, numSectorDesague);
    }

    @Override
    public void registrarSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException {
        tbSectorAguaFacadeLocal.create(s, tbSectorAgua);
    }

    @Override
    public void actualizarSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException {
        tbSectorAguaFacadeLocal.edit(s, tbSectorAgua);
    }
    
    @Override
    public void guardarSectorCalidadAgua(Session s, TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException {
        tbSectorCalidadAguaFacadeLocal.guardarSectorCalidadAgua(s, tbSectorCalidadAgua);
    }

    @Override
    public void eliminarSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException {
        tbSectorAgua.setHabilitado(false);
        tbSectorAguaFacadeLocal.edit(s, tbSectorAgua);
    }

    @Override
    public List<TbSectorDesague> buscarTodosSectorDesague(Session session) throws RuntimeException {
        return tbSectorDesagueFacadeLocal.buscarSectorDesague(session);
    }

    @Override
    public List<TbSectorDesague> buscarTodosSectorDesague(Session session, int idProvincia) throws RuntimeException {
        return tbSectorDesagueFacadeLocal.buscarSectorDesague(session, idProvincia);
    }

    @Override
    public List<TbSectorDesague> buscarTodosSectorDesague(Session session, int id_provincia, int id_distrito) throws RuntimeException {
        return tbSectorDesagueFacadeLocal.buscarSectorDesague(session, id_provincia, id_distrito);
    }

    @Override
    public void registrarSectorDesague(Session session, TbSectorDesague tbSectorDesague) throws RuntimeException {
        tbSectorDesagueFacadeLocal.create(session, tbSectorDesague);
    }

    @Override
    public void actualizarSectorDesague(Session session, TbSectorDesague tbSectorDesague) throws RuntimeException {
        tbSectorDesagueFacadeLocal.edit(session, tbSectorDesague);
    }

    @Override
    public void eliminarSectorDesague(Session session, TbSectorDesague tbSectorDesague) throws RuntimeException {
        tbSectorDesague.setHabilitado(false);
        tbSectorDesagueFacadeLocal.edit(session, tbSectorDesague);
    }

    @Override
    public List<TbCiiu> listarTbCiius(Session s) {
        return tbCiiuFacadeLocal.findAll(s);
    }

    @Override
    public TbCiiu buscarTbCiiu(Session s, TbCiiuPK tbCiiuPK) throws Exception {
        return tbCiiuFacadeLocal.find(s, tbCiiuPK);
    }

    @Override
    public void registrarTbCiiu(Session session, TbCiiu tbCiiu) throws Exception {
        tbCiiuFacadeLocal.create(session, tbCiiu);
    }

    @Override
    public void actualizarTbCiiu(Session session, TbCiiu tbCiiu) throws Exception {
        tbCiiuFacadeLocal.edit(session, tbCiiu);
    }

    @Override
    public void eliminarTbCiiu(Session session, TbCiiu tbCiiu) throws Exception {
        tbCiiu.setFlagMostrarLista(false);
        tbCiiuFacadeLocal.edit(session, tbCiiu);
    }
    
    @Override
    public int numeroCiclosPorProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception{
        return this.tbCicloFacadeLocal.count(s,idProvincia, idDistrito );
    }
    
    //**************************************************************************

    public TbManzanaFacadeLocal getTbManzanaFacadeLocal() {
        return tbManzanaFacadeLocal;
    }

    public void setTbManzanaFacadeLocal(TbManzanaFacadeLocal tbManzanaFacadeLocal) {
        this.tbManzanaFacadeLocal = tbManzanaFacadeLocal;
    }

    public void setTbSectorComercialFacadeLocal(TbSectorComercialFacadeLocal tbSectorComercialFacadeLocal) {
        this.tbSectorComercialFacadeLocal = tbSectorComercialFacadeLocal;
    }

    public TbViaFacadeLocal getTbViaFacadeLocal() {
        return tbViaFacadeLocal;
    }

    public void setTbViaFacadeLocal(TbViaFacadeLocal tbViaFacadeLocal) {
        this.tbViaFacadeLocal = tbViaFacadeLocal;
    }

    public TbZonaFacadeLocal getTbZonaFacadeLocal() {
        return tbZonaFacadeLocal;
    }

    public void setTbZonaFacadeLocal(TbZonaFacadeLocal tbZonaFacadeLocal) {
        this.tbZonaFacadeLocal = tbZonaFacadeLocal;
    }

    public TbSectorComercialFacadeLocal getTbSectorComercialFacadeLocal() {
        return tbSectorComercialFacadeLocal;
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
        dsComercial = traComercial.getDataSource();
    }

    public TbCiiuFacadeLocal getTbCiiuFacadeLocal() {
        return tbCiiuFacadeLocal;
    }

    public void setTbCiiuFacadeLocal(TbCiiuFacadeLocal tbCiiuFacadeLocal) {
        this.tbCiiuFacadeLocal = tbCiiuFacadeLocal;
    }

    public void setTbRutaRepartoFacadeLocal(TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal) {
        this.tbRutaRepartoFacadeLocal = tbRutaRepartoFacadeLocal;
    }

    public void setTbSecuenciaRepartoFacadeLocal(TbSecuenciaRepartoFacadeLocal tbSecuenciaRepartoFacadeLocal) {
        this.tbSecuenciaRepartoFacadeLocal = tbSecuenciaRepartoFacadeLocal;
    }

    public TbRutaRepartoFacadeLocal getTbRutaRepartoFacadeLocal() {
        return tbRutaRepartoFacadeLocal;
    }

    public TbSecuenciaRepartoFacadeLocal getTbSecuenciaRepartoFacadeLocal() {
        return tbSecuenciaRepartoFacadeLocal;
    }

    @Override
    public void guardarRutaReparto(Session s, TbRutaReparto tbRutaReparto) throws Exception {
        this.tbRutaRepartoFacadeLocal.create(s, tbRutaReparto);
    }

    @Override
    public void editarRutaReparto(Session s, TbRutaReparto tbRutaReparto) throws Exception {
        this.tbRutaRepartoFacadeLocal.edit(s, tbRutaReparto);
    }

    @Override
    public void eliminarRutaReparto(Session s, TbRutaReparto tbRutaReparto) throws Exception {
        this.tbRutaRepartoFacadeLocal.remove(s, tbRutaReparto);
    }

    @Override
    public Integer cantSecuencia_RutaReparto(Session s, int numCorreRutaReparto) throws Exception {
        Integer cant = 0;
        try {

            Query q = s.createSQLQuery("select count(*) from tb_secuencia_reparto where id_corr_ruta_reparto=?").setInteger(0, numCorreRutaReparto);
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
    public boolean veriProvDisSec(Session s, int id_provincia, int id_distrito, int id_sector_comercial) {
        int num = 0;
        try {
            Query q = s.createSQLQuery("select count(*) from tb_sector_comercial where id_provincia=? and id_distrito=? and id_sector_comercial=?").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector_comercial);
            num = Integer.parseInt(q.uniqueResult().toString());
            
            verlog.debug("sec encontrados" + num);
            return (num > 0);//significa que no existe combinacion provincia,distrito,sector,mzn
        } catch (Exception e) {

            throw e;
        } finally {
             verlog.debug("sec encontradosf" + num);
            return (num > 0);
        }

        //  Criteria cq = (Criteria) s.createCriteria(TbSectorComercial.class).add(Expression.eq("tbSectorComercialPK.idProvincia", idProvincia)).add((Expression.eq("tbSectorComercialPK.idDistrito", idDistrito))).add(Expression.eq("tbSectorComercialPK.idSectorComercial", idSectorComercial)).uniqueResult();
//        Query q = s.createSQLQuery("select count(*) from tb_predio where id_provincia=? and id_distrito=? and id_sector_comercial=? and id_manzana=? and lote=? and subLote=?").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector).setInteger(3, id_manzana).setInteger(4, id_lote).setInteger(5, id_subLote);
//        int num = Integer.parseInt(q.uniqueResult().toString());


    }

    @Override
    public boolean veriProvDisSecMzn(Session s, int id_provincia, int id_distrito, int id_sector_comercial, int id_manzana) throws Exception {
        int num = 0;
        try {
            Query q = s.createSQLQuery("select count(*) from tb_manzana where id_provincia=? and id_distrito=? and id_sector_comercial=? and id_manzana=?").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector_comercial).setInteger(3, id_manzana);
            num = Integer.parseInt(q.uniqueResult().toString());
            verlog.debug("mzn encontrados" + num);
        } catch (Exception e) {
            throw e;
        }
        return (num > 0);
    }
    
    @Override
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(Session session, int idSectorCalidadAgua) throws RuntimeException {
        return tbSectorAguaFacadeLocal.buscarSectorAguaBySectorCalidad(session, idSectorCalidadAgua);
    }
    
    @Override
    public List<TbSectorCalidadAgua> buscarTodosSectorCalidadAgua(Session session) throws RuntimeException {
        return tbSectorCalidadAguaFacadeLocal.buscarSectorCalidadAgua(session);
    }

    @Override
    public List<TbSectorCalidadAgua> buscarTodosSectorCalidadAgua(Session session, int idProvincia) throws RuntimeException {
        return tbSectorCalidadAguaFacadeLocal.buscarSectorCalidadAgua(session, idProvincia);
    }

    @Override
    public List<TbSectorCalidadAgua> buscarTodosSectorCalidadAgua(Session session, int id_provincia, int id_distrito) throws RuntimeException {
        return tbSectorCalidadAguaFacadeLocal.buscarSectorCalidadAgua(session, id_provincia, id_distrito);
    }
    
    @Override
    public TbSectorCalidadAgua buscarSectorCalidadAguaByNumSector(Session session, int numSectorCalidadAgua) throws RuntimeException {
        return tbSectorCalidadAguaFacadeLocal.buscarSectorCalidadAguaByNumSector(session, numSectorCalidadAgua);
    }
    
    private void registrarComportamientoComercial(Session s, TbSuministroTitular tbSuministroTitular, TbCliente tbCliente) throws Exception{
        Parametro parametro = Parametro.getTipoDocumento(tbCliente.getTbClientePK().getIdTipoDocumentoT());
        boolean clienteIngresadoPorOficinaVirtual = Boolean.TRUE.equals(tbCliente.getFlagActualizadoPorOv());
        System.out.println("clienteIngresadoPorOficinaVirtual: " + clienteIngresadoPorOficinaVirtual);
        String dniUsuario = servicioUsuario.getDniUsuarioPlataforma();
        String descripcion = clienteIngresadoPorOficinaVirtual ? "SE ACTUALIZÓ DATOS DEL "+ parametro.getDescripcion() + " Nro " + tbCliente.getTbClientePK().getIdCliente()+ ", MEDIANTE LA OFICINA VIRTUAL" : "SE ACTUALIZÓ DATOS DEL "+ parametro.getDescripcion() + " Nro " + tbCliente.getTbClientePK().getIdCliente()+ ", POR USUARIO " + dniUsuario + " - " + servicioUsuario.getUsuarioLogueadoPlataforma();
        if(parametro == null) throw new ExceptionComercial("TIPO DE DOCUMENTO NO ENCONTRADO");
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();        
        comportamientoComercial.setDescripcion(descripcion);
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(clienteIngresadoPorOficinaVirtual ? Parametro.IdAnexo_CAMBIO_DATOS_TITULAR_SUMINISTRO_POR_ACTUALIZACION_OFICINA_VIRTUAL.getVal() : Parametro.IdAnexo_CAMBIO_DATOS_TITULAR_SUMINISTRO_OCURRENCIA.getVal());
        comportamientoComercial.setNumAnexo(dniUsuario);
        comportamientoComercial.setTbSuministro(tbSuministroTitular.getTbSuministro());
        s.save(comportamientoComercial);
    }
    
    @Override
    public void registrarClienteOficinaVirtual(Session s, TbClienteOficinaVirtual tbClienteOficinaVirtual) throws Exception {        
        try {
            transaccion = s.beginTransaction();
            Long idCorrClienteOficinaVirtual = Funciones.getSiguienteCorrelativoTabla(s, "TbClienteOficinaVirtual", "idCorrClienteOficinaVirtual");
            tbClienteOficinaVirtual.setIdCorrClienteOficinaVirtual(idCorrClienteOficinaVirtual);                
            s.save(tbClienteOficinaVirtual);
            s.flush();
            long tiempoEsperaConfirmar = Long.parseLong(servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_REGISTRO_CLIENTE_OFICINA_VIRTUAL"));
            System.out.println("===========================");
            System.out.println("tiempoEsperaConfirmar: " + tiempoEsperaConfirmar);
            anularRegistroClienteOficinaVirtualNoSeConfirmo(idCorrClienteOficinaVirtual, tiempoEsperaConfirmar);             
            transaccion.commit();            

        } catch (Exception e) {            
            verlog.warn("registrarClienteOficinaVirtual-------->" + e.getMessage());
            if (transaccion != null) transaccion.rollback();            
            throw e;
        }        
    }
    
    public void anularRegistroClienteOficinaVirtualNoSeConfirmo(final Long idCorrClienteOficinaVirtual, final long tiempo){
        ScheduledExecutorService ses = Executors.newScheduledThreadPool(1);
        ses.schedule(new Runnable() {
            @Override
            public void run() {                
                System.out.println("fecha_programada_anulacion_regisro_cliente_oficina_virtual: " + new Date() + " / id_registro_cliente_a_anular: " + idCorrClienteOficinaVirtual);                
                bussinessSolicitudesLocal.anularRegistroClienteOficinaVirtualNoConfirmado(idCorrClienteOficinaVirtual);
            }
        }, (tiempo), TimeUnit.MINUTES);
        ses.shutdown();        
    }
}
