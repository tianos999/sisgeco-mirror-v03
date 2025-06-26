/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import cas.dao.ConsultaCASDAOLocal;
import comercial.dao.entity.TbDiasNegociacionFacadeLocal;
import comercial.dao.entity.TbMedidorFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.dao.entity.TbProblemaFacadeLocal;
import comercial.dao.entity.TbProblemaSolicitanteFacadeLocal;
import comercial.dao.entity.TbProgramaCorteDetalleFacadeLocal;
import comercial.dao.entity.TbSeguimientoSolicitudServicioFacadeLocal;
import comercial.dao.entity.TbServicioFacadeLocal;
import comercial.dao.entity.TbSolicitudClienteRucEstablecimientoFacadeLocal;
import comercial.dao.entity.TbSolicitudServicioFacadeLocal;
import comercial.dao.entity.TbSolicitudServiciosSolicitadosFacadeLocal;
import comercial.dao.entity.TbSuministroFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbCompraVales;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbComprobantePagoDetalle;
import comercial.entity.TbConceptos;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbMedidoresRobados;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbPeriodo;
import comercial.entity.TbProgramaCorteDetalle;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudClienteRucEstablecimiento;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioConvenio;
import comercial.entity.TbSolicitudServicioConvenioDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioConvenioRecibos;
import comercial.entity.TbSolicitudServicioFactibilidad;
import comercial.entity.TbSolicitudServicioFactibilidadDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioImpugnacion;
import comercial.entity.TbSolicitudServicioImpugnacionDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioImpugnacionRecibos;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSolicitudServicioRecupero;
import comercial.entity.TbSolicitudServicioTipoUso;
import comercial.entity.TbSolicitudServicioWeb;
import comercial.entity.TbSolicitudServicioWebDocumentosAdjuntos;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSolicitudServiciosSolicitadosPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.helper.Parametro;
import contabilidad.dao.AdministrarAsientosContabilidadDAO;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import exceptions.ExceptionFactElectronica;
import helper.Fecha;
import helper.Funciones;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import pojo.DatosDocumentosAdjuntos;
import pojo.SolicitudConvenio;
import pojo.SolicitudRecuperoConsumoIndebido;
import pojo.TableBeanBinding_ImpedimentosPermanentesSuministro;
import pojo.TbMuestraServicio_Binding;
import pojo.ca_TableBeanBinding_SolicitudesPendientes;
import pojo.mac_TableBeanBinding_Solicitud_Impugnacion;
import pojo.mac_TableBeanBinding_Solicitudes_Reclamos;
import reportes.beans.DatosAdjuntosSolicitud;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioListas;
/**
 *
 * @author USUARIO
 */
public class AdministrarSolicitudesDAO implements AdministrarSolicitudesDAOLocal {

