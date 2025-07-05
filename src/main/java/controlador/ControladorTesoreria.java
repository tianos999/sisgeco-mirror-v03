/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import helper.Util_Request;
import jakarta.servlet.http.HttpServletRequest;
import net.sf.json.JSONSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import tesoreria.delegate.DelegateTesoreria;
import to.TO_Respuesta;
import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorTesoreria {
    @Autowired
    DelegateTesoreria delegateTesoreria;    
    private static final Logger verlog = LoggerFactory.getLogger(ControladorTesoreria.class);
    
    @RequestMapping(value="buscarSolicitudDevolucionCheque.htm")
    public @ResponseBody
    String buscarSolicitudDevolucionCheque(Model modelo, HttpServletRequest request){
        
        TO_Respuesta respuesta= new TO_Respuesta();
        try{            
            System.out.println("buscarSolicitudDevolucionCheque");
            Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            System.out.println("numSolicitud: " + numSolicitud);
            TO_SolicitudDevolucion toSolicitudDevolucion = delegateTesoreria.buscarSolicitudDevolucionCheque(numSolicitud);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(toSolicitudDevolucion).toString());
            respuesta.setMensaje("SE ENCONTRÓ SOLICITUD DE DEVOLUCIÓN POR CHEQUE");
        }catch(Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }                
        return JSONSerializer.toJSON(respuesta).toString();
    }        
}
