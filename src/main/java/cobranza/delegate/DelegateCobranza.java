/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.delegate;

import cobranza.facade.AdministrarProgramaCortesFacadeLocal;
import cobranza.facade.AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal;
import cobranza.facade.BeanBindingCobranzaFacadeLocal;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbCargaTrabajo;
import comercial.entity.TbCategoriaTasasConvenio;
import comercial.entity.TbCheque;
import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import comercial.entity.TbProcesoJudicial;
import comercial.entity.TbProcesoJudicialSeguimiento;
import comercial.entity.TbProgramaCorte;
import comercial.entity.TbProgramaLevantamiento;
import comercial.entity.TbReciboFacturacion;
import comercial.helper.Parametro;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionUsuario;
import facturacion.bussiness.AdministrarTablasBusiness;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.ProgramaCorteDetalle;
import pojo.SuministrosAptosCargaTrabajoOperadorArchivo;
import pojo.SuministrosAptosProgramaCortesArchivo;
import pojo.SuministrosCargaTrabajoOperadorRechazo;
import pojo.SuministrosProgramaCortesRechazo;
import pojo.TableBeanBinding_HistoricoCortesReaperturasSuministro;
import pojo.TableBeanBinding_PrevioProgramaCortes;
import pojo.cob_TableBeanBinding_ConsultarProcesoJudicial;
import pojo.cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial;
import pojo.cob_TableBeanBinding_ConsultarRecibosProcesoJudicial;
import pojo.me_TableBeanBinding_Previo_Reaperturas;
import pojo.me_TableBeanBinding_Previo_Suministros_Reapertura;
import to.DatosRegistroChequeTransferencia;
import to.TO_ChequeTransferencia;
import to.TO_GestionCobranza;
import to.TO_GestionCobranzaDetalle;
import to.TO_GestionCobranzaMonitoreo;
import to.TO_GestionCobranzaSeguimiento;
import to.TO_GestionCobranzaTotales;
import to.TO_SuministroActivarDesactivarFacturacion;
import to.TO_SuministroCortarActivarTomaLectura;

/**
 *
 * @author jacosta
 */
public class DelegateCobranza {
    private AdministrarProgramaCortesFacadeLocal administrarProgramaCortesFacadeLocal;
    private AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal administrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal;
    private BeanBindingCobranzaFacadeLocal beanBindingCobranzaFacadeLocal;
    @Autowired
    private AdministrarTablasBusiness administrarTablasBusiness;

    public void setBeanBindingCobranzaFacadeLocal(BeanBindingCobranzaFacadeLocal beanBindingCobranzaFacadeLocal) {
        this.beanBindingCobranzaFacadeLocal = beanBindingCobranzaFacadeLocal;
    }
    
    public String generarProgramaCortesByStoredProcedure(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector, int num_zona,String dniUsuario, String cadenaIdZonas,String cadenaIdCategorias, Long canCortes, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses) throws Exception {
        return administrarProgramaCortesFacadeLocal.generarProgramaCortesByStoredProcedure(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, num_zona,dniUsuario, cadenaIdZonas, cadenaIdCategorias, canCortes, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses);
    }
    
    public String generarProgramaCortesSimpleByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception{
        return administrarProgramaCortesFacadeLocal.generarProgramaCortesSimpleByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT);
    }
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesSimple(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias,  Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes, boolean soloSuministrosConConvenio) throws Exception{
        return administrarProgramaCortesFacadeLocal.obtenerPrevioProgramaCortesSimple(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses, cantidadCortes, soloSuministrosConConvenio);
    }
    
    public TbProgramaCorte buscarProgramaCortes(long numPrograma) throws Exception {
        return administrarProgramaCortesFacadeLocal.buscarProgramaCortes(numPrograma);
    }
   
    public TbProgramaLevantamiento buscarProgramaLevantamientos(long numPrograma) throws Exception {
        return administrarProgramaCortesFacadeLocal.buscarProgramaLevantamientos(numPrograma);
    }

    public boolean existeProgramaCortes(long numPrograma, int idProvincia, int idDistrito, int idCiclo) throws ExceptionComercial, Exception {
        return administrarProgramaCortesFacadeLocal.existeProgramaCortes(numPrograma, idProvincia, idDistrito, idCiclo);
    }

    public long hayReaperturasPendientes(int idProvincia, int idDistrito, int idCiclo,boolean flag_inserta_accion,String dniUsuario) throws ExceptionComercial, Exception {
        return administrarProgramaCortesFacadeLocal.hayReaperturasPendientes(idProvincia, idDistrito, idCiclo, flag_inserta_accion, dniUsuario);
    }
    public List<me_TableBeanBinding_Previo_Reaperturas> ObtenerPrevioReaperturasPendientes(int idProvincia, int idDistrito, int idCiclo, boolean flag_inserta_accion, String dniUsuario) throws ExceptionComercial, Exception{
        return administrarProgramaCortesFacadeLocal.ObtenerPrevioReaperturasPendientes(idProvincia, idDistrito, idCiclo, flag_inserta_accion, dniUsuario);
    }
    public TbCategoriaTasasConvenio buscarCategoriaTasasConvenio(Long id_categoria, String id_tipo_convenio) throws Exception {
        return administrarProgramaCortesFacadeLocal.buscarCategoriaTasasConvenio(id_categoria, id_tipo_convenio);
    }

    public void guardarCategoriaTasasConvenio(TbCategoriaTasasConvenio categoriaTasasConvenio) throws Exception {
        administrarProgramaCortesFacadeLocal.guardarCategoriaTasasConvenio(categoriaTasasConvenio);
    }

    public List<cob_TableBeanBinding_ConsultarProcesoJudicial> buscar_ProcesosJudiciales(Long num_inscripcion) throws Exception {
        return administrarProgramaCortesFacadeLocal.buscar_ProcesosJudiciales(num_inscripcion);

    }

    public List<cob_TableBeanBinding_ConsultarRecibosProcesoJudicial> buscar_recibosProcesosJudiciales(Long num_inscripcion) throws Exception {
        return administrarProgramaCortesFacadeLocal.buscar_recibosProcesosJudiciales(num_inscripcion);
    }

    public List<TbProcesoJudicialSeguimiento> buscar_seguimientoProcesosJudiciales(Long num_proceso) throws Exception {
        return administrarProgramaCortesFacadeLocal.buscar_seguimientoProcesosJudiciales(num_proceso);

    }

    public TbProcesoJudicial buscar_ProcesoJudicial(Long idProcesoJudicial) throws Exception {
        return administrarProgramaCortesFacadeLocal.buscar_ProcesoJudicial(idProcesoJudicial);
    }

    public void actualizarEstadoProcesoJudicial(TbProcesoJudicial procesoJudicial, TbProcesoJudicialSeguimiento seguimiento) throws Exception {
        administrarProgramaCortesFacadeLocal.actualizarEstadoProcesoJudicial(procesoJudicial, seguimiento);

    }

    public void guardarProcesoJudicial(TbProcesoJudicial procesoJudicial, TbProcesoJudicialSeguimiento seguimiento, List<TbReciboFacturacion> lista_recibos) throws Exception {
        administrarProgramaCortesFacadeLocal.guardarProcesoJudicial(procesoJudicial, seguimiento, lista_recibos);
    }
    
    public List<cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial> consultarRecibosRelacionadosProcesoJudicial(Long num_proceso) throws Exception {
        return administrarProgramaCortesFacadeLocal.consultarRecibosRelacionadosProcesoJudicial(num_proceso);
    }
    
    

    //*****************************************************************************************
    public AdministrarProgramaCortesFacadeLocal getAdministrarProgramaCortesFacadeLocal() {
        return administrarProgramaCortesFacadeLocal;
    }

    public void setAdministrarProgramaCortesFacadeLocal(AdministrarProgramaCortesFacadeLocal administrarProgramaCortesFacadeLocal) {
        this.administrarProgramaCortesFacadeLocal = administrarProgramaCortesFacadeLocal;
    }

    public AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal getAdministrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal() {
        return administrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal;
    }

    public void setAdministrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal(AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal administrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal) {
        this.administrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal = administrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal;
    }

    public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad() throws Exception {
        return administrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal.buscarConceptoPrioridad();
    }

    public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception {
        return administrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal.guardaConceptoPrioridad(id_concepto, prioridad);
    }
    public TO_SuministroActivarDesactivarFacturacion buscarSuministroNumInscripcionActivarDesactivarFacturacion(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception{
        return administrarProgramaCortesFacadeLocal.buscarSuministroNumInscripcionActivarDesactivarFacturacion(numInscripcion);
    }
    public boolean modificaSuministroFlagTomaLectura(Long numInscripcion, boolean flagTomaLectura, String motivo) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return administrarProgramaCortesFacadeLocal.modificaSuministroFlagTomaLectura(numInscripcion, flagTomaLectura, motivo);
    }
    public TO_SuministroCortarActivarTomaLectura buscarSuministroNumInscripcionCortarActivarTomaLectura(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception{
        return administrarProgramaCortesFacadeLocal.buscarSuministroNumInscripcionCortarActivarTomaLectura(numInscripcion);
    }
    public boolean modificaSuministroFlagFacturacion(Long numInscripcion, boolean flagFacturacionActual, String observaciones) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception{
        return administrarProgramaCortesFacadeLocal.modificaSuministroFlagFacturacion(numInscripcion, flagFacturacionActual, observaciones);
    }
    public List<TableBeanBinding_HistoricoCortesReaperturasSuministro> getListaHistoricoCortesReaperturasByNumSuministro(Long numInscripcion) throws Exception{
        return this.beanBindingCobranzaFacadeLocal.getListaHistoricoCortesReaperturasByNumSuministro(numInscripcion);
    }
    
    public List<ProgramaCorteDetalle> buscarProgramaCorteDetalleVigenteXSuministro(long numSuministro) throws Exception{
        return this.administrarProgramaCortesFacadeLocal.buscarProgramaCorteDetalleVigenteXSuministro(numSuministro);
    }
    
    public TO_ChequeTransferencia buscarChequeTransferenciaTO(Parametro idTipoChTrT, Long idBanco, String numCheque, String numOperacion, Date fechaOperacion, String idTipoRegimen) throws Exception {
        return this.beanBindingCobranzaFacadeLocal.buscarChequeTransferenciaTO(idTipoChTrT, idBanco, numCheque, numOperacion, fechaOperacion, idTipoRegimen);
    }
    
    public String registrarChequeTransferencia(Parametro idTipoChTrT, DatosRegistroChequeTransferencia datosRegistroChequeTransferencia)throws Exception{
        return this.beanBindingCobranzaFacadeLocal.registrarChequeTransferencia(idTipoChTrT, datosRegistroChequeTransferencia);
    }
    
    public TO_ChequeTransferencia buscarChequeTransferenciaCodigoGeneradoTO(String codigoGenerado) throws Exception{
        return this.beanBindingCobranzaFacadeLocal.buscarChequeTransferenciaCodigoGeneradoTO(codigoGenerado);
    }
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDrastico(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias,  Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception{
        return administrarProgramaCortesFacadeLocal.obtenerPrevioProgramaCortesDrastico(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses, cantidadCortes);
    }
    
    public String generarProgramaCortesDrasticoByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception{
        return administrarProgramaCortesFacadeLocal.generarProgramaCortesDrasticoByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT);
    }
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDesague(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias,  Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception{
        return administrarProgramaCortesFacadeLocal.obtenerPrevioProgramaCortesDesague(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses, cantidadCortes);
    }
    
    public String generarProgramaCortesDesagueByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception{
        return administrarProgramaCortesFacadeLocal.generarProgramaCortesDesagueByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT);
    }
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaLevantamientoAgua(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Integer opcionCasoLevantamiento, int cantidadLevantamientos) throws Exception{
        return administrarProgramaCortesFacadeLocal.obtenerPrevioProgramaLevantamientoAgua(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, opcionCasoLevantamiento, cantidadLevantamientos);
    }
    
    public String generarProgramaLevantamientoAguaByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, String idCasoAplicacionLevantamientoT) throws Exception{
        return administrarProgramaCortesFacadeLocal.generarProgramaLevantamientoAguaByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT, idCasoAplicacionLevantamientoT);
    }
    
    public List<TO_ChequeTransferencia> buscarChequesTransferencias(Integer opcion, String codGenerado, String idTipoChtT, Long idCorrBanco, Date fecRegistro, String dniRecaudador)throws Exception{
        return beanBindingCobranzaFacadeLocal.buscarChequesTransferencias(opcion, codGenerado, idTipoChtT, idCorrBanco, fecRegistro, dniRecaudador);
    }
    //Programa de cortes manual Actualzicion
    public String generarProgramaCortesAguaManualByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar, String idCasoAplicacionCorteT, String otroCasoCierreSimple) throws Exception{
        return administrarProgramaCortesFacadeLocal.generarProgramaCortesAguaManualByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT, codTipoAccion, idTipoServiceCortar, idCasoAplicacionCorteT, otroCasoCierreSimple);
    }
    //Programa de levantamiento manual
    public String generarProgramaLevantamientoManualByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar) throws Exception{
        return administrarProgramaCortesFacadeLocal.generarProgramaLevantamientoManualByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT, codTipoAccion, idTipoServiceCortar);
    }
    
    public List<TbBancoEmpresa> buscarTodosTbBancoEmpresa() throws Exception{
        return administrarTablasBusiness.buscarTodosTbBancoEmpresa();
    }
    
    public List<TO_GestionCobranzaTotales> gestionCobranzaTotales(Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCiclo,  Integer numZona, String idSituacionConaguaT, String idClaseCategoriaT, String idModoConvenioT, BigDecimal deudaMinima, boolean recibosVencidos) throws Exception{
        return beanBindingCobranzaFacadeLocal.gestionCobranzaTotales(idProvincia, idDistrito, idSector, idCiclo, numZona, idSituacionConaguaT, idClaseCategoriaT, idModoConvenioT, deudaMinima, recibosVencidos);
    }
    
    
    public List<TO_GestionCobranzaDetalle> gestionCobranzaDetalle(Integer idProvincia, Integer idDistrito, Integer idCategoria, Integer idSector, Integer numCaso, Boolean flagTotalizado, Boolean flagArchivo, String cadenaSuministro, boolean recibosVencidos) throws Exception{
        return beanBindingCobranzaFacadeLocal.gestionCobranzaDetalle(idProvincia, idDistrito, idCategoria, idSector, numCaso, flagTotalizado, flagArchivo, cadenaSuministro, recibosVencidos);
    }
    
    
    public BigInteger gestionCobranzaDetalleGuardar(String idTipoGestionCobranzaT, Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCiclo, Integer numZona, String idSituacionConaguaT, String idClaseCategoriaT, String idModoConvenioT, BigDecimal deudaMinima, Integer idProvinciaDet, Integer idDistritoDet, Integer idCategoriaDet, Integer idSectorDet, Integer numCaso, String desCaso, Boolean flagTotalizado, Boolean flagArchivo, String nombreArchivo, String cadenaSuministro, boolean recibosVencidos) throws Exception{
        return beanBindingCobranzaFacadeLocal.gestionCobranzaDetalleGuardar(idTipoGestionCobranzaT, idProvincia, idDistrito, idSector, idCiclo, numZona, idSituacionConaguaT, idClaseCategoriaT, idModoConvenioT, deudaMinima, idProvinciaDet, idDistritoDet, idCategoriaDet, idSectorDet, numCaso, desCaso, flagTotalizado, flagArchivo, nombreArchivo, cadenaSuministro, recibosVencidos);
    }

    public List<TO_GestionCobranzaSeguimiento> gestionCobranzaSeguimiento(Long idGestionCobranza, boolean recibosVencidos) throws Exception{
//    public TO_GestionCobranzaMonitoreo gestionCobranzaSeguimiento(Long idGestionCobranza) throws Exception{
        return beanBindingCobranzaFacadeLocal.gestionCobranzaSeguimiento(idGestionCobranza, recibosVencidos);
    }
    
    public List<TO_GestionCobranza> gestionCobranzaBuscar(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, String fechaInicio, String fechaFin, String nombreArchivo) throws Exception{
        return beanBindingCobranzaFacadeLocal.gestionCobranzaBuscar(tipoBusqueda, idProvincia, idDistrito, fechaInicio, fechaFin, nombreArchivo);
    }
    
    public SuministrosProgramaCortesRechazo obtenerAvanceProgramaCortesRechazados(List<Long> suministrosCorrectos) throws Exception{
        return administrarProgramaCortesFacadeLocal.obtenerAvanceProgramaCortesRechazados(suministrosCorrectos);
    }
    
    public SuministrosAptosProgramaCortesArchivo cargarSuministrosAptosProgramaCortesArchivo(List<Long> suministrosCorrectos){
        return administrarProgramaCortesFacadeLocal.cargarSuministrosAptosProgramaCortesArchivo(suministrosCorrectos);
    }
    
    public TbCheque buscarTbCheque(Long idCorrCheque) throws Exception {
        return administrarTablasBusiness.buscarTbCheque(idCorrCheque);
    }
    
    public TbCheque actualizarTbCheque(TbCheque tbCheque) throws Exception {
        return administrarTablasBusiness.actualizarTbCheque(tbCheque);
    }
    
    public TbCheque anularChequeTransferencia(Long idCorrCheque) throws Exception {
        return administrarTablasBusiness.anularChequeTransferencia(idCorrCheque);
    }
    public List<me_TableBeanBinding_Previo_Suministros_Reapertura> getListaSuministrosAlDiaParaReaperturas(int idProvincia, int idDistrito, String fechaPago) throws Exception{
        return this.beanBindingCobranzaFacadeLocal.getListaSuministrosAlDiaParaReaperturas(idProvincia, idDistrito, fechaPago);
    }
    
    public SuministrosCargaTrabajoOperadorRechazo obtenerAvanceCargaTrabajoOperadorRechazados(List<Long> suministrosCorrectos) throws Exception{
        return this.administrarProgramaCortesFacadeLocal.obtenerAvanceCargaTrabajoOperadorRechazados(suministrosCorrectos);
    }
    
    public SuministrosAptosCargaTrabajoOperadorArchivo cargarSuministrosAptosCargaTrabajoOperadorArchivo(List<Long> suministrosCorrectos){
        return this.administrarProgramaCortesFacadeLocal.cargarSuministrosAptosCargaTrabajoOperadorArchivo(suministrosCorrectos);
    }
    
    public String generarCargaTrabajoOperadorManual(int anio, int mes, String idTipoMotivoCargaTrabajo, String dniTrabajador, String nombreTrabajador, String idUsuarioGeneracion, String cadenaSuministros) throws Exception{
        return this.administrarProgramaCortesFacadeLocal.generarCargaTrabajoOperadorManual(anio, mes, idTipoMotivoCargaTrabajo, dniTrabajador, nombreTrabajador, idUsuarioGeneracion, cadenaSuministros);
    }
    
    public TbCargaTrabajo buscarTbCargaTrabajo(Long numCargaTrabajo) throws Exception {
        return this.administrarProgramaCortesFacadeLocal.buscarTbCargaTrabajo(numCargaTrabajo);
    }
}
