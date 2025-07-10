/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.remoting;

import org.springframework.stereotype.Component;

import controlador.ControladorCatastro;
import controlador.ControladorEstadistico;
import controlador.ControladorFacturacion;
import controlador.ControladorFacturacionElectronica;
import controlador.ControladorGisteco;
import controlador.ControladorMAC;
import controlador.ControladorMedicion;
import controlador.ControladorRecaudacion;
import controlador.ControladorSeguridad;
import controlador.ControladorVMA;
import facturacion.bussiness.AdministrarReciboBusinessLocal;

/**
 *
 * @author cmop
 */
@Component
public class ControladorSOA {

    private static ControladorMAC miControladorMAC;
    private static ControladorCatastro miControladorCatastro;    
    private static ControladorFacturacion miControladorFacturacion;
    private static ControladorMedicion miControladorMedicion;
    private static ControladorRecaudacion miControladorRecaudacion;
    private static ControladorSeguridad miControlSeguridad;
    private static ControladorEstadistico miControladorEstadistico;
    private static ControladorFacturacionElectronica miControladorFacturacionElectronica;
    private static AdministrarReciboBusinessLocal administrarReciboBusinessLocal;
    private static ControladorGisteco miControladorGisteco;
    private static ControladorVMA miControladorVMA;

    public ControladorSOA() {
    }

    public static void setMiControladorMAC(ControladorMAC miControladorMAC) {
        ControladorSOA.miControladorMAC = miControladorMAC;
    }

    public static ControladorMAC getMiControladorMAC() {
        return miControladorMAC;
    }

    public static ControladorCatastro getMiControladorCatastro() {
        return miControladorCatastro;
    }

    public static void setMiControladorCatastro(ControladorCatastro miControladorCatastro) {
        ControladorSOA.miControladorCatastro = miControladorCatastro;
    }

    public static ControladorFacturacion getMiControladorFacturacion() {
        return miControladorFacturacion;
    }

    public static void setMiControladorFacturacion(ControladorFacturacion miControladorFacturacion) {
        ControladorSOA.miControladorFacturacion = miControladorFacturacion;
    }

    public static ControladorMedicion getMiControladorMedicion() {
        return miControladorMedicion;
    }

    public static void setMiControladorMedicion(ControladorMedicion miControladorMedicion) {
        ControladorSOA.miControladorMedicion = miControladorMedicion;
    }

    public static ControladorRecaudacion getMiControladorRecaudacion() {
        return miControladorRecaudacion;
    }

    public static void setMiControladorRecaudacion(ControladorRecaudacion miControladorRecaudacion) {
        ControladorSOA.miControladorRecaudacion = miControladorRecaudacion;
    }
    
    public static AdministrarReciboBusinessLocal getAdministrarReciboBusinessLocal() {
        return administrarReciboBusinessLocal;
    }

    public static void setAdministrarReciboBusinessLocal(AdministrarReciboBusinessLocal administrarReciboBusinessLocal) {
        ControladorSOA.administrarReciboBusinessLocal = administrarReciboBusinessLocal;
    }

    public static ControladorSeguridad getMiControlSeguridad() {
        return miControlSeguridad;
    }

    public static void setMiControlSeguridad(ControladorSeguridad miControlSeguridad) {
        ControladorSOA.miControlSeguridad = miControlSeguridad;
    }

    public static ControladorEstadistico getMiControladorEstadistico() {
        return miControladorEstadistico;
    }

    public static void setMiControladorEstadistico(ControladorEstadistico miControladorEstadistico) {
        ControladorSOA.miControladorEstadistico = miControladorEstadistico;
    }

    public static ControladorFacturacionElectronica getMiControladorFacturacionElectronica() {
        return miControladorFacturacionElectronica;
    }

    public static void setMiControladorFacturacionElectronica(ControladorFacturacionElectronica miControladorFacturacionElectronica) {
        ControladorSOA.miControladorFacturacionElectronica = miControladorFacturacionElectronica;
    }
    
    public static ControladorGisteco getMiControladorGisteco() {
        return miControladorGisteco;
    }

    public static void setMiControladorGisteco(ControladorGisteco miControladorGisteco) {
        ControladorSOA.miControladorGisteco = miControladorGisteco;
    }

    public static ControladorVMA getMiControladorVMA() {
        return miControladorVMA;
    }

    public static void setMiControladorVMA(ControladorVMA miControladorVMA) {
        ControladorSOA.miControladorVMA = miControladorVMA;
    }
}