    public Session session;
    TbSolicitudServicioFacadeLocal tbSolicitudServicioFacadeLocal;
    TbServicioFacadeLocal tbServicioFacadeLocal;
    TbProblemaFacadeLocal tbProblemaFacadeLocal;
    TbProblemaSolicitanteFacadeLocal tbProblemaSolicitanteFacadeLocal;
    TbDiasNegociacionFacadeLocal tbDiasNegociacionFacadeLocal;
    TbSuministroFacadeLocal tbSuministroFacadeLocal;
    TbSolicitudServiciosSolicitadosFacadeLocal tbSolicitudServiciosSolicitadosFacadeLocal;
    TbSeguimientoSolicitudServicioFacadeLocal tbSeguimientoSolicitudServicioFacadeLocal;
    private TbSolicitudClienteRucEstablecimientoFacadeLocal tbSolicitudClienteRucEstablecimientoFacadeLocal;
    private AdministrarAsientosContabilidadDAO administrarAsientosContabilidadDAO;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private TbProgramaCorteDetalleFacadeLocal tbProgramaCorteDetalleFacadeLocal;
    @Autowired
    private ConsultaCASDAOLocal consultaCASDAOLocal;
    @Autowired
    private TbMedidorFacadeLocal tbMedidorFacadeLocal;
    @Autowired
    private facturacion.dao.AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private ServicioListas servicioListas;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarSolicitudesDAO.class);

    @Override
    public void derivarSolicitud(Session s, TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws HibernateException {
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            derivarSolicitudSinTx(s, tbSeguimientoSolicitudServicio);
            s.flush();
            tx.commit();

        } catch (HibernateException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public void derivarSolicitudSinTx(Session s, TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws HibernateException {
        try {
//            TablaTemporal tablaTemporal = (TablaTemporal) s.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            s.persist(tbSeguimientoSolicitudServicio);
            TbSolicitudServicio tbSolicitudServicio = tbSeguimientoSolicitudServicio.getTbSolicitudServicio();
            tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
            tbSolicitudServicio.setFechaSeguimientoUlt(tbSeguimientoSolicitudServicio.getFechaSeguimiento());
            s.merge(tbSolicitudServicio);
            if(tbSolicitudServicio.getTbSolicitudServicioReclamo() != null){
                TbSolicitudServicioReclamo tbSolicitudServicioReclamo= tbSolicitudServicio.getTbSolicitudServicioReclamo();
                tbSolicitudServicioReclamo.setIdEstadoAtencionT(tbSolicitudServicio.getIdEstadoAtencionT());
                s.merge(tbSolicitudServicioReclamo);
            }
        } catch (HibernateException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
    }

    @Override
    public List<TbSeguimientoSolicitudServicio> buscarRecorridoSolicitud(Session s, Long numSolicitud) throws HibernateException {
        List<TbSeguimientoSolicitudServicio> lista = null;
        try {
            
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbSeguimientoSolicitudServicio> cq = cb.createQuery(TbSeguimientoSolicitudServicio.class);
            Root<TbSeguimientoSolicitudServicio> root = cq.from(TbSeguimientoSolicitudServicio.class);

            // Realiza un join a tbSolicitudServicio
            root.fetch("tbSolicitudServicio", JoinType.LEFT);

            cq.select(root)
              .where(cb.equal(root.get("tbSolicitudServicio").get("numSolicitud"), numSolicitud))
              .orderBy(cb.asc(root.get("numSeguimiento")));

            lista = s.createQuery(cq).getResultList();
            
        } catch (HibernateException he) {
            verlog.warn("mostrarRecorridoSolicitud ----", he);
            throw he;
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(Session s, Long numSolicitud, String idAreaSig, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal) throws RuntimeException {
        List<ca_TableBeanBinding_SolicitudesPendientes> lista = null;
        try {
            Date fechaI = ((fechaInicial.equals("")) ? (null) : (new Fecha(fechaInicial).getDate()));
            Date fechaF = ((fechaFinal.equals("")) ? (null) : (new Fecha(fechaFinal).getDate()));
            idAreaSig=((idAreaSig.equals(""))?(null):(idAreaSig));
            Query<ca_TableBeanBinding_SolicitudesPendientes> q = s.createNamedQuery("ca_TableBeanBinding_SolicitudesPendientes.getSolicitudesPendientes", ca_TableBeanBinding_SolicitudesPendientes.class)
                    .setParameter(1, idProvincia)
                    .setParameter(2, idDistrito)
                    .setParameter(3, numSolicitud)
                    .setParameter(4, idAreaSig)
                    .setParameter(5, fechaI)
                    .setParameter(6, fechaF);
            
            if (q.list() != null) {
                lista = q.list();
            }
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        } catch (ParseException ex) {
            java.util.logging.Logger.getLogger(AdministrarSolicitudesDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public Long buscarNumSolInicial_Contrato(Session s, long numContrato) throws Exception {
        Long numSolicitudInicial = null;
        try {
            Query<Long> query = s.createNativeQuery("select oficio.num_solicitud from tb_contrato_suministro  as contr inner join tb_solicitud_servicio as sol on contr.num_solicitud = sol.num_solicitud"
                    + " inner join tb_oficio_rpta as oficio on oficio.oficio_numero= sol.oficio_numero where contr.id_corr_num_contrato = ?", Long.class)
            		.setParameter(1, numContrato);
            
            if (query.uniqueResult() != null) numSolicitudInicial = Long.parseLong(query.uniqueResult().toString());            
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
        }
        return numSolicitudInicial;
    }

    @Override
    public Long buscarEstablecimientoByIdContratoSuministro(Session s, Long idCorrNumContratoSuministro) throws RuntimeException {
        Long idEstablecimiento = null;
        try {
            Query<Long> query = s.createNativeQuery("select * from sp_mac_obtenerEstablecimientoByIdContrato(?)", Long.class)
            		.setParameter(1, idCorrNumContratoSuministro);
            
            
            if (query.uniqueResult() != null) idEstablecimiento = Long.parseLong(query.uniqueResult().toString());            
        } catch (RuntimeException e) {
            verlog.warn("buscarEstablecimientoByIdContratoSuministro-------->" + e.getMessage());
            throw e;
        }
        return idEstablecimiento;
    }

    @Override
    public Long buscarNumSolInicial_Sol(Session s, long numSolicitud) throws Exception {
        Long numSolicitudInicial = null;
        try {
            Query<Long> query = s.createNativeQuery("select oficio.num_solicitud from tb_solicitud_servicio as sol inner join tb_oficio_rpta" + " as oficio on oficio.oficio_numero= sol.oficio_numero where sol.num_solicitud =?", Long.class)
            		.setParameter(1, numSolicitud);
            
            
            if (query.uniqueResult() != null) numSolicitudInicial = Long.parseLong(query.uniqueResult().toString());            
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
        }
        return numSolicitudInicial;
    }

    @Override
    public boolean tieneAsientoServicioFactColaCob(Session s, int numServicio) throws RuntimeException {
        boolean validacion = false;
        try {
            validacion = s.createNativeQuery("select f_tiene_asiento_servicio(?) ", Boolean.class)
            		.setParameter(1, numServicio).uniqueResultOptional()
            .orElse(false);           
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
        return validacion;
    }

    @Override
    public void validacionAsientoServicioFactColaCob(Session s, int numServicio) throws ExceptionComercial {
        boolean validacion = tieneAsientoServicioFactColaCob(s, numServicio);
        if (!validacion) throw new ExceptionComercial("SERVICIO NO CUENTA CON INTERFAZ CONTABLE PARA GENERAR ASIENTOS");        
    }

    @Override
    public TbSolicitudServicio buscarSolicitudServicio_OficioRpta(Session s, long num_solicitud) {
        TbSolicitudServicio tbSolicitudServicio = null;
        try {
            
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
            Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

            // Realiza el fetch join a tbOficioRpta
            root.fetch("tbOficioRpta", JoinType.LEFT); // Cambia a JoinType.INNER si necesitas INNER JOIN

            cq.select(root)
              .where(cb.equal(root.get("numSolicitud"), num_solicitud));

            tbSolicitudServicio = s.createQuery(cq).uniqueResultOptional().orElse(null);
            
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
        return tbSolicitudServicio;
    }

    @Override
    public TbSolicitudServicio buscarSolicitudServicio(Session s, long num_solicitud) {
        TbSolicitudServicio tbSolicitudServicio = null;
        try {
            
        
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
            Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

            cq.select(root)
              .where(cb.equal(root.get("numSolicitud"), num_solicitud));

            tbSolicitudServicio = s.createQuery(cq).uniqueResultOptional().orElse(null);
            
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
        return tbSolicitudServicio;
    }

    @Override
    public TbSolicitudServicio buscarSolicitudServicio_DC(Session s, long num_solicitud) {
        TbSolicitudServicio tbSolicitudServicio = null;
        try {
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
            Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

            // Realiza los fetch join equivalentes a setFetchMode(FetchMode.JOIN)
            root.fetch("tbSuministro", JoinType.LEFT); // Usa JoinType.INNER si necesitas INNER JOIN
            root.fetch("tbSolicitudDatosComplementariosCollection", JoinType.LEFT);

            cq.select(root)
              .where(cb.equal(root.get("numSolicitud"), num_solicitud));

            tbSolicitudServicio = s.createQuery(cq).uniqueResultOptional().orElse(null);
        
        
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
        return tbSolicitudServicio;
    }

    @Override
    public TbSolicitudServicio buscarSolicitudServicio_SS(Session s, long num_solicitud) {
        TbSolicitudServicio tbSolicitudServicio = null;
        try {

            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
            Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

            // Realiza los fetch join equivalentes a setFetchMode(FetchMode.JOIN)
            root.fetch("tbSuministro", JoinType.LEFT); // Usa JoinType.INNER si así se requiere
            root.fetch("tbSolicitudServiciosSolicitadosCollection", JoinType.LEFT);

            cq.select(root)
              .where(cb.equal(root.get("numSolicitud"), num_solicitud));

            tbSolicitudServicio = s.createQuery(cq).uniqueResultOptional().orElse(null);
            
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
        return tbSolicitudServicio;
    }
    
    @Override
    public TbSolicitudServicioReclamo buscarSolicitudServicioReclamo(Session s, long num_solicitud) {
        TbSolicitudServicioReclamo tbSolicitudServicioReclamo = null;
        try {            
//            tbSolicitudServicioReclamo = (TbSolicitudServicioReclamo) s.createCriteria(TbSolicitudServicioReclamo.class).setFetchMode("tbSolicitudServicioReclamoDocumentosAdjuntosCollection", FetchMode.JOIN).add(Expression.eq("tbSolicitudServicio.numSolicitud", num_solicitud)).uniqueResult();            
            
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbSolicitudServicioReclamo> cq = cb.createQuery(TbSolicitudServicioReclamo.class);
            Root<TbSolicitudServicioReclamo> root = cq.from(TbSolicitudServicioReclamo.class);

            cq.select(root)
              .where(cb.equal(root.get("tbSolicitudServicio").get("numSolicitud"), num_solicitud));

            tbSolicitudServicioReclamo = s.createQuery(cq).uniqueResultOptional().orElse(null);
            
            //            List<TbSolicitudServicioReclamoRecibos> listaTbSolicitudServicioReclamoRecibos = new ArrayList(tbSolicitudServicioReclamo.getTbSolicitudServicioReclamoRecibosCollection());
        } catch (RuntimeException e) {
            verlog.warn("buscarSolicitudServicioReclamo-------->" + e.getMessage());
            throw e;
        }
        return tbSolicitudServicioReclamo;
    }
    
    @Override
    public void solicitudHabilitadaParaConvertirseReclamo(Session s, long num_solicitud_servicio_reclamo, String id_estado_atencion_t) {        
        try {            
            Boolean solicitudHabilitadaParaConvertirseReclamo = s.createNativeQuery(
            		"select * from f_solicitud_habilitada_para_convertirse_reclamo(?, ?);", Boolean.class)
            		.setParameter(1, num_solicitud_servicio_reclamo)
            		.setParameter(2,id_estado_atencion_t)
            		.uniqueResultOptional()
            		.orElse(false);
            
            if(!solicitudHabilitadaParaConvertirseReclamo) throw new ExceptionComercial("LA SOLICITUD " + num_solicitud_servicio_reclamo + " NO PUEDE CONVERTIRSE EN RECLAMO. VUELVA DAR CLICK EN EL BOTÓN BUSCAR.");                            
        } catch (RuntimeException e) {
            verlog.warn("solicitudHabilitadaParaConvertirseReclamo-------->" + e.getMessage());
            throw e;
        }
    }
    
    @Override
    public List<TbSolicitudServicioReclamoDocumentosAdjuntos> buscarSolicitudServicioReclamoDocumentosAdjuntos(Session s, long num_solicitud_reclamo) {
        List<TbSolicitudServicioReclamoDocumentosAdjuntos> listaTbSolicitudServicioReclamoDocumentosAdjuntos = null;
        try {            
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbSolicitudServicioReclamoDocumentosAdjuntos> cq = cb.createQuery(TbSolicitudServicioReclamoDocumentosAdjuntos.class);
            Root<TbSolicitudServicioReclamoDocumentosAdjuntos> root = cq.from(TbSolicitudServicioReclamoDocumentosAdjuntos.class);

            cq.select(root)
              .where(cb.equal(root.get("tbSolicitudServicioReclamo").get("numSolicitudServicioReclamo"), num_solicitud_reclamo));

            listaTbSolicitudServicioReclamoDocumentosAdjuntos = s.createQuery(cq).getResultList();
            
        
        } catch (RuntimeException e) {
            verlog.warn("buscarSolicitudServicioReclamoDocumentosAdjuntos-------->" + e.getMessage());
            throw e;
        }
        return listaTbSolicitudServicioReclamoDocumentosAdjuntos;
    }
    
    @Override
    public List<TbSolicitudServicioReclamoRecibos> buscarSolicitudServicioReclamoRecibos(Session s, long num_solicitud_reclamo) {
        List<TbSolicitudServicioReclamoRecibos> listaTbSolicitudServicioReclamoRecibos = null;
        try {            
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbSolicitudServicioReclamoRecibos> cq = cb.createQuery(TbSolicitudServicioReclamoRecibos.class);
            Root<TbSolicitudServicioReclamoRecibos> root = cq.from(TbSolicitudServicioReclamoRecibos.class);

            cq.select(root)
              .where(cb.equal(root.get("tbSolicitudServicioReclamo").get("numSolicitudServicioReclamo"), num_solicitud_reclamo));

            listaTbSolicitudServicioReclamoRecibos = s.createQuery(cq).getResultList();
            
            
        } catch (RuntimeException e) {
            verlog.warn("buscarSolicitudServicioReclamoRecibos-------->" + e.getMessage());
            throw e;
        }
        return listaTbSolicitudServicioReclamoRecibos;
    }

    @Override
    public TbSeguimientoSolicitudServicio buscarUltimoSeguimientoSolicitudServicio(Session s, long numSolicitud) {
        CriteriaBuilder cb = s.getCriteriaBuilder();
        CriteriaQuery<TbSeguimientoSolicitudServicio> cq = cb.createQuery(TbSeguimientoSolicitudServicio.class);
        Root<TbSeguimientoSolicitudServicio> root = cq.from(TbSeguimientoSolicitudServicio.class);

        cq.select(root)
          .where(cb.equal(root.get("tbSolicitudServicio").get("numSolicitud"), numSolicitud))
          .orderBy(cb.desc(root.get("numSeguimiento")));

        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = s.createQuery(cq)
            .setMaxResults(1)
            .uniqueResultOptional()
            .orElse(null);

        return tbSeguimientoSolicitudServicio;
    }

    @Override
    public int buscarIdAreaActual_Solicitud(Session s, long num_solicitud) throws RuntimeException {
        int idArea = 0;
        try {
        	idArea = s.createNativeQuery("select * from sp_ca_idareapendiente_solicitud(?)", Integer.class)
            		.setParameter(1, num_solicitud)
            		.uniqueResultOptional()
            		.orElse(0);
        } catch (HibernateException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
        return idArea;
    }

//    @Override
//    public TO_DocumentoAdjuntosSolicitud buscarServicios_Solicitud(Session s, long num_solicitud) throws HibernateException {
//        String servicios = null;
//        try {
//            Query consulta = s.createSQLQuery("select textcat_all(descripcion||', ') as servicio from tb_servicio where num_servicio in"
//                    + "    (select num_servicio from tb_solicitud_servicios_solicitados where num_solicitud=?)").setLong(0, num_solicitud);
//
//            if (consulta.uniqueResult() != null) {
//                servicios = consulta.uniqueResult().toString();
//                if (servicios.trim().endsWith(",")) {
//                    servicios = servicios.substring(0, servicios.lastIndexOf(","));
//                } else {
//                    servicios = null;
//                }
//            } else {
//                servicios = null;
//            }
//
//        } catch (HibernateException e) {
//            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
//            throw e;
//        }
//        return servicios.toString();
//    }
    @Override
    public String buscarServicios_SolicitudSep(Session s, long num_solicitud) throws HibernateException {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            List<TbMuestraServicio_Binding> consulta = s.createNamedQuery("TbMuestraServicio_Binding.getSP", TbMuestraServicio_Binding.class)
            		.setParameter(1, num_solicitud)
            		.list();
            
            
            for (Iterator<TbMuestraServicio_Binding> it = consulta.iterator(); it.hasNext();) {
                TbMuestraServicio_Binding tbMuestraServicio_Binding = it.next();
//                sb.append(tbMuestraServicio_Binding.getServicio());
                jSONObject.put("ds", tbMuestraServicio_Binding.getServicio());
                jSONArray.add(jSONObject);

            }
        } catch (HibernateException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
        verlog.debug("ccris" + JSONSerializer.toJSON(jSONArray).toString());
        return jSONArray == null || jSONArray.isEmpty() ? "" : JSONSerializer.toJSON(jSONArray).toString();
    }

    @Override
    public List<TbSolicitudServiciosSolicitados> buscarSolicitudServiciosSolicitados(Session s, long numSolicitud) {
        CriteriaBuilder cb = s.getCriteriaBuilder();
        CriteriaQuery<TbSolicitudServiciosSolicitados> cq = cb.createQuery(TbSolicitudServiciosSolicitados.class);
        Root<TbSolicitudServiciosSolicitados> root = cq.from(TbSolicitudServiciosSolicitados.class);

        // Realiza el fetch join equivalente a setFetchMode("tbServicio", FetchMode.JOIN)
        root.fetch("tbServicio", JoinType.LEFT); // Usa JoinType.INNER si tu relación lo requiere

        cq.select(root)
          .where(cb.equal(root.get("tbSolicitudServicio").get("numSolicitud"), numSolicitud));

        List<TbSolicitudServiciosSolicitados> listTbSolicitudServiciosSolicitados = s.createQuery(cq).getResultList();
        return listTbSolicitudServiciosSolicitados;
    }

    @Override
    public TbServicio buscarServicio(Session s, int num_servicio) throws RuntimeException {
        return tbServicioFacadeLocal.find(s, num_servicio);
    }

    @Override
    public TbServicio buscarServicioComoConcepto(Session s, long numConcepto) throws RuntimeException {
        return tbServicioFacadeLocal.buscarServicioComoConcepto(s, numConcepto);
    }

    @Override
    public boolean actualizarSolicitud(Session s, TbSolicitudServicio tbSolicitudServicio) throws Exception {
        boolean rpta = false;
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            s.merge(tbSolicitudServicio);
            s.flush();
            tx.commit();
            rpta = true;

        } catch (HibernateException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
        return rpta;
    }

    @Override
    public void actualizarServicio(Session s, TbServicio servicio) throws Exception {
        tbServicioFacadeLocal.edit(s, servicio);
    }

    @Override
    public void buscarTodosServicios(Session s) throws Exception {
        tbServicioFacadeLocal.findAll(s);
    }

    @Override
    public void registrarServicio(Session s, TbServicio servicio) throws Exception {
        tbServicioFacadeLocal.create(s, servicio);
    }

    @Override
    public void eliminarServicio(Session s, TbServicio servicio) throws Exception {
        tbServicioFacadeLocal.remove(s, servicio);
    }

    public void setTbSeguimientoSolicitudServicioFacadeLocal(TbSeguimientoSolicitudServicioFacadeLocal tbSeguimientoSolicitudServicioFacadeLocal) {
        this.tbSeguimientoSolicitudServicioFacadeLocal = tbSeguimientoSolicitudServicioFacadeLocal;
    }

    public void setTbServicioFacadeLocal(TbServicioFacadeLocal tbServicioFacadeLocal) {
        this.tbServicioFacadeLocal = tbServicioFacadeLocal;
    }

    public void setTbSolicitudServiciosSolicitadosFacadeLocal(TbSolicitudServiciosSolicitadosFacadeLocal tbSolicitudServiciosSolicitadosFacadeLocal) {
        this.tbSolicitudServiciosSolicitadosFacadeLocal = tbSolicitudServiciosSolicitadosFacadeLocal;
    }

    public TbSolicitudServicioFacadeLocal getTbSolicitudServicioFacadeLocal() {
        return tbSolicitudServicioFacadeLocal;
    }

    public void setTbSolicitudServicioFacadeLocal(TbSolicitudServicioFacadeLocal tbSolicitudServicioFacadeLocal) {
        this.tbSolicitudServicioFacadeLocal = tbSolicitudServicioFacadeLocal;
    }

    public TbSeguimientoSolicitudServicioFacadeLocal getTbSeguimientoSolicitudServicioFacadeLocal() {
        return tbSeguimientoSolicitudServicioFacadeLocal;
    }

    public TbServicioFacadeLocal getTbServicioFacadeLocal() {
        return tbServicioFacadeLocal;
    }

    public TbSolicitudServiciosSolicitadosFacadeLocal getTbSolicitudServiciosSolicitadosFacadeLocal() {
        return tbSolicitudServiciosSolicitadosFacadeLocal;
    }

    public TbSolicitudClienteRucEstablecimientoFacadeLocal getTbSolicitudClienteRucEstablecimientoFacadeLocal() {
        return tbSolicitudClienteRucEstablecimientoFacadeLocal;
    }

    public void setTbSolicitudClienteRucEstablecimientoFacadeLocal(TbSolicitudClienteRucEstablecimientoFacadeLocal tbSolicitudClienteRucEstablecimientoFacadeLocal) {
        this.tbSolicitudClienteRucEstablecimientoFacadeLocal = tbSolicitudClienteRucEstablecimientoFacadeLocal;
    }

    public TbProblemaFacadeLocal getTbProblemaFacadeLocal() {
        return tbProblemaFacadeLocal;
    }

    public void setTbProblemaFacadeLocal(TbProblemaFacadeLocal tbProblemaFacadeLocal) {
        this.tbProblemaFacadeLocal = tbProblemaFacadeLocal;
    }

    public TbSuministroFacadeLocal getTbSuministroFacadeLocal() {
        return tbSuministroFacadeLocal;
    }

    public void setTbSuministroFacadeLocal(TbSuministroFacadeLocal tbSuministroFacadeLocal) {
        this.tbSuministroFacadeLocal = tbSuministroFacadeLocal;
    }

    public TbProblemaSolicitanteFacadeLocal getTbProblemaSolicitanteFacadeLocal() {
        return tbProblemaSolicitanteFacadeLocal;
    }

    public void setTbProblemaSolicitanteFacadeLocal(TbProblemaSolicitanteFacadeLocal tbProblemaSolicitanteFacadeLocal) {
        this.tbProblemaSolicitanteFacadeLocal = tbProblemaSolicitanteFacadeLocal;
    }

    public TbDiasNegociacionFacadeLocal getTbDiasNegociacionFacadeLocal() {
        return tbDiasNegociacionFacadeLocal;
    }

    public void setTbDiasNegociacionFacadeLocal(TbDiasNegociacionFacadeLocal tbDiasNegociacionFacadeLocal) {
        this.tbDiasNegociacionFacadeLocal = tbDiasNegociacionFacadeLocal;
    }

    public AdministrarAsientosContabilidadDAO getAdministrarAsientosContabilidadDAO() {
        return administrarAsientosContabilidadDAO;
    }

    public void setAdministrarAsientosContabilidadDAO(AdministrarAsientosContabilidadDAO administrarAsientosContabilidadDAO) {
        this.administrarAsientosContabilidadDAO = administrarAsientosContabilidadDAO;
    }

    //**************************************************************************
    @Override
    public boolean existeSolicitud(Session s, Long numSolicitud) throws HibernateException {
        Boolean object = false;
        try {

            object = s.createNativeQuery("select num_solicitud from tb_solicitud_servicio where num_solicitud = ?", Boolean.class)
            		.setParameter(1, numSolicitud)
            		.uniqueResultOptional()
            		.orElse(false);
        } catch (HibernateException he) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + he.getMessage());
            throw he;
        }
        return object;
    }

    @Override
    public Boolean registrarSolicitudServicio(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio, TbReciboColateral tbReciboColateral, TbCompraVales tbCompraVales) throws Exception {
        Boolean bandera = null;
        Transaction transaccion = null;
        try {            
            transaccion = s.beginTransaction();
            transaccion.begin();
            registrarSolicitudServicios_SS(s, objetoRegistrarSolicitudServicio);            
            registrarSolicitudDatosComplementarios_SS(s, objetoRegistrarSolicitudServicio);
            registrarSolicitudClienteRucEstablecimiento_SS(s, objetoRegistrarSolicitudServicio);
            registrarDatosAdjuntosSolicitud_SS(s, objetoRegistrarSolicitudServicio);
            registrarSolicitudServicioTipoUso_SS(s, objetoRegistrarSolicitudServicio);
            registrarSolicitudServiciosSolicitados_SS(s, objetoRegistrarSolicitudServicio);
            asignarServicioParticular(objetoRegistrarSolicitudServicio);
            registrarVerificarSolicitudServiciosParticulares(s, objetoRegistrarSolicitudServicio);
            actualizarObservacionSolicitudServiciosParticulares(s, objetoRegistrarSolicitudServicio);
            registrarCargosSuministroSolicitudServiciosParticulares(s, objetoRegistrarSolicitudServicio);
            registrarReciboColateral_SS(s, objetoRegistrarSolicitudServicio, tbReciboColateral);
            registrarCompraVales_SS(s, objetoRegistrarSolicitudServicio, tbCompraVales, tbReciboColateral);
            actualizarContratoSuministroPendiente_SS(s, objetoRegistrarSolicitudServicio);
            registrarCuentaCorrienteAsientos_SS(s, objetoRegistrarSolicitudServicio, tbReciboColateral);
            registrarAccionReaperturaProxMes_SS(s, objetoRegistrarSolicitudServicio);
            registrarAccionCorteProxMes_SS(s, objetoRegistrarSolicitudServicio);
            registrarAccionReaperturaCorteIndebido_SS(s, objetoRegistrarSolicitudServicio);
            registrarBajaProgramaCortes(s, objetoRegistrarSolicitudServicio);
            actualizarCargoCorteSuministro(s, objetoRegistrarSolicitudServicio, tbReciboColateral);
            registrarReciboComprobantePago_SS(s, objetoRegistrarSolicitudServicio);
            registrarAsientoContableComprobantePago(s,objetoRegistrarSolicitudServicio);
            registrarEmisionComprobantePago_CuentaCorriente(s, objetoRegistrarSolicitudServicio);
            registroComportamientoComercialRegistrarComprobantePago(s, objetoRegistrarSolicitudServicio);
            transaccion.commit();
            bandera = true;
        } catch (Exception e) {
            if (transaccion != null) transaccion.rollback();            
            throw e;
        }
        return bandera;
    }

    private void registrarBajaProgramaCortes(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        if (objetoRegistrarSolicitudServicio.isSolicitaCorteYOReapertura()) {
            TbSuministro tbSuministro = objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getTbSuministro();
            TbProgramaCorteDetalle tbProgramaCorteDetalle = tbProgramaCorteDetalleFacadeLocal.obtenerUltimoProgramaCorteSuministro(s, tbSuministro);
            if (tbProgramaCorteDetalle != null && tbProgramaCorteDetalle.getFechaEjecucion() != null) {
                tbProgramaCorteDetalle.setFlagRegularizar(Boolean.TRUE);
                s.update(tbProgramaCorteDetalle);
                s.flush();
            }
        }
    }

    private void registrarSolicitudServicios_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        s.save(tbSolicitudServicio);        
        s.flush();
        //objetoRegistrarSolicitudServicio.getTbSolicitudServicio().setNumSolicitud(tbSolicitudServicio.getnum);
    }

    private void registrarSolicitudClienteRucEstablecimiento_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        List<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementarioses = objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses();
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : tbSolicitudDatosComplementarioses) {
            String idTipoDocumentoT = tbSolicitudDatosComplementarios.getIdTipoDocumentoT();
            String idTipoComplementoSolicitudT = tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT();
            if (idTipoDocumentoT == null || idTipoComplementoSolicitudT == null) continue;           
            if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(idTipoComplementoSolicitudT) && Parametro.IdTipoDocumentoT_RUC.compare(idTipoDocumentoT)) {
                TbOficioRpta tbOficioRpta = tbSolicitudServicio.getTbOficioRpta();
                if (tbOficioRpta != null) {
                    TbSolicitudClienteRucEstablecimiento tscre = tbOficioRpta.getTbSolicitudServicio().getTbSolicitudClienteRucEstablecimiento();
                    tbSolicitudServicio.setTbSolicitudClienteRucEstablecimiento(tscre);
                    s.update(tbSolicitudServicio);
                    s.flush();
                } else {
                    TbSolicitudClienteRucEstablecimiento tscre = new TbSolicitudClienteRucEstablecimiento();
                    tscre.setIdCliente(tbSolicitudDatosComplementarios.getCodigoCliente());
                    tscre.setIdTipoDocumentoT(idTipoDocumentoT);
                    tscre.setRazonSocial(objetoRegistrarSolicitudServicio.getEstablecimiento());
                    s.persist(tscre);
                    s.flush();
                    tbSolicitudServicio.setTbSolicitudClienteRucEstablecimiento(tscre);
                    s.update(tbSolicitudServicio);
                    s.flush();
                }
            }
        }
    }

    private void registrarSolicitudDatosComplementarios_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        List<TbSolicitudDatosComplementarios> datosComplementarios = objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses();
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : datosComplementarios) {
            TbSolicitudDatosComplementariosPK pk = new TbSolicitudDatosComplementariosPK();
            pk.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            pk.setIdTipoComplementoSolicitudT(tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT());
            tbSolicitudDatosComplementarios.setTbSolicitudDatosComplementariosPK(pk);
            tbSolicitudDatosComplementarios.setTbSolicitudServicio(tbSolicitudServicio);
            s.persist(tbSolicitudDatosComplementarios);
            s.flush();
        }
    }

     private void registrarSolicitudServicioTipoUso_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        List<TbSolicitudServicioTipoUso> listaSolicitudServicioTipoUso = objetoRegistrarSolicitudServicio.getTbSolicitudServicioTipoUso();
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();         
        if (listaSolicitudServicioTipoUso != null && !listaSolicitudServicioTipoUso.isEmpty()) {            
            for (TbSolicitudServicioTipoUso tbSolicitudServicioTipoUso : listaSolicitudServicioTipoUso) {
                tbSolicitudServicioTipoUso.setTbSolicitudServicio(tbSolicitudServicio);
                s.persist(tbSolicitudServicioTipoUso);
                s.flush();
            }
        }
    }     
    private boolean solicitaRecuperoConsumoIndebido(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        return solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt());
    }
    
    private boolean solicitaLucroCesante(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        return solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_LucroCesante.getInt());
    }
    private boolean solicitaReaperturaProxMes(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        return (solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_REAPERTURA_CARGAR_PROXIMO_MES.getInt()) || solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_REAPERTURA_DRASTICA_CARGAR_PROXIMO_MES.getInt()) || solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_ReaperturaConexAguaPotableConcepCargarFacturacion.getInt()) || solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaConcepCargarFacturacion.getInt()));
    }

    @Override
    public boolean solicitaConsumoAguaNoFacturado(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        return solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_CosumoAguaNoFacturado.getInt());
    }
    
    private boolean solicitaConvenio(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        return solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_SolicitudConvenio.getInt());
    }
    
    private boolean solicitaReclamo(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        return solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_SolicitudReclamo.getInt());
    }
    
    private boolean solicitaFactibilidad(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        return solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_SolicitudFactibilidad.getInt());
    }
    
    private boolean solicitaImpugnacion(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        return solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_SolicitudImpugnacion.getInt());
    }

    private boolean solicitaServicio(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio, int servicio) {
        List<TbSolicitudServiciosSolicitados> listaServicios = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaServicios) 
            if (servicio == tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio()) return true;                    
        return false;
    }
    
    private boolean solicitaCambioTitular(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        return solicitaServicio(objetoRegistrarSolicitudServicio, Parametro.SERVICIO_SolicitudCambioTitular.getInt());
    }
    
    private void asignarServicioParticular(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        objetoRegistrarSolicitudServicio.setSolicitaRecuperoConsumoIndebido(solicitaRecuperoConsumoIndebido(objetoRegistrarSolicitudServicio));
        objetoRegistrarSolicitudServicio.setSolicitaConsumoAguaNoFacturado(solicitaConsumoAguaNoFacturado(objetoRegistrarSolicitudServicio));
        objetoRegistrarSolicitudServicio.setSolicitaReaperturaProxMes(solicitaReaperturaProxMes(objetoRegistrarSolicitudServicio));
        objetoRegistrarSolicitudServicio.setSolicitaLucroCesante(solicitaLucroCesante(objetoRegistrarSolicitudServicio));
        objetoRegistrarSolicitudServicio.setSolicitaConvenio(solicitaConvenio(objetoRegistrarSolicitudServicio));
        objetoRegistrarSolicitudServicio.setSolicitaReclamo(solicitaReclamo(objetoRegistrarSolicitudServicio));
        objetoRegistrarSolicitudServicio.setSolicitaFactibilidad(solicitaFactibilidad(objetoRegistrarSolicitudServicio));
        objetoRegistrarSolicitudServicio.setSolicitaImpugnacion(solicitaImpugnacion(objetoRegistrarSolicitudServicio));
        objetoRegistrarSolicitudServicio.setSolicitudServicioWeb(solicitaCambioTitular(objetoRegistrarSolicitudServicio));
    }

    private void registrarVerificarSolicitudServiciosParticulares(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception {        
        if (objetoRegistrarSolicitudServicio.isSolicitaRecuperoConsumoIndebido()) {
            SolicitudRecuperoConsumoIndebido solicitudRecupero = objetoRegistrarSolicitudServicio.getSolicitudRecupero();
            if (solicitudRecupero != null) registrarSolicitudRecuperoConsumoIndebido(s, objetoRegistrarSolicitudServicio);            
        }
        if (objetoRegistrarSolicitudServicio.isSolicitaConsumoAguaNoFacturado()) {
            SolicitudRecuperoConsumoIndebido solicitudRecupero = objetoRegistrarSolicitudServicio.getSolicitudRecupero();
            if (solicitudRecupero != null){
                registrarSolicitudRecuperoConsumoIndebido(s, objetoRegistrarSolicitudServicio);
            }
        }
        if (objetoRegistrarSolicitudServicio.isSolicitaLucroCesante()) {
            SolicitudRecuperoConsumoIndebido solicitudRecupero = objetoRegistrarSolicitudServicio.getSolicitudRecupero();
            if (solicitudRecupero != null) registrarSolicitudRecuperoConsumoIndebido(s, objetoRegistrarSolicitudServicio);            
        }
        if (objetoRegistrarSolicitudServicio.isSolicitaConvenio()) {            
            SolicitudConvenio solicitudConvenio = objetoRegistrarSolicitudServicio.getSolicitudConvenio();
            if (solicitudConvenio != null) registrarSolicitudConvenio(s, objetoRegistrarSolicitudServicio);            
        }        
        if (objetoRegistrarSolicitudServicio.isSolicitaReclamo()) {
            TbSolicitudServicioReclamo tbSolicitudServicioReclamo = objetoRegistrarSolicitudServicio.getTbSolicitudServicioReclamo();
            if (tbSolicitudServicioReclamo != null) registrarSolicitudReclamo(s, objetoRegistrarSolicitudServicio);
        }
        if (objetoRegistrarSolicitudServicio.isSolicitaFactibilidad()) {
            TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad = objetoRegistrarSolicitudServicio.getTbSolicitudServicioFactibilidad();
            if (tbSolicitudServicioFactibilidad != null) registrarSolicitudFactibilidad(s, objetoRegistrarSolicitudServicio);
        }
        if (objetoRegistrarSolicitudServicio.isSolicitaImpugnacion()) {
            TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion = objetoRegistrarSolicitudServicio.getTbSolicitudServicioImpugnacion();
            if (tbSolicitudServicioImpugnacion != null) registrarSolicitudImpugnacion(s, objetoRegistrarSolicitudServicio);
        }
        if (objetoRegistrarSolicitudServicio.isSolicitudServicioWeb()) {
            TbSolicitudServicioWeb tbSolicitudServicioWeb = objetoRegistrarSolicitudServicio.getTbSolicitudServicioWeb();
            if (tbSolicitudServicioWeb != null) registrarSolicitudServicioWeb(s, objetoRegistrarSolicitudServicio);
        }
    }

    private void actualizarObservacionSolicitudRecuperoConsumoIndebido(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        String observacion = tbSolicitudServicio.getObservacion() == null ? "" : tbSolicitudServicio.getObservacion();
        SolicitudRecuperoConsumoIndebido solicitudRecupero = objetoRegistrarSolicitudServicio.getSolicitudRecupero();
        String adicional = getObservacionSolicitudRecuperoConsumoIndebido(solicitudRecupero);
        tbSolicitudServicio.setObservacion(observacion + " --- " + adicional);
        s.update(tbSolicitudServicio);
        s.flush();
    }

    private String getObservacionSolicitudRecuperoConsumoIndebido(SolicitudRecuperoConsumoIndebido solicitudRecupero) {
        StringBuilder adicional = new StringBuilder(" RECUPERO: ");
        if(solicitudRecupero != null){
            adicional.append("CATEGORIA:");
            adicional.append(Parametro.getCategoria(String.valueOf(solicitudRecupero.getIdCategoria())).getDescripcion());
            adicional.append(", MOTIVO:");
            adicional.append(Parametro.getMotivoRecuperoConsumoIndebido(solicitudRecupero.getIdMotivoRecuperoT()).getDescripcion());
            adicional.append(", VOLUMEN:");
            adicional.append(solicitudRecupero.getVolumen());
            adicional.append(", IMPORTE:");
            adicional.append(solicitudRecupero.getImporte());
            if (!Parametro.IdModalidadPagoRecupero_NO_DECISION.compare(solicitudRecupero.getIdModalidadPagoT())) {
                adicional.append(", MODALIDAD PAGO:");
                adicional.append(Parametro.getModalidadPagoRecupero(solicitudRecupero.getIdModalidadPagoT()).getDescripcion());
            }
        }
        
        return adicional.toString();
    }
    
    private void actualizarObservacionSolicitudConvenio(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        String observacion = tbSolicitudServicio.getObservacion() == null ? "" : tbSolicitudServicio.getObservacion();
        SolicitudConvenio solicitudConvenio = objetoRegistrarSolicitudServicio.getSolicitudConvenio();
        String adicional = "En el lapso de 24 horas hábiles le informaremos a su dirección electrónica si su solicitud ha sido aceptada o denegada."; //getObservacionSolicitudConvenio(solicitudConvenio);
        tbSolicitudServicio.setObservacion(observacion + "\n\n" + adicional);
        s.update(tbSolicitudServicio);
        s.flush();
    }

    private String getObservacionSolicitudConvenio(SolicitudConvenio solicitudConvenio) {
        StringBuilder adicional = new StringBuilder(" CONVENIO: ");
        /*if(solicitudRecupero != null){
            adicional.append("CATEGORIA:");
            adicional.append(Parametro.getCategoria(String.valueOf(solicitudRecupero.getIdCategoria())).getDescripcion());
            adicional.append(", MOTIVO:");
            adicional.append(Parametro.getMotivoRecuperoConsumoIndebido(solicitudRecupero.getIdMotivoRecuperoT()).getDescripcion());
            adicional.append(", VOLUMEN:");
            adicional.append(solicitudRecupero.getVolumen());
            adicional.append(", IMPORTE:");
            adicional.append(solicitudRecupero.getImporte());
            if (!Parametro.IdModalidadPagoRecupero_NO_DECISION.compare(solicitudRecupero.getIdModalidadPagoT())) {
                adicional.append(", MODALIDAD PAGO:");
                adicional.append(Parametro.getModalidadPagoRecupero(solicitudRecupero.getIdModalidadPagoT()).getDescripcion());
            }
        }
        */
        //return adicional.toString();
        return adicional.toString();
    }

    private void registrarSolicitudRecuperoConsumoIndebido(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbSolicitudServicioRecupero tbSolicitudServicioRecupero = new TbSolicitudServicioRecupero();
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        SolicitudRecuperoConsumoIndebido solicitudRecupero = objetoRegistrarSolicitudServicio.getSolicitudRecupero();
        tbSolicitudServicioRecupero.setIdCategoria(solicitudRecupero.getIdCategoria());
        tbSolicitudServicioRecupero.setIdMotivoRecuperoT(solicitudRecupero.getIdMotivoRecuperoT());
        tbSolicitudServicioRecupero.setImporte(solicitudRecupero.getImporte());
        tbSolicitudServicioRecupero.setVolumen(solicitudRecupero.getVolumen());
        tbSolicitudServicioRecupero.setCantidadMeses(solicitudRecupero.getCantidadMeses());
        tbSolicitudServicioRecupero.setTbSolicitudServicio(tbSolicitudServicio);
        tbSolicitudServicioRecupero.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());        
        tbSolicitudServicioRecupero.setIdModalidadPagoT(solicitudRecupero.getIdMotivoRecuperoT());
        s.persist(tbSolicitudServicioRecupero);
        s.flush();

    }
    
    private void registrarSolicitudConvenio(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception {        
        TbSolicitudServicioConvenio tbSolicitudServicioConvenio = new TbSolicitudServicioConvenio();
        Long numSolicitudServicioConvenio = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioConvenio", "numSolicitudServicioConvenio");
        tbSolicitudServicioConvenio.setNumSolicitudServicioConvenio(numSolicitudServicioConvenio);
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        SolicitudConvenio solicitudConvenio = objetoRegistrarSolicitudServicio.getSolicitudConvenio();        
        //CAMPOS PARA EL TITULAR
        tbSolicitudServicioConvenio.setIdTipoDocumentoTitularT(solicitudConvenio.getId_tipo_documento_titular_t());
        tbSolicitudServicioConvenio.setIdTitular(solicitudConvenio.getId_titular());
        tbSolicitudServicioConvenio.setNombreTitular(solicitudConvenio.getNombre_titular());
        tbSolicitudServicioConvenio.setApellidoPaternoTitular(solicitudConvenio.getApellido_paterno_titular());
        tbSolicitudServicioConvenio.setApellidoMaternoTitular(solicitudConvenio.getApellido_materno_titular());
        
        tbSolicitudServicioConvenio.setNombreCompletoTitular(solicitudConvenio.getNombre_completo_titular());
        tbSolicitudServicioConvenio.setIdProvincia(solicitudConvenio.getId_provincia());
        tbSolicitudServicioConvenio.setIdDistrito(solicitudConvenio.getId_distrito());
        tbSolicitudServicioConvenio.setDireccionPredio(solicitudConvenio.getDireccion_predio());
        tbSolicitudServicioConvenio.setFechaRegistro(solicitudConvenio.getFecha_registro());
        tbSolicitudServicioConvenio.setIdEstadoAtencionT(solicitudConvenio.getId_estado_atencion_t());
        tbSolicitudServicioConvenio.setIdUsuarioRegistro(solicitudConvenio.getId_usuario_registro());
        tbSolicitudServicioConvenio.setIdTipoSolicitanteConvenioT(solicitudConvenio.getId_tipo_solicitante_convenio_t());
        
        tbSolicitudServicioConvenio.setIdTipoDocumentoSolicitanteT(solicitudConvenio.getId_tipo_documento_solicitante_t());        
        tbSolicitudServicioConvenio.setIdSolicitante(solicitudConvenio.getId_solicitante());
        tbSolicitudServicioConvenio.setDigitoVerificadorSolicitante(solicitudConvenio.getDigito_verificador_solicitante());
        tbSolicitudServicioConvenio.setNombreSolicitante(solicitudConvenio.getNombre_solicitante());
        tbSolicitudServicioConvenio.setApellidoPaternoSolicitante(solicitudConvenio.getApellido_paterno_solicitante());
        tbSolicitudServicioConvenio.setApellidoMaternoSolicitante(solicitudConvenio.getApellido_materno_solicitante());
        tbSolicitudServicioConvenio.setNombreCompletoSolicitante(solicitudConvenio.getNombre_completo_solicitante());
        tbSolicitudServicioConvenio.setDireccionSolicitante(solicitudConvenio.getDireccion_solicitante());
        tbSolicitudServicioConvenio.setEmailSolicitante(solicitudConvenio.getEmail_solicitante());
        tbSolicitudServicioConvenio.setTelefonoCelularSolicitante(solicitudConvenio.getTelefono_celular_solicitante());
        
        tbSolicitudServicioConvenio.setIdTipoDocumentoRepresentanteT(solicitudConvenio.getId_tipo_documento_representante_t());        
        tbSolicitudServicioConvenio.setIdRepresentante(solicitudConvenio.getId_representante());
        tbSolicitudServicioConvenio.setDigitoVerificadorRepresentante(solicitudConvenio.getDigito_verificador_representante());
        tbSolicitudServicioConvenio.setNombreRepresentante(solicitudConvenio.getNombre_representante());
        tbSolicitudServicioConvenio.setApellidoPaternoRepresentante(solicitudConvenio.getApellido_paterno_representante());
        tbSolicitudServicioConvenio.setApellidoMaternoRepresentante(solicitudConvenio.getApellido_materno_representante());
        tbSolicitudServicioConvenio.setNombreCompletoRepresentante(solicitudConvenio.getNombre_completo_representante());
        tbSolicitudServicioConvenio.setDireccionRepresentante(solicitudConvenio.getDireccion_representante());
        tbSolicitudServicioConvenio.setEmailRepresentante(solicitudConvenio.getEmail_representante());
        tbSolicitudServicioConvenio.setTelefonoCelularRepresentante(solicitudConvenio.getTelefono_celular_representante());        
        
        tbSolicitudServicioConvenio.setIdTipoConvenioT(solicitudConvenio.getId_tipo_convenio_t());
        tbSolicitudServicioConvenio.setIdTipoFiliacionT(solicitudConvenio.getId_tipo_filiacion_t());
        tbSolicitudServicioConvenio.setFiliacionOtro(solicitudConvenio.getFiliacion_otro());
        tbSolicitudServicioConvenio.setIdCorrCategoria(solicitudConvenio.getId_corr_categoria());
        tbSolicitudServicioConvenio.setTam(solicitudConvenio.getTam());
        tbSolicitudServicioConvenio.setTasa(solicitudConvenio.getTasa());
        tbSolicitudServicioConvenio.setIdCorrConvenioAnterior(solicitudConvenio.getId_corr_convenio_anterior());
        tbSolicitudServicioConvenio.setMontoConvenioAnterior(solicitudConvenio.getMonto_convenio_anterior());
        tbSolicitudServicioConvenio.setNumRecibos(solicitudConvenio.getNum_recibos());
        tbSolicitudServicioConvenio.setMontoTotalRecibos(solicitudConvenio.getMonto_total_recibos());
        tbSolicitudServicioConvenio.setMinCuotaInicial(solicitudConvenio.getMin_cuota_inicial());
        tbSolicitudServicioConvenio.setMaxNumCuotas(solicitudConvenio.getMax_num_cuotas());        
        tbSolicitudServicioConvenio.setMontoCuotaInicial(solicitudConvenio.getMonto_cuota_inicial());
        tbSolicitudServicioConvenio.setMontoSaldo(solicitudConvenio.getMonto_saldo());        
        tbSolicitudServicioConvenio.setNumCuotas(solicitudConvenio.getNum_cuotas());
        tbSolicitudServicioConvenio.setMontoCuota(solicitudConvenio.getMonto_cuota());
        tbSolicitudServicioConvenio.setMontoCuotaFija(solicitudConvenio.getMonto_cuota_fija());        
        tbSolicitudServicioConvenio.setNumDocumentosAdjuntos(solicitudConvenio.getNum_documentos_adjuntos());
        tbSolicitudServicioConvenio.setFlagSuministroTieneDescuadreCc(solicitudConvenio.getFlag_suministro_tiene_descuadre_cc());
        tbSolicitudServicioConvenio.setObservacion(solicitudConvenio.getObservacion());        
        tbSolicitudServicioConvenio.setFlagAceptaNotificadoEmail(solicitudConvenio.getFlag_acepta_notificado_email());        
//        tbSolicitudServicioConvenio.setFlagSolicitaFacilidadesPago(solicitudConvenio.getFlag_solicita_facilidades_pago());        
        tbSolicitudServicioConvenio.setTokenConfirmacion(solicitudConvenio.getToken_confirmacion());
        tbSolicitudServicioConvenio.setFlagConfirmado(solicitudConvenio.getFlag_confirmado());
        tbSolicitudServicioConvenio.setTbSuministro(tbSolicitudServicio.getTbSuministro());
        tbSolicitudServicioConvenio.setTbSolicitudServicio(tbSolicitudServicio);                
        s.persist(tbSolicitudServicioConvenio);
        s.flush();
        //DOCUMENTOS ADJTUNTOS        
        List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos = solicitudConvenio.getListaDocumentosAdjuntos();        
        for (DatosDocumentosAdjuntos datosDocumentosAdjuntos : listaDocumentosAdjuntos) {                        
            TbSolicitudServicioConvenioDocumentosAdjuntos tbSolicitudServicioConvenioDocumentosAdjuntos = new TbSolicitudServicioConvenioDocumentosAdjuntos();
            Long numDocumentoAdjunto = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioConvenioDocumentosAdjuntos", "numDocumentoAdjunto");
            tbSolicitudServicioConvenioDocumentosAdjuntos.setNumDocumentoAdjunto(numDocumentoAdjunto);
            tbSolicitudServicioConvenioDocumentosAdjuntos.setTbSolicitudServicioConvenio(tbSolicitudServicioConvenio);
            tbSolicitudServicioConvenioDocumentosAdjuntos.setTbSolicitudServicio(tbSolicitudServicio);
            tbSolicitudServicioConvenioDocumentosAdjuntos.setTbSuministro(tbSolicitudServicio.getTbSuministro());
            tbSolicitudServicioConvenioDocumentosAdjuntos.setIdTipoDocumentoAdjuntoT(datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT());
            tbSolicitudServicioConvenioDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(), datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT()));
            tbSolicitudServicioConvenioDocumentosAdjuntos.setUrl(datosDocumentosAdjuntos.getUrl());        
            tbSolicitudServicioConvenioDocumentosAdjuntos.setNombreArchivo(datosDocumentosAdjuntos.getNombreArchivo());
            tbSolicitudServicioConvenioDocumentosAdjuntos.setContentType(datosDocumentosAdjuntos.getContentType());
            tbSolicitudServicioConvenioDocumentosAdjuntos.setExtension(datosDocumentosAdjuntos.getExtension());
            s.persist(tbSolicitudServicioConvenioDocumentosAdjuntos);
            s.flush();
        }
        
        List<Long> listaRecibos = solicitudConvenio.getListaRecibos();
        for (Long idRecibo : listaRecibos) {
            TbSolicitudServicioConvenioRecibos tbSolicitudServicioConvenioRecibos = new TbSolicitudServicioConvenioRecibos();
            Long numRecibo = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioConvenioRecibos", "numRecibo");
            tbSolicitudServicioConvenioRecibos.setNumRecibo(numRecibo);
            tbSolicitudServicioConvenioRecibos.setTbSolicitudServicioConvenio(tbSolicitudServicioConvenio);
            tbSolicitudServicioConvenioRecibos.setTbSolicitudServicio(tbSolicitudServicio);
            tbSolicitudServicioConvenioRecibos.setTbSuministro(tbSolicitudServicio.getTbSuministro());
            TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.get(TbReciboFacturacion.class, idRecibo);            
            tbSolicitudServicioConvenioRecibos.setIdTipoReciboT(Parametro.idTipoReciboSolicitudConvenioT_RECIBO_FACTURACION.getVal());
            tbSolicitudServicioConvenioRecibos.setDesTipoReciboT(Parametro.idTipoReciboSolicitudConvenioT_RECIBO_FACTURACION.getDescripcion());
            tbSolicitudServicioConvenioRecibos.setIdCorrRecibo(idRecibo);
            String codigoRecibo = (tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion());
            tbSolicitudServicioConvenioRecibos.setCodigoRecibo(codigoRecibo);
            tbSolicitudServicioConvenioRecibos.setIdEstadoReciboT(String.valueOf(tbReciboFacturacion.getIdEstadoReciboT()));
            tbSolicitudServicioConvenioRecibos.setDesEstadoReciboT(Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT()).getDescripcion());
            tbSolicitudServicioConvenioRecibos.setFechaEmision(tbReciboFacturacion.getFechaEmision());
            tbSolicitudServicioConvenioRecibos.setAnioFacturacion(tbReciboFacturacion.getAnioFacturacion());
            tbSolicitudServicioConvenioRecibos.setMesFacturacion(tbReciboFacturacion.getMesFacturacion());
            tbSolicitudServicioConvenioRecibos.setMonto(tbReciboFacturacion.getTotalPendiente());
            tbSolicitudServicioConvenioRecibos.setVolumen(tbReciboFacturacion.getVolumenAgua());
            s.persist(tbSolicitudServicioConvenioRecibos);
            s.flush();
        }
    }
    
    private void registrarSolicitudReclamo(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbSolicitudServicioReclamo tbSolicitudServicioReclamo = objetoRegistrarSolicitudServicio.getTbSolicitudServicioReclamo();        
        Long numSolicitudServicioReclamo = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioReclamo", "numSolicitudServicioReclamo");
        tbSolicitudServicioReclamo.setNumSolicitudServicioReclamo(numSolicitudServicioReclamo);
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        tbSolicitudServicioReclamo.setTbSolicitudServicio(tbSolicitudServicio);
        s.persist(tbSolicitudServicioReclamo);
        s.flush();
        Collection<TbSolicitudServicioReclamoDocumentosAdjuntos> tbSolicitudServicioReclamoDocumentosAdjuntosCollection = objetoRegistrarSolicitudServicio.getTbSolicitudServicioReclamoDocumentosAdjuntosCollection();
        for (TbSolicitudServicioReclamoDocumentosAdjuntos tbSolicitudServicioReclamoDocumentosAdjuntos : tbSolicitudServicioReclamoDocumentosAdjuntosCollection) {
            Long numDocumentoAdjunto = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioReclamoDocumentosAdjuntos", "numDocumentoAdjunto");
            tbSolicitudServicioReclamoDocumentosAdjuntos.setNumDocumentoAdjunto(numDocumentoAdjunto);
            tbSolicitudServicioReclamoDocumentosAdjuntos.setTbSolicitudServicioReclamo(tbSolicitudServicioReclamo);
            tbSolicitudServicioReclamoDocumentosAdjuntos.setTbSolicitudServicio(tbSolicitudServicio);
            s.persist(tbSolicitudServicioReclamoDocumentosAdjuntos);
            s.flush();
        }
        Collection<TbSolicitudServicioReclamoRecibos> tbSolicitudServicioReclamoRecibosCollection = objetoRegistrarSolicitudServicio.getTbSolicitudServicioReclamoRecibosCollection();
        for (TbSolicitudServicioReclamoRecibos tbSolicitudServicioReclamoRecibos : tbSolicitudServicioReclamoRecibosCollection) {
            Long numRecibo = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioReclamoRecibos", "numRecibo");
            tbSolicitudServicioReclamoRecibos.setNumRecibo(numRecibo);
            tbSolicitudServicioReclamoRecibos.setTbSolicitudServicioReclamo(tbSolicitudServicioReclamo);
            tbSolicitudServicioReclamoRecibos.setTbSolicitudServicio(tbSolicitudServicio);
            s.persist(tbSolicitudServicioReclamoRecibos);
            s.flush();
        }
    }
   
    private void registrarSolicitudFactibilidad(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad = objetoRegistrarSolicitudServicio.getTbSolicitudServicioFactibilidad();                
        Long numSolicitudServicioFactibilidad = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioFactibilidad", "numSolicitudServicioFactibilidad");
        tbSolicitudServicioFactibilidad.setNumSolicitudServicioFactibilidad(numSolicitudServicioFactibilidad);
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        tbSolicitudServicioFactibilidad.setTbSolicitudServicio(tbSolicitudServicio);        
        s.persist(tbSolicitudServicioFactibilidad);
        s.flush();
        
        Collection<TbSolicitudServicioFactibilidadDocumentosAdjuntos> tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection = objetoRegistrarSolicitudServicio.getTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection();
        for (TbSolicitudServicioFactibilidadDocumentosAdjuntos tbSolicitudServicioFactibilidadDocumentosAdjuntos : tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection) {
            Long numDocumentoAdjunto = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioFactibilidadDocumentosAdjuntos", "numDocumentoAdjunto");
            tbSolicitudServicioFactibilidadDocumentosAdjuntos.setNumDocumentoAdjunto(numDocumentoAdjunto);
            tbSolicitudServicioFactibilidadDocumentosAdjuntos.setTbSolicitudServicioFactibilidad(tbSolicitudServicioFactibilidad);
            tbSolicitudServicioFactibilidadDocumentosAdjuntos.setTbSolicitudServicio(tbSolicitudServicio);
            s.persist(tbSolicitudServicioFactibilidadDocumentosAdjuntos);
            s.flush();
        }
        /*Collection<TbSolicitudServicioFactibilidadRecibos> tbSolicitudServicioFactibilidadRecibosCollection = objetoRegistrarSolicitudServicio.getTbSolicitudServicioFactibilidadRecibosCollection();
        for (TbSolicitudServicioFactibilidadRecibos tbSolicitudServicioFactibilidadRecibos : tbSolicitudServicioFactibilidadRecibosCollection) {
            tbSolicitudServicioFactibilidadRecibos.setTbSolicitudServicioFactibilidad(tbSolicitudServicioFactibilidad);
            tbSolicitudServicioFactibilidadRecibos.setTbSolicitudServicio(tbSolicitudServicio);
            s.persist(tbSolicitudServicioFactibilidadRecibos);
            s.flush();
        }*/
    }
    
    private void registrarSolicitudImpugnacion(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion = objetoRegistrarSolicitudServicio.getTbSolicitudServicioImpugnacion();        
        Long numSolicitudServicioImpugnacion = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioImpugnacion", "numSolicitudServicioImpugnacion");
        tbSolicitudServicioImpugnacion.setNumSolicitudServicioImpugnacion(numSolicitudServicioImpugnacion);
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        tbSolicitudServicioImpugnacion.setTbSolicitudServicio(tbSolicitudServicio);
        s.persist(tbSolicitudServicioImpugnacion);
        s.flush();
        Collection<TbSolicitudServicioImpugnacionDocumentosAdjuntos> tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection = objetoRegistrarSolicitudServicio.getTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection();
        for (TbSolicitudServicioImpugnacionDocumentosAdjuntos tbSolicitudServicioImpugnacionDocumentosAdjuntos : tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection) {
            Long numDocumentoAdjunto = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioImpugnacionDocumentosAdjuntos", "numDocumentoAdjunto");
            tbSolicitudServicioImpugnacionDocumentosAdjuntos.setNumDocumentoAdjunto(numDocumentoAdjunto);
            tbSolicitudServicioImpugnacionDocumentosAdjuntos.setTbSolicitudServicioImpugnacion(tbSolicitudServicioImpugnacion);
            tbSolicitudServicioImpugnacionDocumentosAdjuntos.setTbSolicitudServicio(tbSolicitudServicio);
            s.persist(tbSolicitudServicioImpugnacionDocumentosAdjuntos);
            s.flush();
        }       
        Collection<TbSolicitudServicioImpugnacionRecibos> tbSolicitudServicioImpugnacionRecibosCollection = objetoRegistrarSolicitudServicio.getTbSolicitudServicioImpugnacionRecibosCollection();
        for (TbSolicitudServicioImpugnacionRecibos tbSolicitudServicioImpugnacionRecibos : tbSolicitudServicioImpugnacionRecibosCollection) {
            Long numRecibo = Funciones.getSiguienteCorrelativoTabla(s, "TbSolicitudServicioImpugnacionRecibos", "numRecibo");
            tbSolicitudServicioImpugnacionRecibos.setNumRecibo(numRecibo);
            tbSolicitudServicioImpugnacionRecibos.setTbSolicitudServicioImpugnacion(tbSolicitudServicioImpugnacion);
            tbSolicitudServicioImpugnacionRecibos.setTbSolicitudServicio(tbSolicitudServicio);
            s.persist(tbSolicitudServicioImpugnacionRecibos);
            s.flush();
        }
    }

    private void actualizarObservacionSolicitudServiciosParticulares(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        if (objetoRegistrarSolicitudServicio.isSolicitaRecuperoConsumoIndebido()) actualizarObservacionSolicitudRecuperoConsumoIndebido(s, objetoRegistrarSolicitudServicio);        
        if (objetoRegistrarSolicitudServicio.isSolicitaConsumoAguaNoFacturado()) actualizarObservacionSolicitudRecuperoConsumoIndebido(s, objetoRegistrarSolicitudServicio);        
    }

    private void registrarCargosSuministroSolicitudServiciosParticulares(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        if (objetoRegistrarSolicitudServicio.isSolicitaConsumoAguaNoFacturado()) {
            SolicitudRecuperoConsumoIndebido solicitudRecupero = objetoRegistrarSolicitudServicio.getSolicitudRecupero();
            if(solicitudRecupero != null){
                if (Parametro.IdModalidadPagoRecupero_CARG_PROX_FACT.compare(solicitudRecupero.getIdModalidadPagoT())) {
                    registrarCargosSuministroDesdeServicios(s, objetoRegistrarSolicitudServicio);
                }
            }
        } else if (objetoRegistrarSolicitudServicio.isSolicitaReaperturaProxMes()) {
            //EL CARGO DE REAPERTURA PROX. MES SERÁ EFECTUADA AL MOMENTO DE PROCESAR EL ARCHIVO DE CARGA DE TRABAJO
//            registrarCargosSuministroDesdeServicios(s, objetoRegistrarSolicitudServicio);
        }
    }

    private void registrarCargosSuministroDesdeServicios(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        List<TbCargosSuministro> tbCargosSuministroDesdeServicios = getTbCargosSuministroDesdeServicios(s, objetoRegistrarSolicitudServicio);
        for (TbCargosSuministro tbCargosSuministro : tbCargosSuministroDesdeServicios) {
            s.persist(tbCargosSuministro);
        }
        s.flush();
    }

    private List<TbCargosSuministro> getTbCargosSuministroDesdeServicios(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
        List<TbCargosSuministro> listaCargosSuministros = new ArrayList<TbCargosSuministro>(tbSolicitudServiciosSolicitadoses.size());
        TbPeriodo tbPeriodo = tbPeriodoFacadeLocal.buscarPeriodoActual(s);
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
//            TbServicio tbServicio = tbServicioFacadeLocal.find(s, tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio());
//            tbSolicitudServiciosSolicitados.setTbServicio(tbServicio);            
            if (objetoRegistrarSolicitudServicio.isSolicitaReaperturaProxMes()) {
                if (tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio().intValue() == Parametro.SERVICIO_REAPERTURA_CARGAR_PROXIMO_MES.getInt()) {
                    TbServicio reemplazo = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt());
                    tbSolicitudServiciosSolicitados.setPrecio(reemplazo.getPrecio());
                }
                if (tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio().intValue() == Parametro.SERVICIO_ReaperturaConexAguaPotableConcepCargarFacturacion.getInt()) {
                    TbServicio reemplazo = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt());
                    tbSolicitudServiciosSolicitados.setPrecio(reemplazo.getPrecio());
                }
                if (tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio().intValue() == Parametro.SERVICIO_REAPERTURA_DRASTICA_CARGAR_PROXIMO_MES.getInt()) {
                    TbServicio reemplazo = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt());
                    tbSolicitudServiciosSolicitados.setPrecio(reemplazo.getPrecio());
                }
                if (tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio().intValue() == Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaConcepCargarFacturacion.getInt()) {
                    TbServicio reemplazo = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt());
                    tbSolicitudServiciosSolicitados.setPrecio(reemplazo.getPrecio());
                }
            }
            TbCargosSuministro tbCargoSuministroDesdeServicio = getTbCargoSuministroDesdeServicio(tbPeriodo, tbSolicitudServiciosSolicitados);
            listaCargosSuministros.add(tbCargoSuministroDesdeServicio);
        }
        return listaCargosSuministros;
    }

    private TbCargosSuministro getTbCargoSuministroDesdeServicio(TbPeriodo tbPeriodo, TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados) {
        String dniUsuario = servicioUsuario.getDniUsuario();
        BigDecimal monto = tbSolicitudServiciosSolicitados.getPrecio().multiply(BigDecimal.valueOf(tbSolicitudServiciosSolicitados.getCantidad()));
        TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK = tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK();
        TbCargosSuministro tbCargosSuministro = new TbCargosSuministro();
        tbCargosSuministro.setFechaRegistro(Calendar.getInstance().getTime());
        tbCargosSuministro.setIdPeriodoAnio(tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio());
        tbCargosSuministro.setIdPeriodoMes(tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
        tbCargosSuministro.setIdUsuarioRegistro(dniUsuario);
        tbCargosSuministro.setMonto(monto);
        tbCargosSuministro.setTbConceptos(tbSolicitudServiciosSolicitados.getTbServicio().getTbConceptos());
        tbCargosSuministro.setTbSuministro(tbSolicitudServiciosSolicitados.getTbSolicitudServicio().getTbSuministro());
        tbCargosSuministro.setTbCompraVales(null);
        tbCargosSuministro.setNumServicio(tbSolicitudServiciosSolicitadosPK.getNumServicio());
        tbCargosSuministro.setNumSolicitud(tbSolicitudServiciosSolicitadosPK.getNumSolicitud());
        tbCargosSuministro.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_POR_FACTURAR.getVal());
        return tbCargosSuministro;
    }

    private void registrarDatosAdjuntosSolicitud_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ParseException {
        List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos = objetoRegistrarSolicitudServicio.getListaDocumentosAdjuntos();
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        if (listaDocumentosAdjuntos != null && !listaDocumentosAdjuntos.isEmpty()) {
            for (DatosAdjuntosSolicitud da : listaDocumentosAdjuntos) {
                String sfecha = da.getFecha();
                Date fechaDoc = (sfecha == null || sfecha.trim().isEmpty()) ? null : new Fecha(sfecha).getDate();
                TbSolicitudDocumentosAdjuntos tbda = new TbSolicitudDocumentosAdjuntos();
                tbda.setFecha(fechaDoc);
                tbda.setLugar(da.getLugar());
                tbda.setNumeroDocumento(da.getNumero());
                tbda.setFlagRecibido(da.getFlagRecibido());
                tbda.setIdSolicitudTipoDocumentoT(da.getIdDato());
                tbda.setTbSolicitudServicio(tbSolicitudServicio);
                tbda.setEspecifiqueDato(da.getEspecifiqueDato());
                s.persist(tbda);
                s.flush();
            }
        }
    }

    private void registrarSolicitudServiciosSolicitados_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws ParseException {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            tbSolicitudServiciosSolicitados.setTbSolicitudServicio(tbSolicitudServicio);
            tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_DENUNCIA_ROBO_MEDIDOR_AGUA.getInt()) {//REGISTRAR MEDIDORES ROBADOS
                TbMedidoresRobados tbMedidorRobado = objetoRegistrarSolicitudServicio.getTbMedidorRobado();
                tbMedidorRobado.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
                s.persist(tbMedidorRobado);
                s.flush();
            }
            s.persist(tbSolicitudServiciosSolicitados);
            s.flush();
        }
    }
    private void regularizarProgramaCorteSuministro(Session s, TbSuministro suministro) {
        if (suministro != null) {
            TbProgramaCorteDetalle tbProgramaCorteDetalle = tbProgramaCorteDetalleFacadeLocal.obtenerUltimoProgramaCorteSuministro(s, suministro);
            if (tbProgramaCorteDetalle != null && tbProgramaCorteDetalle.getFechaEjecucion() != null) {
                tbProgramaCorteDetalle.setFlagRegularizar(Boolean.TRUE);
                s.update(tbProgramaCorteDetalle);
                s.flush();
            }
        }
    }
    private void registrarAccionReaperturaProxMes_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
        TbSuministro tbSuministro = objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getTbSuministro();
        boolean isReaperturaProxMes =Boolean.TRUE;
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaConexAguaPotableConcepCargarFacturacion.getInt()) {// SOLICITA REAPERTURA SIMPLE PARA EL PRÓXIMO MES
                registrarAccionReapertura_SS(s, objetoRegistrarSolicitudServicio,Parametro.IdTipoAccion_ReaperturaSimpleActivos.getInt(), isReaperturaProxMes);
                objetoRegistrarSolicitudServicio.setSolicitaCorteYOReapertura(Boolean.TRUE);
                if(tbSuministro != null) regularizarProgramaCorteSuministro(s, tbSuministro);                
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaConcepCargarFacturacion.getInt()) {// SOLICITA REAPERTURA DRÁSTICA PARA EL PRÓXIMO MES
                registrarAccionReapertura_SS(s, objetoRegistrarSolicitudServicio,Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt(), isReaperturaProxMes);
                objetoRegistrarSolicitudServicio.setSolicitaCorteYOReapertura(Boolean.TRUE);
                if(tbSuministro != null) regularizarProgramaCorteSuministro(s, tbSuministro);                
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaDesagueConcepCargarFacturacion.getInt()) {// SOLICITA REAPERTURA DESAGUE PARA EL PRÓXIMO MES
                registrarAccionReapertura_SS(s, objetoRegistrarSolicitudServicio,Parametro.IdTipoAccion_ReaperturaDesague.getInt(), isReaperturaProxMes);
                objetoRegistrarSolicitudServicio.setSolicitaCorteYOReapertura(Boolean.TRUE);
                if(tbSuministro != null) regularizarProgramaCorteSuministro(s, tbSuministro);                
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaCortesEspecialesCargarFacturacion.getInt()) {// SOLICITA REAPERTURA CORTES ESPECIALES PARA EL PRÓXIMO MES
                registrarAccionReapertura_SS(s, objetoRegistrarSolicitudServicio,Parametro.IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacion.getInt(), isReaperturaProxMes);
                objetoRegistrarSolicitudServicio.setSolicitaCorteYOReapertura(Boolean.TRUE);
                if(tbSuministro != null) regularizarProgramaCorteSuministro(s, tbSuministro);                
            }
        }
    }
    private void registrarAccionCorteProxMes_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception {
       List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
        TbSuministro tbSuministro = objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getTbSuministro();
        boolean isCorteProxMes =Boolean.TRUE;
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_CierreConexionAguaPotableConcepCargarFacturacion.getInt()) {// SOLICITA REAPERTURA SIMPLE PARA EL PRÓXIMO MES
                registrarAccionCorte_SS(s, objetoRegistrarSolicitudServicio,Parametro.IdTipoAccion_CierreSimpleActivos.getInt(), isCorteProxMes);
                objetoRegistrarSolicitudServicio.setSolicitaCorteYOReapertura(Boolean.TRUE);
                if(tbSuministro != null) regularizarProgramaCorteSuministro(s, tbSuministro);                
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_CierreObturcionConexionDesagueConcepCargarFacturacion.getInt()) {// SOLICITA REAPERTURA DRÁSTICA PARA EL PRÓXIMO MES
                registrarAccionCorte_SS(s, objetoRegistrarSolicitudServicio,Parametro.IdTipoAccion_CierreDesague.getInt(), isCorteProxMes);
                objetoRegistrarSolicitudServicio.setSolicitaCorteYOReapertura(Boolean.TRUE);
                if(tbSuministro != null) regularizarProgramaCorteSuministro(s, tbSuministro);                
            }
        } 
    }
    
    private void registrarAccionReaperturaCorteIndebido_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws Exception {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
        boolean isReaperturaProxMes =Boolean.FALSE;
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_REAPERTURA_CORTE_SIMPLE_INDEBIDO.getInt()) registrarAccionReapertura_SS(s, objetoRegistrarSolicitudServicio,Parametro.IdTipoAccion_ReaperturaSimpleActivos.getInt(), isReaperturaProxMes);            
        }
    }

    private void registrarAccionReapertura_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio, int idTipoAccion, boolean isReaperturaProxMes) throws Exception {
        TbSuministro tbSuministro = objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getTbSuministro();
        if (tbSuministro != null) {
            List<TableBeanBinding_ImpedimentosPermanentesSuministro> lista = this.consultaCASDAOLocal.getListaImpedimentosPermanentesSuministro(s, tbSuministro.getNumInscripcion());
            if (lista != null && !lista.isEmpty()) {
                String relacionImpedimento = "";
                for (TableBeanBinding_ImpedimentosPermanentesSuministro temp : lista) {
                    relacionImpedimento += temp.getImpedimento() + ", ";
                }
                throw new ExceptionAdministrarSolicitudes("EL SUMINISTRO TIENE IMPEDIMENTO(S) PERMANENTE(S): \"" + relacionImpedimento.substring(0, relacionImpedimento.lastIndexOf(", ")) + "\"");
            }
            TbPeriodo tbPeriodo = this.tbPeriodoFacadeLocal.buscarPeriodoActual(s);
            TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = this.consultaCASDAOLocal.getTipoAccionBySistemaIndividuales(s, Parametro.IdAreaCas_Cobranza.getInt(), idTipoAccion);
            Parametro parametro = Parametro.getTipoAccionCorteReaperturaLevantamiento(String.valueOf(idTipoAccion));
            String idTipoServiceT = null;
            if(parametro != null){
                TbAccion tbAccionCorteAnteriorReapertura = null;
                switch(parametro){
                    case IdTipoAccion_ReaperturaSimpleActivos:
                        
                        tbAccionCorteAnteriorReapertura = s.createQuery(
                        	    "FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion = :numInscripcion " +
                        	    "AND t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion = :codTipoAccion " +
                        	    "ORDER BY t.idAccion DESC", TbAccion.class)
                        	    .setParameter("numInscripcion", tbSuministro.getNumInscripcion())
                        	    .setParameter("codTipoAccion", Parametro.IdTipoAccion_CierreSimpleActivos.getInt())
                        	    .setMaxResults(1)
                                .uniqueResultOptional()
                        		.orElse(null);
                        
                        break;
                    case IdTipoAccion_ReaperturaMedioMetroTuberia:
                        tbAccionCorteAnteriorReapertura = s.createQuery("FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion=? "
                                + "and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion=? order by t.idAccion desc", TbAccion.class)
                                .setParameter(1, tbSuministro.getNumInscripcion())
                                .setParameter(2, Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt())
                                .setMaxResults(1)
                                .uniqueResultOptional()
                        		.orElse(null);
                        
                        
                        break;
                    case IdTipoAccion_ReaperturaDesague:
                        
                        
                        tbAccionCorteAnteriorReapertura = s.createQuery("FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion=? "
                                + "and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion=? order by t.idAccion desc", TbAccion.class)
                                .setParameter(1, tbSuministro.getNumInscripcion())
                                .setParameter(2, Parametro.IdTipoAccion_CierreDesague.getInt())
                                .setMaxResults(1)
                                .uniqueResultOptional()
                        		.orElse(null);
                        
                        break;
                    case IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacion:
                        
                        tbAccionCorteAnteriorReapertura = s.createQuery("FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion=? "
                                + "and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion=? order by t.idAccion desc", TbAccion.class)
                                .setParameter(1, tbSuministro.getNumInscripcion())
                                .setParameter(2, Parametro.IdTipoAccion_CierreAguaPotableConElementoDeObturacion.getInt())
                                .setMaxResults(1)
                                .uniqueResultOptional()
                        		.orElse(null);
                        
                        
                        break;
                }
                if(tbAccionCorteAnteriorReapertura != null){
                    idTipoServiceT = tbAccionCorteAnteriorReapertura.getIdTipoServiceT();
                }
            }
            if(idTipoServiceT == null){
                idTipoServiceT =Parametro.IdTipoServiceT_CONTRATISTA.getVal();
            }
            TbAccion tbAccion = new TbAccion();
            tbAccion.setFechaRegistro(Calendar.getInstance().getTime());
            tbAccion.setIdProvincia(tbSuministro.getIdProvincia());
            tbAccion.setIdDistrito(tbSuministro.getIdDistrito());
            tbAccion.setIdCiclo(tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
            tbAccion.setIdUsuario(this.servicioUsuario.getDniUsuario());
            tbAccion.setObservacion("REAPERTURA POR SOLICITUD (SC)");
            tbAccion.setIdPeriodoAnio(tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio());
            tbAccion.setIdPeriodoMes(tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
            tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
            tbAccion.setFlagAnulada(Boolean.FALSE);
            tbAccion.setCantidad(1);
            tbAccion.setFlagPorOcurrencia(Boolean.FALSE);
            tbAccion.setIdTipoServiceT(idTipoServiceT);
            if(isReaperturaProxMes) tbAccion.setFlagConCargo(Boolean.TRUE);
            else tbAccion.setFlagConCargo(Boolean.FALSE);            
            s.persist(tbAccion);
            s.flush();

            TbAccionCliente tbAccionCliente = new TbAccionCliente();
            tbAccionCliente.setTbSuministro(tbSuministro);
            tbAccionCliente.setDireccion(tbSuministro.getDireccionPredio());
            tbAccionCliente.setNombreCliente(tbSuministro.getNombreTitularSuministro());
            tbAccionCliente.setIdMedidor(tbMedidorFacadeLocal.buscarMedidorAsignadoSuministro(s, tbSuministro.getNumInscripcion()));
            tbAccionCliente.setNumSolicitud(objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getNumSolicitud());
            tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
            tbAccionCliente.setTbAccion(tbAccion);
            s.persist(tbAccionCliente);
            s.flush();
        }

    }
    
    private void registrarAccionCorte_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio, int idTipoAccion, boolean isCorteProxMes) throws Exception {
        TbSuministro tbSuministro = objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getTbSuministro();
        if (tbSuministro != null) {
            List<TableBeanBinding_ImpedimentosPermanentesSuministro> lista = this.consultaCASDAOLocal.getListaImpedimentosPermanentesSuministro(s, tbSuministro.getNumInscripcion());
            if (lista != null && !lista.isEmpty()) {
                String relacionImpedimento = "";
                for (TableBeanBinding_ImpedimentosPermanentesSuministro temp : lista) {
                    relacionImpedimento += temp.getImpedimento() + ", ";
                }
                throw new ExceptionAdministrarSolicitudes("EL SUMINISTRO TIENE IMPEDIMENTO(S) PERMANENTE(S): \"" + relacionImpedimento.substring(0, relacionImpedimento.lastIndexOf(", ")) + "\"");
            }
            TbPeriodo tbPeriodo = this.tbPeriodoFacadeLocal.buscarPeriodoActual(s);
            TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = this.consultaCASDAOLocal.getTipoAccionBySistemaIndividuales(s, Parametro.IdAreaCas_Cobranza.getInt(), idTipoAccion);
//            Parametro parametro = Parametro.getTipoAccionCorteReaperturaLevantamiento(String.valueOf(idTipoAccion));
            String idTipoServiceT = null;
            /*if(parametro != null){
                TbAccion tbAccionCorteAnteriorReapertura = null;
                switch(parametro){
                    case IdTipoAccion_ReaperturaSimpleActivos:
                        tbAccionCorteAnteriorReapertura = (TbAccion)s.createQuery("FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion=? "
                                + "and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion=? order by t.idAccion desc")
                                .setLong(0, tbSuministro.getNumInscripcion())
                                .setInteger(1, Parametro.IdTipoAccion_CierreSimpleActivos.getInt())
                                .setMaxResults(1)
                                .uniqueResult();
                        break;
                    case IdTipoAccion_ReaperturaMedioMetroTuberia:
                        tbAccionCorteAnteriorReapertura = (TbAccion)s.createQuery("FROM TbAccion t WHERE t.tbAccionCliente.tbSuministro.numInscripcion=? "
                                + "and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion=? order by t.idAccion desc")
                                .setLong(0, tbSuministro.getNumInscripcion())
                                .setInteger(1, Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt())
                                .setMaxResults(1)
                                .uniqueResult();
                        
                        break;
                }
                if(tbAccionCorteAnteriorReapertura != null){
                    idTipoServiceT = tbAccionCorteAnteriorReapertura.getIdTipoServiceT();
                }
            }*/
            if(idTipoServiceT == null){
                idTipoServiceT =Parametro.IdTipoServiceT_CONTRATISTA.getVal();
            }
            TbAccion tbAccion = new TbAccion();
            tbAccion.setFechaRegistro(Calendar.getInstance().getTime());
            tbAccion.setIdProvincia(tbSuministro.getIdProvincia());
            tbAccion.setIdDistrito(tbSuministro.getIdDistrito());
            tbAccion.setIdCiclo(tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
            tbAccion.setIdUsuario(this.servicioUsuario.getDniUsuario());
            tbAccion.setObservacion("CORTE POR SOLICITUD (SC)");
            tbAccion.setIdPeriodoAnio(tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio());
            tbAccion.setIdPeriodoMes(tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
            tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
            tbAccion.setFlagAnulada(Boolean.FALSE);
            tbAccion.setCantidad(1);
            tbAccion.setFlagPorOcurrencia(Boolean.FALSE);
            tbAccion.setIdTipoServiceT(idTipoServiceT);
            if(isCorteProxMes) tbAccion.setFlagConCargo(Boolean.TRUE);
            else tbAccion.setFlagConCargo(Boolean.FALSE);            
            s.persist(tbAccion);
            s.flush();

            TbAccionCliente tbAccionCliente = new TbAccionCliente();
            tbAccionCliente.setTbSuministro(tbSuministro);
            tbAccionCliente.setDireccion(tbSuministro.getDireccionPredio());
            tbAccionCliente.setNombreCliente(tbSuministro.getNombreTitularSuministro());
            tbAccionCliente.setIdMedidor(tbMedidorFacadeLocal.buscarMedidorAsignadoSuministro(s, tbSuministro.getNumInscripcion()));
            tbAccionCliente.setNumSolicitud(objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getNumSolicitud());
            tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
            tbAccionCliente.setTbAccion(tbAccion);
            s.persist(tbAccionCliente);
            s.flush();
        }

    }

    private void registrarReciboColateral_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio, TbReciboColateral tbReciboColateral) {
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        if (tbReciboColateral != null) {
            String siguienteCodReciboColateral = getSiguienteCodReciboColateral(s,tbReciboColateral.getReccolSerie());
            tbReciboColateral.setTbSolicitudServicio(tbSolicitudServicio);
            tbReciboColateral.setReccolCodigo(siguienteCodReciboColateral);
            s.persist(tbReciboColateral);
            s.flush();
        }
    }

    private void registrarCompraVales_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio, TbCompraVales tbCompraVales, TbReciboColateral tbReciboColateral) {
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        if (tbCompraVales != null) {
            tbCompraVales.setTbSolicitudServicio(tbSolicitudServicio);
            if (tbReciboColateral != null) tbCompraVales.setColateralNumero(tbReciboColateral.getReccolCodigo());           
            s.persist(tbCompraVales);
            s.flush();
        }
    }

    private void actualizarContratoSuministroPendiente_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        if (objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getTbOficioRpta() != null) {
            TbOficioRpta oficioRpta = objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getTbOficioRpta();
            TbContratoSuministroPendiente tbContratoSuministroPendiente = s.createNamedQuery("TbContratoSuministroPendiente.findByIdCorrNumContratoPendiente", TbContratoSuministroPendiente.class)
            		.setParameter("idCorrNumContratoPendiente", oficioRpta.getIdCorrNumContratoPendiente())
            		.uniqueResultOptional()
            		.orElse(null);
            
            
            tbContratoSuministroPendiente.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            tbContratoSuministroPendiente.setIdTipoServicioT(tbSolicitudServicio.getIdTipoServicioT());
            s.update(tbContratoSuministroPendiente);
            s.flush();
        }
    }

    private void registrarCuentaCorrienteAsientos_SS(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio, TbReciboColateral tbReciboColateral) throws Exception {
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
        if (tbReciboColateral != null) {
            if (tbReciboColateral.getNumInscripcion() != null) {
                registrarEmisionRecibo_CuentaCorriente(s, tbReciboColateral);
                s.flush();
            }
            registrarAsientoContableColateral(s, tbReciboColateral, tbSolicitudServiciosSolicitadoses, tbSolicitudServicio);
        }
    }

    public void registrarEmisionRecibo_CuentaCorriente(Session s, TbReciboColateral tbReciboColateral) throws RuntimeException {
        Date now = tbReciboColateral.getFechaEmision();
        long numInscripcion = tbReciboColateral.getNumInscripcion();
        TbCuentaCorrienteDetalle corrienteDetalle_actual = s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1", TbCuentaCorrienteDetalle.class)
        		.setParameter(1, numInscripcion)
        		.setMaxResults(1)
        		.uniqueResultOptional()
        		.orElse(null);

        
        
        if (corrienteDetalle_actual == null) throw new ExceptionComercial("Tabla TbCuentaCorrienteDetalle no presenta N° de inscripcion: " + numInscripcion);        
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(now);
        ccd.setHora(now);
        ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        ccd.setTbReciboColateral(tbReciboColateral);
        ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_FACTURACION_COLATERALES.getInt());
        ccd.setMontoCargo(tbReciboColateral.getTotalPendiente());
        ccd.setMontoAbono(BigDecimal.ZERO);
        ccd.setMontoSaldo(corrienteDetalle_actual.getMontoSaldo().add(ccd.getMontoCargo()).subtract(ccd.getMontoAbono()));
        verlog.debug("REGISTRO DE RECIBO " + tbReciboColateral.toString() + " EN CTA CTE DE SUMINISTRO " + tbReciboColateral.getNumInscripcion());
        s.persist(ccd);
    }

    private void registrarAsientoContableColateral(Session s, TbReciboColateral tbReciboColateral, List<TbSolicitudServiciosSolicitados> listaServiciosSolicitados, TbSolicitudServicio tbSolicitudServicio) throws Exception {
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;
        Integer idProvinciaCancelado = null;
        Integer idDistritoCancelado = null;
        Long numAsientoContableGenerado = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaServiciosSolicitados) {
            TbConceptos tbConceptos = tbSolicitudServiciosSolicitados.getTbServicio().getTbConceptos();
            if (tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio() == Parametro.SERVICIO_VENTA_AGUA_TANCADA.getInt()) {
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), tbSolicitudServiciosSolicitados.getCantidad(), Parametro.idTipoDocumentoSustentoRC_ASIENTOS_CONTABLES.getInt(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion(), Parametro.idMomento_COLATERAL_ASIENTOS_CONTABLES.getInt(), tbSolicitudServiciosSolicitados.getPrecio(), tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito(), tbReciboColateral.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
            } else {
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), new Double("1"), Parametro.idTipoDocumentoSustentoRC_ASIENTOS_CONTABLES.getInt(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion(), Parametro.idMomento_COLATERAL_ASIENTOS_CONTABLES.getInt(), tbSolicitudServiciosSolicitados.getPrecio(), tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito(), tbReciboColateral.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
            }
        }
        // Insertando igv
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_IGV.getInt(), 1, Parametro.idTipoDocumentoSustentoRC_ASIENTOS_CONTABLES.getInt(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion(), Parametro.idMomento_COLATERAL_ASIENTOS_CONTABLES.getInt(), tbReciboColateral.getIgvCalculado(), tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito(), tbReciboColateral.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
        // Insertando redondeo
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, Parametro.idTipoDocumentoSustentoRC_ASIENTOS_CONTABLES.getInt(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion(), Parametro.idMomento_COLATERAL_ASIENTOS_CONTABLES.getInt(), tbReciboColateral.getRedondeo().abs(), tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito(), tbReciboColateral.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);

    }

    @Override
    public String getSiguienteCodReciboColateral(Session s, String serieColateral) throws HibernateException {
        String siguiente = "1";
        synchronized (this) {
            try {
                TbReciboColateral tbReciboColateral = s.createQuery("FROM TbReciboColateral o WHERE o.reccolSerie=? ORDER BY o.reccolCodigo DESC", TbReciboColateral.class)
                		.setParameter(1, serieColateral)
                		.setMaxResults(1)
                		.uniqueResultOptional()
                		.orElse(null);
                if (tbReciboColateral != null) {
                    long reccolCodigo = Long.parseLong(tbReciboColateral.getReccolCodigo());
                    reccolCodigo = reccolCodigo + 1;
                    siguiente = "" + reccolCodigo;
                }
            } catch (HibernateException ex) {
                System.out.println("getSiguienteCodReciboColateral: " + ex.getMessage());
                throw ex;
            } finally {
                String siguienteReccolCodigo = "00000000" + siguiente;
                siguiente = siguienteReccolCodigo.substring(siguienteReccolCodigo.length() - 8);
                return siguiente;
            }
        }
    }

    @Override
    public Boolean buscarSolicitudConFactibilidadPredio(Session s, long num_solicitud) throws RuntimeException {
        Boolean flag = null;
        flag = s.createNativeQuery("select * from solicitudtienefactibilidadconpredio(?)", Boolean.class)
        		.setParameter(1, num_solicitud)
        		.uniqueResultOptional()
        		.orElse(false);
        return flag;
    }

    @Override
    public TbSolicitudClienteRucEstablecimiento buscarTbSolicitudClienteRucEstablecimiento(Session s, Long idSolicitudEstablecimiento) throws RuntimeException {
        return this.tbSolicitudClienteRucEstablecimientoFacadeLocal.find(s, idSolicitudEstablecimiento);
    }

    @Override
    public boolean verificarNumeroSuministroPasarProblemaAReclamo(Session s, Long numSuministro, Integer idProvincia, Integer idDistrito) throws Exception {
        boolean rpta = false;
        try {
            TbSuministro tbSuministro = this.tbSuministroFacadeLocal.find(s, numSuministro);
            if (tbSuministro != null) servicioUsuario.verificarProvDistSeleccionado(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), idProvincia, idDistrito);
            if (tbSuministro != null && !tbSuministro.getHabilitado()) throw new ExceptionComercial("EL SUMINISTRO " + numSuministro + " NO SE ENCUENTRA HABILITADO");            
            rpta = tbSuministro != null;
        } catch (Exception e) {
            verlog.warn("AdministrarSolicitudesDao, verificarNumSuministro-------->" + e.getMessage());
            throw e;
        }
        return rpta;
    }

    @Override
    public void actualizarSolicitud(Session s, TbSolicitudServicio tbSolicitudServicio, TbReciboColateral tbReciboColateral)throws Exception {
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            if (tbReciboColateral != null) {
                List<TbSolicitudServiciosSolicitados> servSolicitados = new ArrayList<TbSolicitudServiciosSolicitados>(tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection());
                s.save(tbReciboColateral);                
                registrarAsientoContableColateral(s, tbReciboColateral, servSolicitados, tbSolicitudServicio);
                if (tbReciboColateral.getNumInscripcion() != null) {
                    registrarEmisionRecibo_CuentaCorriente(s, tbReciboColateral);
                    s.flush();
                }
            }
            s.update(tbSolicitudServicio);
            tx.commit();
        } catch (Exception he) {
            if (tx != null) {
                tx.rollback();
            }
            throw he;
        }
    }

    private void actualizarCargoCorteSuministro(Session s, ObjetoRegistrarSolicitudServicio orss, TbReciboColateral tbReciboColateral) throws Exception {
        TbProgramaCorteDetalle corte;
        TbServicio servicio;
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        List<TbSolicitudServiciosSolicitados> servicios = orss.getTbSolicitudServiciosSolicitadoses();
        for (TbSolicitudServiciosSolicitados serv : servicios) {
            servicio = serv.getTbServicio();
            if (Parametro.SERVICIO_CierreRetiroMedioMetroConexionDomiciliariaAguaPotable.getInt() == servicio.getNumServicio() || Parametro.SERVICIO_CierreConElementoObturacionConexionDomiciliariaAguaPotable.getInt() == servicio.getNumServicio()) {
                if (tbSolicitudServicio.getTbSuministro() != null) {
                    corte = tbProgramaCorteDetalleFacadeLocal.obtenerUltimoProgramaCorteSuministro(s, tbSolicitudServicio.getTbSuministro());
                    if (corte != null && corte.getFechaEjecucion() != null && corte.getIdCorrCargosSuministro() != null) {
                        TbCargosSuministro cargo = administrarTablasDAOLocal.buscarTbCargo(s, corte.getIdCorrCargosSuministro());
                        if (cargo != null && Parametro.IdEstadoCargoSuministro_POR_FACTURAR.compare(cargo.getIdEstadoCargoT())) {
                            cargo.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_EMITIDO_REC.getVal());
                            cargo.setTbReciboColateral(tbReciboColateral);
                            s.update(cargo);
                        }
                    }
                }

            }
        }
    }
    
    @Override
    public TbInformeTecnicoOperacional buscarInformeOperacional(Session s, long num_informe) {
        TbInformeTecnicoOperacional tbInformeOperacional = null;
        try {
        
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbInformeTecnicoOperacional> cq = cb.createQuery(TbInformeTecnicoOperacional.class);
            Root<TbInformeTecnicoOperacional> root = cq.from(TbInformeTecnicoOperacional.class);

            cq.select(root)
              .where(cb.equal(root.get("idCorrInformeTec"), num_informe));

            tbInformeOperacional = s.createQuery(cq).uniqueResultOptional().orElse(null);
            
        } catch (RuntimeException e) {
            verlog.warn("AdministrarInformeTecnicoOperacionalDAO-------->" + e.getMessage());
            throw e;
        }
        return tbInformeOperacional;

    }
    
    @Override
    public TbInformeTecnicoOperacional buscarInformeOperacionalByNumReclamo(Session s, long numReclamo) {
        TbInformeTecnicoOperacional tbInformeOperacional = null;
        try {
            tbInformeOperacional = s.createNamedQuery("TbInformeTecnicoOperacional.findByNumReclamo", TbInformeTecnicoOperacional.class)
            		.setParameter("numReclamo", numReclamo)
            		.uniqueResultOptional()
            		.orElse(null);         
            
            
        } catch (RuntimeException e) {
            verlog.warn("buscarInformeOperacionalByNumReclamo-------->" + e.getMessage());
            throw e;
        }
        return tbInformeOperacional;

    }
    
    @Override
    public List<TbSolicitudServicio> buscarSolicitudesPorSuministroYServicio(Session s, long numSuministro, long numServico) {
        verlog.info("buscarSolicitudesPorSuministroYServicio_pk");
        List<TbSolicitudServicio> listTbSolicitudServicioAux = new ArrayList<>();

        // Estados a excluir
        String[] arregloEstadosSolcitud = {
            Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal(),
            Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal()
        };

        CriteriaBuilder cb = s.getCriteriaBuilder();

        // Consulta principal para TbSolicitudServicio
        CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
        Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

        cq.select(root)
          .where(
            cb.and(
                cb.equal(root.get("tbSuministro").get("numInscripcion"), numSuministro),
                cb.not(root.get("idEstadoAtencionT").in((Object[])arregloEstadosSolcitud))
            )
          );

        List<TbSolicitudServicio> listTbSolicitudServicio = s.createQuery(cq).getResultList();

        // Por cada solicitud, buscar los servicios solicitados correspondientes
        for (TbSolicitudServicio tbSolicitudServicio : listTbSolicitudServicio) {
            CriteriaQuery<TbSolicitudServiciosSolicitados> cqServicios = cb.createQuery(TbSolicitudServiciosSolicitados.class);
            Root<TbSolicitudServiciosSolicitados> rootServicios = cqServicios.from(TbSolicitudServiciosSolicitados.class);

            cqServicios.select(rootServicios)
                .where(cb.equal(rootServicios.get("tbSolicitudServicio").get("numSolicitud"), tbSolicitudServicio.getNumSolicitud()));

            List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados = s.createQuery(cqServicios).getResultList();

            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitados) {
                if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == numServico) {
                    listTbSolicitudServicioAux.add(tbSolicitudServicio);
                    break; // Si encuentras uno, puedes romper el ciclo interno
                }
            }
        }

        return listTbSolicitudServicioAux;
    }
    
    @Override
    public Boolean suministroTieneSolicitudesPendientesPorServicio(Session s, long numSuministro, long numServico) {
        verlog.info("suministroTieneSolicitudesPendientes_pk");
        String[] arregloEstadosSolcitud = {
            Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal(),
            Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal()
        };

        CriteriaBuilder cb = s.getCriteriaBuilder();

        // Consulta principal para TbSolicitudServicio
        CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
        Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

        cq.select(root)
          .where(
            cb.and(
                cb.equal(root.get("tbSuministro").get("numInscripcion"), numSuministro),
                cb.not(root.get("idEstadoAtencionT").in((Object[]) arregloEstadosSolcitud))
            )
          );

        List<TbSolicitudServicio> listTbSolicitudServicio = s.createQuery(cq).getResultList();

        for (TbSolicitudServicio tbSolicitudServicio : listTbSolicitudServicio) {
            CriteriaQuery<TbSolicitudServiciosSolicitados> cqServicios = cb.createQuery(TbSolicitudServiciosSolicitados.class);
            Root<TbSolicitudServiciosSolicitados> rootServicios = cqServicios.from(TbSolicitudServiciosSolicitados.class);

            cqServicios.select(rootServicios)
                .where(cb.equal(rootServicios.get("tbSolicitudServicio").get("numSolicitud"), tbSolicitudServicio.getNumSolicitud()));

            List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados = s.createQuery(cqServicios).getResultList();

            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitados) {
                if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == numServico) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public Long buscarPrimeraSolicitudPendientePorSuministroYServicio(Session s, long numSuministro, long numServico) {
        Long numSolicitud = null;
        String[] arregloEstadosSolcitud = {
            Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal(),
            Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal()
        };

        CriteriaBuilder cb = s.getCriteriaBuilder();

        // Consulta para TbSolicitudServicio ordenada por numSolicitud ascendente
        CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
        Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

        cq.select(root)
          .where(
            cb.and(
                cb.equal(root.get("tbSuministro").get("numInscripcion"), numSuministro),
                cb.not(root.get("idEstadoAtencionT").in((Object[]) arregloEstadosSolcitud))
            )
          )
          .orderBy(cb.asc(root.get("numSolicitud")));

        List<TbSolicitudServicio> listTbSolicitudServicio = s.createQuery(cq).getResultList();

        for (TbSolicitudServicio tbSolicitudServicio : listTbSolicitudServicio) {
            CriteriaQuery<TbSolicitudServiciosSolicitados> cqServicios = cb.createQuery(TbSolicitudServiciosSolicitados.class);
            Root<TbSolicitudServiciosSolicitados> rootServicios = cqServicios.from(TbSolicitudServiciosSolicitados.class);

            cqServicios.select(rootServicios)
                .where(cb.equal(rootServicios.get("tbSolicitudServicio").get("numSolicitud"), tbSolicitudServicio.getNumSolicitud()));

            List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados = s.createQuery(cqServicios).getResultList();

            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitados) {
                if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == (int)numServico) {
                    numSolicitud = tbSolicitudServicio.getNumSolicitud();
                    break;
                }
            }
            if(numSolicitud != null) break;
        }
        return numSolicitud;
    }
    
    @Override
    public Long buscarPrimeraSolicitudPendientePorReclamoYServicio(Session s, long numReclamo, long numServico) {
        System.out.println("VERIFICAR_SOL_RECLAMO_POR_IMP_7");
        Long numSolicitud = null;
        String[] arregloEstadosSolcitud = {
            Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal(),
            Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal()
        };

        CriteriaBuilder cb = s.getCriteriaBuilder();

        // Consulta para TbSolicitudServicio con join a tbSolicitudServicioImpugnacion y filtro por idCorrReclamo
        CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
        Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

        // Join a tbSolicitudServicioImpugnacion para filtrar por el reclamo
        Join<Object, Object> joinImpugnacion = root.join("tbSolicitudServicioImpugnacion");

        cq.select(root)
          .where(
            cb.and(
                cb.not(root.get("idEstadoAtencionT").in((Object[]) arregloEstadosSolcitud)),
                cb.equal(joinImpugnacion.get("idCorrReclamo"), numReclamo)
            )
          )
          .orderBy(cb.asc(root.get("numSolicitud")));

        List<TbSolicitudServicio> listTbSolicitudServicio = s.createQuery(cq).getResultList();

        // Por cada solicitud encontrada, buscar si tiene el servicio solicitado
        for (TbSolicitudServicio tbSolicitudServicio : listTbSolicitudServicio) {
            CriteriaQuery<TbSolicitudServiciosSolicitados> cqServicios = cb.createQuery(TbSolicitudServiciosSolicitados.class);
            Root<TbSolicitudServiciosSolicitados> rootServicios = cqServicios.from(TbSolicitudServiciosSolicitados.class);

            cqServicios.select(rootServicios)
                .where(cb.equal(rootServicios.get("tbSolicitudServicio").get("numSolicitud"), tbSolicitudServicio.getNumSolicitud()));

            List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados = s.createQuery(cqServicios).getResultList();

            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitados) {
                if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == (int)numServico) {
                    numSolicitud = tbSolicitudServicio.getNumSolicitud();
                    break;
                }
            }
            if (numSolicitud != null) break;
        }
        return numSolicitud;
    }
        
    @Override
    public List<TbSolicitudServicioReclamo> buscarSolicitudesReclamos(Session s, Integer idProvincia, Integer idDistrito) {               
        
        
        CriteriaBuilder cb = s.getCriteriaBuilder();
        CriteriaQuery<TbSolicitudServicioReclamo> cq = cb.createQuery(TbSolicitudServicioReclamo.class);
        Root<TbSolicitudServicioReclamo> root = cq.from(TbSolicitudServicioReclamo.class);

        cq.select(root)
          .where(
            cb.and(
              cb.equal(root.get("idProvincia"), idProvincia),
              cb.equal(root.get("idDistrito"), idDistrito)
            )
          )
          .orderBy(cb.asc(root.get("numSolicitudServicioReclamo")));

        List<TbSolicitudServicioReclamo> listTbSolicitudServicioReclamo = s.createQuery(cq).getResultList();
        
        
        //List<TbSolicitudServicioReclamo> listTbSolicitudServicioReclamo = s.createQuery("FROM TbSolicitudServicioReclamo o WHERE o.idProvincia=? and o.idDistrito=? ORDER BY o.numSolicitudServicioReclamo ASC").setInteger(0, idProvincia).setInteger(1, idDistrito).list();        
        // NO APLICA PORQUE
        //List<TbSolicitudServicioReclamo> listTbSolicitudServicioReclamo = s.createSQLQuery("SELECT*FROM tb_solicitud_servicio_reclamo o WHERE o.id_provincia=" + idProvincia + " and o.id_distrito=" + idDistrito +" ORDER BY o.num_solicitud_servicio_reclamo ASC").setResultTransformer(Transformers.aliasToBean(TbSolicitudServicioReclamo.class)).list();        
        return listTbSolicitudServicioReclamo;
    }
    
    @Override
    public List<mac_TableBeanBinding_Solicitudes_Reclamos> buscarSolicitudesReclamos(Session s, Integer idProvincia, Integer idDistrito, String idEstadoAtencion) {               
        List<mac_TableBeanBinding_Solicitudes_Reclamos> listTbSolicitudServicioReclamo = s.createNamedQuery("mac_TableBeanBinding_Solicitudes_Reclamos.getSolicitudesReclamos", mac_TableBeanBinding_Solicitudes_Reclamos.class)
        		.setParameter(1, idProvincia)
        		.setParameter(2, idDistrito)
        		.setParameter(3, idEstadoAtencion).list();
        
        return listTbSolicitudServicioReclamo;
    }
    
    @Override
    public List<mac_TableBeanBinding_Solicitud_Impugnacion> buscarSolicitudImpugnacion(Session s, Integer idProvincia, Integer idDistrito, String idEstadoAtencion) {               
        List<mac_TableBeanBinding_Solicitud_Impugnacion> listTbSolicitudServicioImpugnacion = s.createNamedQuery("mac_TableBeanBinding_Solicitud_Impugnacion.getSolicitudImpugnacion", mac_TableBeanBinding_Solicitud_Impugnacion.class)
        		.setParameter(1, idProvincia)
        		.setParameter(2, idDistrito)
        		.setParameter(3, idEstadoAtencion).list();
        
        return listTbSolicitudServicioImpugnacion;
    }
    
    private void registrarReciboComprobantePago_SS(Session s, ObjetoRegistrarSolicitudServicio orss) {
        TbComprobantePago tbComprobantePago = orss.getTbComprobantePago();
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        if (tbComprobantePago != null) {
            tbComprobantePago.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            s.save(tbComprobantePago);
            s.flush();
        }
    }
    
    private void registrarAsientoContableComprobantePago(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
        TbComprobantePago tbComprobantePago = orss.getTbComprobantePago();
        if(tbComprobantePago != null){
            List<TbComprobantePagoDetalle> listaComprobantePagoDetalle = (List<TbComprobantePagoDetalle>) tbComprobantePago.getTbComprobantePagoDetalleCollection();
            String docuSerieOri = null;
            String docuNumeroOri = null;
            String docuVerificacionOri = null;
            String tipoReciboOrigen = null;
            Integer idProvinciaCancelado = null;
            Integer idDistritoCancelado = null;
            Integer idTipoDocumentoSustento = null;
            Integer idMomentoAsientoContable = null;
            Integer anioOrigen = null;
            Integer mesOrigen = null;
            Long numAsientoContableGenerado = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
            idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoFELEC_ASIENTOS_CONTABLES.getInt();
            idMomentoAsientoContable = Parametro.idMomento_FACT_ELECTRONICA_ASIENTOS_CONTABLES.getInt();
            
            boolean esConceptoConCuentaContableDieciSeis = Boolean.FALSE;
            for (TbComprobantePagoDetalle tbComprobantePagoDetalle : listaComprobantePagoDetalle) {
                TbConceptos tbConcepto = s.createNamedQuery("TbConceptos.findByIdConcepto", TbConceptos.class)
                		.setParameter("idConcepto", tbComprobantePagoDetalle.getIdConcepto())
                		.uniqueResultOptional()
                		.orElse(null);
                
                
                if (tbConcepto == null) {
                    throw new ExceptionFactElectronica("CONCEPTO N° " + tbComprobantePagoDetalle.getIdConcepto() + " NO ENCONTRADO");
                }
                esConceptoConCuentaContableDieciSeis = esConceptoConCuentaContableDieciSeis(s, tbConcepto.getIdConcepto(), idMomentoAsientoContable);
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConcepto.getIdConcepto(), tbComprobantePagoDetalle.getCantidad().doubleValue(), idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePagoDetalle.getMontoUnitario(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, null, null);
            }
            if (esConceptoConCuentaContableDieciSeis) {
                // Insertando igv
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_IGV.getInt(), 1, idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePago.getIgvCalculado(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, Parametro.numCuentaContableMomentoEmision_IGV_CTA_DIECISEIS.getDescripcion(), null);
                // Insertando redondeo
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePago.getRedondeo().abs(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, Parametro.numCuentaContableMomentoEmision_REDONDEO_CTA_DIECISEIS.getDescripcion(), null);
            } else {
                // Insertando igv
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_IGV.getInt(), 1, idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePago.getIgvCalculado(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, Parametro.numCuentaContableMomentoEmision_IGV_CTA_DOCE.getDescripcion(), null);
                // Insertando redondeo
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePago.getRedondeo().abs(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, Parametro.numCuentaContableMomentoEmision_REDONDEO_CTA_DOCE.getDescripcion(), null);
            }
        }
    }

    private boolean esConceptoConCuentaContableDieciSeis(Session s, long idConcepto, int idMomentoAsientoContable) {
        boolean esConceptoConCuentaContableDieciSeis = Boolean.FALSE;
        String dieciSeis = "16";
        
        CriteriaBuilder cb = s.getCriteriaBuilder();
        CriteriaQuery<TbAsientosInterface> cq = cb.createQuery(TbAsientosInterface.class);
        Root<TbAsientosInterface> root = cq.from(TbAsientosInterface.class);

        cq.select(root)
          .where(cb.equal(root.get("tbConceptos").get("idConcepto"), idConcepto));

        List<TbAsientosInterface> listaAsientosInterface = s.createQuery(cq).getResultList();
        
        
        if (listaAsientosInterface != null && listaAsientosInterface.size() > 0) {
            for (TbAsientosInterface temp : listaAsientosInterface) {
                if (idMomentoAsientoContable == temp.getTbAsientosInterfacePK().getIdMomento()) {
                    String cuentaContable = "";
                    if (idMomentoAsientoContable == Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt() || idMomentoAsientoContable == Parametro.idMomento_NC_ELECTRONICA_ASIENTOS_CONTABLES.getInt())
                        cuentaContable = temp.getNroCuentaHaber();
                    else cuentaContable = temp.getNroCuentaDebe();                    
                    String substringCuentaContable = cuentaContable.substring(0, 2);
                    if (substringCuentaContable.compareTo(dieciSeis) == 0) esConceptoConCuentaContableDieciSeis = Boolean.TRUE;                    
                }
            }
        }
        return esConceptoConCuentaContableDieciSeis;
    }

    public void registrarEmisionComprobantePago_CuentaCorriente(Session s, ObjetoRegistrarSolicitudServicio orss) throws RuntimeException {
        TbComprobantePago tbComprobantePago = orss.getTbComprobantePago();
        if(tbComprobantePago != null){
            Date now = tbComprobantePago.getFechaEmision();
            Long numInscripcion = tbComprobantePago.getNumInscripcion();
            Integer idConceptoCTACTE = null;
            boolean isNotaCredito = Boolean.FALSE;
            if (numInscripcion != null) {
                TbCuentaCorrienteDetalle corrienteDetalle_actual = s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1", TbCuentaCorrienteDetalle.class)
                		.setParameter(1, numInscripcion)
                		.setMaxResults(1)
                		.uniqueResultOptional()
                		.orElse(null);
                
                
                if (corrienteDetalle_actual == null) throw new ExceptionComercial("Tabla TbCuentaCorrienteDetalle NO PRESENTA N° DE INSCRIPCIÓN: " + numInscripcion);
                idConceptoCTACTE = Parametro.IdConceptoCTACTE_FACTURA_ELECTRONICA.getInt();                
                TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
                ccd.setFecha(now);
                ccd.setHora(now);
                ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
                ccd.setTbComprobantePago(tbComprobantePago);
                ccd.setIdCorrConceptoCuentaCorriente(idConceptoCTACTE);
                if (isNotaCredito) {
                    ccd.setMontoCargo(BigDecimal.ZERO);
                    ccd.setMontoAbono(tbComprobantePago.getTotalPendiente());
                } else {
                    ccd.setMontoCargo(tbComprobantePago.getTotalPendiente());
                    ccd.setMontoAbono(BigDecimal.ZERO);
                }
                ccd.setMontoSaldo(corrienteDetalle_actual.getMontoSaldo().add(ccd.getMontoCargo()).subtract(ccd.getMontoAbono()));
                s.persist(ccd);
            }
        }
    }

    private void registroComportamientoComercialRegistrarComprobantePago(Session s, ObjetoRegistrarSolicitudServicio orss) {
        TbComprobantePago tbComprobantePago = orss.getTbComprobantePago();
        if (tbComprobantePago != null && tbComprobantePago.getNumInscripcion() != null) {
            TbSuministro tbSuministro = s.createNamedQuery("TbSuministro.findByNumInscripcion", TbSuministro.class)
            		.setParameter("numInscripcion", tbComprobantePago.getNumInscripcion())
            		.uniqueResultOptional()
            		.orElse(null);
            
            
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("REGISTRO DE COMPROBANTE ELECTRÓNICO N° " + tbComprobantePago.getReccolSerie() + " - " + tbComprobantePago.getReccolCodigo() + ", POR EL USUARIO: " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_REGISTRAR_COMPROBANTE_PAGO_ELECTRONICO.getVal());
            comportamientoComercial.setNumAnexo(tbComprobantePago.getIdCorrComprobante().toString());
            comportamientoComercial.setTbSuministro(tbSuministro);
            s.persist(comportamientoComercial);
        }
    }
    
    @Override
    public void derivarSolicitud(Session s, Long numSolicitud, Date fecha, String tareaAreaActual, String idAreaSiguienteT, String tareaAreaSiguiente, String idUsuario){
        
        TbSolicitudServicio tbSolicitudServicio = buscarSolicitudServicio(s, numSolicitud);
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioUltimo = buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
        String tareaActual = tareaAreaActual;
        if(Parametro.IdArea_CLIENTE.getVal().equals(idAreaSiguienteT) && !Parametro.IdAreaCas_Comercializacion.getVal().equals(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT())){
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
            tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
            tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fecha);
            tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
            tbSeguimientoSolicitudServicio.setTareaAreaActual(tareaActual);
            tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
            tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACION AUTOMÁTICA)");
            tbSeguimientoSolicitudServicio.setFechaSeguimiento(fecha);                        
            tbSeguimientoSolicitudServicio.setIdUsuario(idUsuario);
            s.save(tbSeguimientoSolicitudServicio);
