/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import alertas.dao.AdministrarAlertasDAO;
import comercial.dao.entity.TbSectorComercialFacadeLocal;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbClienteMedidorHistorico;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDetalleMantenimiento;
import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbLugarContrastacion;
import comercial.entity.TbMantenimiento;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidorEnvioLaboratorio;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbPrecinto;
import comercial.entity.TbPruebaContrastacion;
import comercial.entity.TbReclamoMedidorPc;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import controlmedidores.dao.AdministrarMedidorDAOLocal;
import controlmedidores.dao.ConsultaTipoDAOLocal;
import exceptions.ExceptionComercial;
import helper.Fecha;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import medicion.dao.AdministrarPadronLecturasDAOLocal;
import medicion.dao.BeanBindingMedicionDAOLocal;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pojo.BeanGestionMedidores;
import pojo.entity.BeanGestionMedidoresDetalle;
import pojo.DatosEnvioMedidorLaboratorio;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import to.TO_VerificacionMedidor;

/**
 *
 * 
 */
@Service
public class AdministrarMedidorBusiness implements AdministrarMedidorBusinessLocal {

    @Autowired
    private AdministrarMedidorDAOLocal administrarMedidorDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ConsultaTipoDAOLocal consultaTipoDAOLocal;
    private AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private BeanBindingMedicionDAOLocal beanBindingMedicionDAOLocal;
    @Autowired
    private TbSectorComercialFacadeLocal tbSectorComercialFacadeLocal;
    @Autowired
    SeguridadDelegate seguridadDelegate;

    public AdministrarAlertasDAO getAdministrarAlertasDAO() {
        return administrarAlertasDAO;
    }

    public void setAdministrarAlertasDAO(AdministrarAlertasDAO administrarAlertasDAO) {
        this.administrarAlertasDAO = administrarAlertasDAO;
    }

