/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import comercial.entity.TbCisternaPlacas;
import comercial.entity.TbEncuestador;
import comercial.entity.TbFichaEcoeficienciaPeriodo;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbNegociador;
import comercial.entity.TbNotificador;
import comercial.entity.TbPozo;
import comercial.entity.TbProblemaResponsable;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbResponsableReclamosProblemas;
import comercial.entity.TbServicio;
import comercial.entity.TbSupervisorEncuesta;
import comercial.entity.TbTasaMunicipal;
import comercial.entity.TbTasaMunicipalHistorico;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbUsuarioEcoeficiencia;
import java.util.List;
import net.sf.json.JSONArray;
import pojo.mac_TableBeanBinding_TasasMunicipales;
import to.TO_BasesEnVenta;
import to.TO_ChoferCisterna;
import to.TO_CisternaPlacas;
import to.TO_Negociador;
import to.TO_Notificador;
import to.TO_ProblemaResponsable;

public interface FacadeAdministrarTablasLocal {

    public void registrarServicio(TbServicio tbServicio) throws Exception;

    public void actualizarServicio(TbServicio tbServicio) throws Exception;

    public TbServicio buscarServicio(int num_servicio) throws Exception;

    public void eliminarServicio(TbServicio tbServicio) throws Exception;

    public List<TbServicio> buscarTodosServicios() throws Exception;

    public TbTipoReclamoProblema buscarTipoReclamoProblema(Long id) throws Exception;

    public void guardarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema, JSONArray arrayMedioProbatorio) throws Exception;

    public void eliminarTipoReclamoProblema(long id) throws Exception;

    public void actualizarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema, JSONArray arrayMedioProbatorio) throws Exception;

    public TbNegociador buscarNegociador(String dni_negociador);

    public List<TbNegociador> buscarTodosNegociadores();

    public void guardarTbNegociador(TbNegociador negociador);

    public void actualizarTbNegociador(TbNegociador negociador);

    public List<TO_Negociador> buscarTodosNegociadores_TO();

    public TO_Negociador buscarNegociadores_TO(String dni_negociador);

    public void guardarTbPozo(TbPozo pozo);

    public TbPozo buscarTbPozo(Long idPozo);

    public TbCisternaPlacas buscarTbCisternaPlacas(long idCorrCisternaPlacas);

    public TbCisternaPlacas registrarTbCisternaPlacas(TO_CisternaPlacas cisterna)throws Exception;

    public TbCisternaPlacas actualizarTbCisternaPlacas(TO_CisternaPlacas cisterna)throws Exception;
    
    public TO_CisternaPlacas buscarCisternaPorPlaca(String placa)throws Exception ;
    
    public List<TO_CisternaPlacas> obtenerTodasCisternas()throws Exception;

    public TbLocalidadParametros registrarTbLocalidadParametros(TbLocalidadParametros tbLocalidadParametros);

    public TbLocalidadParametros buscarTbLocalidadParametros(long idCorrLocalidadParametro);

    public List<TO_BasesEnVenta> buscarBasesEnVenta(boolean todos);

    public TO_BasesEnVenta getBasesVenta(Long idCorrBasesEnVenta);

    public void guardarBaseVenta(TO_BasesEnVenta tbBasesEnVenta);

    public void actualizarBaseVenta(TO_BasesEnVenta tbBasesEnVenta);
    
    public TO_ChoferCisterna buscarChoferPorCodigo(String idTipoDocT, String idChofer)throws Exception ;
    
    public List<TO_ChoferCisterna> buscarTodosChoferes()throws Exception;
    
    public void registrarChofer(TO_ChoferCisterna chofer)throws Exception;
    
    public void actualizarChofer(TO_ChoferCisterna chofer)throws Exception;
    
    public List<TbCisternaPlacas> obtenerCisternasPorMedioDespacho(String idMedioDespachoT)throws Exception;
    
    public List<TbReclamoMedioProbatorio> getListaTbReclamoMedioProbatorio() throws Exception;
    
    public List<TbNotificador> getListaTbNotificador() throws Exception;
    
    public List<TbEncuestador> getListaTbEncuestador() throws Exception;
    
    public List<TbSupervisorEncuesta> getListaTbSupervisorEncuesta() throws Exception;
    
    public List<TbNotificador> getListaTbNotificadorPorProvincia(Integer idProvincia) throws Exception;
            
    public List<TbReclamoMedioProbatorio> getListaTbReclamoMedioProbatorio(Integer idTipoReclamoProblema) throws Exception;
    
    public List<TO_Notificador> buscarTodosNotificadores_TO() throws Exception; 

    public TO_Notificador buscarNotificador_TO(String idTipoDocumentoT, String dni_notificador) throws Exception;

    public TbNotificador buscarNotificador(String idTipoDocumentoT, String dni_notificador) throws Exception;

    public void guardarTbNotificador(TbNotificador notificador) throws Exception;
    
    public List<TO_ProblemaResponsable> buscarProblemasResponsablesTodos_TO() throws Exception;  

    public TO_ProblemaResponsable buscarProblemaResponsable_TO(Long idCorrResponsable) throws Exception;
    
    public TbProblemaResponsable buscarProblemaResponsable(Long idCorrProblemaResponsable) throws Exception;
    
    public TbProblemaResponsable restriccionProblemaResponsable(Long idTipoReclamoProblema,Integer idProvincia, Integer idDistrito) throws Exception;

    public void guardarActualizarTbProblemaResponsable(TbProblemaResponsable responsable,Boolean isUpdate) throws Exception;
    
    public void actualizarTbResponsableReclamosProblemas(TbResponsableReclamosProblemas responsable) throws Exception;
    
    public List<mac_TableBeanBinding_TasasMunicipales> buscarTasasMunicipalesByProvinciaDistrito(Integer idProvincia, Integer idDistrito) throws Exception;
    
    public TbTasaMunicipal buscarTasaMunicipalById(Long idCorrTasaMunicipal) throws Exception;

    public TbTasaMunicipal guardarTasaMunicipal(TbTasaMunicipal tbTasaMunicipal, TbTasaMunicipalHistorico tbTasaMunicipalHistorico) throws Exception;

    public List<TbUsuarioEcoeficiencia> getListaTbUsuarioEcoeficiencia() throws Exception;
}
