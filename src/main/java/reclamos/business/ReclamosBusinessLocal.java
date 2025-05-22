/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.business;

import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbQueja;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbInformeTecnicoOperacionalEdicionAutorizada;
import comercial.entity.TbLocalidad;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamoActaExtrajudicial;
import comercial.entity.TbReclamoEliminacionAutorizada;
import comercial.entity.TbReclamoEliminado;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbZonalCartas;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.List;
import org.hibernate.Session;
import pojo.DataQuejaProblemaReclamo;
import pojo.DataSolicitudImpugnacion;
import pojo.DataSuministroReclamo;
import pojo.DatosDerivarReclamo;
import pojo.DatosQuejaSunass;
import pojo.ObjetoRegistrarQueja;
import pojo.ObjetoRegistrarReclamo;
import pojo.PojoReclamo;
import pojo.Problema;
import pojo.QuejaResolucionSunass;
import pojo.ReclamoAtencion;
import pojo.ReclamoParaActaExtrajudicial;
import pojo.ReclamoParaApelacion;
import pojo.TableBeanBinding_Reclamo;
import pojo.TableBeanBinding_Recurso_Apelacion;
import pojo.ca_TableBeanBinding_BuscarDatosDerivarQueja;
import pojo.ca_TableBeanBinding_BuscarDatosQuejaSunass;
import pojo.ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope;
import pojo.ca_TableBeanBinding_BuscarProblemaReclamo;
import pojo.ca_TableBeanBinding_ReclamosPendientes;
import to.TO_CartaUsuarioParametros;
import to.TO_InspeccionInternaExterna;
import to.TO_ReciboFacturacion;
import to.TO_SeguimientoQueja;
import to.TO_SeguimientoReclamo;
import to.TO_TbReclamoInspeccionExterna;
import to.TO_TbReclamoInspeccionInterna;
import to.TO_TbSolicitudAplicacion;

/**
 *
 * @author pablojesus
 */
public interface ReclamosBusinessLocal {

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaOperacionalGeneral() throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularComercialNRF() throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularOperacional() throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialRelativoFacturacion() throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoRelativoVMA() throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialParticularNoRelativoFacturacion() throws Exception;

//    public List<TbTipoReclamoProblema> getListaTipoReclamoOperacional() throws Exception;
    public TbTipoReclamoProblema buscarTipoReclamoProblema(Long id) throws Exception;

    public void guardarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception;

    public void eliminarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception;

    public void actualizarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception;

    public List<TbTipoReclamoProblema> buscarTodos_TipoReclamoProblema() throws Exception;

    public ReclamoParaApelacion buscarDatosReclamoParaApelacion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial, Exception;

    public ReclamoParaApelacion buscarDatosRecursoApelacion(Long numRecursoApelacion) throws ExceptionComercial, Exception;

    public TbReclamo registrarReclamo(ObjetoRegistrarReclamo orr) throws Exception;

    public String obtenerVerificarMedidorParaContrastacion(Session s, long numInscripcion);

    public TbReclamo buscarTbReclamo(Long id) throws Exception;

    public PojoReclamo buscarPojoReclamo(Long id) throws Exception;

    public void registrarTbReclamoInspeccionExterna(TbReclamoInspeccionExterna tbReclamoInspeccionExterna) throws Exception;