    @Override
    public void registrarMedidor(TbMedidor tbMedidor) throws Exception {
        tbMedidor.setIdEstadoMedidorT(Parametro.IdEstadoMedidorT_OPERATIVO.getVal());
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.registrarMedidor(session, tbMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void actualizarMedidor(TbMedidor tbMedidor) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.actualizarMedidor(session, tbMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarMedidor(TbMedidor tbMedidor) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.eliminarMedidor(session, tbMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public int buscarNumMedidor() throws Exception {
        Session session = null;
        int numero = 0;
        try {
            session = Sesion.getSesionComercial();
            numero = administrarMedidorDAOLocal.buscarNumMedidor(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return numero;
    }

    @Override
    public TbMedidor buscarMedidor(String id) throws Exception {
        Session session = null;
        TbMedidor tbMedidor = null;
        try {
            session = Sesion.getSesionComercial();
            tbMedidor = administrarMedidorDAOLocal.buscarMedidor(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
            return tbMedidor;
    }
    
    @Override
    public boolean esMedidorRobado(String codMedidor) throws Exception {
        Session session = null;
        boolean rpta;
        try {
            session = Sesion.getSesionComercial();
            rpta = administrarMedidorDAOLocal.esMedidorRobado(session, codMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return rpta;
    }

    @Override
    public void registrarMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        Session session = null;
        Transaction tx = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            session.persist(tbMovimientoMedidor);
            int num_plan = administrarMedidorDAOLocal.is_Medidor_en_PlanPreventivo_SinEjecutar(session, tbMovimientoMedidor.getTbMedidor().getIdMedidor());
            if (num_plan > 0) {
                administrarMedidorDAOLocal.actualizarEjecucion_DetallePlan(session, num_plan, tbMovimientoMedidor.getTbMedidor().getIdMedidor(), tbMovimientoMedidor.getNumMovimiento());
            }
            administrarMedidorDAOLocal.actualizarUltimoMovimiento(session, tbMovimientoMedidor);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void actualizarMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.actualizarMovimientoMedidor(session, tbMovimientoMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.eliminarMovimientoMedidor(session, tbMovimientoMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public String eliminarMovimientoMedidor_sp(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        Session session = null;
        String string = null;
        try {
            session = Sesion.getSesionComercial();
            string = administrarMedidorDAOLocal.eliminarMovimientoMedidor_sp(session, tbMovimientoMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return string;
    }

    @Override
    public int buscarNumMovimientoMedidor() throws Exception {
        Session session = null;
        int numero = 0;
        try {
            session = Sesion.getSesionComercial();
            numero = administrarMedidorDAOLocal.buscarNumMovimientoMedidor(session);
        } finally {
            Sesion.cerrarSession(session);
        }
            return numero;
    }

    @Override
    public TbMovimientoMedidor buscarMovimientoMedidor(Integer id) throws Exception {
        Session session = null;
        TbMovimientoMedidor tbMovimientoMedidor = null;
        try {
            session = Sesion.getSesionComercial();
            tbMovimientoMedidor = administrarMedidorDAOLocal.buscarMovimientoMedidor(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbMovimientoMedidor;
    }

    @Override
    public List<TbMantenimiento> buscarMantenimientosDesdeMovimientos(Integer numMovimiento) throws Exception {
        Session session = null;
        List<TbMantenimiento> listMantenimiento = null;
        try {
            session = Sesion.getSesionComercial();
            listMantenimiento = administrarMedidorDAOLocal.buscarMantenimientosDesdeMovimientos(session, numMovimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
        return listMantenimiento;
    }

    @Override
    public List<TbPruebaContrastacion> buscarPruebasContrastacionDesdeMovimientos(Integer numMovimiento) throws Exception {
        Session session = null;
        List<TbPruebaContrastacion> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = administrarMedidorDAOLocal.buscarPruebasContrastacionDesdeMovimientos(session, numMovimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public void registrarPrecinto(TbPrecinto precinto) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.registrarPrecinto(session, precinto);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void actualizarPrecinto(TbPrecinto precinto) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.actualizarPrecinto(session, precinto);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarPrecinto(TbPrecinto precinto) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.eliminarPrecinto(session, precinto);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public TbPrecinto buscarPrecintoMedidor(Object id) throws Exception {
        Session session = null;
        TbPrecinto tbPrecinto = null;
        try {
            session = Sesion.getSesionComercial();
            tbPrecinto = administrarMedidorDAOLocal.buscarPrecintoMedidor(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbPrecinto;
    }

    @Override
    public void registrarLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.registrarLugarContrastacion(session, tbLugarContrastacion);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void actualizarLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.actualizarLugarContrastacion(session, tbLugarContrastacion);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.eliminarLugarContrastacion(session, tbLugarContrastacion);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public TbLugarContrastacion buscarLugarContrastacion(Object id) throws Exception {
        Session session = null;
        TbLugarContrastacion tbLugarContrastacion = null;
        try {
            session = Sesion.getSesionComercial();
            tbLugarContrastacion = administrarMedidorDAOLocal.buscarLugarContrastacion(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
            return tbLugarContrastacion;
    }

    @Override
    public void registrarTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.registrarTbPruebaContrastacion(session, tbPruebaContrastacion);
            
            if (tbPruebaContrastacion.getNumInscrip() != null) {
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion("REGISTRO DE PRUEBA DE CONTRASTACIÓN " + tbPruebaContrastacion.getNumPrueba() + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(tbPruebaContrastacion.getFecha());
                comportamientoComercial.setIdTipoAnexo("101");
                comportamientoComercial.setNumAnexo("" + tbPruebaContrastacion.getNumPrueba());
                comportamientoComercial.setTbSuministro(new TbSuministro(tbPruebaContrastacion.getNumInscrip()));
                session.save(comportamientoComercial);
                session.flush();
            }

        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public String actualizarUltimaFechaContrastacion(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        Session session = null;
        String string = null;
        try {
            session = Sesion.getSesionComercial();
            string = administrarMedidorDAOLocal.actualizarUltimaFechaContrastacion(session, tbPruebaContrastacion);
        } finally {
            Sesion.cerrarSession(session);
        }
        return string;
    }

    @Override
    public String actualizarUltimoMovimiento(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        Session session = null;
        String string = null;
        try {
            session = Sesion.getSesionComercial();
            string = administrarMedidorDAOLocal.actualizarUltimoMovimiento(session, tbMovimientoMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return string;
    }

    @Override
    public void actualizarTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.actualizarTbPruebaContrastacion(session, tbPruebaContrastacion);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.eliminarTbPruebaContrastacion(session, tbPruebaContrastacion);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public int buscarNumTbPruebaContrastacion() throws Exception {
        Session session = null;
        int numero = 0;
        try {
            session = Sesion.getSesionComercial();
            numero = administrarMedidorDAOLocal.buscarNumTbPruebaContrastacion(session);
        } finally {
            Sesion.cerrarSession(session);
        }
            return numero;
    }

    @Override
    public TbPruebaContrastacion buscarTbPruebaContrastacion(int id) throws Exception {
        Session session = null;
        TbPruebaContrastacion tbPruebaContrastacion = null;
        try {
            session = Sesion.getSesionComercial();
            tbPruebaContrastacion = administrarMedidorDAOLocal.buscarTbPruebaContrastacion(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
            return tbPruebaContrastacion;
    }
    //Detalle Cliente Medidor

    @Override
    public void registrarTbDetalleClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        Session session = null;
        Transaction tx = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            session.persist(tbDetalleClienteMedidor);
            Query<TbConexionAgua> q = session.createQuery("FROM TbConexionAgua where numInscripcion = :numInscripcion", TbConexionAgua.class)
        		.setParameter("numInscripcion", tbDetalleClienteMedidor.getNumInscripcion());
            
            TbConexionAgua tbConexionAgua = q.uniqueResult();
            
            if (tbConexionAgua != null) {
                tbConexionAgua.setIdUbicacionCajaAguaT(tbDetalleClienteMedidor.getIdUbicacionMedidorT());
                tbConexionAgua.setIdMaterialConaguaT(tbDetalleClienteMedidor.getIdTipoCajaT());
                tbConexionAgua.setIdMarcoTapaT(tbDetalleClienteMedidor.getIdEstadoCajaMedidorT());
                session.merge(tbConexionAgua);
            }
            session.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }
    
    @Override
    public String actualizarTbDetalleClienteMedidor_sp(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        Session session = null;
        String string = null;
        try {
            session = Sesion.getSesionComercial();
            string = administrarMedidorDAOLocal.actualizarTbDetalleClienteMedidor_sp(session, tbDetalleClienteMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return string;
    }

    @Override
    public String actualizarDatosClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        Session session = null;
        String string = null;
        try {
            session = Sesion.getSesionComercial();
            string = administrarMedidorDAOLocal.actualizarDatosClienteMedidor(session, tbDetalleClienteMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return string;
    }

    @Override
    public void actualizarTbDetalleClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.actualizarTbDetalleClienteMedidor(session, tbDetalleClienteMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarTbDetalleClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.eliminarTbDetalleClienteMedidor(session, tbDetalleClienteMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public int buscarNumTbDetalleClienteMedidor() throws Exception {
        Session session = null;
        int numero = 0;
        try {
            session = Sesion.getSesionComercial();
            numero = administrarMedidorDAOLocal.buscarNumTbDetalleClienteMedidor(session);
        } finally {
            Sesion.cerrarSession(session);
        }
            return numero;
    }

    @Override
    public String llenarTablaMedidorCategoria(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        Session session = null;
        String string = null;
        try {
            session = Sesion.getSesionComercial();
            string = administrarMedidorDAOLocal.llenarTablaMedidorCategoria(session, tbDetalleClienteMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return string;
    }

    @Override
    public TbDetalleClienteMedidorHistorico buscarTbDetalleClienteMedidor(Object id) throws Exception {
        Session session = null;
        TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistorico = null;
        try {
            session = Sesion.getSesionComercial();
            tbDetalleClienteMedidorHistorico = administrarMedidorDAOLocal.buscarTbDetalleClienteMedidor(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbDetalleClienteMedidorHistorico;
    }
    //Mantenimiento

    @Override
    public void registrarMantenimiento(TbMantenimiento tbMantenimiento) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.registrarMantenimiento(session, tbMantenimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void actualizarMantenimiento(TbMantenimiento tbMantenimiento) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.actualizarMantenimiento(session, tbMantenimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarMantenimiento(TbMantenimiento tbMantenimiento) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.eliminarMantenimiento(session, tbMantenimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public TbMantenimiento buscarMantenimiento(Object id) throws Exception {
        Session session = null;
        TbMantenimiento tbMantenimiento = null;
        try {
            session = Sesion.getSesionComercial();
            tbMantenimiento = administrarMedidorDAOLocal.buscarMantenimiento(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
            return tbMantenimiento;
    }

    @Override
    public void registrarDetalleMantenimiento(TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.registrarDetalleMantenimiento(session, tbDetalleMantenimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void actualizarDetalleMantenimiento(TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.registrarDetalleMantenimiento(session, tbDetalleMantenimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarDetalleMantenimiento(TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.eliminarDetalleMantenimiento(session, tbDetalleMantenimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarTbClienteMedidorHistorico(TbClienteMedidorHistorico tbClienteMedidorHistorico) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.eliminarTbClienteMedidorHistorico(session, tbClienteMedidorHistorico);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public TbDetalleMantenimiento buscarDetalleMantenimiento(Object id) throws Exception {
        Session session = null;
        TbDetalleMantenimiento TbDetalleMantenimiento = null;
        try {
            session = Sesion.getSesionComercial();
            TbDetalleMantenimiento = administrarMedidorDAOLocal.buscarDetalleMantenimiento(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
        return TbDetalleMantenimiento;
    }

    @Override
    public TbMedidoresInoperativos buscarMedidorInoperativo(String idMedidor) {
        Session session = null;
        TbMedidoresInoperativos medidoresInoperativosTmp = null;
        try {
            session = Sesion.getSesionComercial();
            medidoresInoperativosTmp = administrarMedidorDAOLocal.buscarMedidorInoperativo(session, idMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return medidoresInoperativosTmp;
    }

    @Override
    public void declararMedidorInoperativo(TbMedidor tbMedidor, TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception{
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            tbMedidor = administrarMedidorDAOLocal.buscarMedidor(session, tbMedidor.getIdMedidor());
            if (tbMedidor == null) {
                throw new RuntimeException("MEDIDOR NO EXISTE");
            }
            tbMedidoresInoperativos.setTbMedidor(tbMedidor);
            TbMedidoresInoperativos medidoresInoperativosTmp = null;
            medidoresInoperativosTmp = administrarMedidorDAOLocal.buscarMedidorInoperativo(session, tbMedidor.getIdMedidor());
            if (medidoresInoperativosTmp == null) {
                registrarMedidorInoperativo(session, tbMedidoresInoperativos);
            } else {
                actualizarMedidorInoperativo(session, medidoresInoperativosTmp, tbMedidoresInoperativos);
            }
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    private void actualizarMedidorInoperativo(Session session, TbMedidoresInoperativos tbMedidoresInoperativosOld, TbMedidoresInoperativos tbMedidoresInoperativosNuevo) throws RuntimeException {
        tbMedidoresInoperativosOld.setFecha(tbMedidoresInoperativosNuevo.getFecha());
        tbMedidoresInoperativosOld.setIdMotivoT(tbMedidoresInoperativosNuevo.getIdMotivoT());
        tbMedidoresInoperativosOld.setNumMovimiento(tbMedidoresInoperativosNuevo.getNumMovimiento());
        tbMedidoresInoperativosOld.setObservacion(tbMedidoresInoperativosNuevo.getObservacion());
        tbMedidoresInoperativosOld.setVigente(tbMedidoresInoperativosNuevo.getVigente());
        Transaction tx = null;
        try{
            tx=session.beginTransaction();
            TbMedidor tbMedidor = tbMedidoresInoperativosOld.getTbMedidor();            
            tbMedidor.setIdEstadoMedidorT(tbMedidoresInoperativosOld.getVigente()?Parametro.IdEstadoMedidorT_DESCARTADO.getVal():Parametro.IdEstadoMedidorT_OPERATIVO.getVal());
            session.merge(tbMedidor);
            session.flush();
            session.merge(tbMedidoresInoperativosOld);
            session.flush();
            tx.commit();
        }catch(RuntimeException ex){
            if (tx != null) {
                tx.rollback();
            }
            throw ex;
        }        
    }

    private void registrarMedidorInoperativo(Session session, TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            tx.begin();
            session.persist(tbMedidoresInoperativos);
            session.flush();
            TbMedidor tbMedidor = tbMedidoresInoperativos.getTbMedidor();
            tbMedidor.setIdEstadoMedidorT(Parametro.IdEstadoMedidorT_DESCARTADO.getVal());            
            session.merge(tbMedidor);
            session.flush();
            TbPruebaContrastacion tbPruebaContrastacion = (TbPruebaContrastacion)session.createNamedQuery("TbPruebaContrastacion.findUltimPruebaContrastacionByTbMovimientoMedidor")
	            .setParameter("numMovimiento", tbMedidoresInoperativos.getNumMovimiento())
	            .setMaxResults(1)
	            .uniqueResult();
            
            if(tbPruebaContrastacion != null){
                retirarMedidorDeclaradoInoperativoASuministro(tbPruebaContrastacion, session);
            }
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public void eliminarMedidorInoperativo(String idMedidor) throws Exception {
        Session session = null;
        Transaction tx = null;
        try {
            TbMedidoresInoperativos tbMedidoresInoperativos;
            TbMedidor tbMedidor;
            session = Sesion.getSesionComercial();
            List<TbMedidoresInoperativos> lista = consultaTipoDAOLocal.buscarMedidoresInoperativos(session, idMedidor);
            if (lista.size() > 0) {
                tbMedidoresInoperativos = lista.get(lista.size() - 1);
            } else {
                throw new RuntimeException("Medidor no esta inoperativo");
            }
            tx = session.beginTransaction();
            tx.begin();
            tbMedidor = tbMedidoresInoperativos.getTbMedidor();
            tbMedidor.setIdEstadoMedidorT(Parametro.IdEstadoMedidorT_OPERATIVO.getVal());
            session.merge(tbMedidor);
            session.flush();
            session.delete(tbMedidoresInoperativos);
            session.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }
    
    @Override
    public void declararMedidorOperativo(String idMedidor) throws Exception {
        Session session = null;
        Transaction tx = null;
        try {
            TbMedidoresInoperativos tbMedidoresInoperativos;
            TbMedidor tbMedidor;
            session = Sesion.getSesionComercial();
            List<TbMedidoresInoperativos> lista = consultaTipoDAOLocal.buscarMedidoresInoperativos(session, idMedidor);
            if (lista.size() > 0) {
                tbMedidoresInoperativos = lista.get(lista.size() - 1);
            } else {
                throw new RuntimeException("Medidor no esta inoperativo");
            }
            tx = session.beginTransaction();
            tx.begin();
            tbMedidor = tbMedidoresInoperativos.getTbMedidor();
            tbMedidor.setIdEstadoMedidorT(Parametro.IdEstadoMedidorT_OPERATIVO.getVal());
            session.merge(tbMedidor);
            session.flush();
            tbMedidoresInoperativos.setVigente(Boolean.FALSE);
            session.merge(tbMedidoresInoperativos);
            session.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public int is_Medidor_en_PlanPreventivo_SinEjecutar(String cod_medidor) throws Exception {
        Session session = null;
        int numero = 0;
        try {
            session = Sesion.getSesionComercial();
            numero = administrarMedidorDAOLocal.is_Medidor_en_PlanPreventivo_SinEjecutar(session, cod_medidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return numero;
    }

    @Override
    public Long buscarSuministroAsignado(String id_medidor) throws Exception {
        Session session = null;
        Long numero = null;
        try {
            session = Sesion.getSesionComercial();
            numero = administrarMedidorDAOLocal.buscarSuministroAsignado(session, id_medidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return numero;
    }

    private void registrarRetiroDefinitivoMedidorSuministro(Session session,TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception{
        String ban = "";
        String idTipoLectura = null;
        ban = administrarMedidorDAOLocal.registrarTbDetalleClienteMedidor_sp(session, tbDetalleClienteMedidor);
        if (ban.equalsIgnoreCase("bien")) {
          
            Query<TbConexionAgua> q = session.createQuery("FROM TbConexionAgua where numInscripcion = :numInscripcion", TbConexionAgua.class)
        		.setParameter("numInscripcion", tbDetalleClienteMedidor.getNumInscripcion());
            
            TbConexionAgua tbConexionAgua = q.uniqueResult();
            
            if (tbConexionAgua != null) {
                if(tbDetalleClienteMedidor.getIdUbicacionMedidorT()!= null && tbDetalleClienteMedidor.getIdUbicacionMedidorT().length()>0){
                    tbConexionAgua.setIdUbicacionCajaAguaT(tbDetalleClienteMedidor.getIdUbicacionMedidorT());
                }
                if(tbDetalleClienteMedidor.getIdTipoCajaT()!= null && tbDetalleClienteMedidor.getIdTipoCajaT().length()>0){
                    tbConexionAgua.setIdMaterialCajaAguaT(tbDetalleClienteMedidor.getIdTipoCajaT());
                }
                if(tbDetalleClienteMedidor.getIdEstadoCajaMedidorT()!= null && tbDetalleClienteMedidor.getIdEstadoCajaMedidorT().length()>0){
                    tbConexionAgua.setIdMarcoTapaT(tbDetalleClienteMedidor.getIdEstadoCajaMedidorT());
                }
                
                session.merge(tbConexionAgua);
            }
            String movimiento = "";
            
            Integer id_origen = 0;
            Fecha f = new Fecha(tbDetalleClienteMedidor.getFechaInstalacion());
            if (tbDetalleClienteMedidor.getIdTipoMovT().equalsIgnoreCase(Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getVal())) {
                movimiento = Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getDescripcion();
                id_origen = Parametro.IdOrigenLectura_LECTURAPORRETIRODEFINITIVO.getInt(); //40
                idTipoLectura = Parametro.idTipoLectura_MEDICION_RETIRO_DEFINITIVO.getVal();
            }
            
            TbHistoricoLecturas historicoLecturas = new TbHistoricoLecturas();
            historicoLecturas.setFechaLectura(tbDetalleClienteMedidor.getFechaInstalacion());
            historicoLecturas.setFlagAplicaGradualidad(false);
            historicoLecturas.setIdMedidor(tbDetalleClienteMedidor.getIdMedidor());
            historicoLecturas.setIdTipoLecturaT(idTipoLectura);
            historicoLecturas.setIdOrigenLectura(id_origen);
            historicoLecturas.setIdTipoObservacionT(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal());
            historicoLecturas.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
            historicoLecturas.setEstadoLectura(Parametro.idEstadoLecturaT_LEIDA.getInt());
            historicoLecturas.setLecturaDiametroMayor(tbDetalleClienteMedidor.getLecturaInicial());
            historicoLecturas.setLecturaDiametroMenor(0);
            historicoLecturas.setLecturaFacturable(true);
            historicoLecturas.setLecturaFlagCriticada(false);
            historicoLecturas.setLecturaFlagFinal(true);

            TbPeriodo tbPeriodo = (TbPeriodo) session.get(TbPeriodo.class, new TbPeriodoPK(f.getAnio(), f.getMes() + 1));
            if (tbPeriodo == null) {
                throw new ExceptionComercial("PERIODO DE FECHA DE INSTALACIÓN O RETIRO DEL MEDIDOR NO ENCONTRADO");
            }
            historicoLecturas.setTbPeriodo(tbPeriodo);//
            verlog.debug(f.getAnio() + "----" + f.getMes());
            historicoLecturas.setTbSuministro(new TbSuministro(tbDetalleClienteMedidor.getNumInscripcion()));
            session.save(historicoLecturas);
            
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion(movimiento + " DE MEDIDOR, POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbDetalleClienteMedidor.getFechaInstalacion());
            comportamientoComercial.setIdTipoAnexo("100");
            comportamientoComercial.setNumAnexo(tbDetalleClienteMedidor.getIdMedidor());
            comportamientoComercial.setTbSuministro(new TbSuministro(tbDetalleClienteMedidor.getNumInscripcion()));
            session.save(comportamientoComercial);
            ban = administrarMedidorDAOLocal.actualizarDatosClienteMedidor(session, tbDetalleClienteMedidor);
           
        }
    }
    @Override
    public String registrarTbDetalleClienteMedidorBusiness(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        String ban = "bien";
        String exito = "Exito::";
        Session session = null;
        Transaction tx = null;
        String idTipoLectura = null;
        Date fechaSubidaLectura = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            ban = administrarMedidorDAOLocal.registrarTbDetalleClienteMedidor_sp(session, tbDetalleClienteMedidor);
            if (ban.equalsIgnoreCase("bien")) {
                Query q = session.createQuery("FROM TbConexionAgua where numInscripcion = :numInscripcion")
            		.setParameter("numInscripcion", tbDetalleClienteMedidor.getNumInscripcion());
                
                TbConexionAgua tbConexionAgua = (TbConexionAgua) q.uniqueResult();
                if (tbConexionAgua != null) {
                    tbConexionAgua.setIdUbicacionCajaAguaT(tbDetalleClienteMedidor.getIdUbicacionMedidorT());
                    tbConexionAgua.setIdMaterialCajaAguaT(tbDetalleClienteMedidor.getIdTipoCajaT());
                    tbConexionAgua.setIdMarcoTapaT(tbDetalleClienteMedidor.getIdEstadoCajaMedidorT());
                    session.merge(tbConexionAgua);
                }
                String movimiento = "";
                String mensaje = "UD. SERÁ REDIRIGIDO A  LA PANTALLA ACTUALIZACI&Oacute;N HIST&Oacute;RICA DE MEDIDORES.";
                Integer id_origen = 0;
                Fecha f = new Fecha(tbDetalleClienteMedidor.getFechaInstalacion());
                q = session.createQuery("FROM TbSuministro where numInscripcion = :numInscripcion")
            		.setParameter("numInscripcion", tbDetalleClienteMedidor.getNumInscripcion());
                
                TbSuministro tbSuministro = (TbSuministro)q.uniqueResult();
                
                if (tbDetalleClienteMedidor.getIdTipoMovT().equalsIgnoreCase(Parametro.IdTipoMovimientoT_INSTALACION.getVal())) {
                    movimiento = Parametro.IdTipoMovimientoT_INSTALACION.getDescripcion();
                    id_origen = Parametro.IdOrigenLectura_LECTURAPORINSTALACION.getInt(); //20
                    idTipoLectura = Parametro.idTipoLectura_MEDICION_INICIAL.getVal();
//                    mensaje = this.administrarPadronLecturasDAOLocal.generarVolumenPromedioSuministro(session, tbDetalleClienteMedidor.getNumInscripcion(), f.getAnio(), f.getMes() + 1);
                    activarTomaLecturaSuministro(session, tbSuministro);
                }
                if (tbDetalleClienteMedidor.getIdTipoMovT().equalsIgnoreCase(Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getVal())) {
                    movimiento = Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getDescripcion();
                    id_origen = Parametro.IdOrigenLectura_LECTURAPORRETIRODEFINITIVO.getInt(); //40
                    idTipoLectura = Parametro.idTipoLectura_MEDICION_RETIRO_DEFINITIVO.getVal();
                }
                if (tbDetalleClienteMedidor.getIdTipoMovT().equalsIgnoreCase(Parametro.IdTipoMovimientoT_REINSTALACION.getVal())) {
                    movimiento = Parametro.IdTipoMovimientoT_REINSTALACION.getDescripcion();
                    id_origen = Parametro.IdOrigenLectura_LECTURAPORREINSTALACION.getInt(); //30
                    idTipoLectura = Parametro.idTipoLectura_MEDICION_REINSTALACION.getVal();
//                    mensaje = this.administrarPadronLecturasDAOLocal.generarVolumenPromedioSuministro(session, tbDetalleClienteMedidor.getNumInscripcion(), f.getAnio(), f.getMes() + 1);
                    activarTomaLecturaSuministro(session, tbSuministro);
                }
                if (tbDetalleClienteMedidor.getIdTipoMovT().equalsIgnoreCase(Parametro.IdTipoMovimientoT_RETIRO_TEMPORAL.getVal())) {
                    movimiento = Parametro.IdTipoMovimientoT_RETIRO_TEMPORAL.getDescripcion();
                    idTipoLectura = Parametro.idTipoLectura_MEDICION_RETIRO_TEMPORAL.getVal();
                    id_origen = Parametro.IdOrigenLectura_LECTURAPORRETIROTEMPORAL.getInt(); //50
                }
                exito = exito + mensaje;
                fechaSubidaLectura = Calendar.getInstance().getTime();
                TbHistoricoLecturas historicoLecturas = new TbHistoricoLecturas();
                historicoLecturas.setFechaLectura(tbDetalleClienteMedidor.getFechaInstalacion());
                historicoLecturas.setFlagAplicaGradualidad(Boolean.FALSE);
                historicoLecturas.setIdMedidor(tbDetalleClienteMedidor.getIdMedidor());
                historicoLecturas.setIdTipoLecturaT(idTipoLectura);
                historicoLecturas.setIdOrigenLectura(id_origen);
                historicoLecturas.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                historicoLecturas.setEstadoLectura(Parametro.idEstadoLecturaT_LEIDA.getInt());
                historicoLecturas.setLecturaDiametroMayor(tbDetalleClienteMedidor.getLecturaInicial());
                historicoLecturas.setLecturaDiametroMenor(0);
                historicoLecturas.setFechaSubidaLectura(fechaSubidaLectura);
                historicoLecturas.setLecturaFacturable(Boolean.TRUE);
                historicoLecturas.setLecturaFlagCriticada(Boolean.FALSE);
                historicoLecturas.setLecturaFlagFinal(Boolean.TRUE);
                historicoLecturas.setIdTipoObservacionT(Parametro.DescEmpresaPrestadora.getVal());
                
                String hql = """
	        		FROM TbCicloMedicion cm
					WHERE cm.tbCicloMedicionPK.idProvinciaCiclo = :idProvinciaCiclo
					AND cm.tbCicloMedicionPK.idDistritoCiclo = :idDistritoCiclo
					AND cm.tbCicloMedicionPK.idCiclo = :idCiclo
					ORDER BY cm.tbCicloMedicionPK.idPeriodoAnio DESC, cm.tbCicloMedicionPK.idPeriodoMes DESC
        		""";
                
                TbCicloMedicion tbCicloMedicion = (TbCicloMedicion) session.createNamedQuery(hql, TbCicloMedicion.class)
                    .setParameter("idProvinciaCiclo", tbSuministro.getIdProvincia())
                    .setParameter("idDistritoCiclo", tbSuministro.getIdDistrito())
                    .setParameter("idCiclo", tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo())
                    .setMaxResults(1)
                    .uniqueResult();
                
                TbPeriodo tbPeriodo = null;
                
                if(tbCicloMedicion != null){
                    tbPeriodo = (TbPeriodo) session.get(TbPeriodo.class, new TbPeriodoPK(tbCicloMedicion.getTbCicloMedicionPK().getIdPeriodoAnio(), tbCicloMedicion.getTbCicloMedicionPK().getIdPeriodoMes()));
                }else{
                    tbPeriodo = (TbPeriodo) session.get(TbPeriodo.class, new TbPeriodoPK(f.getAnio(), f.getMes() + 1));
                }
                
                if (tbPeriodo == null) {
                    throw new ExceptionComercial("PERIODO DE FECHA DE INSTALACIÓN O RETIRO DEL MEDIDOR NO ENCONTRADO");
                }
                
                historicoLecturas.setTbPeriodo(tbPeriodo);
                verlog.debug(tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio() + "----" + tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
                historicoLecturas.setTbSuministro(new TbSuministro(tbDetalleClienteMedidor.getNumInscripcion()));
                session.save(historicoLecturas);
//                session.flush();

                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion(movimiento + " DE MEDIDOR, POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(tbDetalleClienteMedidor.getFechaInstalacion());
                comportamientoComercial.setIdTipoAnexo("100");
                comportamientoComercial.setNumAnexo(tbDetalleClienteMedidor.getIdMedidor());
                comportamientoComercial.setTbSuministro(new TbSuministro(tbDetalleClienteMedidor.getNumInscripcion()));
                session.save(comportamientoComercial);
//                session.flush();
                ban = administrarMedidorDAOLocal.actualizarDatosClienteMedidor(session, tbDetalleClienteMedidor);
                tx.commit();
                TbSecuenciaLectura tbSecuenciaLectura = beanBindingMedicionDAOLocal.buscar_TbSecuenciaLectura(session, tbDetalleClienteMedidor.getNumInscripcion());

                if (tbDetalleClienteMedidor.getIdTipoMovT().trim().equals(Parametro.IdTipoMovimientoT_INSTALACION.getVal()) && tbSecuenciaLectura == null) {
                    List<se_TableBeanBinding_UsuariosPorSistema> lista = seguridadDelegate.listaUsuariosPorSistema(Parametro.IdArea_MEDICION.getInt());
                    for (se_TableBeanBinding_UsuariosPorSistema usuarioCat : lista) {
                        int idProvinciaUsuario = usuarioCat.getProvincia();
                        int idDistritoUsuario = usuarioCat.getDistrito();
                        if (idProvinciaUsuario == 0 || (idProvinciaUsuario == tbDetalleClienteMedidor.getIdProvincia() && (idDistritoUsuario == 0 || idDistritoUsuario == tbDetalleClienteMedidor.getIdDistrito()))) {
//                            String msj = "SECUENCIAR AL  SUMINISTRO Nro:" + tbDetalleClienteMedidor.getNumInscripcion() + " CON MEDIDOR " + tbDetalleClienteMedidor.getIdMedidor() + "";
//                            administrarAlertasDAO.guardarNotificacion(tbDetalleClienteMedidor.getUsuario(), usuarioCat.getId_usuario(), msj);

                        }
                    }
                }
                if (tbDetalleClienteMedidor.getIdTipoMovT().trim().equals(Parametro.IdTipoMovimientoT_RETIRO_TEMPORAL.getVal())){
                    alertarRetiroTemporalMedidorUsuariosSistema_X_DetalleCliente_Medidor(Parametro.IdArea_MEDICION.getInt(),tbDetalleClienteMedidor);
                    alertarRetiroTemporalMedidorUsuariosSistema_X_DetalleCliente_Medidor(Parametro.IdArea_COMERCIALIZACION.getInt(),tbDetalleClienteMedidor);
                }
            } else {
                exito = ban;
            }
        } catch (Exception exception) {
            ban = exception.getMessage();
            if (tx != null) {
                tx.rollback();
            }
            throw exception;
        } finally {
            Sesion.cerrarSession(session);
        }
        return exito;
    }
    private void activarTomaLecturaSuministro(Session s, TbSuministro tbSuministro){
        if(tbSuministro != null && tbSuministro.isFlagImpedimentoTomaLecturas()){
            tbSuministro.setFlagImpedimentoTomaLecturas(Boolean.FALSE);
            s.merge(tbSuministro);
            s.flush();
            registrarComportamientoComercialActivarCortarTomaLectura(s, tbSuministro, tbSuministro.isFlagImpedimentoTomaLecturas());
        }
    }
    private void registrarComportamientoComercialActivarCortarTomaLectura(Session s,TbSuministro tbSuministro,boolean flagTomaLectura){
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        String motivo = flagTomaLectura?"CORTÓ":"ACTIVÓ";
        String idTipoAnexo = flagTomaLectura?Parametro.IdAnexo_CORTAR_TOMA_LECTURA.getVal():Parametro.IdAnexo_ACTIVAR_TOMA_LECTURA.getVal();
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SE " + motivo + " TOMA DE LECTURA POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(new Fecha().getDate());
        comportamientoComercial.setIdTipoAnexo(idTipoAnexo);
        comportamientoComercial.setNumAnexo("" + servicioUsuario.getDniUsuario());
        comportamientoComercial.setTbSuministro(tbSuministro);            
        s.persist(comportamientoComercial);
        s.flush();
    }
    @Override
    public void actualizarTbDetalleClienteMedidorBusiness(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        Session session = null;
        Transaction tx = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            session.merge(tbDetalleClienteMedidor);
            Query<TbConexionAgua> q = session.createQuery("FROM TbConexionAgua where numInscripcion = numInscripcion", TbConexionAgua.class)
        		.setParameter("numInscripcion", tbDetalleClienteMedidor.getNumInscripcion());
            
            TbConexionAgua tbConexionAgua = q.uniqueResult();
            if (tbConexionAgua != null) {
                tbConexionAgua.setIdUbicacionCajaAguaT(tbDetalleClienteMedidor.getIdUbicacionMedidorT());
                tbConexionAgua.setIdMaterialCajaAguaT(tbDetalleClienteMedidor.getIdTipoCajaT());
                tbConexionAgua.setIdMarcoTapaT(tbDetalleClienteMedidor.getIdEstadoCajaMedidorT());
                session.merge(tbConexionAgua);
            }
            administrarMedidorDAOLocal.actualizarDatosClienteMedidor(session, tbDetalleClienteMedidor);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarTbDetalleClienteMedidorBusiness(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        Session session = null;
        Transaction tx = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            session.delete(tbDetalleClienteMedidor);
            session.delete(tbDetalleClienteMedidor.getTbClienteMedidorHistorico());
            administrarMedidorDAOLocal.actualizarDatosClienteMedidor(session, tbDetalleClienteMedidor);
            registrarComportamientoComercialEliminacionMovimientoMedidor(session, tbDetalleClienteMedidor);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }
    private void descartarRetirarDefinitivoMedidorDesdePruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion,Session session) throws Exception{
        TbMedidoresInoperativos   tbMedidoresInoperativos = null;
        TbMovimientoMedidor tbMovimientoMedidor = tbPruebaContrastacion.getTbMovimientoMedidor();
        TbMedidor tbMedidor = (TbMedidor)session.createNamedQuery("TbMedidor.findByIdMedidor")
    		.setParameter("idMedidor", tbPruebaContrastacion.getIdMedidor())
    		.uniqueResult();
        
        tbMedidoresInoperativos = administrarMedidorDAOLocal.buscarMedidorInoperativo(session, tbMedidor.getIdMedidor());
        if(tbMedidoresInoperativos == null){
            tbMedidoresInoperativos = new TbMedidoresInoperativos();
        }
        tbMedidoresInoperativos.setIdMotivoT(Parametro.IdTipoMotivoDescarte_DESCARTE_DEFINITIVO.getVal());
        Parametro param = Parametro.getResultadoContrastacion(tbPruebaContrastacion.getIdResultadoT());
        tbMedidoresInoperativos.setObservacion("SE DESCARTÁ EN PRUEBA DE CONTRASTACION Nro: "+tbPruebaContrastacion.getNumPrueba()+", RESULTADO DE MEDIDOR EN PRUEBA: "+param.getDescripcion());

        tbMedidoresInoperativos.setNumMovimiento(tbMovimientoMedidor.getNumMovimiento());
        tbMedidoresInoperativos.setFecha(tbPruebaContrastacion.getFecha());
        tbMedidoresInoperativos.setVigente(Boolean.TRUE);

        tbMedidoresInoperativos.setTbMedidor(tbMedidor);
        session.saveOrUpdate(tbMedidoresInoperativos);
        tbMedidor.setIdEstadoMedidorT(Parametro.IdEstadoMedidorT_DESCARTADO.getVal());
        session.merge(tbMedidor);
        if(tbPruebaContrastacion.getNumInscrip() != null){
            TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistoricoUltimo = null;
            TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistorico = null;
            tbDetalleClienteMedidorHistoricoUltimo = (TbDetalleClienteMedidorHistorico)session.createNamedQuery("TbDetalleClienteMedidorHistorico.findUltMovimientoByIdMedidor")
                    .setParameter("idMedidor", tbMedidor.getIdMedidor())
                    .setMaxResults(1).uniqueResult();
            if(tbDetalleClienteMedidorHistoricoUltimo != null){
                tbDetalleClienteMedidorHistorico = new TbDetalleClienteMedidorHistorico();
                tbDetalleClienteMedidorHistorico.setLecturaInicial(tbDetalleClienteMedidorHistoricoUltimo.getLecturaInicial());
                tbDetalleClienteMedidorHistorico.setIdMedidor(tbMedidor.getIdMedidor());
                TbSuministro sum_obj = (TbSuministro)session.createNamedQuery("TbSuministro.findByNumInscripcion").setParameter("numInscripcion", tbPruebaContrastacion.getNumInscrip()).uniqueResult();
                tbDetalleClienteMedidorHistorico.setNumInscripcion(sum_obj.getNumInscripcion());
                tbDetalleClienteMedidorHistorico.setIdDistrito(sum_obj.getIdDistrito());
                tbDetalleClienteMedidorHistorico.setIdProvincia(sum_obj.getIdProvincia());

                tbDetalleClienteMedidorHistorico.setRutaLectura(tbDetalleClienteMedidorHistoricoUltimo.getRutaLectura());           
                tbDetalleClienteMedidorHistorico.setIdMotivoT(Parametro.IdMotivoComabioMedidorT_POR_REEMPLAZO.getVal());
                tbDetalleClienteMedidorHistorico.setIdTipoMovT(Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getVal());
                tbDetalleClienteMedidorHistorico.setFlagDefinitivo(tbDetalleClienteMedidorHistoricoUltimo.getFlagDefinitivo());
                tbDetalleClienteMedidorHistorico.setFlagPunteroGirando(tbDetalleClienteMedidorHistoricoUltimo.getFlagPunteroGirando());
                tbDetalleClienteMedidorHistorico.setFlagPrecintoSeguridad(tbDetalleClienteMedidorHistoricoUltimo.getFlagPrecintoSeguridad());
                tbDetalleClienteMedidorHistorico.setFlagVisorImposibilidadLectura(tbDetalleClienteMedidorHistoricoUltimo.getFlagVisorImposibilidadLectura());
                tbDetalleClienteMedidorHistorico.setIdUbicacionMedidorT(tbDetalleClienteMedidorHistoricoUltimo.getIdUbicacionMedidorT());
                tbDetalleClienteMedidorHistorico.setIdEstadoCajaMedidorT(tbDetalleClienteMedidorHistoricoUltimo.getIdEstadoCajaMedidorT());
                tbDetalleClienteMedidorHistorico.setIdTipoCajaT(tbDetalleClienteMedidorHistoricoUltimo.getIdTipoCajaT());
                tbDetalleClienteMedidorHistorico.setObservaciones("SE RETIRO DEFINITIVAMENTE EN PRUEBA DE CONTRASTACION Nro "+tbPruebaContrastacion.getNumPrueba() +", RESULTADO DE MEDIDOR EN PRUEBA: "+param.getDescripcion());
                tbDetalleClienteMedidorHistorico.setFechaInstalacion(tbPruebaContrastacion.getFecha());
                tbDetalleClienteMedidorHistorico.setFechaProceso(Calendar.getInstance().getTime());
                tbDetalleClienteMedidorHistorico.setUsuario(this.servicioUsuario.getDniUsuario());
                registrarRetiroDefinitivoMedidorSuministro(session, tbDetalleClienteMedidorHistorico);
            }
            
        }
        
    }
    private void retirarMedidorDeclaradoInoperativoASuministro(TbPruebaContrastacion tbPruebaContrastacion,Session session) throws Exception{
        if(tbPruebaContrastacion.getNumInscrip() != null){
            Parametro param = Parametro.getResultadoContrastacion(tbPruebaContrastacion.getIdResultadoT());
            String medidor = tbPruebaContrastacion.getIdMedidor();
            TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistoricoUltimo = null;
            TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistorico = null;
            tbDetalleClienteMedidorHistoricoUltimo = (TbDetalleClienteMedidorHistorico)session.createNamedQuery("TbDetalleClienteMedidorHistorico.findUltMovimientoByIdMedidor")
                    .setParameter("idMedidor", medidor)
                    .setMaxResults(1).uniqueResult();
            if(tbDetalleClienteMedidorHistoricoUltimo != null){
                tbDetalleClienteMedidorHistorico = new TbDetalleClienteMedidorHistorico();
                tbDetalleClienteMedidorHistorico.setLecturaInicial(tbDetalleClienteMedidorHistoricoUltimo.getLecturaInicial());
                tbDetalleClienteMedidorHistorico.setIdMedidor(medidor);
                TbSuministro sum_obj = (TbSuministro)session.createNamedQuery("TbSuministro.findByNumInscripcion").setParameter("numInscripcion", tbPruebaContrastacion.getNumInscrip()).uniqueResult();
                tbDetalleClienteMedidorHistorico.setNumInscripcion(sum_obj.getNumInscripcion());
                tbDetalleClienteMedidorHistorico.setIdDistrito(sum_obj.getIdDistrito());
                tbDetalleClienteMedidorHistorico.setIdProvincia(sum_obj.getIdProvincia());

                tbDetalleClienteMedidorHistorico.setRutaLectura(tbDetalleClienteMedidorHistoricoUltimo.getRutaLectura());           
                tbDetalleClienteMedidorHistorico.setIdMotivoT(Parametro.IdMotivoComabioMedidorT_POR_REEMPLAZO.getVal());
                tbDetalleClienteMedidorHistorico.setIdTipoMovT(Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getVal());
                tbDetalleClienteMedidorHistorico.setFlagDefinitivo(tbDetalleClienteMedidorHistoricoUltimo.getFlagDefinitivo());
                tbDetalleClienteMedidorHistorico.setFlagPunteroGirando(tbDetalleClienteMedidorHistoricoUltimo.getFlagPunteroGirando());
                tbDetalleClienteMedidorHistorico.setFlagPrecintoSeguridad(tbDetalleClienteMedidorHistoricoUltimo.getFlagPrecintoSeguridad());
                tbDetalleClienteMedidorHistorico.setFlagVisorImposibilidadLectura(tbDetalleClienteMedidorHistoricoUltimo.getFlagVisorImposibilidadLectura());
                tbDetalleClienteMedidorHistorico.setIdUbicacionMedidorT(tbDetalleClienteMedidorHistoricoUltimo.getIdUbicacionMedidorT());
                tbDetalleClienteMedidorHistorico.setIdEstadoCajaMedidorT(tbDetalleClienteMedidorHistoricoUltimo.getIdEstadoCajaMedidorT());
                tbDetalleClienteMedidorHistorico.setIdTipoCajaT(tbDetalleClienteMedidorHistoricoUltimo.getIdTipoCajaT());
                tbDetalleClienteMedidorHistorico.setObservaciones("SE RETIRO DEFINITIVAMENTE EN PRUEBA DE CONTRASTACION Nro "+tbPruebaContrastacion.getNumPrueba() +", RESULTADO DE MEDIDOR EN PRUEBA: "+param.getDescripcion());
                tbDetalleClienteMedidorHistorico.setFechaInstalacion(tbPruebaContrastacion.getFecha());
                tbDetalleClienteMedidorHistorico.setFechaProceso(Calendar.getInstance().getTime());
                tbDetalleClienteMedidorHistorico.setUsuario(this.servicioUsuario.getDniUsuario());
                registrarRetiroDefinitivoMedidorSuministro(session, tbDetalleClienteMedidorHistorico);
            }
            
        }
        
    }
    @Override
    public void registrarTbPruebaContrastacionBusiness(TbPruebaContrastacion tbPruebaContrastacion,boolean medidorParaDescartar) throws Exception {
        Session session = null;
        Transaction tx = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            session.persist(tbPruebaContrastacion);
            if(medidorParaDescartar){
                descartarRetirarDefinitivoMedidorDesdePruebaContrastacion(tbPruebaContrastacion, session);
            }
            if (tbPruebaContrastacion.getNumInscrip() != null) {
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion("PRUEBA DE CONTRASTACIÓN " + tbPruebaContrastacion.getNumPrueba() + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(tbPruebaContrastacion.getFecha());
                comportamientoComercial.setIdTipoAnexo("101");
                comportamientoComercial.setNumAnexo("" + tbPruebaContrastacion.getNumPrueba());
                comportamientoComercial.setTbSuministro((TbSuministro) session.get(TbSuministro.class, tbPruebaContrastacion.getNumInscrip()));
                session.persist(comportamientoComercial);
            }
            administrarMedidorDAOLocal.actualizarUltimaFechaContrastacion(session, tbPruebaContrastacion);
            
            String hql = """
        		from TbReclamoMedidorPc as o 
        		where o.idMedidor= :idMedidor 
        		order by o.idCorrReclamoMedidorPc desc
        		""";
            
            List<TbReclamoMedidorPc> lista_medidorPc = session.createQuery(hql, TbReclamoMedidorPc.class)
        		.setParameter("idMedidor", tbPruebaContrastacion.getIdMedidor())
        		.list();
            
            if (lista_medidorPc != null && lista_medidorPc.size() > 0) {
                TbReclamoMedidorPc medidorPc = lista_medidorPc.get(0);
                if (medidorPc.getIdResultadoT() == null) {
                    medidorPc.setFechaPc(tbPruebaContrastacion.getFecha());
                    medidorPc.setIdResultadoT(tbPruebaContrastacion.getIdResultadoT());
                    medidorPc.setNumPrueba(tbPruebaContrastacion.getNumPrueba());
                    session.merge(medidorPc);
                }
            }
            asignarPruebaContrastacionToTbMedidorEnvioLaboratorio(tbPruebaContrastacion, session);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn(e.toString(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }
    private void asignarPruebaContrastacionToTbMedidorEnvioLaboratorio(TbPruebaContrastacion tbPruebaContrastacion, Session session){
        if(session != null){
            TbMedidorEnvioLaboratorio tbMedidorEnvioLaboratorio = null;
            tbMedidorEnvioLaboratorio = (TbMedidorEnvioLaboratorio)session.createNamedQuery("TbMedidorEnvioLaboratorio.findUltEnvioByTbMedidor")
                    .setParameter("idMedidor", tbPruebaContrastacion.getIdMedidor())
                    .setMaxResults(1).uniqueResult();
            if(tbMedidorEnvioLaboratorio != null && tbMedidorEnvioLaboratorio.getTbPruebaContrastacion() == null){
                tbMedidorEnvioLaboratorio.setTbPruebaContrastacion(tbPruebaContrastacion);
                session.merge(tbMedidorEnvioLaboratorio);
            }
        }
        
    }
    @Override
    public void actualizarTbPruebaContrastacionBusiness(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        Session session = null;
        Transaction tx = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            session.merge(tbPruebaContrastacion);
            administrarMedidorDAOLocal.actualizarUltimaFechaContrastacion(session, tbPruebaContrastacion);

            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn(e.toString(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarTbPruebaContrastacionBusiness(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        Session session = null;
        Transaction tx = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            session.delete(tbPruebaContrastacion);
            administrarMedidorDAOLocal.actualizarUltimaFechaContrastacion(session, tbPruebaContrastacion);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn(e.toString(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }
    
    @Override
    public TbMedidorEnvioLaboratorio obtenerTbMedidorEnvioLaboratorioByCodMedidor(String id_medidor) throws Exception {
        Session session = null;
        Long numero = null;
        TbMedidorEnvioLaboratorio tbMedidorEnvioLaboratorio = null;
        try {
            session = Sesion.getSesionComercial();
            tbMedidorEnvioLaboratorio = administrarMedidorDAOLocal.obtenerTbMedidorEnvioLaboratorioByCodMedidor(session, id_medidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbMedidorEnvioLaboratorio;
    }
    @Override
    public boolean medidorTieneEnvioLaboratorioPendiente(String id_medidor) throws Exception {
        Session session = null;
        boolean flag = false;
        TbMedidorEnvioLaboratorio tbMedidorEnvioLaboratorio = null;
        try {
            session = Sesion.getSesionComercial();
            tbMedidorEnvioLaboratorio = administrarMedidorDAOLocal.obtenerTbMedidorEnvioLaboratorioByCodMedidor(session, id_medidor);
            if(tbMedidorEnvioLaboratorio != null && tbMedidorEnvioLaboratorio.getTbPruebaContrastacion() == null){
                flag = true;
            }
        } finally {
            Sesion.cerrarSession(session);
        }
        return flag;
    }
    
    @Override
    public TbMedidorEnvioLaboratorio enviarMedidorToLaboratorio(DatosEnvioMedidorLaboratorio datosEnvioMedidorLaboratorio) throws Exception {
        TbMedidorEnvioLaboratorio tbMedidorEnvioLaboratorio = null;
        Session session = null;
        Date now = Calendar.getInstance().getTime();
        try{
            if(datosEnvioMedidorLaboratorio != null){
                session = Sesion.getSesionComercial();
                TbMedidor tbMedidor = (TbMedidor)session.createNamedQuery("TbMedidor.findByIdMedidor")
            		.setParameter("idMedidor", datosEnvioMedidorLaboratorio.getIdMedidor())
            		.uniqueResult();
                
                if(tbMedidor == null){
                    throw new ExceptionComercial("MEDIDOR NO ENCONTRADO");
                }
                if(tbMedidor.getIdEstadoMedidorT().equals(Parametro.IdEstadoMedidorT_DESCARTADO.getVal())){
                    throw new ExceptionComercial("EL MEDIDOR SE ENCUENTRA "+Parametro.IdEstadoMedidorT_DESCARTADO.getDescripcion());
                }
                tbMedidorEnvioLaboratorio = new TbMedidorEnvioLaboratorio();
                tbMedidorEnvioLaboratorio.setTbMedidor(tbMedidor);
                tbMedidorEnvioLaboratorio.setUsuarioRegistro(datosEnvioMedidorLaboratorio.getUsuarioRegistro());
                tbMedidorEnvioLaboratorio.setIdMotivoEnvioLaboratorioT(datosEnvioMedidorLaboratorio.getIdMotivoEnvio());
                tbMedidorEnvioLaboratorio.setFechaEnvio(now);
                Fecha fechaCitacion = new Fecha(datosEnvioMedidorLaboratorio.getFechaCitacion());
                tbMedidorEnvioLaboratorio.setFechaCitacion(fechaCitacion.getDate());
                tbMedidorEnvioLaboratorio.setHoraCitacion(datosEnvioMedidorLaboratorio.getHoraCitacion());
                tbMedidorEnvioLaboratorio.setLectura(datosEnvioMedidorLaboratorio.getLectura());
                session.save(tbMedidorEnvioLaboratorio);
                session.flush();
            }else{
                throw new ExceptionComercial("DATOS VACÍOS");
            }
        }finally {
            Sesion.cerrarSession(session);
        }
        
        return tbMedidorEnvioLaboratorio;
    }
    
    @Override
    public String obtenerMedidorAsignadoSuministro(Long numInscripcion)throws Exception{
        String numMedidorAsignado = null;
        Session session = null;
        try{
            session = Sesion.getSesionComercial();
            numMedidorAsignado = administrarMedidorDAOLocal.obtenerMedidorAsignadoSuministro(session, numInscripcion);
        }finally {
            Sesion.cerrarSession(session);
        }
        return numMedidorAsignado;
    }
    private void alertarRetiroTemporalMedidorUsuariosSistema_X_DetalleCliente_Medidor(int idArea,TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception{
        List<se_TableBeanBinding_UsuariosPorSistema> lista = seguridadDelegate.listaUsuariosPorSistema(idArea);
        for (se_TableBeanBinding_UsuariosPorSistema usuarioCat : lista) {
            int idProvinciaUsuario = usuarioCat.getProvincia();
            int idDistritoUsuario = usuarioCat.getDistrito();
            if (idProvinciaUsuario == 0 || (idProvinciaUsuario == tbDetalleClienteMedidor.getIdProvincia() && (idDistritoUsuario == 0 || idDistritoUsuario == tbDetalleClienteMedidor.getIdDistrito()))) {
                Fecha fechaRetiro = new Fecha(tbDetalleClienteMedidor.getFechaInstalacion());
                String msj =  "SE HA RETIRADO TEMPORALMENTE EL MEDIDOR Nro: " + tbDetalleClienteMedidor.getIdMedidor() + " AL  SUMINISTRO :" + tbDetalleClienteMedidor.getNumInscripcion() +" EL DÍA "+fechaRetiro.getFecha();

            }
        }
    }
    private void registrarComportamientoComercialEliminacionMovimientoMedidor(Session s, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbSuministro tbSuministro = null;
        tbSuministro = (TbSuministro)s.createNamedQuery("TbSuministro.findByNumInscripcion")
                .setParameter("numInscripcion", tbDetalleClienteMedidor.getNumInscripcion())
                .uniqueResult();
        if(tbSuministro==null){
            throw new ExceptionComercial("SUMINITRO NO ENCONTRADO");
        }
        
        Parametro param = Parametro.getTipoMovimientoDetalleClienteMedidor(tbDetalleClienteMedidor.getIdTipoMovT());
        if(param ==null){
            throw new ExceptionComercial("TIPO DE MOVIMIENTO NO ENCONTRADO: "+tbDetalleClienteMedidor.getIdTipoMovT());
        }
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SE ELIMINÓ DETALLE CLIENTE MEDIDOR TIPO: " +param.getDescripcion()+ ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ELIMINACION_DETALLE_CLIENTE_MEDIDOR.getVal());
        comportamientoComercial.setNumAnexo(tbDetalleClienteMedidor.getNumDetalle().toString());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.persist(comportamientoComercial);
    }
    
    @Override
    public List<BeanGestionMedidores> obtenerResumenGestionMedidores(Integer idProvincia, Integer idDistrito, Integer idSector) throws Exception {
        List<BeanGestionMedidores> lista = new ArrayList<BeanGestionMedidores>();
        Session session = null;
        try{
            session = Sesion.getSesionComercial();
            if (idSector == -1) {
                List<TbSectorComercial> sectores = tbSectorComercialFacadeLocal.buscaSectoresComerciales(session, idProvincia, idDistrito);
                for (TbSectorComercial sc:sectores) {
                    lista.addAll(getResumenGestionMedidoresPorSector(session, idProvincia, idDistrito, sc.getTbSectorComercialPK().getIdSectorComercial()));
                }
            } else {
                lista = getResumenGestionMedidoresPorSector(session, idProvincia, idDistrito, idSector);
            }            
        } finally {
            Sesion.cerrarSession(session);
        } 
        return lista;
    }
    
    private List<BeanGestionMedidores> getResumenGestionMedidoresPorSector(Session s, Integer idProv, Integer idDist, Integer idSect) throws Exception {
        List<BeanGestionMedidores> list = administrarMedidorDAOLocal.obtenerResumenGestionMedidores(s, idProv, idDist, idSect);
        agregarTotalesGestionMedidores(list);
        return list;
    }
    
    private void agregarTotalesGestionMedidores(List<BeanGestionMedidores> lista) throws Exception{
        BeanGestionMedidores bgm;   
        BeanGestionMedidores bgmAux;
        if (lista != null && !lista.isEmpty()) {
            bgmAux = lista.get(0);
            bgm = new BeanGestionMedidores(bgmAux);
            for (BeanGestionMedidores gm:lista) {
                bgm.setActMedOpHasta5anios(bgm.getActMedOpHasta5anios()+gm.getActMedOpHasta5anios());
                bgm.setActMedOpMas5anios(bgm.getActMedOpMas5anios() + gm.getActMedOpMas5anios());             
                bgm.setActMedAvHasta1anio(bgm.getActMedAvHasta1anio()+ gm.getActMedAvHasta1anio());
                bgm.setActMedAvMas1anio(bgm.getActMedAvMas1anio()+ gm.getActMedAvMas1anio());
                bgm.setActSinMedidor(bgm.getActSinMedidor()+ gm.getActSinMedidor());
                bgm.setCortMedOpHasta5anios(bgm.getCortMedOpHasta5anios()+gm.getCortMedOpHasta5anios());
                bgm.setCortMedOpMas5anios(bgm.getCortMedOpMas5anios() + gm.getCortMedOpMas5anios());             
                bgm.setCortMedAvHasta1anio(bgm.getCortMedAvHasta1anio()+ gm.getCortMedAvHasta1anio());
                bgm.setCortMedAvMas1anio(bgm.getCortMedAvMas1anio()+ gm.getCortMedAvMas1anio());
                bgm.setCortSinMedidor(bgm.getCortSinMedidor()+ gm.getCortSinMedidor());
            }
            lista.add(bgm);            
        }        
    }
    
    @Override
    public List<BeanGestionMedidoresDetalle> obtenerDetalleGestionMedidores(Integer idFiltro, Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCategoria) throws Exception {
        List<BeanGestionMedidoresDetalle> lista = null;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            verlog.info("filtro "+idFiltro + idProvincia + idDistrito + idSector + idCategoria);
            
            lista = s.createNamedQuery("BeanGestionMedidoresDetalle.getDetalleGestionMedidores", BeanGestionMedidoresDetalle.class)
	    		.setParameter("idFiltro", idFiltro)
	    		.setParameter("idProvincia", idProvincia)
	            .setParameter("idDistrito", idDistrito)
	            .setParameter("idSector", idSector)
	            .setParameter("idCategoria", idCategoria)
	            .list();
        } finally {
            Sesion.cerrarSession(s);
        } 
        return lista;
    }
    
    @Override
    public TO_VerificacionMedidor buscarVerificacionInicial(String id) throws Exception {
        Session session = null;
        TO_VerificacionMedidor toVerificacionMedidor = null;
        try {
            session = Sesion.getSesionComercial();
            toVerificacionMedidor = administrarMedidorDAOLocal.buscarVerificacionInicial(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
        return toVerificacionMedidor;
    }
   
    @Override
    public void guardarVerificacionInicial(TO_VerificacionMedidor toVerificacionMedidor) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            administrarMedidorDAOLocal.guardarVerificacionInicial(session, toVerificacionMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
    }
    
    @Override
    public List<TO_VerificacionMedidor> buscarListaVerificacionPosterior(String id) throws Exception {
        Session session = null;
        List<TO_VerificacionMedidor> listaVerificacionMedidor = null;
        try {
            session = Sesion.getSesionComercial();
            listaVerificacionMedidor = administrarMedidorDAOLocal.buscarListaVerificacionPosterior(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
        return listaVerificacionMedidor;
    }
    
    @Override
    public Long obtenerSuministroAsignadoMedidor(String idMedidor)throws Exception{
        Session session = null;
        Long numSuministroAsignado = null;
        try {
            session = Sesion.getSesionComercial();
            numSuministroAsignado = administrarMedidorDAOLocal.obtenerSuministroAsignadoMedidor(session, idMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return numSuministroAsignado;
    }
    
    private static Logger verlog = LoggerFactory.getLogger(AdministrarMedidorBusiness.class);
}
