/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.facade;

import comercial.entity.TbDiasNegociacion;
import comercial.entity.TbNegociacionEdicionAutorizada;
import comercial.entity.TbNegociador;
import comercial.entity.TbNotificacion;
import comercial.entity.TbReclamosResolucionesNotificacion;
import helper.Fecha;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import net.sf.json.JSONArray;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.NegociacionEdicionAutorizada;
import pojo.ObjetoNegociacion;
import pojo.RecibosRefacturadosPorReclamo;
import pojo.ReclamoParaNegociacion;
import reclamos.business.NegociacionBusinessLocal;
import to.TO_Negociador;
import to.TO_ReciboFacturacion;

/**
 *
 * @author pablojesus
 */
public class NegociacionFacade implements NegociacionFacadeLocal {

    @Autowired
    private NegociacionBusinessLocal negociacionBusinessLocal;
    
    private static Logger verlog = LoggerFactory.getLogger(NegociacionFacade.class);

    @Override
    public List<TbDiasNegociacion> mostrarTodosDiasNegociacion(long corrLocalidad) throws Exception {
        return negociacionBusinessLocal.mostrarTodosDiasNegociacion(corrLocalidad);
    }

    @Override
    public TbNegociador buscarNegociador(String dni_negociador) {
        return negociacionBusinessLocal.buscarNegociador(dni_negociador);
    }

    @Override
    public List<TO_Negociador> buscarTodosNegociadores_TO() {
        List<TbNegociador> lista = negociacionBusinessLocal.buscarTodosNegociadores();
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
        TbNegociador obj = negociacionBusinessLocal.buscarNegociador(dni_negociador);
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
    public List<TbNegociador> buscarTodosNegociadores() {
        return negociacionBusinessLocal.buscarTodosNegociadores();
    }

    @Override
    public void guardarTbNegociador(TbNegociador negociador) {
        negociacionBusinessLocal.guardarTbNegociador(negociador);

    }

    @Override
    public void actualizarTbNegociador(TbNegociador negociador) {
        negociacionBusinessLocal.actualizarTbNegociador(negociador);
    }

    @Override
    public boolean guardaDiaNegociacion(long corrLocalidad, int todosDiasAnio, int todosDiasMesAnioMes, int todosDiasMesAnioAnio, String todosDiasDiaAnioDias, boolean filtroSabados, boolean filtroDomingos) throws Exception {
        return negociacionBusinessLocal.guardaDiaNegociacion(corrLocalidad, todosDiasAnio, todosDiasMesAnioMes, todosDiasMesAnioAnio, todosDiasDiaAnioDias, filtroSabados, filtroDomingos);
    }

    @Override
    public TbDiasNegociacion buscarDiaNegociacion(long idCorrLocalidad, Date fecha) throws Exception {
        return negociacionBusinessLocal.buscarDiaNegociacion(idCorrLocalidad, fecha);
    }

    @Override
    public boolean modificarNumInpectoresNegociadores(long idCorrLocalidad, Date fecha, int numInspectores, int numNegociadores, Boolean flagAsignarInsNegPorDiaMes) throws Exception {
        return negociacionBusinessLocal.modificarNumInpectoresNegociadores(idCorrLocalidad, fecha, numInspectores, numNegociadores, flagAsignarInsNegPorDiaMes);
    }

    @Override
    public boolean deshabilitaDiaNegociacion(long corrLocalidad, String listaFechas, int diasEspecialAnioDia, int diasEspecialAnioAnio) throws Exception {
        return negociacionBusinessLocal.deshabilitaDiaNegociacion(corrLocalidad, listaFechas, diasEspecialAnioDia, diasEspecialAnioAnio);
    }

    @Override
    public ReclamoParaNegociacion buscarDatosReclamoParaNegociacion(long numReclamo, Integer idTipoOperacionNegociacion) throws Exception{
        return negociacionBusinessLocal.buscarDatosReclamoParaNegociacion(numReclamo, idTipoOperacionNegociacion);
    }

    @Override
    public ReclamoParaNegociacion buscarDatosReconsideracionParaNegociacion(long numReconsideracion, Integer idTipoOperacionNegociacion) throws Exception{
        return negociacionBusinessLocal.buscarDatosReconsideracionParaNegociacion(numReconsideracion, idTipoOperacionNegociacion);
    }

    @Override
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorReclamo(long numReclamo) throws Exception {
        return negociacionBusinessLocal.buscarRecibosParaRefacturarPorReclamo(numReclamo);
    }
        @Override
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorRecursoReconsideracion(long idRecursoReconsideracion) throws Exception {
        return negociacionBusinessLocal.buscarRecibosParaRefacturarPorRecursoReconsideracion(idRecursoReconsideracion);
    }
    @Override
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorSolicitudAplicacion(long numSolicitudAplicacion) throws Exception {
        return negociacionBusinessLocal.buscarRecibosParaRefacturarPorSolicitudAplicacion(numSolicitudAplicacion);
    }
    
    @Override
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorQueja(long numQueja) throws Exception {
        return negociacionBusinessLocal.buscarRecibosParaRefacturarPorQueja(numQueja);
    }

    @Override
    public List<TO_ReciboFacturacion> buscarListaRecibosRefacturadosPorReclamo(Long numReclamo) throws Exception {
        return negociacionBusinessLocal.buscarListaRecibosRefacturadosPorReclamo(numReclamo);
    }

    @Override
    public void registrarNegociacion(ObjetoNegociacion orn) throws Exception {
        negociacionBusinessLocal.registrarNegociacion(orn);
    }
    
    @Override
    public ObjetoNegociacion buscarNegociacion(Integer idTipoDocumento, Long numDocumento, Integer caso) throws Exception {
        return negociacionBusinessLocal.buscarNegociacion(idTipoDocumento, numDocumento, caso);
    }
    
    @Override
    public void autorizarEdicionNegociacion(TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada) throws Exception {
        negociacionBusinessLocal.autorizarEdicionNegociacion(tbNegociacionEdicionAutorizada);
    }
    
    @Override
    public String registrarNotificacion(String idTipoDocumentoNotificarT, Long idCorrDocumentoNotificarT, Integer idPeriodoMes, Integer idPeriodoAnio, JSONArray arrayNotificacion) throws Exception {
        return negociacionBusinessLocal.registrarNotificacion(idTipoDocumentoNotificarT, idCorrDocumentoNotificarT, idPeriodoMes, idPeriodoAnio, arrayNotificacion);
    }
    
    @Override
    public List<TbReclamosResolucionesNotificacion> obtenerNotificacionesResolucion(Long idCorrReclamoResolucion) throws Exception {
        return negociacionBusinessLocal.obtenerNotificacionesResolucion(idCorrReclamoResolucion);
    }
    
    @Override
    public List<TbNotificacion> obtenerNotificaciones(String idTipoDocumentoNotificarT, Long idCorrDocumentoNotificar, Integer mes, Integer anio) throws Exception {
        return negociacionBusinessLocal.obtenerNotificaciones(idTipoDocumentoNotificarT, idCorrDocumentoNotificar, mes, anio);
    }
    
    @Override
    public List<TO_ReciboFacturacion> buscarRecibosFacturacionPorReclamo(Long idCorrReclamo, String idTipoSession) throws Exception{
        return negociacionBusinessLocal.buscarRecibosFacturacionPorReclamo(idCorrReclamo, idTipoSession);        
    }
}
