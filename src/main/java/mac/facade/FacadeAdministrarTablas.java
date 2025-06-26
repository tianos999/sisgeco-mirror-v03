/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import comercial.entity.TbCisternaPlacas;
import comercial.entity.TbDistrito;
import comercial.entity.TbEncuestador;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbNegociador;
import comercial.entity.TbNotificador;
import comercial.entity.TbPozo;
import comercial.entity.TbProblemaResponsable;
import comercial.entity.TbProvincia;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbResponsableReclamosProblemas;
import comercial.entity.TbServicio;
import comercial.entity.TbSupervisorEncuesta;
import comercial.entity.TbTasaMunicipal;
import comercial.entity.TbTasaMunicipalHistorico;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbUsuarioEcoeficiencia;
import helper.Fecha;
import mac.business.BusinessAdministrarTablasLocal;
import net.sf.json.JSONArray;
import pojo.mac_TableBeanBinding_TasasMunicipales;
import servicio.ServicioListas;
import to.TO_BasesEnVenta;
import to.TO_ChoferCisterna;
import to.TO_CisternaPlacas;
import to.TO_Negociador;
import to.TO_Notificador;
import to.TO_ProblemaResponsable;

public class FacadeAdministrarTablas implements FacadeAdministrarTablasLocal {

    @Autowired
    private ServicioListas servicioListas;

    BusinessAdministrarTablasLocal businessAdministrarTablasLocal;
    private static Logger verlog = LoggerFactory.getLogger(FacadeAdministrarTablas.class);

    public BusinessAdministrarTablasLocal getBusinessAdministrarTablasLocal() {
        return businessAdministrarTablasLocal;
    }

    public void setBusinessAdministrarTablasLocal(BusinessAdministrarTablasLocal businessAdministrarTablasLocal) {
        this.businessAdministrarTablasLocal = businessAdministrarTablasLocal;
    }

    @Override
    public void registrarServicio(TbServicio tbServicio) throws Exception {
        businessAdministrarTablasLocal.registrarServicio(tbServicio);
    }

    @Override
    public void actualizarServicio(TbServicio tbServicio) throws Exception {
        businessAdministrarTablasLocal.actualizarServicio(tbServicio);
    }

    @Override
    public TbServicio buscarServicio(int num_servicio) throws Exception {
        return businessAdministrarTablasLocal.buscarServicio(num_servicio);
    }

    @Override
    public void eliminarServicio(TbServicio tbServicio) throws Exception {
        businessAdministrarTablasLocal.eliminarServicio(tbServicio);
    }

    @Override
    public List<TbServicio> buscarTodosServicios() throws Exception {
        return businessAdministrarTablasLocal.buscarTodosServicios();
    }

    @Override
    public TbTipoReclamoProblema buscarTipoReclamoProblema(Long id) throws Exception {
        return businessAdministrarTablasLocal.buscarTipoReclamoProblema(id);
    }