//            s.flush();
            tbSeguimientoSolicitudServicioUltimo = tbSeguimientoSolicitudServicio;
        }

        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fecha);
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
        tbSeguimientoSolicitudServicio.setTareaAreaActual(Parametro.IdArea_CLIENTE.getVal().equals(idAreaSiguienteT) ? "INFORMAR A CLIENTE. " + tareaActual : tareaActual);
        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(idAreaSiguienteT);
        tbSeguimientoSolicitudServicio.setTareaAreaSiguiente(Parametro.IdArea_CLIENTE.getVal().equals(idAreaSiguienteT) ? "ARCHIVAR SOLICITUD. (DERIVACIÓN AUTOMÁTICA)" : tareaAreaSiguiente);
        tbSeguimientoSolicitudServicio.setFechaSeguimiento(fecha);                        
        tbSeguimientoSolicitudServicio.setIdUsuario(idUsuario);        
        s.save(tbSeguimientoSolicitudServicio);                                
        //ACTUALIZA ESTADO DE SOLICITUDfechaSistema
        tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdArea_CLIENTE.getVal().equals(idAreaSiguienteT) ? Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal() : tbSolicitudServicio.getIdEstadoAtencionT());
        tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
        tbSolicitudServicio.setFechaSeguimientoUlt(fecha);
        s.update(tbSolicitudServicio);
        
    }
    
    @Override
    public void registrarComportamientoComercial(Session s, TbSuministro tbSuministro, String tareaRealizada, Date fecha, String idTipoAnexo, Object numAnexo, String idUsuario) {
        
        if (tbSuministro != null) {
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion(tareaRealizada + ", POR USUARIO " + idUsuario + " - " + servicioUsuario.getUsuario(idUsuario).getNombreCalculado());
            comportamientoComercial.setFechaProceso(fecha);
            comportamientoComercial.setIdTipoAnexo(idTipoAnexo);
            comportamientoComercial.setNumAnexo(String.valueOf(numAnexo));
            comportamientoComercial.setTbSuministro(tbSuministro);
            comportamientoComercial.setIdUsuarioRegistro(idUsuario);
            s.save(comportamientoComercial);
        }
    }
    
    private void registrarSolicitudServicioWeb(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
        TbSolicitudServicioWeb tbSolicitudServicioWeb = objetoRegistrarSolicitudServicio.getTbSolicitudServicioWeb();
        TbSolicitudServicio tbSolicitudServicio = objetoRegistrarSolicitudServicio.getTbSolicitudServicio();
        tbSolicitudServicioWeb.setTbSolicitudServicio(tbSolicitudServicio);        
        s.persist(tbSolicitudServicioWeb);
        s.flush();
        
        Collection<TbSolicitudServicioWebDocumentosAdjuntos> tbSolicitudServicioWebDocumentosAdjuntosCollection = objetoRegistrarSolicitudServicio.getTbSolicitudServicioWebDocumentosAdjuntosCollection();
        for (TbSolicitudServicioWebDocumentosAdjuntos tbSolicitudServicioWebDocumentosAdjuntos : tbSolicitudServicioWebDocumentosAdjuntosCollection) {
            tbSolicitudServicioWebDocumentosAdjuntos.setTbSolicitudServicioWeb(tbSolicitudServicioWeb);
            tbSolicitudServicioWebDocumentosAdjuntos.setTbSolicitudServicio(tbSolicitudServicio);
            s.persist(tbSolicitudServicioWebDocumentosAdjuntos);
            s.flush();
        }
    }
    
    @Override
    public TbClienteOficinaVirtual buscarTbClienteOficinaVirtual(Session s, Long idCorrClienteOficinaVirtual) {
        TbClienteOficinaVirtual tbClienteOficinaVirtual = null;
        try {
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbClienteOficinaVirtual> cq = cb.createQuery(TbClienteOficinaVirtual.class);
            Root<TbClienteOficinaVirtual> root = cq.from(TbClienteOficinaVirtual.class);

            cq.select(root)
              .where(cb.equal(root.get("idCorrClienteOficinaVirtual"), idCorrClienteOficinaVirtual));

            tbClienteOficinaVirtual = s.createQuery(cq).uniqueResultOptional().orElse(null);
            
            
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSolicitudesDAO-------->" + e.getMessage());
            throw e;
        }
        return tbClienteOficinaVirtual;
    }
}
