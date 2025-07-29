package catastro.dao;

import comercial.dao.entity.TbDireccionFacadeLocal;
import comercial.dao.entity.TbPredioComplementarioFacadeLocal;
import comercial.dao.entity.TbPredioFacadeLocal;
import comercial.dao.entity.TbPredioTitularFacadeLocal;
import comercial.entity.TbClientePK;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbManzana;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioComplementario;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbSuministro;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import exceptions.ExceptionAdministrarPredio;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.PropiedadesSistema;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import mac.recurso.ObjetoRegistrarSolicitudCT;
import org.hibernate.HibernateException;
import org.hibernate.ScrollMode;
import org.hibernate.ScrollableResults;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import pojo.TablaTemporal;
import pojo.entity.TableBeanBinding_Predio;
import pojo.entity.TableBeanBinding_PredioComplementario;
import pojo.entity.TableBeanBinding_PredioDireccion;
import pojo.entity.TableBeanBinding_PredioTitular;
import pojo.entity.ca_FactibilidadToPredio;
import pojo.entity.ca_TableBeanBinding_PredioPorSuministro;
import pojo.entity.ca_TableBeanBinding_Predio_lote;
import pojo.entity.ca_TableBeanBinding_Predios_x_ViaZona;
import seguridad.servicios.ServicioUsuario;
import to.TO_Distrito;
import to.TO_Provincia;

/**
 *
 * @author Propietario
 */
@Repository
public class AdministrarPredioDAO implements AdministrarPredioDAOLocal {
	
	private static Logger verlog = LoggerFactory.getLogger(AdministrarPredioDAO.class);
	
	@Autowired
	private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
	@Autowired
	private ConsultaTipoCatastroDAOLocal consultaTipoCatastroDAOLocal;
	@Autowired
	private ServicioUsuario servicioUsuario;
    