    public void registrarTbReclamoInspeccionInterna(TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws Exception;

    public void registrarTbReclamoInspeccionPersona(TbReclamoInspeccionPersona tbReclamoInspeccionPersona) throws Exception;

    public List<TbLocalidadParametros> getListaLocalidadParametros() throws Exception;

    public List<TbLocalidad> getListaTbLocalidad() throws Exception;

    public TbTipoReclamoProblema getTbTipoReclamoProblema(Long idCorrTipoReclamoProblema) throws Exception;

    public TO_SeguimientoReclamo buscarSeguimientoReclamo(long numReclamo);

    public Problema buscarProblema(Long numProblema);

    public ReclamoAtencion buscarDatosReclamoParaDerivar(int idArea, long numReclamo) throws RuntimeException;

    public ReclamoAtencion buscarDatosReclamoFinalizacion(long numReclamo) throws RuntimeException;

    public TbSeguimientoReclamos buscarUltimoSeguimientoReclamo(long numReclamo);

    public DataSuministroReclamo buscarDataSuministroReclamo(long numInscripcion, Integer idTipoSolicitante, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws Exception;

    public TbSeguimientoReclamos derivarReclamo(DatosDerivarReclamo ddr);

    public TO_InspeccionInternaExterna buscarInspeccionInternaExterna(Integer TipoBusqueda, Long numDocumento) throws Exception, ExceptionComercial;

    public boolean guardarInspeccionInternaExterna(Integer TipoBusqueda, TO_TbReclamoInspeccionInterna totrii, TO_TbReclamoInspeccionExterna totrie) throws Exception;

    public List<ca_TableBeanBinding_ReclamosPendientes> obtenerReclamosPendientes(long numDoc, Parametro tipoDocumentoReclamo, String idArea, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal, Integer estadoProblema) throws ParseException;

    public Long guardarTbSolicitudAplicacion(TO_TbSolicitudAplicacion totsa) throws Exception, ExceptionComercial;

    public ReclamoParaApelacion buscarDatosRecursoApelacionDesdeResolucionSUNASS(String numResolucionSunass, String anio) throws ExceptionComercial, Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaGeneralComercialNRF() throws Exception;

    public List<TbTipoReclamoProblema> getListaProblema() throws Exception;

    public List<TbTipoReclamoProblema> getListaProblemasGenerales() throws Exception;

    public List<TbTipoReclamoProblema> getListaProblemasParticulares() throws Exception;

    public TableBeanBinding_Recurso_Apelacion buscarTableBeanBindingRecursoApelacion(long numApelacion) throws Exception;

    public Long registrarActaExtrajudicial(TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial) throws Exception;

    public Boolean[] existeDiasNegociacionInspeccion(Boolean requiereInspeccion, Long numInscripcion) throws Exception;

    public TO_CartaUsuarioParametros obtenerParametrosCartaUsuario(Long numInscripcion, Long idModeloCartaUsuario) throws Exception;

    public TO_CartaUsuarioParametros registraCartaUsuario(TbZonalCartas tbZonalCartas) throws Exception;

    public TbZonalCartas buscarTbZonalCartas(Long numCarta) throws Exception;

    public ReclamoParaActaExtrajudicial buscarDatosReclamoParaRegistrarActaExtrajudicial(long numReclamo) throws ExceptionComercial, Exception;

    public void obtenerFechaHoraNegociacionInspeccion(Session s, TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, boolean requiereInspeccion) throws Exception;

    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo(int reclamoProblema, String idTipoReclamoProblema, String idTipoReclamoProblemaAdicional) throws Exception;

    public String buscarRecibosFacturacionByReclamo(Long numReclamo) throws ExceptionComercial, Exception;

    public TableBeanBinding_Reclamo buscarReclamo(Long numReclamo) throws Exception;

    public ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope buscarReclamoIO(Long numReclamo) throws Exception;

    public void registrarInformeTecnico(TbInformeTecnicoOperacional informe, Boolean edicion) throws Exception;

    public void autorizarEdicionInformeTecnico(TbInformeTecnicoOperacionalEdicionAutorizada tbInformeTecnicoOperacionalAutorizacion, TbInformeTecnicoOperacional tbInformeTecnicoOperacional) throws Exception;

    public void finalizarProcesoReclamo(Long numReclamo, Integer diasTrancurridosDesdeUltimaNotificacionResolucion) throws Exception;

    public String finalizarProcesoReclamoAutomatico() throws Exception;

    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF() throws Exception;

    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF_Y_RVMA() throws Exception;

    public List<TO_ReciboFacturacion> buscarRecibosFacturacionConsumoAtribuible(Long numReclamo, int tipoDocumento) throws Exception;

    public ca_TableBeanBinding_BuscarProblemaReclamo buscarProblemaReclamo(String tipoReclamoProblema, Integer idCorrReclamoProblema, Integer opcion) throws ExceptionComercial, Exception;

    public TbQueja registrarQueja(ObjetoRegistrarQueja org) throws Exception;

    public TO_SeguimientoQueja buscarSeguimientoQueja(long numQueja);

    public TbQueja buscarQueja(Long numQueja);

    public DataSolicitudImpugnacion buscarDataSolicitudImpugnacion(long numReclamo) throws ExceptionComercial, Exception;

    public ca_TableBeanBinding_BuscarDatosQuejaSunass buscarDatosQuejaParaDerivarASunass(Long numQueja);

    public ca_TableBeanBinding_BuscarDatosDerivarQueja buscarDatosQuejaParaDerivar(Long numQueja);

    public TbSeguimientoQuejas enviarQuejaASunass(DatosDerivarReclamo ddr);

    public TbSeguimientoQuejas derivarQuejaOtraArea(DatosDerivarReclamo ddr);

    public DatosQuejaSunass buscarDatosRegistroResolucionSunass(String tipoReclamoProblema, Integer idCorrReclamoProblema) throws ExceptionComercial, Exception;

    public Long registrarQuejaResolucionSunass(QuejaResolucionSunass r) throws ExceptionComercial, Exception;

    public List<BigInteger> obtenerReclamosParaImprimirFormato2Masivo(Integer idProvincia, Integer idDistrito, String fechaInicio, String fechaFin) throws Exception, ExceptionComercial;

    public PojoReclamo buscarReclamoEliminar(Long numReclamo) throws Exception;

    public void autorizarEliminarReclamo(TbReclamoEliminacionAutorizada tbReclamoEliminacionAutorizada) throws Exception;

    public PojoReclamo buscarAutorizacionReclamoEliminar(Long numReclamo) throws Exception;
    
    public String eliminarReclamo(TbReclamoEliminado tbReclamoEliminado) throws Exception;

    public List<BigInteger> obtenerNegociacionDeReclamosParaImprimirFormato2MasivoActaYResolucion(Integer idProvincia, Integer idDistrito, String fechaInicio, String fechaFin) throws Exception, ExceptionComercial;        

    public TbClienteOficinaVirtual verificarClienteSuministroDeOficinaVirtualValido(Session s, String idTipoDocumento, String numDocumento, Long numInscripcion);
    
    public PojoReclamo buscarReclamoParaAutorizarRevertirFinalizacion(Long numReclamo) throws Exception;
    
    public void autorizarReversionFinalizacionReclamo(Long numReclamo, String motivo) throws Exception;
    
    public TableBeanBinding_Reclamo buscarReclamoParaRevertirFinalizacion(Long numReclamo) throws Exception;
    
    public String revertirFinalizacionProcesoReclamo(Long numReclamo) throws Exception;
}
