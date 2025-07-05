/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import comercial.entity.TbReciboFacturacion;
import facturacion.bussiness.AdministrarReciboBusinessLocal;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import recaudacion.business.BusinessPagosLocal;
import sisgeco.impresor.gui.main.InicioRemoto;

/**
 *
 * @author Cmop
 */
@Controller
@RequestMapping("/libre")
public class ControladorLibre {

    private static Logger verlog = LoggerFactory.getLogger(ControladorLibre.class);
    @Autowired
    AdministrarReciboBusinessLocal administrarReciboBusiness;
    @Autowired
    BusinessPagosLocal businessPagos;

    
    public void verificarmetodo() {
        TbReciboFacturacion r = businessPagos.buscarUltimoReciboFacturacionSuministro(45017025L);
        if (r != null) {
            verlog.debug("Recibo Obtenido = " + r.getMesFacturacion() + " - " + r.getAnioFacturacion() + " - " + r.getIdCorrRecfac());
        } else {
            verlog.debug("No se encontro el ultimo recibo");
        }
    }

    @RequestMapping(value = "recibo.htm", method = RequestMethod.GET)
    public @ResponseBody
    String verReciboCliente(HttpServletRequest request, HttpServletResponse response) {
        String ni = request.getParameter("ni");
        return verReciboClienteConsulta(ni, "JPG");
    }

    public String verReciboFacturacionWeb(TbReciboFacturacion tbReciboFacturacion) {
        return getNombreArchivoReciboFacturacion(tbReciboFacturacion, "PDF");
    }

    private String verReciboClienteConsulta(String ni, String formato) {
        String salida = "";
        try {
            List<Long> nis = new ArrayList<Long>();
            nis.add(Long.parseLong(ni));
            TbReciboFacturacion r = businessPagos.buscarUltimoReciboFacturacionSuministro(nis.get(0));
            if (r != null) {
                salida = getNombreArchivoReciboFacturacion(r, formato);
            } else {
                return "ERROR";
            }
        } catch (NumberFormatException nfe) {
            verlog.warn("recibo.htm-->NumberFormatException", nfe);
            salida = "ERROR";
        } catch (Exception iex) {
            verlog.warn("recibo.htm-->Exception", iex);
            salida = "ERROR";
        }
        return salida;
    }

    private String getNombreArchivoReciboFacturacion(TbReciboFacturacion tbReciboFacturacion, String formato) {
        String salida = "";
        ArrayList<Long> nis = new ArrayList<Long>();
        try {
            nis.add(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
            String bd = administrarReciboBusiness.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), nis);
            verlog.debug(bd);
            InicioRemoto ir = new InicioRemoto();
            salida = bd.substring(0, bd.lastIndexOf('/')) + "/";
            salida = ir.obtenerRecibo(formato, "MUL", "NOR", salida, bd, nis);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return salida;
    }
}
