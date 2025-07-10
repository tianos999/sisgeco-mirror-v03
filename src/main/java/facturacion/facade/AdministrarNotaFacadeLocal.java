/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.facade;

import comercial.entity.TbNota;
import exceptions.ExceptionComercial;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import pojo.DetalleServConc;
import pojo.NotaCobranza;
import pojo.ReciboFacCol;

/**
 *
 * @author pablojesus
 */
public interface AdministrarNotaFacadeLocal {

    public TbNota emitirNotaFacturacion(String serie, String codigo, String verificacion, List<DetalleServConc> listaDetalleServConcs, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) throws ExceptionComercial, Exception;

    public TbNota emitirNotaColateral(String serie, String codigo, String verificacion, List<DetalleServConc> detalleServConcs, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) throws ExceptionComercial, Exception;

    public ReciboFacCol buscarReciboColateralDetalle_Nota(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException;

    public ReciboFacCol buscarReciboFacturacionDetalle_Nota(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException;
    
    public ReciboFacCol buscarReciboFacturacionDetalle_Negociacion(long idCorrRecFac) throws ExceptionComercial, RuntimeException ;
    
    public NotaCobranza buscarNotaCobranzaParaDevolucion(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException;
}
