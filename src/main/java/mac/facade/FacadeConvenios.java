/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import comercial.entity.TbConvenioSuspendido;
import comercial.entity.TbConveniosSuministro;
import exceptions.ExceptionComercial;
import java.math.BigDecimal;
import java.util.List;
import mac.business.ConvenioBusinessLocal;
import mac.recurso.SimulacionConvenio;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.mac_TableBeanBinding_buscarConvenio;
import to.TO_Convenio;
import to.TO_ConveniosPorSuministro;
import to.TO_ConveniosPorSuministroCliente;
import to.TO_DataConvenio;
import to.TO_SimuladorConvenio;

public class FacadeConvenios implements FacadeConveniosLocal {

    @Autowired
    private ConvenioBusinessLocal convenioBusinessLocal;

    @Override
    public TO_ConveniosPorSuministro obtenerConveniosPorSuministro(long numInscripcion) {
        return convenioBusinessLocal.obtenerConveniosPorSuministro(numInscripcion);
    }

    @Override
    public TbConveniosSuministro obtenerConvenioActivoPorSuministro(long numInscripcion) {
        return convenioBusinessLocal.obtenerConvenioActivoPorSuministro(numInscripcion);
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException {
        return convenioBusinessLocal.obtenerDataConvenioPorSuministro(numInscripcion);
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioPorConvenio(long numConvenio) throws ExceptionComercial, RuntimeException {
        return convenioBusinessLocal.obtenerDataConvenioPorConvenio(numConvenio);
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, double tam, double amortizacion, int cant_cuotas, double cuotaFija, String periodo_inicial) {
        return convenioBusinessLocal.obtenerDataConvenioParaPagoAdelantado(numConvenio, tam, amortizacion, cant_cuotas, cuotaFija, periodo_inicial);
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, int cant_cuotas_pagar) {
        return convenioBusinessLocal.obtenerDataConvenioParaPagoAdelantado(numConvenio, cant_cuotas_pagar);
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio) throws RuntimeException, Exception  {
        return convenioBusinessLocal.obtenerDataConvenioParaPagoAdelantado(numConvenio);
    }

    @Override
    public List<TbConveniosSuministro> buscarConvenio_NumInscripcion(long numIncripcion) throws Exception {
        return convenioBusinessLocal.buscarConvenio_NumInscripcion(numIncripcion);
    }

    @Override
    public List<TO_Convenio> buscarConvenioPorNumInscripcion(long numIncripcion) throws Exception {
        return convenioBusinessLocal.buscarConvenioPorNumInscripcion(numIncripcion);
    }

    @Override
    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNombreDireccionPaginado(String nombre, String direccion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception {
        return convenioBusinessLocal.buscarConvenioNombreDireccionPaginado(nombre, direccion, numRegistrosDevolver, inicioPaginaActual);
    }

    @Override
    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumIncripcionPaginado(long numInscripcion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception {
        return convenioBusinessLocal.buscarConvenioNumIncripcionPaginado(numInscripcion, numRegistrosDevolver, inicioPaginaActual);
    }

    @Override
    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumeroDocumentoTitularSuministroPaginado(String idTipoDocumento, String numDocumento, int numRegistroDevolver, int inicioPaginaActual) throws Exception {
        return convenioBusinessLocal.buscarConvenioNumeroDocumentoTitularSuministroPaginado(idTipoDocumento, numDocumento, numRegistroDevolver, inicioPaginaActual);
    }
    
    @Override
    public TO_SimuladorConvenio generarSimulacionCuotasConvenio(BigDecimal cuotaInicial, BigDecimal saldoFinanciar, BigDecimal numCuotas, BigDecimal cuotaFija, BigDecimal tasa, Long numSuministro) throws Exception {
        return convenioBusinessLocal.generarSimulacionCuotasConvenio(cuotaInicial, saldoFinanciar, numCuotas, cuotaFija, tasa, numSuministro);
    }
    
    @Override
    public TO_ConveniosPorSuministroCliente obtenerConveniosPorSuministroCliente(long numInscripcion) {
        return convenioBusinessLocal.obtenerConveniosPorSuministroCliente(numInscripcion);
    }
    
    @Override
    public void guardarSuspensionDeConvenio(TbConvenioSuspendido tbConvenioAplazado) throws Exception {
        convenioBusinessLocal.guardarSuspensionDeConvenio(tbConvenioAplazado);
    }
    
}
