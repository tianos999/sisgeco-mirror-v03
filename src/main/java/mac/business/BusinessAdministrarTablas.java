/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;

import comercial.dao.entity.TbBasesEnVentaFacadeLocal;
import comercial.dao.entity.TbChoferCisternaFacadeLocal;
import comercial.dao.entity.TbCisternaPlacasFacadeLocal;
import comercial.entity.TbBasesEnVenta;
import comercial.entity.TbChoferCisterna;
import comercial.entity.TbChoferCisternaPK;
import comercial.entity.TbCisternaPlacas;
import comercial.entity.TbEncuestador;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbNegociador;
import comercial.entity.TbNotificador;
import comercial.entity.TbNotificadorPK;
import comercial.entity.TbPozo;
import comercial.entity.TbProblemaResponsable;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbResponsableReclamosProblemas;
import comercial.entity.TbServicio;
import comercial.entity.TbSupervisorEncuesta;
import comercial.entity.TbTasaMunicipal;
import comercial.entity.TbTasaMunicipalHistorico;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbTipoReclamoProblemaMedioProbatorio;
import comercial.entity.TbTipoReclamoProblemaMedioProbatorioPK;
import comercial.entity.TbUsuarioEcoeficiencia;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Utiles_Convert_Entidad_TO;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import mac.dao.AdministrarTablasDAOLocal;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.mac_TableBeanBinding_TasasMunicipales;
import seguridad.servicios.ServicioUsuario;
import to.TO_BasesEnVenta;
import to.TO_ChoferCisterna;
import to.TO_CisternaPlacas;


/**
 *
 * @author pablojesus
 */
public class BusinessAdministrarTablas implements BusinessAdministrarTablasLocal {

    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private TbBasesEnVentaFacadeLocal tbBasesEnVentaFacadeLocal;
    @Autowired
    private TbCisternaPlacasFacadeLocal tbCisternaPlacasFacadeLocal;
    @Autowired
    private TbChoferCisternaFacadeLocal tbChoferCisternaFacadeLocal;
    

    public AdministrarTablasDAOLocal getAdministrarTablasDAOLocal() {
        return administrarTablasDAOLocal;
    }

    public void setAdministrarTablasDAOLocal(AdministrarTablasDAOLocal administrarTablasDAOLocal) {
        this.administrarTablasDAOLocal = administrarTablasDAOLocal;
    }

