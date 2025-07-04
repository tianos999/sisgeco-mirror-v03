/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbProblema;
import comercial.entity.TbQueja;
import comercial.entity.TbQuejaMesesReclamados;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReclamo;
import comercial.entity.TbSeguimientoQuejas;
import comercial.helper.Parametro;
import helper.TextoProcesoQueja;
import java.util.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author Pk
 */
public class TbQuejaFacade extends AbstractFacade<TbQueja> implements TbQuejaFacadeLocal {
    
    @Autowired
    private ServicioUsuario servicioUsuario;
    
    public TbQuejaFacade() {
        super(TbQueja.class);
    }
    
    @Override
    public TbSeguimientoQuejas buscarUltimoSeguimientoQueja(Session s, long numQueja) {

        TbSeguimientoQuejas tbSeguimientoQuejas = null;
        Criteria criteria = s.createCriteria(TbSeguimientoQuejas.class).add(Restrictions.eq("tbQueja.idCorrQueja", numQueja)).addOrder(Order.desc("idCorrSeguimientoQuejas")).setMaxResults(1);
        tbSeguimientoQuejas = (TbSeguimientoQuejas) criteria.uniqueResult();
        return tbSeguimientoQuejas;
    }
    
    @Override
    public void finalizarProcesoQueja(Session s, TbQueja tbQueja, Parametro tipoFinalizacionQueja, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Boolean finalizacionAutomatica) throws Exception {        
        Date fecha = Calendar.getInstance().getTime();                              
        revertirFlagRecibosEnQueja(s, tbQueja);
        //if(true) throw new Exception("PK");
        derivarQuejaFinalizada(s, tbQueja, tipoFinalizacionQueja, recibosRefacturados, numDocumentoFinalizacion, diasTrancurridosDesdeUltimaNotificacionResolucion, fecha, finalizacionAutomatica);        
        registrarComportamientoComercialFinalizacionQueja(s, tbQueja, tipoFinalizacionQueja, numDocumentoFinalizacion, diasTrancurridosDesdeUltimaNotificacionResolucion, fecha, finalizacionAutomatica);                
    }
    
    @Override
    public void revertirFlagRecibosEnQueja(Session s, TbQueja tbQueja) throws RuntimeException {
        System.out.println("TbQuejaMesesReclamadosCollection()_size: " + tbQueja.getTbQuejaMesesReclamadosCollection().size());
        List<TbQuejaMesesReclamados> listaTbQuejaMesesReclamados = new ArrayList<TbQuejaMesesReclamados>(tbQueja.getTbQuejaMesesReclamadosCollection());
        if (!listaTbQuejaMesesReclamados.isEmpty())
            for (TbQuejaMesesReclamados temp : listaTbQuejaMesesReclamados) {
                TbReciboFacturacion tbReciboFacturacion = temp.getTbReciboFacturacion();                
                tbReciboFacturacion.setFlagEnQueja(Boolean.FALSE);                
                s.update(tbReciboFacturacion);                              
            }        
    }
    