    @Override
    public boolean registrarPredio(Session s, TbPredio tbPredio, TbPredioComplementario tbPredioComplementario, TbPredioDireccion tbDireccion, TbPredioTitular tbPredioTitular) throws Exception {
        Transaction tx = null;
        try {
        	
        	String var01 = SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba";
        	
            tx = s.beginTransaction();
            tx.begin();
            TablaTemporal tablaTemporal = s.createNamedQuery("TablaTemporal.CreaTablaTemp", TablaTemporal.class)
                .setParameter(0, var01)
                .setParameter(1, PropiedadesSistema.getIp())
                .setParameter(2, PropiedadesSistema.getHost())
                .uniqueResult();
            
            s.persist(tbPredio);
            s.flush();//para obtener la secuencia

            verlog.debug("REGISTR&Oacute; TBPREDIO");

            tbPredioComplementario.setNumPredio(tbPredio.getNumPredio());
            tbPredioComplementario.setTbPredio(tbPredio);
            s.persist(tbPredioComplementario);
            verlog.debug("REGISTR&Oacute; TBPREDIOCOMPLEMENTO");
            s.flush();

            tbDireccion.setNumPredio(tbPredio.getNumPredio());
            tbDireccion.setTbPredio(tbPredio);
            s.persist(tbDireccion);
            verlog.debug("REGISTR&Oacute; TBPREDIODIRECCION");
            s.flush();

            if (tbPredioTitular != null) {
                tbPredioTitular.setNumPredio(tbPredio.getNumPredio());
                tbPredioTitular.setTbPredio(tbPredio);
                s.persist(tbPredioTitular);
                verlog.debug("REGISTR&Oacute; TBPREDIOTITULAR");
                s.flush();
            }
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                verlog.debug("ENTRO A BORRAR " + e.getMessage());
                tx.rollback();
            }
            verlog.warn("ERROR En la Transaccio por  TRANSACCIONAL:" + e.getMessage() + "\n", e);
            throw e;
        } finally {
            verlog.debug("Num Predio :" + tbPredio.getNumPredio());
        }
    }

    @Override
    public Long registrarPredioSinComplementario(Session s, TbPredio tbPredio, TbPredioDireccion tbPredioDireccion, TbPredioTitular tbPredioTitular) throws Exception {
        Transaction tx = s.beginTransaction();
        tx.begin();
        Long numPredio = null;
        try {
            TablaTemporal tablaTemporal = s.createNamedQuery("TablaTemporal.CreaTablaTemp", TablaTemporal.class)
                .setParameter(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba")
                .setParameter(1, PropiedadesSistema.getIp())
                .setParameter(2, PropiedadesSistema.getHost())
                .uniqueResult();

            s.persist(tbPredio);
            s.flush();//para obtener la secuencia
            verlog.debug("REGISTR&Oacute; TBPREDIO");
            tbPredioDireccion.setNumPredio(tbPredio.getNumPredio());
            tbPredioDireccion.setTbPredio(tbPredio);
            s.persist(tbPredioDireccion);
            verlog.debug("REGISTR&Oacute; TBPREDIODIRECCION");
            s.flush();
            tbPredioTitular.setNumPredio(tbPredio.getNumPredio());
            tbPredioTitular.setTbPredio(tbPredio);
            s.persist(tbPredioTitular);
            verlog.debug("REGISTR&Oacute; TBPREDIOTITULAR");
            s.flush();
            tx.commit();
            numPredio = tbPredio.getNumPredio();
        } catch (Exception e) {
            if (tx != null) {
                verlog.debug("ENTRO A BORRAR " + e.getMessage());
                tx.rollback();
            }
            verlog.warn("ERROR En la Transaccio por  TRANSACCIONAL:" + e.getMessage() + "\n", e);
            throw e;
        } finally {
            verlog.debug("Num Predio :" + tbPredio.getNumPredio());
        }
        return numPredio;
    }

    @Override
    public Long actualizarPredioSinComplementario(Session s, TbPredio tbPredio, TbPredioDireccion tbPredioDireccion, TbPredioTitular tbPredioTitular) throws Exception {
        Transaction tx = s.beginTransaction();
        tx.begin();
        Long numPredio = null;
        try {
            TablaTemporal tablaTemporal = (TablaTemporal) s.getNamedQuery("TablaTemporal.CreaTablaTemp")
        		.setParameter(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba")
        		.setParameter(1, PropiedadesSistema.getIp())
        		.setParameter(2, PropiedadesSistema.getHost())
        		.uniqueResult();
            
            s.merge(tbPredio);
            s.flush();//para obtener la secuencia
            s.clear();
            verlog.debug("ACTUALIZANDO TBPREDIO");
            tbPredioDireccion.setTbPredio(tbPredio);
            s.merge(tbPredioDireccion);
            s.flush();
            s.clear();
            verlog.debug("ACTUALIZANDO TBPREDIODIRECCION");
            tbPredioTitular.setTbPredio(tbPredio);
            s.merge(tbPredioTitular);
            verlog.debug("ACTUALIZANDO TBPREDIOTITULAR");
            s.flush();
            tx.commit();
            numPredio = tbPredio.getNumPredio();
        } catch (Exception e) {
            if (tx != null) {
                verlog.debug("ENTRO A BORRAR " + e.getMessage());
                tx.rollback();
            }
            verlog.warn("ERROR En la Transaccio por  TRANSACCIONAL:" + e.getMessage() + "\n", e);
            throw e;
        } finally {
            verlog.debug("Num Predio :" + tbPredio.getNumPredio());
        }
        return numPredio;
    }

    private boolean existeCliente(Session s, TbClientePK clientePK) throws Exception {
        int cantidad = 0;
        try {
        	
        	String sql = """
    			SELECT count(*) 
    			FROM tb_cliente 
    			WHERE id_cliente = :idCliente 
    			and id_tipo_documento_t = :idTipoDocumentoT
    			""";
        	
            Query<Integer> query = s.createNativeQuery(sql, Integer.class)
        		.setParameter("idCliente", clientePK.getIdCliente())
        		.setParameter("idTipoDocumentoT", clientePK.getIdTipoDocumentoT());
            
            if (query.uniqueResult() != null) {
                cantidad = Integer.parseInt(query.uniqueResult().toString());
            }

        } catch (Exception he) {
            throw he;
        }
        return cantidad != 0;
    }

    @Override
    public List<ca_TableBeanBinding_Predios_x_ViaZona> getPrediosxViaZona(Session s, int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception {
        List<ca_TableBeanBinding_Predios_x_ViaZona> lista = null;
        try {
            Query<ca_TableBeanBinding_Predios_x_ViaZona> consulta = s.createNamedQuery(
                "ca_TableBeanBinding_Predios_x_ViaZona.getPredios_x_ViaZona", ca_TableBeanBinding_Predios_x_ViaZona.class)
                .setParameter(0, id_provincia)
                .setParameter(1, id_distrito)
                .setParameter(2, num_via)
                .setParameter(3, num_zona)
                .setParameter(4, id_manzana)
                .setParameter(5, id_lote)
                .setParameter(6, id_subLote);
            
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_Predios_x_ViaZona> getTodosPredios_Direccion(Session s, int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception {
        List<ca_TableBeanBinding_Predios_x_ViaZona> lista = null;
        try {
            Query<ca_TableBeanBinding_Predios_x_ViaZona> consulta = s.createNamedQuery(
                "ca_TableBeanBinding_Predios_x_ViaZona.getTodosPredios_Direccion", ca_TableBeanBinding_Predios_x_ViaZona.class)
                .setParameter(0, id_provincia)
                .setParameter(1, id_distrito)
                .setParameter(2, num_via)
                .setParameter(3, num_zona)
                .setParameter(4, id_manzana)
                .setParameter(5, id_lote)
                .setParameter(6, id_subLote);
            
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_Predio_lote> getPrediosxLote(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote) throws Exception {
        List<ca_TableBeanBinding_Predio_lote> lista = null;
        try {
            Query<ca_TableBeanBinding_Predio_lote> consulta = s.createNamedQuery("ca_TableBeanBinding_Predio_lote.getPredios_lote", ca_TableBeanBinding_Predio_lote.class)
        		.setParameter(0, id_provincia)
        		.setParameter(1, id_distrito)
        		.setParameter(2, id_sector)
        		.setParameter(3, id_manzana)
        		.setParameter(4, id_lote);
            
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public void actualizarDireccion(Session s, TbPredioDireccion tbDireccion) throws Exception {
        tbDireccionFacadeLocal.edit(s, tbDireccion);
    }

    @Override
    public void actualizarPredioComplementario(Session s, TbPredioComplementario tbPredioComplementario) throws Exception {
        tbPredioComplementarioFacadeLocal.edit(s, tbPredioComplementario);
    }

    @Override
    public void actualizarPredio(Session s, TbPredio tbPredio) throws RuntimeException {
        tbPredioFacadeLocal.edit(s, tbPredio);
    }

    @Override
    public void actualizarPredioConFactilidad(Session s, long numPredio, long numFactibilidad) throws HibernateException {
        tbPredioFacadeLocal.actualizarPredioConFactilidad(s, numPredio, numFactibilidad);
    }

    @Override
    public TbPredio buscarPredio_E(Session s, long num_predio) throws RuntimeException {
        return tbPredioFacadeLocal.find(s, num_predio);
    }

    @Override
    public TbPredio buscarPredioxNumFactibilidad(Session s, long numFactibilidad) throws Exception {
        TbPredio obj = null;
        Object numPredio = null;
        try {
            Query<Object> query = s.createNativeQuery("select num_predio from tb_predio  where num_factibilidad=?  limit 1", Object.class)
        		.setParameter(0, numFactibilidad);
            
            if (query.uniqueResult() != null) {
                obj = buscarPredio_E(s, Long.parseLong(query.uniqueResult().toString()));
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }

        return obj;
    }

    @Override
    public Long buscarNumPredioPorNumContrato(Session s, long numContrato) throws RuntimeException {
        Long numPredio = null;
        try {
            Query<Object> query = s.createNativeQuery("select predio.num_predio from tb_contrato_suministro  as contr"
                    + " inner join tb_solicitud_servicio as sol on contr.num_solicitud = sol.num_solicitud"
                    + " inner join tb_oficio_rpta as oficio on oficio.oficio_numero= sol.oficio_numero"
                    + " inner join tb_predio as predio on predio.num_factibilidad= oficio.num_factibilidad"
                    + " where contr.id_corr_num_contrato = :numContrato", Object.class)
            		.setParameter("numContrato", numContrato);
            
            if (query.list() != null) {
                numPredio = Long.parseLong(query.list().getFirst().toString());
            }
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
        return numPredio;
    }

    @Override
    public boolean verificarPredio_Disponible(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        return tbPredioFacadeLocal.verificarPredio_Disponible(s, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    @Override
    public boolean verificarPrediosConNumFactibilidad(Session s, Long numFactibilidad) throws Exception {
        return tbPredioFacadeLocal.verificarPrediosConNumFactibilidad(s, numFactibilidad);
    }

    @Override
    public TbPredio buscarPredio(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws RuntimeException {
        return tbPredioFacadeLocal.buscarPredio(s, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    @Override
    public List<TbPredio> buscarPredioCodiCatastral(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        return this.tbPredioFacadeLocal.buscarPredioCodiCatastral(s, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    @Override
    public List<TbPredio> buscarPrediobyDireccion(Session s, String direccion) throws Exception {
        return this.tbPredioFacadeLocal.buscarPrediobyDireccion(s, direccion);
    }

    @Override
    public TbPredioComplementario buscarPredioComplementario(Session s, long numPredio) throws Exception {
        return this.tbPredioComplementarioFacadeLocal.find(s, numPredio);
    }

    @Override
    public TbPredioDireccion buscarDireccion(Session s, long numPredio) throws Exception {
        return this.tbDireccionFacadeLocal.find(s, numPredio);
    }

    @Override
    public TbPredioTitular buscarPredioTitular(Session s, long numPredio) throws Exception {
        return this.tbPredioTitularFacadeLocal.find(s, numPredio);

    }

    @Override
    public void actualizarPredioAll(Session s, TbPredio tbPredio, TbPredioComplementario tbPredioComplementario, TbPredioDireccion tbDireccion) throws Exception {
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            TablaTemporal tablaTemporal = s.createNamedQuery("TablaTemporal.CreaTablaTemp", TablaTemporal.class)
                .setParameter(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba")
                .setParameter(1, PropiedadesSistema.getIp())
                .setParameter(2, PropiedadesSistema.getHost())
                .uniqueResult();
            
            s.merge(tbPredio);
            s.flush();
            s.clear();

            s.merge(tbPredioComplementario);

            s.merge(tbDireccion);

            s.flush();
            tx.commit();

        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }

            throw e;
        }
    }

    @Override
    public ca_FactibilidadToPredio getPredioFromFactibilidad(Session s, Long numFactibilidad) throws Exception {
        ca_FactibilidadToPredio lista = null;
        try {
            Query<ca_FactibilidadToPredio> consulta = s.createNamedQuery("ca_FactibilidadToPredio.getdatosFactToPredio", ca_FactibilidadToPredio.class)
                .setParameter(0, numFactibilidad);
            
            if (consulta.list() != null) {
                lista = consulta.uniqueResult();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public boolean buscarNumInscripcion_x_NumFactibilidad(Session s, Long numFactibilidad) throws Exception {
        boolean NumInscripcionEncontrado = false;
        Long NumInscripcion;
        try {
            Query<Long> q = s.createNativeQuery("select tss.num_inscripcion from tb_factibilidad as tf "
                    + "inner join tb_solicitud_servicio as tss on tf.num_solicitud = tss.num_solicitud "
                    + "where tf.num_factibilidad = :numFactibilidad", Long.class)
            		.setParameter("numFactibilidad", numFactibilidad);
            
            if (q.uniqueResult() != null) {
                NumInscripcion = q.uniqueResult();
                if (NumInscripcion != 0) {
                    NumInscripcionEncontrado = true;
                }
            }

        } catch (Exception ex) {
            throw ex;
        }
        return NumInscripcionEncontrado;
    }

    @Override
    public TableBeanBinding_Predio getTableBeanBinding_Predio(Session s, Long numPredio) throws Exception {
        TableBeanBinding_Predio tbbp = null;
        try {
            Query<TableBeanBinding_Predio> query = s.createNamedQuery("TableBeanBinding_Predio.getPredio", TableBeanBinding_Predio.class)
                .setParameter(0, numPredio);
            
            tbbp = query.uniqueResult() == null ? null : query.uniqueResult();
        } catch (Exception ex) {
            verlog.warn("AdministrarPredioDAO.class-------->" + ex.getMessage());
            throw ex;
        }
        return tbbp;
    }

    @Override
    public TableBeanBinding_PredioTitular getTableBeanBinding_PredioTitular(Session s, Long numPredio) throws Exception {
        TableBeanBinding_PredioTitular tbbp = null;
        try {
            Query<TableBeanBinding_PredioTitular> query = s.createNamedQuery("TableBeanBinding_PredioTitular.getPredioTitular", TableBeanBinding_PredioTitular.class)
                .setParameter(0, numPredio);
            
            tbbp = query == null ? null : query.uniqueResult();
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return tbbp;
    }

    @Override
    public TableBeanBinding_PredioComplementario getTableBeanBinding_PredioComplementario(Session s, Long numPredio) throws Exception {
        TableBeanBinding_PredioComplementario tbbp = null;
        try {
            Query query = s.getNamedQuery("TableBeanBinding_PredioComplementario.getPredioComplementario")
        		.setParameter(0, numPredio);
            
            tbbp = query.uniqueResult() == null ? null : (TableBeanBinding_PredioComplementario) query.uniqueResult();
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return tbbp;
    }

    @Override
    public TableBeanBinding_PredioDireccion getTableBeanBinding_PredioDireccion(Session s, Long numPredio) throws Exception {
        TableBeanBinding_PredioDireccion tbbp = null;
        try {
            Query query = s.getNamedQuery("TableBeanBinding_PredioDireccion.getPredioDireccion")
        		.setParameter(0, numPredio);
            
            tbbp = query.uniqueResult() == null ? null : (TableBeanBinding_PredioDireccion) query.uniqueResult();
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return tbbp;
    }

    @Override
    public TbZona buscarTbZona(Session s, Integer numZona) throws Exception {
        TbZona tbZona = null;
        try {
            Query<TbZona> query = s.createQuery("FROM TbZona o WHERE o.numZona = :numZona", TbZona.class)
        		.setParameter("numZona", numZona);
            
            if (query.uniqueResult() != null) {
                tbZona = query.uniqueResult();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return tbZona;
    }

    @Override
    public TbVia buscarTbVia(Session s, Integer numVia) throws Exception {
        TbVia tbVia = null;
        try {
            Query<TbVia> query = s.createQuery("FROM TbVia o WHERE o.numVia = :numVia", TbVia.class)
        		.setParameter("numVia", numVia);
            
            if (query.uniqueResult() != null) {
                tbVia = query.uniqueResult();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return tbVia;
    }

    @Override
    public boolean existeVia(Session s, Integer numVia) throws Exception {
        boolean existe = false;
        try {
            Query query = s.createNativeQuery("SELECT count(*) FROM tb_via WHERE num_via = :numVia")
        		.setParameter("numVia", numVia);
            
            if (query.uniqueResult() != null) {
                int cantidad = Integer.parseInt(query.uniqueResult().toString());
                existe = cantidad != 0;
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return existe;
    }

    @Override
    public boolean existeZona(Session s, Integer numZona) throws Exception {
        boolean existe = false;
        try {
            Query query = s.createNativeQuery("SELECT count(*) FROM tb_zona WHERE num_zona=?").setParameter(0, numZona);
            if (query.uniqueResult() != null) {
                int cantidad = Integer.parseInt(query.uniqueResult().toString());
                existe = cantidad != 0;
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return existe;
    }

    @Override
    public TO_Provincia buscarProvincia(Session s, int idProvincia) throws Exception {
      try {
        Object[] result = s.createNativeQuery("""
                SELECT id_provincia, descripcion_provincia
                FROM tb_provincia
                WHERE id_provincia = ?
            """, Object[].class)
            .setParameter(0, idProvincia)
            .uniqueResult();

        return result != null
            ? new TO_Provincia(idProvincia, result[1] != null ? result[1].toString() : null)
            : null;

      } catch (Exception e) {
        verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
        throw e;
      }
    }

    @Override
    public TO_Distrito buscarDistrito(Session s, int idProvincia, int idDistrito) throws Exception {
      try {
        Object[] result = s.createNativeQuery("""
                SELECT id_provincia, id_distrito, descripcion_distrito
                FROM tb_distrito
                WHERE id_provincia = :idProvincia AND id_distrito = :idDistrito
            """, Object[].class)
            .setParameter("idProvincia", idProvincia)
            .setParameter("idDistrito", idDistrito)
            .uniqueResult();
        return result != null ? new TO_Distrito(idDistrito, idProvincia, result[2] != null ? result[2].toString() : null) : null;
      } catch (Exception e) {
        verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
        throw e;
      }
    }

    @Override
    public List<TbPredio> buscarPredios_AP_Cat(Session s, Long numPredio, TbManzana manzana, int lote, int sublote, String direccion, int provincia, int distrito, Long numInscripcion) throws Exception {
        List<TbPredio> lista = null;
        try {
            if (numPredio != null) {
                Query q = s.createQuery("from TbPredio as o where o.numPredio=?").setParameter(0, numPredio);
                if (q.list() != null) {
                    lista = q.list();
                }

            } else if (manzana != null) {
                lista = tbPredioFacadeLocal.buscarPredioCodiCatastral(s, manzana.getTbManzanaPK().getIdProvincia(), manzana.getTbManzanaPK().getIdDistrito(), manzana.getTbManzanaPK().getIdSectorComercial(), manzana.getTbManzanaPK().getIdManzana(), lote, sublote);

            } else if (direccion.length() > 0) {
                lista = tbPredioFacadeLocal.buscarPrediobyDireccion_ProvDist(s, direccion, provincia, distrito);
            } else if (numInscripcion != null) {
                TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
                if (tbSuministro != null) {
                    lista = new ArrayList<TbPredio>(1);
                    lista.add(tbSuministro.getTbPredio());
                } else {
                    throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
                }
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    public List<TbSuministro> buscarSuministrosPorPredio(Session s, Long numPredio) {
      return s.createQuery("""
                FROM TbSuministro
                WHERE tbPredio.numPredio = :numPredio
            """, TbSuministro.class)
          .setParameter("numPredio", numPredio)
          .getResultList();
    }

    @Override
    public String buscarSuministro_Predio_AP_Cat(Session s, Long numPredio) throws Exception {
        String rpta = "";
        try {
            if (numPredio != null) {
                //si se kiere ser mas exacto------------------
                /*
                 select s.num_inscripcion||'-'||cast(coalesce(c.apellido_paterno||' ','')||coalesce(c.apellido_materno||' ','')||coalesce(c.nombre_cliente||' ','')as varchar)
                 from tb_suministro as s 
                 inner join tb_suministro_titular as st
                 on s.num_inscripcion=st.num_inscripcion and trim(st.id_tipo_responsable_t)='1' and id_tipo_suministro_t in ('1','4') 
                 inner join tb_cliente as c
                 on st.id_tipo_documento_t=c.id_tipo_documento_t and st.id_cliente=c.id_cliente
                
                 */
                Query q = s.createNativeQuery("select num_inscripcion||'-'||s.nombre_titular_suministro from tb_suministro as s inner join tb_predio as p on s.num_predio=p.num_predio "
                        + " where p.num_predio=? order by num_inscripcion desc limit 1 ").setParameter(0, numPredio);
                if (q.uniqueResult() != null) {
                    rpta = q.uniqueResult().toString();
                }
            }
        } catch (Exception e) {

            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());
            throw e;
        }
        return rpta;
    }

    @Override
    public String actualizarPredio(Session s, TbPredio predio, TbPredioComplementario predioComplementario, TbPredioDireccion predioDireccion, TbPredioTitular predioTitular) throws Exception {

        Transaction tx = s.beginTransaction();
        tx.begin();

        try {
            TbPredio tbPredio = (TbPredio) s.get(TbPredio.class, (Serializable) predio.getNumPredio());
            if (!predio.getIdEstadoPredioT().trim().equals(Parametro.IdEstadoPredioT_REAL.toString())) {
            	
                Query q = s.createNativeQuery("select count(*) from tb_suministro  where num_predio = :numPredio and habilitado=true")
            		.setParameter("numPredio", predio.getNumPredio());
                
                if (q != null) {
                    String cant = q.uniqueResult().toString();
                    if (!cant.equals("0")) {
                        if (predio.getIdEstadoPredioT().trim().equals(Parametro.IdEstadoPredioT_ANULADA.toString())) {
                            return "2-PARA ANULAR EL PREDIO,PREVIAMENTE DEBE ANULAR EL SUMINISTRO";
                        }
                        if (predio.getIdEstadoPredioT().trim().equals(Parametro.IdEstadoPredioT_FACTIBLE.toString())) {
                            return "2-EL PREDIO TIENE ASIGNADO UN SUMINISTRO,NO PUEDE CAMBIAR AL ESTADO DE FACTIBLE";
                        }
                        if (predio.getIdEstadoPredioT().trim().equals(Parametro.IdEstadoPredioT_POTENCIAL.toString())) {
                            return "2-EL PREDIO TIENE ASIGNADO UN SUMINISTRO,NO PUEDE CAMBIAR AL ESTADO DE POTENCIAL";
                        }
                    } else {
                        tbPredio.setIdEstadoPredioT(predio.getIdEstadoPredioT());
                    }

                }
            } else {
                tbPredio.setIdEstadoPredioT(predio.getIdEstadoPredioT());
            }
            
            /*DETECTAR SI HAY CAMBIOS EN LA DIRECCION DEL PREDIO PARA REGISTRAR EN COMPORTAMIENTO COMERCIAL*/
            String cambios = getCambiosEnDireccionDelPredio(tbPredio, predioDireccion, predio.getDireccionPredioConjunta());
            if(!cambios.isEmpty()){
                List<TbSuministro> listSuministros = buscarSuministrosPorPredio(s, predio.getNumPredio());
                if (listSuministros.size() > 0) {
                    for (TbSuministro suministro : listSuministros) {
                        if(suministro.getHabilitado()){
                            suministro.setNumVia(predioDireccion.getTbVia().getNumVia());
                            suministro.setNumZona(predioDireccion.getTbZona().getNumZona());
                            suministro.setDireccionPredio(predio.getDireccionPredioConjunta());
                            s.persist(suministro);
                            registrarComportamientoComercialCambioDireccion(s, suministro, tbPredio.getNumPredio(), cambios);
                        }                        
                    }
                }
            }
            
            /*VALIDACIONES DE DATOS COMPLEMENTARIOS DEL PREDIO*/
            TbProyectoConexiones tbProyectoCoagua = null;
            if (predio.getTbProyectoConexionesAgua() != null) {
                tbProyectoCoagua = consultaTipoCatastroDAOLocal.obtenerProyectoConexionesById(s, predio.getTbProyectoConexionesAgua().getIdCorrProyectoConexiones());
                if (tbProyectoCoagua == null) {
                    throw new ExceptionAdministrarPredio("EL PROYECTO DE CONEXION DE AGUA INDICADO NO EXISTE");
                } else if (Parametro.IdTipoServicioT_DESAGUE.compare(tbProyectoCoagua.getIdTipoServicioT())) {
                    throw new ExceptionAdministrarPredio("EL PROYECTO DE CONEXION INDICADO NO OTORGA EL SERVICIO DE AGUA");
                }
            }
            TbProyectoConexiones tbProyectoCodesa = null;
            if (predio.getTbProyectoConexionesDesague() != null) {
                tbProyectoCodesa = consultaTipoCatastroDAOLocal.obtenerProyectoConexionesById(s, predio.getTbProyectoConexionesDesague().getIdCorrProyectoConexiones());
                if (tbProyectoCodesa == null) {
                    throw new ExceptionAdministrarPredio("EL PROYECTO DE CONEXION DE DESAGUE INDICADO NO EXISTE");
                } else if (Parametro.IdTipoServicioT_AGUA.compare(tbProyectoCodesa.getIdTipoServicioT())) {
                    throw new ExceptionAdministrarPredio("EL PROYECTO DE CONEXION INDICADO NO OTORGA EL SERVICIO DE DESAGUE");
                }
            }

            tbPredio.setIdTipoConstruccionT(predio.getIdTipoConstruccionT());
            tbPredio.setNumSuministroElectrico(predio.getNumSuministroElectrico());
            tbPredio.setDireccionPredioConjunta(predio.getDireccionPredioConjunta());
            tbPredio.setFlagConexionAgua(predio.getFlagConexionAgua());
            tbPredio.setFlagConexionDesague(predio.getFlagConexionDesague());
            tbPredio.setIdOrigenCoaguaFisicaT(predio.getIdOrigenCoaguaFisicaT());
            tbPredio.setIdOrigenCodesaFisicaT(predio.getIdOrigenCodesaFisicaT());
            tbPredio.setTbProyectoConexionesAgua(tbProyectoCoagua);
            tbPredio.setTbProyectoConexionesDesague(tbProyectoCodesa);

            tbPredio.getTbPredioComplementario().setAreaConstruida(predioComplementario.getAreaConstruida());
            tbPredio.getTbPredioComplementario().setAreaLote(predioComplementario.getAreaLote());
            tbPredio.getTbPredioComplementario().setFrentera(predioComplementario.getFrentera());
            tbPredio.getTbPredioComplementario().setIdTipoColectorDesT(predioComplementario.getIdTipoColectorDesT());
            tbPredio.getTbPredioComplementario().setIdTipoMaterialConstruccionT(predioComplementario.getIdTipoMaterialConstruccionT());
            tbPredio.getTbPredioComplementario().setIdTipoPiscinaT(predioComplementario.getIdTipoPiscinaT());
            tbPredio.getTbPredioComplementario().setIdTipoPropiedadT(predioComplementario.getIdTipoPropiedadT());
            tbPredio.getTbPredioComplementario().setIdTipoReservorioT(predioComplementario.getIdTipoReservorioT());
            tbPredio.getTbPredioComplementario().setNumPisos(predioComplementario.getNumPisos());
            tbPredio.getTbPredioComplementario().setFlagHabitado(predioComplementario.getFlagHabitado());
            tbPredio.getTbPredioComplementario().setNumHabitantes(predioComplementario.getNumHabitantes());
            tbPredio.getTbPredioComplementario().setFlagTienePista(predioComplementario.getFlagTienePista());
            tbPredio.getTbPredioComplementario().setIdTipoMaterialPistaT(predioComplementario.getIdTipoMaterialPistaT());
            tbPredio.getTbPredioComplementario().setFlagTieneVereda(predioComplementario.getFlagTieneVereda());
            tbPredio.getTbPredioComplementario().setIdTipoHuertoJardinT(predioComplementario.getIdTipoHuertoJardinT());

            //tbPredio.setTbPredioComplementario(predioComplementario);
            tbPredio.getTbPredioDireccion().setIdDistrito(predioDireccion.getIdDistrito());
            tbPredio.getTbPredioDireccion().setIdProvincia(predioDireccion.getIdProvincia());
            tbPredio.getTbPredioDireccion().setTbVia(new TbVia(predioDireccion.getTbVia().getNumVia()));
            tbPredio.getTbPredioDireccion().setTbZona(new TbZona(predioDireccion.getTbZona().getNumZona()));
            tbPredio.getTbPredioDireccion().setLote(predioDireccion.getLote());
            tbPredio.getTbPredioDireccion().setManzana(predioDireccion.getManzana());
            tbPredio.getTbPredioDireccion().setNroDepartamento(predioDireccion.getNroDepartamento());
            tbPredio.getTbPredioDireccion().setNumero(predioDireccion.getNumero());
            tbPredio.getTbPredioDireccion().setPiso(predioDireccion.getPiso());
            tbPredio.getTbPredioDireccion().setReferencia(predioDireccion.getReferencia());

            //tbPredio.setTbPredioDireccion(predioDireccion);
            if (predioTitular != null) {
                //-----------cargar Cliente--------------
                TbPredioTitular titular = null;
                titular = tbPredio.getTbPredioTitular();
                if (titular == null) {
                    titular = new TbPredioTitular();
                }
                //if (cliente != null) {

                titular.setIdCliente(predioTitular.getIdCliente());
                titular.setIdTipoDocumentoT(predioTitular.getIdTipoDocumentoT());
                titular.setApellidoMaterno(predioTitular.getApellidoMaterno());
                titular.setApellidoPaterno(predioTitular.getApellidoPaterno());
                titular.setFechaAlta(new Fecha().getDate());
                titular.setHabilitado(true);
                titular.setIdDistrito(predioTitular.getIdDistrito());
                titular.setIdProvincia(predioTitular.getIdProvincia());
                titular.setNombre(predioTitular.getNombre());
                titular.setNumPredio(tbPredio.getNumPredio());
                titular.setTbPredio(tbPredio);
                tbPredio.setTbPredioTitular(titular);

//                } else {
//                    
//                    predioTitular.setTbPredio(tbPredio);
//                    predioTitular.setNumPredio(tbPredio.getNumPredio());
//                    tbPredio.setTbPredioTitular(predioTitular);
                //}
            }

            s.merge(tbPredio);
            s.flush();
            s.clear();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage());

            throw e;
        }

        return "1-EL PREDIO SE ACTUALIZÓ CON ÉXITO";
    }
    
    /**
     * Verifica si en los cambios a actualizar existen cambios en la direccion del predio
     * @param predio
     * @param direccionNueva
     * @param direcCjtaNueva
     * @return 
     */
    private String getCambiosEnDireccionDelPredio(TbPredio predio, TbPredioDireccion direccionNueva, String direcCjtaNueva){
        String cambios = "", dirAntes = predio.getDireccionPredioConjunta().trim();
        if(dirAntes.compareTo(direcCjtaNueva)==0){
            String refAntes = predio.getTbPredioDireccion().getReferencia(), refNueva = direccionNueva.getReferencia();
            refAntes = refAntes!=null?refAntes.trim():""; refNueva = refNueva!=null?refNueva.trim():"";
            if(refAntes.compareTo(refNueva)!=0){
                cambios = "SE ACTUALIZÓ LA REFERENCIA DE DIRECCIÓN DEL PREDIO, DE %s A REFERENCIA %s, POR USUARIO %s";
                cambios = String.format(cambios, refAntes, refNueva, (servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado()));
            }
        }else{
            cambios = "SE ACTUALIZÓ DIRECCIÓN DEL PREDIO, DE %s A DIRECCIÓN %s, POR USUARIO %s";
            cambios = String.format(cambios, dirAntes, direcCjtaNueva, (servicioUsuario.getDniUsuario() + " - " +servicioUsuario.getUsuarioLogueado()));
        }
        return cambios;
    }    
    
    private void registrarComportamientoComercialCambioDireccion(Session s, TbSuministro tbSuministro, Long numPredio, String descMovimiento){
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion(descMovimiento);
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CAMBIO_DIRECCION_PREDIO.getVal());
        comportamientoComercial.setNumAnexo(numPredio.toString());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.persist(comportamientoComercial);
    }
    //------------------------------------------------------------------

    public TbDireccionFacadeLocal getTbDireccionFacadeLocal() {
        return tbDireccionFacadeLocal;
    }

    public void setTbDireccionFacadeLocal(TbDireccionFacadeLocal tbDireccionFacadeLocal) {
        this.tbDireccionFacadeLocal = tbDireccionFacadeLocal;
    }

    public TbPredioComplementarioFacadeLocal getTbPredioComplementarioFacadeLocal() {
        return tbPredioComplementarioFacadeLocal;
    }

    public void setTbPredioComplementarioFacadeLocal(TbPredioComplementarioFacadeLocal tbPredioComplementarioFacadeLocal) {
        this.tbPredioComplementarioFacadeLocal = tbPredioComplementarioFacadeLocal;
    }

    public TbPredioFacadeLocal getTbPredioFacadeLocal() {
        return tbPredioFacadeLocal;
    }

    public void setTbPredioFacadeLocal(TbPredioFacadeLocal tbPredioFacadeLocal) {
        this.tbPredioFacadeLocal = tbPredioFacadeLocal;
    }

    public void setTbPredioTitularFacadeLocal(TbPredioTitularFacadeLocal tbPredioTitularFacadeLocal) {
        this.tbPredioTitularFacadeLocal = tbPredioTitularFacadeLocal;
    }

    public TbPredioTitularFacadeLocal getTbPredioTitularFacadeLocal() {
        return tbPredioTitularFacadeLocal;
    }
    TbPredioFacadeLocal tbPredioFacadeLocal;
    TbPredioComplementarioFacadeLocal tbPredioComplementarioFacadeLocal;
    TbDireccionFacadeLocal tbDireccionFacadeLocal;
    TbPredioTitularFacadeLocal tbPredioTitularFacadeLocal;

    @Override
    public List<ca_TableBeanBinding_PredioPorSuministro> buscarDireccionbyDireccion(Session s, int idProvincia, int idDistrito, Integer numZona, Integer numVia, String manzana, String lote, String numero) throws Exception {
        List<ca_TableBeanBinding_PredioPorSuministro> tbpps = null;

        try {
            Query query = s.getNamedQuery("TableBeanBinding_PredioPorSuministro.getPredioPorSuministro")
        		.setParameter(0, idProvincia)
        		.setParameter(1, idDistrito)
        		.setParameter(2, numZona)
        		.setParameter(3, numVia)
        		.setParameter(4, manzana)
        		.setParameter(5, lote)
        		.setParameter(6, numero);
            
            if (query.list() != null) {
                tbpps = query.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarPredioDAO.class-------->" + e.getMessage(), e);
            throw e;
        }
        return tbpps;
    }
}