/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.facade;

import comercial.entity.TbDiasNegociacion;
import comercial.entity.TbNegociacion;
import comercial.entity.TbNegociacionEdicionAutorizada;
import comercial.entity.TbNegociador;
import comercial.entity.TbNotificacion;
import comercial.entity.TbReclamosResolucionesNotificacion;
import java.util.Date;
import java.util.List;
import net.sf.json.JSONArray;
import pojo.NegociacionEdicionAutorizada;
import pojo.ObjetoNegociacion;
import pojo.RecibosRefacturadosPorReclamo;
import pojo.ReclamoParaNegociacion;
import to.TO_Negociador;
import to.TO_ReciboFacturacion;
import to.TO_ReciboFacturacionParaNegociacion;

/**
 *
 * @author pablojesus
 */
public interface NegociacionFacadeLocal {

    public List<TbDiasNegociacion> mostrarTodosDiasNegociacion(long corrLocalidad) throws Exception;

    public TbDiasNegociacion buscarDiaNegociacion(long idCorrLocalidad, Date fecha) throws Exception;

    public boolean modificarNumInpectoresNegociadores(long idCorrLocalidad, Date fecha, int numInspectores, int numNegociadores, Boolean flagAsignarInsNegPorDiaMes) throws Exception;

    public TbNegociador buscarNegociador(String dni_negociador);

    public void guardarTbNegociador(TbNegociador negociador);

    public void actualizarTbNegociador(TbNegociador negociador);

    public TO_Negociador buscarNegociadores_TO(String dni_negociador);

    public List<TbNegociador> buscarTodosNegociadores();

    public boolean guardaDiaNegociacion(long corrLocalidad, int todosDiasAnio, int todosDiasMesAnioMes, int todosDiasMesAnioAnio, String todosDiasDiaAnioDias, boolean filtroSabados, boolean filtroDomingos) throws Exception;

    public boolean deshabilitaDiaNegociacion(long corrLocalidad, String listaFechas, int diasEspecialAnioDia, int diasEspecialAnioAnio) throws Exception;

    public List<TO_Negociador> buscarTodosNegociadores_TO();

    public ReclamoParaNegociacion buscarDatosReclamoParaNegociacion(long numReclamo, Integer idTipoOperacionNegociacion) throws Exception;
    
    public ReclamoParaNegociacion buscarDatosReconsideracionParaNegociacion(long numReconsideracion, Integer idTipoOperacionNegociacion) throws Exception;

    public void registrarNegociacion(ObjetoNegociacion orn) throws Exception;

    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorReclamo(long numReclamo) throws Exception;
    
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorRecursoReconsideracion(long idRecursoReconsideracion) throws Exception;
    
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorSolicitudAplicacion(long numSolicitudAplicacion) throws Exception;
    
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorQueja(long numQueja) throws Exception;

    public List<TO_ReciboFacturacion> buscarListaRecibosRefacturadosPorReclamo(Long numReclamo) throws Exception;    
    
    public ObjetoNegociacion buscarNegociacion(Integer idTipoDocumento, Long numDocumento, Integer caso) throws Exception;            
    
    public void autorizarEdicionNegociacion(TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada) throws Exception;
    
    public String registrarNotificacion(String idTipoDocumentoNotificarT, Long idCorrDocumentoNotificarT, Integer  idPeriodoMes, Integer idPeriodoAnio, JSONArray arrayNotificacion) throws Exception;            
    
    public List<TbReclamosResolucionesNotificacion> obtenerNotificacionesResolucion(Long idCorrReclamoResolucion) throws Exception;            
    
    public List<TbNotificacion> obtenerNotificaciones(String idTipoDocumentoNotificarT, Long idCorrDocumentoNotificar, Integer mes, Integer anio) throws Exception;
    
    public List<TO_ReciboFacturacion> buscarRecibosFacturacionPorReclamo(Long idCorrReclamo, String idTipoSession) throws Exception;
        
}