    @Override
    public void derivarQuejaFinalizada(Session s, TbQueja tbQueja, Parametro tipoFinalizacionQueja, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha, Boolean finalizacionAutomatica) {
        //DERIVAMOS MAC, NUNCA ESTARA EN MAC POR ESO PRIMERO SE MANDA A ESA AREA
        TbSeguimientoQuejas tbSeguimientoQuejas = new TbSeguimientoQuejas();
        TbSeguimientoQuejas tbSeguimientoQuejasUltimo = buscarUltimoSeguimientoQueja(s, tbQueja.getIdCorrQueja());
        String tareaAreaActual = tipoFinalizacionQueja.getDescripcion();        
        TbUsuario tbUsuario = (finalizacionAutomatica) ? new TbUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal()) : servicioUsuario.getUsuario();
        String numDocumentoFinalizacionAux = " Nro " + numDocumentoFinalizacion;
        String diasTrancurridosDesdeUltimaNotificacionResolucionAux = "";
        // AHORA A PESAR QUE YA ESTA EN CLIENTE SE GENERARA MOVIMIENTO DE FINALIZACION PARA TENER SEGUIMEINTO ASI LO HAYAN ENVIADO A CLIENTE
        //if (!Parametro.IdArea_CLIENTE.getVal().equals(tbSeguimientoQuejasUltimo.getIdAreaSiguienteT())) {
            if (!Parametro.IdArea_COMERCIALIZACION.getVal().equals(tbSeguimientoQuejasUltimo.getIdAreaSiguienteT())) {
                tbSeguimientoQuejas.setTbQueja(tbQueja);
                tbSeguimientoQuejas.setFechaTareaRealizada(fecha);
                tbSeguimientoQuejas.setIdAreaActualT(tbSeguimientoQuejasUltimo.getIdAreaSiguienteT());
                tbSeguimientoQuejas.setTareaAreaActual(tareaAreaActual + numDocumentoFinalizacionAux);
                tbSeguimientoQuejas.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                tbSeguimientoQuejas.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACIÓN AUTOMÁTICA)");
                tbSeguimientoQuejas.setFechaSeguimiento(fecha);
                tbSeguimientoQuejas.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
                s.save(tbSeguimientoQuejas);
                s.flush();
            }
            //DERIVAMOS A CLIENTE
            String problemaReclamo = " DE " + (tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_PROBLEMA.getVal()) ?"PROBLEMA":"RECLAMO") + " Nro " +  tbQueja.getIdCorrProblemaReclamo();
            tbSeguimientoQuejasUltimo = buscarUltimoSeguimientoQueja(s, tbQueja.getIdCorrQueja());
            tareaAreaActual = "INFORMAR A CLIENTE. QUEJA Nro " + tbQueja.getIdCorrQueja() + problemaReclamo + " FINALIZÓ POR " + tareaAreaActual + numDocumentoFinalizacionAux + diasTrancurridosDesdeUltimaNotificacionResolucionAux;            
            tbSeguimientoQuejas = new TbSeguimientoQuejas();
            tbSeguimientoQuejas.setTbQueja(tbQueja);
            tbSeguimientoQuejas.setFechaTareaRealizada(fecha);
            tbSeguimientoQuejas.setIdAreaActualT(tbSeguimientoQuejasUltimo.getIdAreaSiguienteT());
            tbSeguimientoQuejas.setTareaAreaActual(tareaAreaActual);
            tbSeguimientoQuejas.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
            tbSeguimientoQuejas.setTareaAreaSiguiente("ARCHIVAR QUEJA. (DERIVACIÓN AUTOMÁTICA)");
            tbSeguimientoQuejas.setFechaSeguimiento(fecha);
            tbSeguimientoQuejas.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
            s.save(tbSeguimientoQuejas);
            s.flush();

            //Actualizar queja            
            tbQueja.setNumSeguimientoUlt(tbSeguimientoQuejas.getIdCorrSeguimientoQuejas().intValue());
            tbQueja.setFechaSeguimientoUlt(fecha);
        //}
        tbQueja.setIdEstadoQuejaT(Parametro.IdEstadoQueja_ATENDIDO.getVal());        
        tbQueja.setFechaFinalizacionQueja(fecha);
        tbQueja.setIdUsuarioFinalizacionQueja(tbUsuario.getIdUsuario());
        tbQueja.setObservacionFinalizacion(TextoProcesoQueja.descripcionQuejaFinalizada(tipoFinalizacionQueja, tbQueja, tbUsuario, recibosRefacturados, numDocumentoFinalizacion, diasTrancurridosDesdeUltimaNotificacionResolucion, fecha));
        tbQueja.setFlagQuejaFinalizada(Boolean.TRUE);
        tbQueja.setFlagFinalizadoAutomatico(finalizacionAutomatica);
        tbQueja.setIdTipoFinalizacionQuejaT(tipoFinalizacionQueja.getInt());
        s.update(tbQueja);
        
        if(tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_PROBLEMA.getVal())){
            TbProblema tbProblema =  (TbProblema) s.get( TbReclamo.class,tbQueja.getIdCorrProblemaReclamo());
            tbProblema.setFlagQuejaAtendida(Boolean.TRUE);
            s.update(tbProblema);
        }
        
        if(tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_RECLAMO.getVal())){
            TbReclamo tbReclamo =  (TbReclamo) s.get( TbReclamo.class,tbQueja.getIdCorrProblemaReclamo());
            tbReclamo.setFlagQuejaAtendida(Boolean.TRUE);
            s.update(tbReclamo);
        }
        
        s.flush();
    }
    
    private void registrarComportamientoComercialFinalizacionQueja(Session s, TbQueja tbQueja, Parametro tipoFinalizacionQueja, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha, Boolean finalizacionAutomatica) throws Exception {
        if(tbQueja.getTbSuministro() != null) {
            String usuario = (finalizacionAutomatica) ? "" : ". POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado();
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            String diasTrancurridosDesdeUltimaNotificacionResolucionAux = "";
            comportamientoComercial.setDescripcion("QUEJA Nro " + tbQueja.getIdCorrQueja() + " DE " + (tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_PROBLEMA.getVal()) ?"PROBLEMA":"RECLAMO") + " Nro " +  tbQueja.getIdCorrProblemaReclamo() +  " FINALIZÓ POR " + tipoFinalizacionQueja.getDescripcion() + diasTrancurridosDesdeUltimaNotificacionResolucionAux + usuario);
            comportamientoComercial.setFechaProceso(fecha);
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_FINALIZACION_QUEJA.getVal());
            comportamientoComercial.setNumAnexo(numDocumentoFinalizacion);
            comportamientoComercial.setTbSuministro(tbQueja.getTbSuministro());
            s.save(comportamientoComercial);
            s.flush();
        }
    }
}
