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
import mac.recurso.SimulacionConvenio;
import pojo.mac_TableBeanBinding_buscarConvenio;
import to.TO_Convenio;
import to.TO_ConveniosPorSuministro;
import to.TO_ConveniosPorSuministroCliente;
import to.TO_DataConvenio;
import to.TO_SimuladorConvenio;

public interface FacadeConveniosLocal {

    public TO_ConveniosPorSuministro obtenerConveniosPorSuministro(long numInscripcion);

    public TbConveniosSuministro obtenerConvenioActivoPorSuministro(long numInscripcion);

    public TO_DataConvenio obtenerDataConvenioPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException;

    public TO_DataConvenio obtenerDataConvenioPorConvenio(long numConvenio) throws ExceptionComercial, RuntimeException;

    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, double tam, double amortizacion, int cant_cuotas, double cuotaFija, String periodo_inicial);

    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, int cant_cuotas_pagar);

    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio) throws RuntimeException, Exception ;

    public List<TbConveniosSuministro> buscarConvenio_NumInscripcion(long numIncripcion) throws Exception;

    public List<TO_Convenio> buscarConvenioPorNumInscripcion(long numIncripcion) throws Exception;

    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNombreDireccionPaginado(String nombre, String direccion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception;

    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumIncripcionPaginado(long numInscripcion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception;

    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumeroDocumentoTitularSuministroPaginado(String idTipoDocumento, String numDocumento, int numRegistroDevolver, int inicioPaginaActual) throws Exception;

    public TO_SimuladorConvenio generarSimulacionCuotasConvenio(BigDecimal cuotaInicial, BigDecimal saldoFinanciar, BigDecimal numCuotas, BigDecimal cuotaFija, BigDecimal tasa, Long numSuministro) throws Exception;
    
    public TO_ConveniosPorSuministroCliente obtenerConveniosPorSuministroCliente(long numInscripcion);
    
    public void guardarSuspensionDeConvenio(TbConvenioSuspendido tbConvenioAplazado) throws Exception;
    
}