    @Override
    public void guardarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema, JSONArray arrayMedioProbatorio) throws Exception {
        businessAdministrarTablasLocal.guardarTipoReclamoProblema(reclamoProblema, arrayMedioProbatorio);
    }

    @Override
    public void eliminarTipoReclamoProblema(long id) throws Exception {
        businessAdministrarTablasLocal.eliminarTipoReclamoProblema(id);

    }

    @Override
    public void actualizarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema, JSONArray arrayMedioProbatorio) throws Exception {
        businessAdministrarTablasLocal.actualizarTipoReclamoProblema(reclamoProblema, arrayMedioProbatorio);
    }

    @Override
    public TbNegociador buscarNegociador(String dni_negociador) {
        return businessAdministrarTablasLocal.buscarNegociador(dni_negociador);
    }

    @Override
    public List<TbNegociador> buscarTodosNegociadores() {
        return businessAdministrarTablasLocal.buscarTodosNegociadores();
    }

    @Override
    public List<TO_Negociador> buscarTodosNegociadores_TO() {
        List<TbNegociador> lista = businessAdministrarTablasLocal.buscarTodosNegociadores();
        List<TO_Negociador> lista2 = new ArrayList<TO_Negociador>();
        for (TbNegociador obj : lista) {
            verlog.debug(">>>>>>" + obj.getDniNegociador());
            TO_Negociador negociador = new TO_Negociador();
            negociador.setDniNegociador(obj.getDniNegociador());
            negociador.setDniUsuarioAlta(obj.getDniUsuarioAlta());
            negociador.setFechaAlta(new Fecha(obj.getFechaAlta()).getFecha());
            negociador.setFlagHabilitado(obj.getFlagHabilitado());
            negociador.setNombres(obj.getNombres());
            lista2.add(negociador);
        }
        return lista2;
    }

    @Override
    public TO_Negociador buscarNegociadores_TO(String dni_negociador) {
        TbNegociador obj = businessAdministrarTablasLocal.buscarNegociador(dni_negociador);
        TO_Negociador negociador = null;
        if (obj != null) {
            verlog.debug(">>>>>>" + obj.getDniNegociador());
            negociador = new TO_Negociador();
            negociador.setDniNegociador(obj.getDniNegociador());
            negociador.setDniUsuarioAlta(obj.getDniUsuarioAlta());
            negociador.setFechaAlta(new Fecha(obj.getFechaAlta()).getFecha());
            negociador.setFlagHabilitado(obj.getFlagHabilitado());
            negociador.setNombres(obj.getNombres());
        }
        return negociador;
    }

    @Override
    public void guardarTbNegociador(TbNegociador negociador) {
        businessAdministrarTablasLocal.guardarTbNegociador(negociador);

    }

    @Override
    public void actualizarTbNegociador(TbNegociador negociador) {
        businessAdministrarTablasLocal.actualizarTbNegociador(negociador);

    }

    @Override
    public void guardarTbPozo(TbPozo pozo) {
        businessAdministrarTablasLocal.guardarTbPozo(pozo);
    }

    @Override
    public TbPozo buscarTbPozo(Long idPozo) {
        return businessAdministrarTablasLocal.buscarTbPozo(idPozo);
    }

    @Override
    public TbCisternaPlacas buscarTbCisternaPlacas(long idCorrCisternaPlacas) {
        return businessAdministrarTablasLocal.buscarTbCisternaPlacas(idCorrCisternaPlacas);
    }

    @Override
    public TbCisternaPlacas registrarTbCisternaPlacas(TO_CisternaPlacas cisterna) throws Exception {
        return businessAdministrarTablasLocal.registrarTbCisternaPlacas(cisterna);
    }

    @Override
    public TbCisternaPlacas actualizarTbCisternaPlacas(TO_CisternaPlacas cisterna) throws Exception {
        return businessAdministrarTablasLocal.actualizarTbCisternaPlacas(cisterna);
    }

    @Override
    public TO_CisternaPlacas buscarCisternaPorPlaca(String placa) throws Exception {
        return businessAdministrarTablasLocal.buscarCisternaPorPlaca(placa);
    }

    @Override
    public List<TO_CisternaPlacas> obtenerTodasCisternas() throws Exception {
        return businessAdministrarTablasLocal.obtenerTodasCisternas();
    }

    @Override
    public TbLocalidadParametros registrarTbLocalidadParametros(TbLocalidadParametros tbLocalidadParametros) {
        return businessAdministrarTablasLocal.registrarTbLocalidadParametros(tbLocalidadParametros);
    }

    @Override
    public TbLocalidadParametros buscarTbLocalidadParametros(long idCorrLocalidadParametro) {
        return businessAdministrarTablasLocal.buscarTbLocalidadParametros(idCorrLocalidadParametro);
    }

    @Override
    public List<TO_BasesEnVenta> buscarBasesEnVenta(boolean todos) {
        return businessAdministrarTablasLocal.buscarBasesEnVenta(todos);
    }

    @Override
    public TO_BasesEnVenta getBasesVenta(Long idCorrBasesEnVenta) {
        return businessAdministrarTablasLocal.getBasesVenta(idCorrBasesEnVenta);
    }

    @Override
    public void guardarBaseVenta(TO_BasesEnVenta tO_BasesEnVenta) {
        businessAdministrarTablasLocal.guardarBaseVenta(tO_BasesEnVenta);
    }

    @Override
    public void actualizarBaseVenta(TO_BasesEnVenta tO_BasesEnVenta) {
        businessAdministrarTablasLocal.actualizarBaseVenta(tO_BasesEnVenta);
    }

    @Override
    public TO_ChoferCisterna buscarChoferPorCodigo(String idTipoDocT, String idChofer) throws Exception {
        return businessAdministrarTablasLocal.buscarChoferPorCodigo(idTipoDocT, idChofer);
    }

    @Override
    public List<TO_ChoferCisterna> buscarTodosChoferes() throws Exception {
        return businessAdministrarTablasLocal.buscarTodosChoferes();
    }

    @Override
    public void registrarChofer(TO_ChoferCisterna chofer) throws Exception {
        businessAdministrarTablasLocal.registrarChofer(chofer);
    }

    @Override
    public void actualizarChofer(TO_ChoferCisterna chofer) throws Exception {
        businessAdministrarTablasLocal.actualizarChofer(chofer);
    }

    @Override
    public List<TbCisternaPlacas> obtenerCisternasPorMedioDespacho(String idMedioDespachoT) throws Exception {
        return businessAdministrarTablasLocal.obtenerCisternasPorMedioDespacho(idMedioDespachoT);
    }

    @Override
    public List<TbReclamoMedioProbatorio> getListaTbReclamoMedioProbatorio() throws Exception {
        return businessAdministrarTablasLocal.getListaTbReclamoMedioProbatorio();
    }

    @Override
    public List<TbReclamoMedioProbatorio> getListaTbReclamoMedioProbatorio(Integer idTipoReclamoProblema) throws Exception {
        return businessAdministrarTablasLocal.getListaTbReclamoMedioProbatorio(idTipoReclamoProblema);
    }

    @Override
    public List<TbNotificador> getListaTbNotificador() throws Exception {
        return businessAdministrarTablasLocal.getListaTbNotificador();
    }

    @Override
    public List<TbEncuestador> getListaTbEncuestador() throws Exception {
        return businessAdministrarTablasLocal.getListaTbEncuestador();
    }

    @Override
    public List<TbSupervisorEncuesta> getListaTbSupervisorEncuesta() throws Exception {
        return businessAdministrarTablasLocal.getListaTbSupervisorEncuesta();
    }

    @Override
    public List<TbNotificador> getListaTbNotificadorPorProvincia(Integer idProvincia) throws Exception {
        return businessAdministrarTablasLocal.getListaTbNotificadorPorProvincia(idProvincia);
    }

    @Override
    public List<TO_Notificador> buscarTodosNotificadores_TO() throws Exception {
        List<TbNotificador> lista = businessAdministrarTablasLocal.buscarTodosNotificadores();
        List<TO_Notificador> lista2 = new ArrayList<TO_Notificador>();
        for (TbNotificador obj : lista) {
            TO_Notificador notificador = new TO_Notificador();
            notificador.setIdTipoDocumentoT(obj.getTbNotificadorPK().getIdTipoDocumentoT());
            notificador.setIdNotificador(obj.getTbNotificadorPK().getIdNotificador());
            notificador.setIdUsuarioAlta(obj.getIdUsuarioAlta());
            notificador.setNombreUsuarioAlta(obj.getNombreUsuarioAlta());
            notificador.setFechaAlta(new Fecha(obj.getFechaAlta()).getFecha());
            notificador.setFlagHabilitado(obj.getFlagHabilitado());
            notificador.setNombreNotificador(obj.getNombreNotificador());
            notificador.setIdProvincia(obj.getIdProvincia());
            notificador.setIdDistrito(obj.getIdDistrito());
            TbDistrito distrito = servicioListas.buscarDistrito(obj.getIdProvincia(), obj.getIdDistrito());
            notificador.setDescDistrito(distrito.getDescripcionDistrito());
            TbProvincia provincia = servicioListas.buscarProvincia(obj.getIdProvincia());
            notificador.setDescProvincia(provincia.getDescripcionProvincia());
            lista2.add(notificador);
        }
        return lista2;
    }

    @Override
    public TO_Notificador buscarNotificador_TO(String idTipoDocumentoT, String dni_notificador) throws Exception {
        TbNotificador obj = businessAdministrarTablasLocal.buscarNotificador(idTipoDocumentoT, dni_notificador);
        TO_Notificador notificador = null;
        if (obj != null) {
            notificador = new TO_Notificador();
            notificador.setIdTipoDocumentoT(obj.getTbNotificadorPK().getIdTipoDocumentoT());
            notificador.setIdNotificador(obj.getTbNotificadorPK().getIdNotificador());
            notificador.setIdUsuarioAlta(obj.getIdUsuarioAlta());
            notificador.setNombreUsuarioAlta(obj.getNombreUsuarioAlta());
            notificador.setFechaAlta(new Fecha(obj.getFechaAlta()).getFecha());
            notificador.setFlagHabilitado(obj.getFlagHabilitado());
            notificador.setNombreNotificador(obj.getNombreNotificador());
            notificador.setIdProvincia(obj.getIdProvincia());
            notificador.setIdDistrito(obj.getIdDistrito());
            TbDistrito distrito = servicioListas.buscarDistrito(obj.getIdProvincia(), obj.getIdDistrito());
            notificador.setDescDistrito(distrito.getDescripcionDistrito());
            TbProvincia provincia = servicioListas.buscarProvincia(obj.getIdProvincia());
            notificador.setDescProvincia(provincia.getDescripcionProvincia());
        }
        return notificador;
    }

    @Override
    public TbNotificador buscarNotificador(String idTipoDocumentoT, String dni_notificador) throws Exception {
        return businessAdministrarTablasLocal.buscarNotificador(idTipoDocumentoT, dni_notificador);
    }

    @Override
    public void guardarTbNotificador(TbNotificador notificador) throws Exception {
        businessAdministrarTablasLocal.guardarTbNotificador(notificador);
    }

    @Override
    public List<TO_ProblemaResponsable> buscarProblemasResponsablesTodos_TO() throws Exception {
        List<TbProblemaResponsable> lista = businessAdministrarTablasLocal.buscarTodosProblemasResponsables();
        List<TO_ProblemaResponsable> lista2 = new ArrayList<TO_ProblemaResponsable>();
        for (TbProblemaResponsable obj : lista) {
            TO_ProblemaResponsable responsable = new TO_ProblemaResponsable();
            responsable.setIdCorrProblemaResponsable(obj.getIdCorrProblemaResponsable());
            responsable.setIdProvincia(obj.getIdProvincia());
            responsable.setIdDistrito(obj.getIdDistrito());
            TbTipoReclamoProblema tipoProblema = businessAdministrarTablasLocal.buscarTipoReclamoProblema(obj.getIdCorrTipoReclamoProblema());
            responsable.setIdCorrTipoReclamoProblema(tipoProblema.getIdCorrTipoReclamoProblema());
            responsable.setDescripcionProblema(tipoProblema.getDescripcion());
            responsable.setDniResponsable(obj.getNombreResponsable());
            responsable.setNombreResponsable(obj.getNombreResponsable());
            responsable.setTelefonoResponsable(obj.getTelefonoResponsable());
            TbDistrito distrito = servicioListas.buscarDistrito(obj.getIdProvincia(), obj.getIdDistrito());
            responsable.setDescDistrito(distrito.getDescripcionDistrito());
            TbProvincia provincia = servicioListas.buscarProvincia(obj.getIdProvincia());
            responsable.setDescProvincia(provincia.getDescripcionProvincia());
            lista2.add(responsable);
        }
        return lista2;
    }

    @Override
    public TO_ProblemaResponsable buscarProblemaResponsable_TO(Long idCorrResponsable) throws Exception {
        TbProblemaResponsable obj = businessAdministrarTablasLocal.buscarProblemaResponsable(idCorrResponsable);
        TO_ProblemaResponsable responsable = null;
        if (obj != null) {
            responsable = new TO_ProblemaResponsable();
            responsable.setIdCorrProblemaResponsable(obj.getIdCorrProblemaResponsable());
            responsable.setIdCorrTipoReclamoProblema(obj.getIdCorrTipoReclamoProblema());
            TbTipoReclamoProblema tipoProblema = businessAdministrarTablasLocal.buscarTipoReclamoProblema(obj.getIdCorrTipoReclamoProblema());
            responsable.setDescripcionProblema(tipoProblema.getDescripcion());
            responsable.setDniResponsable(obj.getDniResponsable());
            responsable.setNombreResponsable(obj.getNombreResponsable());
            responsable.setTelefonoResponsable(obj.getTelefonoResponsable());
            responsable.setIdProvincia(obj.getIdProvincia());
            responsable.setIdDistrito(obj.getIdDistrito());
            TbDistrito distrito = servicioListas.buscarDistrito(obj.getIdProvincia(), obj.getIdDistrito());
            responsable.setDescDistrito(distrito.getDescripcionDistrito());
            TbProvincia provincia = servicioListas.buscarProvincia(obj.getIdProvincia());
            responsable.setDescProvincia(provincia.getDescripcionProvincia());

        }
        return responsable;
    }

    @Override
    public TbProblemaResponsable buscarProblemaResponsable(Long idCorrResponsable) throws Exception {
        return businessAdministrarTablasLocal.buscarProblemaResponsable(idCorrResponsable);
    }

    @Override
    public TbProblemaResponsable restriccionProblemaResponsable(Long idTipoReclamoProblema, Integer idProvincia, Integer idDistrito) throws Exception {
        return businessAdministrarTablasLocal.restriccionProblemaResponsable(idTipoReclamoProblema, idProvincia, idDistrito);
    }

    @Override
    public void guardarActualizarTbProblemaResponsable(TbProblemaResponsable responsable, Boolean isUpdate) throws Exception {
        businessAdministrarTablasLocal.guardarActualizarTbProblemaResponsable(responsable, isUpdate);
    }

    @Override
    public void actualizarTbResponsableReclamosProblemas(TbResponsableReclamosProblemas responsable) throws Exception {
        businessAdministrarTablasLocal.actualizarTbResponsableReclamosProblemas(responsable);
    }

    @Override
    public List<mac_TableBeanBinding_TasasMunicipales> buscarTasasMunicipalesByProvinciaDistrito(Integer idProvincia, Integer idDistrito) throws Exception {
        return businessAdministrarTablasLocal.buscarTasasMunicipalesByProvinciaDistrito(idProvincia, idDistrito);
    }

    @Override
    public TbTasaMunicipal buscarTasaMunicipalById(Long idCorrTasaMunicipal) throws Exception {
        return businessAdministrarTablasLocal.buscarTasaMunicipalById(idCorrTasaMunicipal);
    }

    @Override
    public TbTasaMunicipal guardarTasaMunicipal(TbTasaMunicipal tbTasaMunicipal, TbTasaMunicipalHistorico tbTasaMunicipalHistorico) throws Exception {
        return businessAdministrarTablasLocal.guardarTasaMunicipal(tbTasaMunicipal, tbTasaMunicipalHistorico);
    }

    @Override
    public List<TbUsuarioEcoeficiencia> getListaTbUsuarioEcoeficiencia() throws Exception {
        return businessAdministrarTablasLocal.buscarTodosTbUsuarioEcoeficiencia();
    }

}
