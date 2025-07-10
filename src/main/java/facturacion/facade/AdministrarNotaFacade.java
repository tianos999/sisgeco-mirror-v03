/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.facade;

import comercial.entity.TbNota;
import exceptions.ExceptionComercial;
import facturacion.bussiness.AdministrarNotaBusinessLocal;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pojo.DetalleServConc;
import pojo.NotaCobranza;
import pojo.ReciboFacCol;

/**
 *
 * @author pablojesus
 */
@Service
public class AdministrarNotaFacade implements AdministrarNotaFacadeLocal {

    @Autowired
    private AdministrarNotaBusinessLocal administrarNotaBusinessLocal;

    @Override
    public TbNota emitirNotaFacturacion(String serie, String codigo, String verificacion, List<DetalleServConc> listaDetalleServConcs, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) throws ExceptionComercial, Exception {
        return administrarNotaBusinessLocal.emitirNotaFacturacion(serie, codigo, verificacion, listaDetalleServConcs, numSolicitud, montoOriginal, montoNuevo);
    }

    @Override
    public TbNota emitirNotaColateral(String serie, String codigo, String verificacion, List<DetalleServConc> detalleServConcs, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) throws ExceptionComercial, Exception {
        return administrarNotaBusinessLocal.emitirNotaColateral(serie, codigo, verificacion, detalleServConcs, numSolicitud, montoOriginal, montoNuevo);
    }

    @Override
    public ReciboFacCol buscarReciboColateralDetalle_Nota(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException {
        return administrarNotaBusinessLocal.buscarReciboColateralDetalle_Nota(serie, codigo, verificacion, numSolicitud);
    }

    @Override
    public ReciboFacCol buscarReciboFacturacionDetalle_Nota(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException {
        return administrarNotaBusinessLocal.buscarReciboFacturacionDetalle_Nota(serie, codigo, verificacion, numSolicitud);
    }

    @Override
    public ReciboFacCol buscarReciboFacturacionDetalle_Negociacion(long idCorrRecFac) throws ExceptionComercial, RuntimeException {
        return administrarNotaBusinessLocal.buscarReciboFacturacionDetalle_Negociacion(idCorrRecFac);
    }
    
    @Override
    public NotaCobranza buscarNotaCobranzaParaDevolucion(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException {
        return administrarNotaBusinessLocal.buscarNotaCobranzaParaDevolucion(serie, codigo, verificacion, numSolicitud);
    }
}
