/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.facade;

import comercial.entity.TbQueja;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbInformeTecnicoOperacionalEdicionAutorizada;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoEliminacionAutorizada;
import comercial.entity.TbReclamoEliminado;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoReclamos;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.List;
import pojo.DatosDerivarReclamo;
import pojo.ObjetoRegistrarQueja;
import pojo.ObjetoRegistrarReclamo;
import pojo.PojoReclamo;
import pojo.QuejaResolucionSunass;
import pojo.TableBeanBinding_Reclamo;
import pojo.ca_TableBeanBinding_BuscarDatosDerivarQueja;
import pojo.ca_TableBeanBinding_BuscarDatosQuejaSunass;
import pojo.ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope;
import pojo.ca_TableBeanBinding_ReclamosPendientes;
import to.TO_InspeccionInternaExterna;
import to.TO_ReciboFacturacion;
import to.TO_TbReclamoInspeccionExterna;
import to.TO_TbReclamoInspeccionInterna;
import to.TO_TbSolicitudAplicacion;

/**
 *
 * @author jacosta
 */
public interface FacadeReclamoRemote {

    public TbReclamo registrarReclamo(ObjetoRegistrarReclamo orr) throws ExceptionComercial, Exception;

    public TbReclamo buscarTbReclamo(Long id) throws Exception;

    public PojoReclamo buscarPojoReclamo(Long id) throws Exception;

    public TbSeguimientoReclamos derivarReclamo(DatosDerivarReclamo ddr);

    public TO_InspeccionInternaExterna buscarInspeccionInternaExterna(Integer TipoBusqueda, Long numReclamo) throws Exception, ExceptionComercial;

    public boolean guardarInspeccionInternaExterna(Integer TipoBusqueda, TO_TbReclamoInspeccionInterna totrii, TO_TbReclamoInspeccionExterna totrie) throws Exception;

    public List<ca_TableBeanBinding_ReclamosPendientes> obtenerReclamosPendientes(long numDoc, Parametro tipoDocumentoReclamo, String idArea, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal, Integer estadoProblema) throws ParseException;

    public Long guardarTbSolicitudAplicacion(TO_TbSolicitudAplicacion totsa) throws Exception, ExceptionComercial;

    public String buscarRecibosFacturacionByReclamo(Long numReclamo) throws ExceptionComercial, Exception;

    public TableBeanBinding_Reclamo buscarReclamo(Long numReclamo) throws Exception;

    public ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope buscarReclamoITO(Long numReclamo) throws Exception;

    public void registrarInformeTecnico(TbInformeTecnicoOperacional informe, Boolean edicion) throws Exception;

    public void autorizarEdicionInformeTecnico(TbInformeTecnicoOperacionalEdicionAutorizada tbInformeTecnicoOperacionalAutorizacion, TbInformeTecnicoOperacional tbInformeTecnicoOperacional) throws Exception;

    public void finalizarProcesoReclamo(Long numReclamo, Integer diasTrancurridosDesdeUltimaNotificacionResolucion) throws Exception;

    public List<TO_ReciboFacturacion> buscarRecibosFacturacionConsumoAtribuible(Long numReclamo, int tipoDocumento) throws Exception;

    public TbQueja registrarQueja(ObjetoRegistrarQueja org) throws ExceptionComercial, Exception;

    public TbQueja buscarQueja(Long numQueja) throws Exception;

    public ca_TableBeanBinding_BuscarDatosQuejaSunass buscarDatosQuejaParaDerivarASunass(Long numQueja) throws Exception;

    public ca_TableBeanBinding_BuscarDatosDerivarQueja buscarDatosQuejaParaDerivar(Long numQueja) throws Exception;

    public TbSeguimientoQuejas enviarQuejaASunass(DatosDerivarReclamo ddr) throws Exception;

    public TbSeguimientoQuejas derivarQuejaOtraArea(DatosDerivarReclamo ddr) throws Exception;

    public Long registrarQuejaResolucionSunass(QuejaResolucionSunass r) throws ExceptionComercial, Exception;

    public List<BigInteger> obtenerReclamosParaImprimirFormato2Masivo(Integer idProvincia, Integer idDistrito, String fechaInicial, String fechaFinal) throws Exception, ExceptionComercial;

    public PojoReclamo buscarReclamoEliminar(Long numReclamo) throws Exception;

    public void autorizarEliminarReclamo(TbReclamoEliminacionAutorizada tbReclamoEliminacionAutorizada) throws Exception;

    public PojoReclamo buscarAutorizacionReclamoEliminar(Long numReclamo) throws Exception;

    public String eliminarReclamo(TbReclamoEliminado tbReclamoEliminado) throws Exception;
    
    public List<BigInteger> obtenerNegociacionDeReclamosParaImprimirFormato2MasivoActaYResolucion(Integer idProvincia, Integer idDistrito, String fechaInicial, String fechaFinal) throws Exception, ExceptionComercial;
    
    public PojoReclamo buscarReclamoParaAutorizarRevertirFinalizacion(Long numReclamo) throws Exception;
    
    public void autorizarReversionFinalizacionReclamo(Long numReclamo, String motivo) throws Exception;
    
    public TableBeanBinding_Reclamo buscarReclamoParaRevertirFinalizacion(Long numReclamo) throws Exception;
    
    public String revertirFinalizacionProcesoReclamo(Long numReclamo) throws Exception;

}
