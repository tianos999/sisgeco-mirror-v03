/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gisteco.business;

import comercial.entity.TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias;
import comercial.entity.TbPerdidaOperacionalPurgas;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import helper.Fecha;
import java.util.Date;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario;
import pojo.DatosPerdidaOperacionalPurgas;
import seguridad.servicios.ServicioUsuario;
import servicio.AmazonClienteServicioImpl;

/**
 *
 * @author papu
 */
public class BusinessGisteco implements BusinessGistecoLocal {

    @Autowired
    private ServicioUsuario servicioUsuario;
//    @Autowired
//    private AmazonClienteServicioImpl amazonClienteServicioImpl;

    @Override
    public String registrarCalculoPurga(DatosPerdidaOperacionalPurgas pdp) throws Exception {
        Session session = null;
        String mensaje = "";
        Transaction tx = null;
        Session s = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            TbPerdidaOperacionalPurgas pop = new TbPerdidaOperacionalPurgas();
            pop.setIdProvincia(pdp.getIdProvincia());
            pop.setIdDistrito(pdp.getIdDistrito());
            pop.setPeriodo(pdp.getPeriodo());
            pop.setFecha(pdp.getFecha());
            pop.setDireccion(pdp.getDireccion());
            pop.setTipoTrabajoT(pdp.getTipoTrabajo());
            pop.setLatitud(pdp.getLatitud());
            pop.setLongitud(pdp.getLongitud());
            pop.setDiametroOrificio(pdp.getDiametroOrificio());
            pop.setPresion(pdp.getPresion());

            Fecha fecha1 = new Fecha(pdp.getHoraInicio(), Fecha.DATE_FORMAT_HOUR);
            Fecha fecha2 = new Fecha(pdp.getHoraInicio(), Fecha.DATE_FORMAT_HOUR);
            pop.setHoraInicio(fecha1.getDate());
            pop.setHoraFin(fecha2.getDate());
            pop.setTiempoPurga(pdp.getTiempoPurga());
            pop.setCaudal(pdp.getCaudal());
            pop.setVolumen(pdp.getVolumen());
            pop.setObservacion(pdp.getObservacion());
            pop.setUsuarioRegistro(servicioUsuario.getDniUsuario());
            pop.setFechaRegistro(new Date());
            session.save(pop);
            session.flush();
            tx.commit();
            mensaje = "SE REGISTRO CORRECTAMENTE LA PURGA N° " + pop.getIdCorrPerOpePurga();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return mensaje;
    }

    @Override
    public String registrarDespachoCisternaHidrojetNoMonetario(DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario pdodcnm) throws Exception {
        Session session = null;
        String mensaje = "";
        Transaction tx = null;
        Session s = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias tbpo = new TbPerdidaOperacionalDespachoCisternasHidrojetsNoMonetarias();
            tbpo.setIdProvincia(pdodcnm.getIdProvincia());
            tbpo.setIdDistrito(pdodcnm.getIdDistrito());
            tbpo.setPeriodo(pdodcnm.getPeriodo());
            tbpo.setFecha(pdodcnm.getFecha());
            tbpo.setIdTipoVehiculo(pdodcnm.getIdTipoVehiculo());
            tbpo.setPlacaVehiculo(pdodcnm.getPlacaVehiculo());
            tbpo.setCapacidadAlmacenamiento(pdodcnm.getCapacidadAlmacenamiento());
            tbpo.setSurtidor(pdodcnm.getSurtidor());
            tbpo.setDestino(pdodcnm.getDestino());
            tbpo.setLecturaInicial(pdodcnm.getLecturaInicial());
            tbpo.setLecturaFinal(pdodcnm.getLecturaFinal());
            tbpo.setVolumenDespachado(pdodcnm.getVolumenDespachado());
            tbpo.setObservacion(pdodcnm.getObservacion());
            tbpo.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbpo.setFechaRegistro(new Date());
            session.save(tbpo);
            session.flush();
            tx.commit();
            String cadena=pdodcnm.getIdTipoVehiculo().equals(Parametro.idTipoVehiculo_CISTERNA.getInt())?Parametro.idTipoVehiculo_CISTERNA.getDescripcion():Parametro.idTipoVehiculo_HIDROJET.getDescripcion();
            mensaje = "SE REGISTRO CORRECTAMENTE EL DESPACHO DE "+cadena+" NO MONETARIA N° " + tbpo.getIdCorrPerOpeDespCistNoMon();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return mensaje;
    }

}
