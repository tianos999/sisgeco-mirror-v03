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
import org.springframework.beans.factory.annotation.Autowired;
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
import reclamos.business.ReclamosBusinessLocal;
import to.TO_InspeccionInternaExterna;
import to.TO_ReciboFacturacion;
import to.TO_TbReclamoInspeccionExterna;
import to.TO_TbReclamoInspeccionInterna;
import to.TO_TbSolicitudAplicacion;

/**
 *
 * @author jacosta
 */
public class FacadeReclamo implements FacadeReclamoRemote {

    @Autowired
    private ReclamosBusinessLocal reclamoBusinessLocal;

    @Override
    public TbReclamo registrarReclamo(ObjetoRegistrarReclamo orr) throws ExceptionComercial, Exception {
        return reclamoBusinessLocal.registrarReclamo(orr);
    }

    @Override
    public TbReclamo buscarTbReclamo(Long id) throws Exception {
        return reclamoBusinessLocal.buscarTbReclamo(id);
    }

    @Override
    public PojoReclamo buscarPojoReclamo(Long id) throws Exception {
        return reclamoBusinessLocal.buscarPojoReclamo(id);
    }

    @Override
    public TbSeguimientoReclamos derivarReclamo(DatosDerivarReclamo ddr) {
        return reclamoBusinessLocal.derivarReclamo(ddr);
    }

    @Override
    public TO_InspeccionInternaExterna buscarInspeccionInternaExterna(Integer TipoBusqueda, Long numDocumento) throws Exception, ExceptionComercial {
        return reclamoBusinessLocal.buscarInspeccionInternaExterna(TipoBusqueda, numDocumento);
    }

    @Override
    public boolean guardarInspeccionInternaExterna(Integer TipoBusqueda, TO_TbReclamoInspeccionInterna totrii, TO_TbReclamoInspeccionExterna totrie) throws Exception {
        return reclamoBusinessLocal.guardarInspeccionInternaExterna(TipoBusqueda, totrii, totrie);
    }

    @Override
    public List<ca_TableBeanBinding_ReclamosPendientes> obtenerReclamosPendientes(long numDoc, Parametro tipoDocumentoReclamo, String idArea, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal, Integer estadoProblema) throws ParseException{
        return reclamoBusinessLocal.obtenerReclamosPendientes(numDoc, tipoDocumentoReclamo, idArea, idProvincia, idDistrito, fechaInicial, fechaFinal, estadoProblema);
    }

    @Override
    public Long guardarTbSolicitudAplicacion(TO_TbSolicitudAplicacion totsa) throws Exception, ExceptionComercial {
        return reclamoBusinessLocal.guardarTbSolicitudAplicacion(totsa);
    }
    
    @Override
    public String buscarRecibosFacturacionByReclamo(Long numReclamo) throws ExceptionComercial, Exception {
        return reclamoBusinessLocal.buscarRecibosFacturacionByReclamo(numReclamo);
    }
    
    @Override
    public TableBeanBinding_Reclamo buscarReclamo(Long numReclamo) throws ExceptionComercial, Exception {
        return reclamoBusinessLocal.buscarReclamo(numReclamo);
    }
    
    @Override
    public void finalizarProcesoReclamo(Long numReclamo, Integer diasTrancurridosDesdeUltimaNotificacionResolucion) throws Exception {
        reclamoBusinessLocal.finalizarProcesoReclamo(numReclamo, diasTrancurridosDesdeUltimaNotificacionResolucion);
    }

    @Override
    public ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope buscarReclamoITO(Long numReclamo) throws Exception {
         return reclamoBusinessLocal.buscarReclamoIO(numReclamo);
    }

    @Override
    public void registrarInformeTecnico(TbInformeTecnicoOperacional informe,Boolean edicion) throws Exception {
         reclamoBusinessLocal.registrarInformeTecnico(informe, edicion);
    }

    @Override
    public void autorizarEdicionInformeTecnico(TbInformeTecnicoOperacionalEdicionAutorizada tbInformeTecnicoOperacionalAutorizacion,TbInformeTecnicoOperacional tbInformeTecnicoOperacional) throws Exception {
         reclamoBusinessLocal.autorizarEdicionInformeTecnico(tbInformeTecnicoOperacionalAutorizacion,tbInformeTecnicoOperacional);
    }
    
    @Override
    public List<TO_ReciboFacturacion> buscarRecibosFacturacionConsumoAtribuible(Long numReclamo, int tipoDocumento) throws Exception {
        return reclamoBusinessLocal.buscarRecibosFacturacionConsumoAtribuible(numReclamo, tipoDocumento);
    }