    @Override
    public void registrarServicio(TbServicio tbServicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.registrarServicio(s, tbServicio);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarServicio(TbServicio tbServicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarServicio(s, tbServicio);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public TbServicio buscarServicio(int num_servicio) throws Exception {
        Session s = null;
        TbServicio tbServicio = null;
        try {
            s = Sesion.getSesionComercial();
            tbServicio = administrarTablasDAOLocal.buscarServicio(s, num_servicio);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbServicio;
    }

    @Override
    public void eliminarServicio(TbServicio tbServicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarServicio(s, tbServicio);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbServicio> buscarTodosServicios() throws Exception {
        Session s = null;
        List<TbServicio> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarTodosServicios(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbTipoReclamoProblema buscarTipoReclamoProblema(Long id) throws Exception {
        Session s = null;
        TbTipoReclamoProblema problema;
        try {
            s = Sesion.getSesionComercial();
            problema = (TbTipoReclamoProblema) s.get(TbTipoReclamoProblema.class, id);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return problema;
    }

    @Override
    public void guardarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema, JSONArray arrayMedioProbatorio) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            s.save(reclamoProblema);
            s.flush();
            guardarMediosProbatorios(s, reclamoProblema, arrayMedioProbatorio);
            //s.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
//            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void eliminarTipoReclamoProblema(long id) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbTipoReclamoProblema reclamoProblema = (TbTipoReclamoProblema) s.get(TbTipoReclamoProblema.class, id);
            if (reclamoProblema == null) {
                throw new ExceptionComercial("TIPO RECLAMO PROBLEMA NO ENCONTRADO");
            }
            s.delete(reclamoProblema);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
//            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema, JSONArray arrayMedioProbatorio) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            s.update(reclamoProblema);
            guardarMediosProbatorios(s, reclamoProblema, arrayMedioProbatorio);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
//            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbNegociador buscarNegociador(String dni_negociador) {
        Session s = null;
        TbNegociador negociador = null;
        try {
            s = Sesion.getSesionComercial();
            negociador = (TbNegociador) s.get(TbNegociador.class, dni_negociador);
        } finally {
            Sesion.cerrarSession(s);
        }
        return negociador;
    }

    @Override
    public List<TbNegociador> buscarTodosNegociadores() {
        Session s = null;
        List<TbNegociador> negociadores = null;
        try {
            s = Sesion.getSesionComercial();
            negociadores = s.createQuery("from TbNegociador as o").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return negociadores;
    }

    @Override
    public void guardarTbNegociador(TbNegociador negociador) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            negociador.setDniUsuarioAlta(servicioUsuario.getDniUsuario());
            s.saveOrUpdate(negociador);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void guardarTbPozo(TbPozo pozo) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.saveOrUpdate(pozo);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbPozo buscarTbPozo(Long idPozo) {
        Session s = null;
        TbPozo pozo1 = null;
        try {
            s = Sesion.getSesionComercial();
            pozo1 = (TbPozo) s.get(TbPozo.class, idPozo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return pozo1;
    }

    @Override
    public void actualizarTbNegociador(TbNegociador negociador) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            negociador.setDniUsuarioAlta(servicioUsuario.getDniUsuario());
            s.update(negociador);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public TbCisternaPlacas buscarTbCisternaPlacas(long idCorrCisternaPlacas) {
        Session s = null;
        TbCisternaPlacas tbCisternaPlacas = null;
        try {
            s = Sesion.getSesionComercial();
            tbCisternaPlacas = tbCisternaPlacasFacadeLocal.find(s, idCorrCisternaPlacas);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCisternaPlacas;
    }

    @Override
    public TbCisternaPlacas registrarTbCisternaPlacas(TO_CisternaPlacas cisterna) throws Exception {
        Session s = null;
        TbCisternaPlacas tbCisternaPlacas = null;
        try {
            s = Sesion.getSesionComercial();
            tbCisternaPlacas = tbCisternaPlacasFacadeLocal.buscarPorPlaca(s, cisterna.getNumeroPlaca());
            verificarExistePlacaCisterna(tbCisternaPlacas);
            tbCisternaPlacas = getTbCisternaPlacas(new TbCisternaPlacas(), cisterna);
            setTbCisternasDatosRegistro(tbCisternaPlacas);
            tbCisternaPlacasFacadeLocal.create(s, tbCisternaPlacas);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCisternaPlacas;
    }

    private void verificarExistePlacaCisterna(TbCisternaPlacas cisterna) throws Exception {
        if (cisterna != null) {
            throw new ExceptionComercial("CISTERNA CON PLACA " + cisterna.getNumeroPlaca() + " YA EXISTE");
        }
    }

    private TbCisternaPlacas getTbCisternaPlacas(TbCisternaPlacas tbCisternaPlacas, TO_CisternaPlacas cisterna) throws Exception {
        tbCisternaPlacas.setIdTipoMedioDespachoT(cisterna.getIdTipoMedioDespachoT());
        tbCisternaPlacas.setNumeroPlaca(cisterna.getNumeroPlaca());
        tbCisternaPlacas.setTarjetaPropiedad(cisterna.getTarjetaPropiedad());
        tbCisternaPlacas.setNumCertificadoDesinfeccion(cisterna.getNumCertificadoDesinfeccion());
        tbCisternaPlacas.setFechaEmisionCertificado(new Fecha(cisterna.getFecEmisionCert()).getDate());
        tbCisternaPlacas.setFechaCaducidadCertificado(new Fecha(cisterna.getFecCaducidadCert()).getDate());
        tbCisternaPlacas.setNumAutorizacionSanitaria(cisterna.getNumAutorizacionSanitaria());
        return tbCisternaPlacas;
    }

    private void setTbCisternasDatosRegistro(TbCisternaPlacas cisterna) {
        cisterna.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        cisterna.setFechaRegistro(new Fecha().getDate());
    }

    @Override
    public TbCisternaPlacas actualizarTbCisternaPlacas(TO_CisternaPlacas cisterna) throws Exception {
        Session s = null;
        TbCisternaPlacas tbCisternaPlacas = null;
        try {
            s = Sesion.getSesionComercial();
            tbCisternaPlacas = tbCisternaPlacasFacadeLocal.find(s, cisterna.getIdCorrCisterna());
            verificarExisteCisternaActualizar(tbCisternaPlacas, cisterna.getIdCorrCisterna());
            verificarExistePlacaCisternaActualizar(s, tbCisternaPlacas, cisterna.getNumeroPlaca());
            tbCisternaPlacas = getTbCisternaPlacas(tbCisternaPlacas, cisterna);
            setTbCisternasDatosActualizacion(tbCisternaPlacas);
            tbCisternaPlacasFacadeLocal.edit(s, tbCisternaPlacas);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCisternaPlacas;
    }

    private void verificarExisteCisternaActualizar(TbCisternaPlacas cisterna, Long idCorrCisterna) throws Exception {
        if (cisterna == null) {
            throw new ExceptionComercial("CISTERNA CON ID " + idCorrCisterna + " NO REGISTRADA");
        }
    }

    private void verificarExistePlacaCisternaActualizar(Session s, TbCisternaPlacas cisterna, String placa) throws Exception {
        if (cisterna.getNumeroPlaca().compareTo(placa) != 0) {
            cisterna = tbCisternaPlacasFacadeLocal.buscarPorPlaca(s, placa);
            verificarExistePlacaCisterna(cisterna);
        }
    }

    private void setTbCisternasDatosActualizacion(TbCisternaPlacas cisterna) {
        cisterna.setIdUsuarioActualizacion(servicioUsuario.getDniUsuario());
        cisterna.setFechaActualizacion(new Fecha().getDate());
    }

    @Override
    public TO_CisternaPlacas buscarCisternaPorPlaca(String placa) {
        Session s = null;
        TO_CisternaPlacas toCisterna = null;
        TbCisternaPlacas tbCisterna;
        try {
            s = Sesion.getSesionComercial();
            tbCisterna = tbCisternaPlacasFacadeLocal.buscarPorPlaca(s, placa);
            verificarBusquedaCisterna(tbCisterna, placa);
            toCisterna = Utiles_Convert_Entidad_TO.convierteTbCisternaPlacasATO(tbCisterna);
        } finally {
            Sesion.cerrarSession(s);
        }
        return toCisterna;
    }

    private void verificarBusquedaCisterna(TbCisternaPlacas cisterna, String placa) {
        if (cisterna == null) {
            throw new ExceptionComercial("CISTERNA CON PLACA " + placa + " NO ENCONTRADA");
        }
    }

    @Override
    public TbLocalidadParametros registrarTbLocalidadParametros(TbLocalidadParametros tbLocalidadParametros) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.saveOrUpdate(tbLocalidadParametros);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbLocalidadParametros;
    }

    @Override
    public TbLocalidadParametros buscarTbLocalidadParametros(long idCorrLocalidadParametro) {
        Session s = null;
        TbLocalidadParametros tbLocalidadParametros = null;
        try {
            s = Sesion.getSesionComercial();
            tbLocalidadParametros = (TbLocalidadParametros) s.get(TbLocalidadParametros.class, idCorrLocalidadParametro);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbLocalidadParametros;
    }

    @Override
    public List<TO_BasesEnVenta> buscarBasesEnVenta(boolean todos) {
        Session s = null;
        List<TO_BasesEnVenta> list = null;
        List<TbBasesEnVenta> listaTb = null;
        try {
            s = Sesion.getSesionComercial();
            if (todos) {
                listaTb = tbBasesEnVentaFacadeLocal.findAll(s);
            } else {
                
                listaTb = s.getNamedQuery("TbBasesEnVenta.findByFlagHabilitado")
                        .setParameter("flagHabilitado", true)
                        .list();
            }
            list = new ArrayList<TO_BasesEnVenta>(listaTb.size());
            for (TbBasesEnVenta tbBasesEnVenta : listaTb) {
                list.add(new TO_BasesEnVenta(tbBasesEnVenta));
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return list;
    }

    @Override
    public TO_BasesEnVenta getBasesVenta(Long idCorrBasesEnVenta) {
        Session s = null;
        TO_BasesEnVenta tO_BasesEnVenta = null;
        try {
            s = Sesion.getSesionComercial();
            TbBasesEnVenta tbBasesEnVenta = tbBasesEnVentaFacadeLocal.find(s, idCorrBasesEnVenta);
            if (tbBasesEnVenta == null) {
                throw new ExceptionComercial("BASE EN VENTA NO ENCONTRADA");
            }
            tO_BasesEnVenta = new TO_BasesEnVenta(tbBasesEnVenta);
        } catch (Exception ex) {
            throw new ExceptionComercial(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_BasesEnVenta;
    }

    @Override
    public void guardarBaseVenta(TO_BasesEnVenta tO_BasesEnVenta) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tO_BasesEnVenta.setIdCorrTbBasesEnVenta(null);
            tbBasesEnVentaFacadeLocal.create(s, tO_BasesEnVenta.toTbBasesEnVenta());
        } catch (Exception ex) {
            throw new ExceptionComercial(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarBaseVenta(TO_BasesEnVenta tO_BasesEnVenta) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbBasesEnVenta tbBasesEnVenta = tbBasesEnVentaFacadeLocal.find(s, tO_BasesEnVenta.getIdCorrTbBasesEnVenta());

            if (tbBasesEnVenta == null) {
                throw new ExceptionComercial("NO EXISTE BASE EN VENTA NUMERO " + tO_BasesEnVenta.getIdCorrTbBasesEnVenta());
            }

            tbBasesEnVenta.setDescripcion(tO_BasesEnVenta.getDescripcion());
            tbBasesEnVenta.setFlagHabilitado(tO_BasesEnVenta.isFlagHabilitado());
            tbBasesEnVenta.setIdCorrTbBasesEnVenta(tO_BasesEnVenta.getIdCorrTbBasesEnVenta());
            tbBasesEnVenta.setPrecioSinIgv(tO_BasesEnVenta.getPrecioSinIgv());
            tbBasesEnVentaFacadeLocal.edit(s, tbBasesEnVenta);
        } catch (Exception ex) {
            throw new ExceptionComercial(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_ChoferCisterna buscarChoferPorCodigo(String idTipoDocT, String idChofer) throws Exception {
        Session s = null;
        TO_ChoferCisterna toChofer;
        TbChoferCisterna tbChofer;
        try {
            s = Sesion.getSesionComercial();
            tbChofer = tbChoferCisternaFacadeLocal.find(s, new TbChoferCisternaPK(idTipoDocT, idChofer));
            verificarBusquedaChofer(tbChofer, idTipoDocT, idChofer);
            toChofer = Utiles_Convert_Entidad_TO.convierteTbChoferCisternaATO(tbChofer);
        } finally {
            Sesion.cerrarSession(s);
        }
        return toChofer;
    }

    private void verificarBusquedaChofer(TbChoferCisterna chofer, String idTipoDocT, String idChofer) {
        if (chofer == null) {
            throw new ExceptionComercial("CHOFER CON " + Parametro.getTipoDocumento(idTipoDocT).getDescripcion()
                    + " N&deg; " + idChofer + " NO ENCONTRADO");
        }
    }

    @Override
    public List<TO_CisternaPlacas> obtenerTodasCisternas() throws Exception {
        Session s = null;
        List<TO_CisternaPlacas> listaTO = null;
        List<TbCisternaPlacas> lista;
        try {
            s = Sesion.getSesionComercial();
            lista = tbCisternaPlacasFacadeLocal.findAll(s);
            listaTO = getListaTOCisterna(lista);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTO;
    }

    private List<TO_CisternaPlacas> getListaTOCisterna(List<TbCisternaPlacas> lista) {
        List<TO_CisternaPlacas> listaTO = new ArrayList<TO_CisternaPlacas>();
        for (TbCisternaPlacas cisterna : lista) {
            listaTO.add(Utiles_Convert_Entidad_TO.convierteTbCisternaPlacasATO(cisterna));
        }
        return listaTO;
    }

    @Override
    public List<TO_ChoferCisterna> buscarTodosChoferes() throws Exception {
        Session s = null;
        List<TO_ChoferCisterna> listaTO = null;
        List<TbChoferCisterna> lista;
        try {
            s = Sesion.getSesionComercial();
            lista = tbChoferCisternaFacadeLocal.findAll(s);
            listaTO = getListaTOChoferes(lista);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTO;
    }

    private List<TO_ChoferCisterna> getListaTOChoferes(List<TbChoferCisterna> lista) {
        List<TO_ChoferCisterna> listaTO = new ArrayList<TO_ChoferCisterna>();
        for (TbChoferCisterna chofer : lista) {
            listaTO.add(Utiles_Convert_Entidad_TO.convierteTbChoferCisternaATO(chofer));
        }
        return listaTO;
    }

    @Override
    public synchronized void registrarChofer(TO_ChoferCisterna chofer) throws Exception {
        Session s = null;
        TbChoferCisterna tbChofer;
        try {
            s = Sesion.getSesionComercial();
            tbChofer = tbChoferCisternaFacadeLocal.find(s, new TbChoferCisternaPK(chofer.getIdTipoDocumentoT(), chofer.getIdChofer()));
            verificarExisteChofer(tbChofer, chofer);
            tbChofer = getTbChoferCisternaNuevo(chofer);
            tbChoferCisternaFacadeLocal.create(s, tbChofer);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void verificarExisteChofer(TbChoferCisterna tbChofer, TO_ChoferCisterna toChofer) throws Exception {
        if (tbChofer != null) {
            throw new ExceptionComercial(String.format("CHOFER CON %s N&deg; %s YA EXISTE", Parametro.getTipoDocumento(toChofer.getIdTipoDocumentoT()).getDescripcion(), toChofer.getIdChofer()));
        }
    }

    private TbChoferCisterna getTbChoferCisternaNuevo(TO_ChoferCisterna toChofer) {
        TbChoferCisterna tbChofer = new TbChoferCisterna();
        tbChofer.setTbChoferCisternaPK(new TbChoferCisternaPK(toChofer.getIdTipoDocumentoT(), toChofer.getIdChofer()));
        tbChofer.setNombreChofer(toChofer.getNombreChofer());
        tbChofer.setApellidoPaterno(toChofer.getApellidoPaterno());
        tbChofer.setApellidoMaterno(toChofer.getApellidoMaterno());
        tbChofer.setDireccionChofer(toChofer.getDireccionChofer());
        tbChofer.setNumLicencia(toChofer.getNumLicencia());
        tbChofer.setTelefonoChofer(toChofer.getTelefonoChofer());
        tbChofer.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        tbChofer.setFechaRegistro(new Fecha().getDate());
        return tbChofer;
    }

    @Override
    public synchronized void actualizarChofer(TO_ChoferCisterna chofer) throws Exception {
        Session s = null;
        TbChoferCisterna tbChofer;
        try {
            s = Sesion.getSesionComercial();
            tbChofer = tbChoferCisternaFacadeLocal.find(s, new TbChoferCisternaPK(chofer.getIdTipoDocumentoT(), chofer.getIdChofer()));
            verificarBusquedaChofer(tbChofer, chofer.getIdTipoDocumentoT(), chofer.getIdChofer());
            actualizarDatosChofer(tbChofer, chofer);
            tbChoferCisternaFacadeLocal.edit(s, tbChofer);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void actualizarDatosChofer(TbChoferCisterna tbChofer, TO_ChoferCisterna toChofer) {
        tbChofer.setNombreChofer(toChofer.getNombreChofer());
        tbChofer.setApellidoPaterno(toChofer.getApellidoPaterno());
        tbChofer.setApellidoMaterno(toChofer.getApellidoMaterno());
        tbChofer.setDireccionChofer(toChofer.getDireccionChofer());
        tbChofer.setNumLicencia(toChofer.getNumLicencia());
        tbChofer.setTelefonoChofer(toChofer.getTelefonoChofer());
        tbChofer.setIdUsuarioActualizacion(servicioUsuario.getDniUsuario());
        tbChofer.setFechaActualizacion(new Fecha().getDate());
    }

    @Override
    public List<TbCisternaPlacas> obtenerCisternasPorMedioDespacho(String idMedioDespachoT) throws Exception {
        Session s = null;
        List<TbCisternaPlacas> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbCisternaPlacasFacadeLocal.obtenerCisternasPorMedioDespacho(s, idMedioDespachoT);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    //public void guardarMediosProbatorios(Session s, Long idCorrTipoReclamoProblema, JSONArray arrayMedioProbatorio){
    public void guardarMediosProbatorios(Session s, TbTipoReclamoProblema tbTipoReclamoProblema, JSONArray arrayMedioProbatorio) {
        //Eliminamos los medios probatorio que ya tienen. Se quita cascade = CascadeType.ALL para que se pueda eliminar regisitro de tb_tipo_reclamo_problema_medio_probatorio              
        if (tbTipoReclamoProblema.getTbTipoReclamoProblemaMedioProbatorioCollection() != null) { //Para cuando se agrega un nuevo tbTipoReclamoProblema
            List<TbTipoReclamoProblemaMedioProbatorio> listaTbTipoReclamoProblemaMedioProbatorio = new ArrayList<TbTipoReclamoProblemaMedioProbatorio>(tbTipoReclamoProblema.getTbTipoReclamoProblemaMedioProbatorioCollection());
            if (listaTbTipoReclamoProblemaMedioProbatorio != null && !listaTbTipoReclamoProblemaMedioProbatorio.isEmpty()) {
                for (TbTipoReclamoProblemaMedioProbatorio tbTipoReclamoProblemaMedioProbatorio : listaTbTipoReclamoProblemaMedioProbatorio) {
                    s.delete(tbTipoReclamoProblemaMedioProbatorio);
                }
            }
        }
        //Agregamos los nuevos        
        if (arrayMedioProbatorio != null && !arrayMedioProbatorio.isEmpty()) {
            for (int i = 0; i < arrayMedioProbatorio.size(); i++) {
                JSONObject objMedioProbatorio = arrayMedioProbatorio.getJSONObject(i);
//                System.out.println("objMedioProbatorio: " + objMedioProbatorio.toString());
                TbTipoReclamoProblemaMedioProbatorio tbTipoReclamoProblemaMedioProbatorio = new TbTipoReclamoProblemaMedioProbatorio();
                tbTipoReclamoProblemaMedioProbatorio.setTbTipoReclamoProblemaMedioProbatorioPK(new TbTipoReclamoProblemaMedioProbatorioPK(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema(), objMedioProbatorio.getInt("id_medio_probatorio")));
                s.save(tbTipoReclamoProblemaMedioProbatorio);
            }
        }

    }

    @Override
    public List<TbReclamoMedioProbatorio> getListaTbReclamoMedioProbatorio() throws Exception {
        Session s = null;
        List<TbReclamoMedioProbatorio> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbReclamoMedioProbatorio.findAll").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbReclamoMedioProbatorio> getListaTbReclamoMedioProbatorio(Integer idTipoReclamoProblema) throws Exception {
        Session s = null;
        List<TbReclamoMedioProbatorio> lista = null;
        try {
            s = Sesion.getSesionComercial();
            String sql = "select*from sp_medio_probatorio_por_tipo_reclamo_problema(?)";
            lista = s.createNativeQuery(sql, TbReclamoMedioProbatorio.class)
                    .setParameter(1, idTipoReclamoProblema)
                    .getResultList();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TbNotificador> getListaTbNotificador() throws Exception {
        Session s = null;
        List<TbNotificador> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbNotificador.findAll").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TbEncuestador> getListaTbEncuestador() throws Exception {
        Session s = null;
        List<TbEncuestador> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbEncuestador.findByFlagHabilitado")
            		.setParameter("flagHabilitado", Boolean.TRUE).list();;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TbSupervisorEncuesta> getListaTbSupervisorEncuesta() throws Exception {
        Session s = null;
        List<TbSupervisorEncuesta> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbSupervisorEncuesta.findByFlagHabilitado")
            		.setParameter("flagHabilitado", Boolean.TRUE).list();;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TbNotificador> getListaTbNotificadorPorProvincia(Integer idProvincia) throws Exception {
        Session s = null;
        List<TbNotificador> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbNotificador.findByIdProvincia")
            		.setParameter("idProvincia", idProvincia).list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

        @Override
        public TbNotificador buscarNotificador(String idTipoDocumentoT, String dni_notificador) throws Exception {
            Session s = null;
            TbNotificador notificador = null;
            try {
                s = Sesion.getSesionComercial();
                notificador = (TbNotificador) s.get(TbNotificador.class, new TbNotificadorPK(idTipoDocumentoT, dni_notificador));
            } finally {
                Sesion.cerrarSession(s);
            }
            return notificador;
        }

    @Override
    public List<TbNotificador> buscarTodosNotificadores() throws Exception {
        Session s = null;
        List<TbNotificador> notificadores = null;
        try {
            s = Sesion.getSesionComercial();
            //notificadores = s.getNamedQuery("TbNotificador.findAll").list();
            notificadores = s.createQuery("from TbNotificador as o").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return notificadores;
    }

    @Override
    public void guardarTbNotificador(TbNotificador notificador) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            notificador.setIdUsuarioAlta(servicioUsuario.getDniUsuario());
            notificador.setNombreUsuarioAlta(servicioUsuario.getUsuarioLogueado());
            s.saveOrUpdate(notificador);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }

    }
    
    @Override
    public List<TbProblemaResponsable> buscarTodosProblemasResponsables(){
       Session s = null;
        List<TbProblemaResponsable> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbProblemaResponsable.findAll").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public TbProblemaResponsable restriccionProblemaResponsable(Long idCorrProblemaResponsable,Integer idProvincia, Integer idDistrito) throws Exception {
        Session s = null;
        TbProblemaResponsable responsable = null;
        try {
            s = Sesion.getSesionComercial();
            responsable = s.createNativeQuery(
            		"from TbProblemaResponsable as o where o.idCorrTipoReclamoProblema=? and o.idProvincia=? and o.idDistrito=?", TbProblemaResponsable.class)
            		.setParameter(1, idCorrProblemaResponsable)
            		.setParameter(2,idProvincia)
            		.setParameter(3,idDistrito).uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return responsable;
    }
    
    @Override
    public TbProblemaResponsable buscarProblemaResponsable(Long idCorrResponsable) throws Exception {
        Session s = null;
        TbProblemaResponsable responsable = null;
        try {
            s = Sesion.getSesionComercial();
            responsable = (TbProblemaResponsable) s.get(TbProblemaResponsable.class,idCorrResponsable );
        } finally {
            Sesion.cerrarSession(s);
        }
        return responsable;
    }
    
    @Override
    public void guardarActualizarTbProblemaResponsable(TbProblemaResponsable responsable,Boolean isUpdate) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            if(isUpdate){
                s.merge(responsable);
            }else{
                s.persist(responsable);
            }
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public void actualizarTbResponsableReclamosProblemas(TbResponsableReclamosProblemas responsable) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            System.out.println("dato--------"+responsable.getNombres());
            s.merge(responsable);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public List<mac_TableBeanBinding_TasasMunicipales> buscarTasasMunicipalesByProvinciaDistrito(Integer idProvincia, Integer idDistrito) throws Exception {
        Session s = null;
        List<mac_TableBeanBinding_TasasMunicipales> lista = new ArrayList<mac_TableBeanBinding_TasasMunicipales>();
        try {
            s = Sesion.getSesionComercial();
            String sql;
            sql = "select * from sp_mac_gettasasmunicipales(?,?)";
            Query<mac_TableBeanBinding_TasasMunicipales> q = s.createNativeQuery(sql, mac_TableBeanBinding_TasasMunicipales.class)
            		.setParameter(1, idProvincia)
            		.setParameter(2, idDistrito);
            if (q.list() != null) {
                lista = q.getResultList();
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbTasaMunicipal buscarTasaMunicipalById(Long idCorrTasaMunicipal) throws Exception {
        Session s = null;
        TbTasaMunicipal tbTasaMunicipal = null;
        try {
            s = Sesion.getSesionComercial();
            // 1. Obtén CriteriaBuilder
            CriteriaBuilder cb = s.getCriteriaBuilder();
            // 2. Crea CriteriaQuery
            CriteriaQuery<TbTasaMunicipal> cq = cb.createQuery(TbTasaMunicipal.class);
            // 3. Define el root (FROM)
            Root<TbTasaMunicipal> root = cq.from(TbTasaMunicipal.class);
            // 4. Agrega la condición WHERE
            cq.select(root).where(cb.equal(root.get("idCorrTasaMunicipal"), idCorrTasaMunicipal));
            // 5. Ejecuta y obtiene el resultado único
            tbTasaMunicipal = s.createQuery(cq).uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbTasaMunicipal;
    }

    @Override
    public TbTasaMunicipal guardarTasaMunicipal(TbTasaMunicipal tbTasaMunicipal, TbTasaMunicipalHistorico tbTasaMunicipalHistorico) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.saveOrUpdate(tbTasaMunicipal);
            s.flush();
            if (tbTasaMunicipalHistorico != null) {
                s.saveOrUpdate(tbTasaMunicipalHistorico);
                s.flush();
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbTasaMunicipal;
    }
    
    @Override
    public List<TbUsuarioEcoeficiencia> buscarTodosTbUsuarioEcoeficiencia() throws Exception {
        Session s = null;
        List<TbUsuarioEcoeficiencia> usuariosEcoeficiencia = null;
        try {
            s = Sesion.getSesionComercial();
            Query que = s.createQuery("from TbUsuarioEcoeficiencia as t ORDER BY t.idUsuarioEcoeficiencia");
            usuariosEcoeficiencia = que.list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return usuariosEcoeficiencia;
    }

    
}
    