    @Override
    public TbQueja registrarQueja(ObjetoRegistrarQueja org) throws ExceptionComercial, Exception {
        return reclamoBusinessLocal.registrarQueja(org);
    }

    @Override
    public TbQueja buscarQueja(Long numQueja) throws Exception {
        return reclamoBusinessLocal.buscarQueja(numQueja);
    }
 
    @Override
    public ca_TableBeanBinding_BuscarDatosQuejaSunass buscarDatosQuejaParaDerivarASunass(Long numQueja) throws Exception {
        return reclamoBusinessLocal.buscarDatosQuejaParaDerivarASunass(numQueja);
    }

    @Override
    public  ca_TableBeanBinding_BuscarDatosDerivarQueja buscarDatosQuejaParaDerivar(Long numQueja) throws Exception {
        return reclamoBusinessLocal.buscarDatosQuejaParaDerivar(numQueja);
    }

    @Override
    public TbSeguimientoQuejas enviarQuejaASunass(DatosDerivarReclamo ddr) throws Exception {
        return reclamoBusinessLocal.enviarQuejaASunass(ddr);
    }
    
    @Override
    public TbSeguimientoQuejas derivarQuejaOtraArea(DatosDerivarReclamo ddr) throws Exception {
        return reclamoBusinessLocal.derivarQuejaOtraArea(ddr);
    }

    @Override
    public Long registrarQuejaResolucionSunass(QuejaResolucionSunass r) throws ExceptionComercial, Exception {
        return reclamoBusinessLocal.registrarQuejaResolucionSunass(r);    
    }
    
    public List<BigInteger> obtenerReclamosParaImprimirFormato2Masivo(Integer idProvincia, Integer idDistrito, String fechaInicial, String fechaFinal) throws Exception, ExceptionComercial {
        return reclamoBusinessLocal.obtenerReclamosParaImprimirFormato2Masivo(idProvincia, idDistrito, fechaInicial, fechaFinal);
    }
    
    @Override
    public PojoReclamo buscarReclamoEliminar(Long numReclamo) throws ExceptionComercial, Exception {
        return reclamoBusinessLocal.buscarReclamoEliminar(numReclamo);
    }
    
    @Override
    public void autorizarEliminarReclamo(TbReclamoEliminacionAutorizada tbReclamoEliminacionAutorizada) throws ExceptionComercial, Exception {
         reclamoBusinessLocal.autorizarEliminarReclamo(tbReclamoEliminacionAutorizada);
    }
    
    @Override
    public PojoReclamo buscarAutorizacionReclamoEliminar(Long numReclamo) throws ExceptionComercial, Exception {
        return reclamoBusinessLocal.buscarAutorizacionReclamoEliminar(numReclamo);
    }
    
    @Override
    public String eliminarReclamo(TbReclamoEliminado tbReclamoEliminado) throws ExceptionComercial, Exception {
         return reclamoBusinessLocal.eliminarReclamo(tbReclamoEliminado);
    }
    
    @Override
    public List<BigInteger> obtenerNegociacionDeReclamosParaImprimirFormato2MasivoActaYResolucion(Integer idProvincia, Integer idDistrito, String fechaInicial, String fechaFinal) throws Exception, ExceptionComercial {
            return reclamoBusinessLocal.obtenerNegociacionDeReclamosParaImprimirFormato2MasivoActaYResolucion(idProvincia, idDistrito, fechaInicial, fechaFinal);
    }
    
    public PojoReclamo buscarReclamoParaAutorizarRevertirFinalizacion(Long numReclamo) throws Exception {
        return this.reclamoBusinessLocal.buscarReclamoParaAutorizarRevertirFinalizacion(numReclamo);
    }
    
    @Override
    public void autorizarReversionFinalizacionReclamo(Long numReclamo, String motivo) throws Exception {
        this.reclamoBusinessLocal.autorizarReversionFinalizacionReclamo(numReclamo, motivo);
    }
    
    @Override
    public TableBeanBinding_Reclamo buscarReclamoParaRevertirFinalizacion(Long numReclamo) throws Exception {
        return this.reclamoBusinessLocal.buscarReclamoParaRevertirFinalizacion(numReclamo);
    }
    
    @Override
    public String revertirFinalizacionProcesoReclamo(Long numReclamo) throws Exception {
        return this.reclamoBusinessLocal.revertirFinalizacionProcesoReclamo(numReclamo);
    }
}
