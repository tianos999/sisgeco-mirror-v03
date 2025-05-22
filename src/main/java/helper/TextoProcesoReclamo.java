/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import comercial.entity.TbQueja;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionInternaInstalaciones;
import comercial.entity.TbRecursoReconsideracion;
import comercial.helper.Parametro;
import static comercial.helper.Parametro.idTipoInstalacionSanitaria_BIDET;
import static comercial.helper.Parametro.idTipoInstalacionSanitaria_DUCHA;
import static comercial.helper.Parametro.idTipoInstalacionSanitaria_INODORO;
import static comercial.helper.Parametro.idTipoInstalacionSanitaria_LAVATORIO;
import static comercial.helper.Parametro.idTipoInstalacionSanitaria_TANQUE;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import pojo.ReclamoParaNegociacion;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author USUARIO
 */
public class TextoProcesoReclamo {
        
    //ID TIPO FINALIZACION: 1,2,3,12
    public static String reclamoFinalizadoPorRefacturacion(TbReclamo tbReclamo, TbUsuario tbUsuario, String recibosRefacturados, String tipoRefacturacion, String numDocumentoFinalizacion, String fecha){
        
       Long numReclamo=tbReclamo.getIdCorrReclamo();              
       return "RECLAMO N° " +numReclamo + " FINALIZÓ POR " + tipoRefacturacion + " N° "+ numDocumentoFinalizacion +" DE RECIBOS" + recibosRefacturados + "EL DIA "+ fecha + " POR USUARIO " + tbUsuario.getIdUsuario() + " - "+ tbUsuario.getNombreCalculado();
    }
    //ID TIPO FINALIZACION: 4
    public static String reclamoFinalizadoPorActaExtrajudicial(TbReclamo tbReclamo, TbUsuario tbUsuario, String numDocumentoFinalizacion, String fecha, Boolean flagDesistimiento){
        
       Long numReclamo=tbReclamo.getIdCorrReclamo();       
       return "RECLAMO N° " +numReclamo + " FINALIZÓ POR ACTA EXTRAJUDICIAL POR " + (flagDesistimiento ? "DESISTIMIENTO":"ACUERDO") + " N° " +numDocumentoFinalizacion+ " EL DIA "+ fecha + " POR USUARIO " + tbUsuario.getIdUsuario() + " - "+ tbUsuario.getNombreCalculado();
    }
    //ID TIPO FINALIZACION: 5
    public static String reclamoFinalizadoPorResolucionSunassNoFundado(TbReclamo tbReclamo, TbUsuario tbUsuario, String numDocumentoFinalizacion, String fecha){
        
       Long numReclamo=tbReclamo.getIdCorrReclamo();                      
       return "RECLAMO N° " +numReclamo + " FINALIZÓ POR RESOLUCIÓN SUNASS NO FUNDADO N° " + numDocumentoFinalizacion+ " EL DÍA "+ fecha + " REGISTRADO POR USUARIO " + tbUsuario.getIdUsuario() + " - "+ tbUsuario.getNombreCalculado();
    }
    //ID TIPO FINALIZACION: 6
    public static String reclamoFinalizadoPorPlazoImpugnacionResolucionVencido(TbReclamo tbReclamo, TbUsuario tbUsuario, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, String fecha){
        
       Long numReclamo=tbReclamo.getIdCorrReclamo();                      
       return "RECLAMO N° " +numReclamo + " FINALIZÓ POR PLAZO DE IMPUGNACION DE RESOLUCION VENCIDO (" + diasTrancurridosDesdeUltimaNotificacionResolucion+ " DIA(S)) EL DIA "+ fecha ;              
    }
    //ID TIPO FINALIZACION: 7,8,9
    public static String reclamoFinalizadoPorConsumoAtribuibleUsuarioAnterior(TbReclamo tbReclamo, TbUsuario tbUsuario, String descripcionFinalizacion, String numDocumentoFinalizacion, String fecha){
        
       Long numReclamo=tbReclamo.getIdCorrReclamo();              
       return "RECLAMO N° " +numReclamo + " FINALIZÓ POR " + descripcionFinalizacion + " N° "+ numDocumentoFinalizacion + " EL DIA "+ fecha + " POR USUARIO " + tbUsuario.getIdUsuario() + " - "+ tbUsuario.getNombreCalculado();
    }
    
    //ID TIPO FINALIZACION: 13
    public static String reclamoFinalizadoPorResolucionSunassNoFundadoPorQueja(TbReclamo tbReclamo, TbUsuario tbUsuario, String numDocumentoFinalizacion, String fecha){
        
       Long numReclamo=tbReclamo.getIdCorrReclamo();
       Long numQueja=tbReclamo.getIdCorrQueja();
       return "RECLAMO N° " +numReclamo + " FINALIZÓ POR RESOLUCIÓN SUNASS NO FUNDADO N° " + numDocumentoFinalizacion+ " POR QUEJA N° " + numQueja + " EL DÍA "+ fecha + " REGISTRADO POR USUARIO " + tbUsuario.getIdUsuario() + " - "+ tbUsuario.getNombreCalculado();
    }
    
    public static String articuloPrimeroActaExtrajudicial(){
        return "y el CLIENTE en mutuo acuerdo dan por finalizado el reclamo a través de la presente acta de Transacción Extrajudicial.";
        }
    
    public static String articuloSegundoActaExtrajudicial(long numReclamo, String fechaReclamo, String descripcionReclamo){
        return "El CLIENTE desiste de continuar con la interposición del reclamo N° " + numReclamo + " de fecha "+ fechaReclamo +  " por los siguientes documentos: "+descripcionReclamo;
    }
    
    public static String reclamoFinalizadoPorNegociacionReclamoReconsideracionInfundadaClienteAcuerdo(TbReclamo tbReclamo, TbUsuario tbUsuario, String descripcionFinalizacion, String numDocumentoFinalizacion, String fecha){
        
       Long numReclamo=tbReclamo.getIdCorrReclamo();                      
       return "RECLAMO N° " +numReclamo + " FINALIZÓ POR " + descripcionFinalizacion + " N° " + numDocumentoFinalizacion+ " EL DÍA "+ fecha + " REGISTRADO POR USUARIO " + tbUsuario.getIdUsuario() + " - "+ tbUsuario.getNombreCalculado();
    }       
    
    public static String descripcionReclamoFinalizado(Parametro tipoFinalizacionReclamo, TbReclamo tbReclamo, TbUsuario tbUsuario, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucionAux, Date fecha){
        
        String descripcion; 
        String fechaProceso = Fecha.cambiarFormatoInmediato(fecha, "dd/MM/yyyy hh:mm:ss a");        
        switch(tipoFinalizacionReclamo){
            case IdTipoFinalizacionReclamoT_REFACTURACION_RECLAMO: 
                descripcion = reclamoFinalizadoPorRefacturacion(tbReclamo, tbUsuario, recibosRefacturados, Parametro.IdTipoFinalizacionReclamoT_REFACTURACION_RECLAMO.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_REFACTURACION_RECONSIDERACION:
                descripcion = reclamoFinalizadoPorRefacturacion(tbReclamo, tbUsuario, recibosRefacturados, Parametro.IdTipoFinalizacionReclamoT_REFACTURACION_RECONSIDERACION.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_REFACTURACION_SOLICITUD_APLICACION:
                descripcion = reclamoFinalizadoPorRefacturacion(tbReclamo, tbUsuario, recibosRefacturados, Parametro.IdTipoFinalizacionReclamoT_REFACTURACION_SOLICITUD_APLICACION.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_ACTA_EXTRAJUDICIAL_ACUERDO:
                descripcion = reclamoFinalizadoPorActaExtrajudicial(tbReclamo, tbUsuario, numDocumentoFinalizacion, fechaProceso, false); break;
            case IdTipoFinalizacionReclamoT_ACTA_EXTRAJUDICIAL_DESISTIMIENTO:
                descripcion = reclamoFinalizadoPorActaExtrajudicial(tbReclamo, tbUsuario, numDocumentoFinalizacion, fechaProceso, true); break;
            case IdTipoFinalizacionReclamoT_RESOLUCION_SUNASS_NO_FUNDADO:
                descripcion = reclamoFinalizadoPorResolucionSunassNoFundado(tbReclamo, tbUsuario, numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO:
                descripcion = reclamoFinalizadoPorPlazoImpugnacionResolucionVencido(tbReclamo, tbUsuario, diasTrancurridosDesdeUltimaNotificacionResolucionAux, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECLAMO:
                descripcion = reclamoFinalizadoPorConsumoAtribuibleUsuarioAnterior(tbReclamo, tbUsuario, Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECLAMO.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECONSIDERACION:
                descripcion = reclamoFinalizadoPorConsumoAtribuibleUsuarioAnterior(tbReclamo, tbUsuario, Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECONSIDERACION.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_SOLICITUD_APLICACION:
                descripcion = reclamoFinalizadoPorConsumoAtribuibleUsuarioAnterior(tbReclamo, tbUsuario, Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_SOLICITUD_APLICACION.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_NEGOCIACION_RECLAMO_INFUNDADA_CLIENTE_ACUERDO:
                descripcion = reclamoFinalizadoPorNegociacionReclamoReconsideracionInfundadaClienteAcuerdo(tbReclamo, tbUsuario, Parametro.IdTipoFinalizacionReclamoT_NEGOCIACION_RECLAMO_INFUNDADA_CLIENTE_ACUERDO.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_NEGOCIACION_RECONSIDERACION_INFUNDADA_CLIENTE_ACUERDO:
                descripcion = reclamoFinalizadoPorNegociacionReclamoReconsideracionInfundadaClienteAcuerdo(tbReclamo, tbUsuario, Parametro.IdTipoFinalizacionReclamoT_NEGOCIACION_RECONSIDERACION_INFUNDADA_CLIENTE_ACUERDO.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_REFACTURACION_QUEJA:
                descripcion = reclamoFinalizadoPorRefacturacion(tbReclamo, tbUsuario, recibosRefacturados, Parametro.IdTipoFinalizacionReclamoT_REFACTURACION_QUEJA.getDescripcion(), numDocumentoFinalizacion, fechaProceso); break;
            case IdTipoFinalizacionReclamoT_RESOLUCION_SUNASS_NO_FUNDADO_POR_QUEJA:
                descripcion = reclamoFinalizadoPorResolucionSunassNoFundadoPorQueja(tbReclamo, tbUsuario, numDocumentoFinalizacion, fechaProceso); break;
            default:                
                descripcion = "NO EXISTE TIPO DE FINALIZACION.";
        }        
        return descripcion;     
    }
    
    public static String resolucionNegociacion_VISTO(TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, ReclamoParaNegociacion reclamoParaNegociacion){
               
        String fechaReclamoReconsideracion = ((tbReclamo == null) ? Fecha.cambiarFormatoInmediato(tbRecursoReconsideracion.getFechaRecursoReconsideracion(), "dd/MM/yyyy") : reclamoParaNegociacion.getFechaReclamo());
        String predio = reclamoParaNegociacion.getNumInscripcion() == null ? "" : ", conductor del predio sito en " + reclamoParaNegociacion.getDireccionSuministro();
        String suministro = reclamoParaNegociacion.getNumInscripcion() == null ? "": ", con código de suministro " + reclamoParaNegociacion.getNumInscripcion();
        return "El " + ((tbReclamo == null) ? "Recurso de Reconsideración" : "Reclamo") + " N° " + ((tbReclamo == null) ? tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() : reclamoParaNegociacion.getNumReclamo()) + " de fecha " + fechaReclamoReconsideracion + " presentado por el señor (a) "
        + reclamoParaNegociacion.getSolicitante() + predio + suministro + ", con tipología de " + reclamoParaNegociacion.getDescTipoReclamoProblema();
    }
    
    public static String resolucionNegociacion_MATERIACONTROVERTIDA(TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion){            
        return (tbReclamo != null) ? ((tbReclamo.getBreveDescripcion() == null) ? "" : tbReclamo.getBreveDescripcion()):((tbRecursoReconsideracion.getTbReclamo().getBreveDescripcion() == null) ? "" : tbRecursoReconsideracion.getTbReclamo().getBreveDescripcion());
    }
    
    public static String resolucionNegociacion_ANALISIS(TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, ReclamoParaNegociacion reclamoParaNegociacion, String unidadesUsoHabidas){
        
        TbReclamoInspeccionInterna tbReclamoInspeccionInterna = null;
        TbReclamoInspeccionExterna tbReclamoInspeccionExterna = null;
        if (tbReclamo != null) {
            List<TbReclamoInspeccionInterna> collectiontbReclamoInspeccionInterna = new ArrayList(tbReclamo.getTbReclamoInspeccionInternaCollection());
            if (collectiontbReclamoInspeccionInterna != null && !collectiontbReclamoInspeccionInterna.isEmpty()) {
                int num = collectiontbReclamoInspeccionInterna.size();
                tbReclamoInspeccionInterna = (TbReclamoInspeccionInterna) collectiontbReclamoInspeccionInterna.get(num - 1);
            }

            List<TbReclamoInspeccionExterna> collectiontbReclamoInspeccionExterna = new ArrayList(tbReclamo.getTbReclamoInspeccionExternaCollection());
            if (collectiontbReclamoInspeccionExterna != null && !collectiontbReclamoInspeccionExterna.isEmpty()) {
                int num = collectiontbReclamoInspeccionExterna.size();
                tbReclamoInspeccionExterna = (TbReclamoInspeccionExterna) collectiontbReclamoInspeccionExterna.get(num - 1);
            }
        }
        String inspeccionIntExt = "";
        String inspeccionInt = "";
        String inspeccionExt = "";
        
        if (tbReclamoInspeccionInterna != null && tbReclamoInspeccionExterna != null) {
            Boolean flagInpInt = Boolean.TRUE.equals(tbReclamoInspeccionInterna.getFlagInspeccionRealizada());
            Boolean flagInpExt = Boolean.TRUE.equals(tbReclamoInspeccionExterna.getFlagInspeccionRealizada());
            Boolean flagTieneSuministro = (tbReclamo.getTbSuministro() != null);
            String observacionesSuministroInsExt = tbReclamoInspeccionExterna.getObservacionesSuministro();
            String observacionesMedidorInsExt = tbReclamoInspeccionExterna.getObservacionesMedidor();            
            
            String fechaInsInt = Fecha.cambiarFormatoInmediato(tbReclamoInspeccionInterna.getFecha(), Fecha.DATE_FORMAT_DEFAULT);
            Integer numActaInsInt  = tbReclamoInspeccionInterna.getNumActa();
            String horaIniciaInsInt = Fecha.cambiarFormatoInmediato(tbReclamoInspeccionInterna.getHoraInicio(), Fecha.HORA_FORMAT_LOCALE);            
            String horaFinaInsInt = Fecha.cambiarFormatoInmediato(tbReclamoInspeccionInterna.getHoraFin(), Fecha.HORA_FORMAT_LOCALE);
            String unidadesUsoDescripcionInsInt = ""; String cantidadUnidadesUsoInsInt = ""; String unidadesUsoInsInt = "";
            String estadoAbastecimientoInsInt = ""; int canTotalInstalacionesSanitarias = 0; String instalacionesSanitariasInsInt = "";
            String observacionInstalacionesInsInt = ""; String nombrePersonaPresenteInpInt = ""; String dniPersonaPresenteInpInt = "";
            String tipoPersonaPresenteInpInt = ""; String personaPresenteObservacionesInsInt = "";
            if(flagInpInt){
                Integer numUnidadesUsoOcupadoDesocupadoInsInt = tbReclamoInspeccionInterna.getNroSocialOcupada() + tbReclamoInspeccionInterna.getNroSocialDesocupada() + tbReclamoInspeccionInterna.getNroDomesticaOcupada() + tbReclamoInspeccionInterna.getNroDomesticaDesocupada() + tbReclamoInspeccionInterna.getNroComercialOcupada() + tbReclamoInspeccionInterna.getNroComercialDesocupada() + tbReclamoInspeccionInterna.getNroIndustrialOcupada() + tbReclamoInspeccionInterna.getNroIndustrialDesocupada() + tbReclamoInspeccionInterna.getNroEstatalOcupada() + tbReclamoInspeccionInterna.getNroEstatalDesocupada();             
                unidadesUsoDescripcionInsInt = (numUnidadesUsoOcupadoDesocupadoInsInt == 0) ? " actualmente el suministro tiene ": "se constatò en inspecciòn que el suminitro cuenta con ";           
                
                cantidadUnidadesUsoInsInt = (numUnidadesUsoOcupadoDesocupadoInsInt == 0) ? (flagTieneSuministro ? tbReclamo.getTbSuministro().getNumUnidades().toString() : "") : numUnidadesUsoOcupadoDesocupadoInsInt.toString();            
                String unidadesUsoEncontradasInsInt = "";
                unidadesUsoEncontradasInsInt = unidadesUsoEncontradasInsInt + (tbReclamoInspeccionInterna.getNroDomesticaOcupada() + tbReclamoInspeccionInterna.getNroDomesticaDesocupada() > 0 ? (tbReclamoInspeccionInterna.getNroDomesticaOcupada() + tbReclamoInspeccionInterna.getNroDomesticaDesocupada()) + " DOMESTICA(S), " : "");
                unidadesUsoEncontradasInsInt = unidadesUsoEncontradasInsInt + (tbReclamoInspeccionInterna.getNroComercialOcupada() + tbReclamoInspeccionInterna.getNroComercialDesocupada() > 0 ? (tbReclamoInspeccionInterna.getNroComercialOcupada() + tbReclamoInspeccionInterna.getNroComercialDesocupada()) +  " COMERCIAL(ES), " : "");
                unidadesUsoEncontradasInsInt = unidadesUsoEncontradasInsInt + (tbReclamoInspeccionInterna.getNroIndustrialOcupada() + tbReclamoInspeccionInterna.getNroIndustrialDesocupada() > 0 ? (tbReclamoInspeccionInterna.getNroIndustrialOcupada() + tbReclamoInspeccionInterna.getNroIndustrialDesocupada()) + " INDUSTRIAL(ES), " : ""); 
                unidadesUsoEncontradasInsInt = unidadesUsoEncontradasInsInt + (tbReclamoInspeccionInterna.getNroEstatalOcupada() + tbReclamoInspeccionInterna.getNroEstatalDesocupada() > 0 ? (tbReclamoInspeccionInterna.getNroEstatalOcupada() + tbReclamoInspeccionInterna.getNroEstatalDesocupada()) + " ESTATAL(ES), ": "");
                unidadesUsoEncontradasInsInt = unidadesUsoEncontradasInsInt + (tbReclamoInspeccionInterna.getNroSocialOcupada() + tbReclamoInspeccionInterna.getNroSocialDesocupada() > 0 ? (tbReclamoInspeccionInterna.getNroEstatalOcupada() + tbReclamoInspeccionInterna.getNroSocialDesocupada()) + " SOCIAL(ES), ": "");            
                if (unidadesUsoEncontradasInsInt.length() > 0) unidadesUsoEncontradasInsInt = unidadesUsoEncontradasInsInt.substring(0, unidadesUsoEncontradasInsInt.length() - 2);                        
                unidadesUsoInsInt = (numUnidadesUsoOcupadoDesocupadoInsInt == 0) ? unidadesUsoHabidas : unidadesUsoEncontradasInsInt;            
                estadoAbastecimientoInsInt =  Parametro.getTipoAbastecimientoInspeccion(tbReclamoInspeccionInterna.getIdEstadoAbastecimientoInspeccionT().toString()).getDescripcion();            
                List<TbReclamoInspeccionInternaInstalaciones> collectionTbReclamoInspeccionInternaInstalaciones = new ArrayList(tbReclamoInspeccionInterna.getTbReclamoInspeccionInternaInstalacionesCollection());
                //---
                
                int canInodoro = 0, canLavatorio = 0, canDucha = 0, canUrinario = 0, canBidet = 0, canGrifo = 0, canCisterna = 0, canTanque = 0, canPiscina = 0;
                for (TbReclamoInspeccionInternaInstalaciones tbReclamoInspeccionInternaInstalaciones : collectionTbReclamoInspeccionInternaInstalaciones) {
                    String idTipoInstalacion = tbReclamoInspeccionInternaInstalaciones.getIdTipoInstalacionT();                
                    Parametro param = Parametro.getTipoInstalacionSanitaria(idTipoInstalacion);
                    switch (param) {
                        case idTipoInstalacionSanitaria_INODORO: canInodoro = canInodoro + tbReclamoInspeccionInternaInstalaciones.getCantidad() ; break;
                        case idTipoInstalacionSanitaria_LAVATORIO: canLavatorio = canLavatorio + tbReclamoInspeccionInternaInstalaciones.getCantidad(); break;
                        case idTipoInstalacionSanitaria_DUCHA: canDucha = canDucha + tbReclamoInspeccionInternaInstalaciones.getCantidad(); break;
                        case idTipoInstalacionSanitaria_URINARIO: canUrinario = canUrinario + tbReclamoInspeccionInternaInstalaciones.getCantidad(); break;
                        case idTipoInstalacionSanitaria_BIDET: canBidet = canBidet + tbReclamoInspeccionInternaInstalaciones.getCantidad(); break;
                        case idTipoInstalacionSanitaria_GRIFO: canGrifo = canGrifo + tbReclamoInspeccionInternaInstalaciones.getCantidad(); break;
                        case idTipoInstalacionSanitaria_CISTERNA: canCisterna = canCisterna + tbReclamoInspeccionInternaInstalaciones.getCantidad(); break;
                        case idTipoInstalacionSanitaria_TANQUE: canTanque = canTanque + tbReclamoInspeccionInternaInstalaciones.getCantidad(); break;
                        case idTipoInstalacionSanitaria_PISCINA: canPiscina = canPiscina + tbReclamoInspeccionInternaInstalaciones.getCantidad(); break;
                        default: System.out.println("Categoria no encontrada"); break;                
                    }                               
                }
                canTotalInstalacionesSanitarias = canInodoro + canLavatorio + canDucha + canUrinario + canBidet + canGrifo + canCisterna + canTanque + canPiscina;            
                instalacionesSanitariasInsInt = instalacionesSanitariasInsInt + (canInodoro >0 ? canInodoro + " " + Parametro.idTipoInstalacionSanitaria_INODORO.getDescripcion() + "(s), ": ""); 
                instalacionesSanitariasInsInt = instalacionesSanitariasInsInt + (canLavatorio >0 ? canLavatorio + " " + Parametro.idTipoInstalacionSanitaria_LAVATORIO.getDescripcion() + "(s), ": ""); 
                instalacionesSanitariasInsInt = instalacionesSanitariasInsInt + (canDucha >0 ? canDucha + " " + Parametro.idTipoInstalacionSanitaria_DUCHA.getDescripcion() + "(s), ": ""); 
                instalacionesSanitariasInsInt = instalacionesSanitariasInsInt + (canUrinario >0 ? canUrinario + " " + Parametro.idTipoInstalacionSanitaria_URINARIO.getDescripcion() + "(s), ": ""); 
                instalacionesSanitariasInsInt = instalacionesSanitariasInsInt + (canBidet >0 ? canBidet + " " + Parametro.idTipoInstalacionSanitaria_BIDET.getDescripcion() + "(s), ": ""); 
                instalacionesSanitariasInsInt = instalacionesSanitariasInsInt + (canGrifo >0 ? canGrifo + " " + Parametro.idTipoInstalacionSanitaria_GRIFO.getDescripcion() + "(s), ": ""); 
                instalacionesSanitariasInsInt = instalacionesSanitariasInsInt + (canCisterna >0 ? canCisterna + " " + Parametro.idTipoInstalacionSanitaria_CISTERNA.getDescripcion() + "(s), ": ""); 
                instalacionesSanitariasInsInt = instalacionesSanitariasInsInt + (canTanque >0 ? canTanque + " " + Parametro.idTipoInstalacionSanitaria_TANQUE.getDescripcion() + "(s), ": ""); 
                instalacionesSanitariasInsInt = instalacionesSanitariasInsInt + (canPiscina >0 ? canPiscina + " " + Parametro.idTipoInstalacionSanitaria_PISCINA.getDescripcion() + "(s), ": ""); 
                if(instalacionesSanitariasInsInt.length() > 0) instalacionesSanitariasInsInt = instalacionesSanitariasInsInt.substring(0, instalacionesSanitariasInsInt.length()-2);            
                //---
                observacionInstalacionesInsInt = tbReclamoInspeccionInterna.getObservacionInstalaciones();            
                nombrePersonaPresenteInpInt = tbReclamoInspeccionInterna.getTbReclamoInspeccionPersona().getPersonaPresenteNombres();
                dniPersonaPresenteInpInt = tbReclamoInspeccionInterna.getTbReclamoInspeccionPersona().getPersonaPresenteDni();
                tipoPersonaPresenteInpInt = Parametro.getTipoPersonaInspeccionIntExt(tbReclamoInspeccionInterna.getTbReclamoInspeccionPersona().getIdPersonaPresenteTipoT()).getDescripcion();
                personaPresenteObservacionesInsInt = tbReclamoInspeccionInterna.getTbReclamoInspeccionPersona().getPersonaPresenteObservaciones();
            }
            /*
            inspeccionInt = "\n\nQue con fecha " + fechaInsInt + (flagInpInt ? "SÍ " : "NO ") + "se realizó el acta de inspección Interna N° _______" //+ tbReclamoInspeccionInterna.getIdCorrReclamoInspeccionInterna() //NUM TOMADO DE FORMATO DE SERVICE 
                    + (flagInpInt ? ", se constató que " : ", dado que ") + ": "
                    + (flagInpInt ? ((observacionInstalacionesInsInt == null ||
            ("").equals(observacionInstalacionesInsInt.trim())) ? "NO PRESENTÓ OBSERVACIONES." : ((observacionInstalacionesInsInt == null || ("").equals(observacionInstalacionesInsInt.trim()) ? "" : observacionInstalacionesInsInt) + "."))
                            : personaPresenteObservacionesInsInt);
            */            
            inspeccionInt = "\n\nQue con fecha " + fechaInsInt + (flagInpInt ? " SÍ " : " NO ") + "se realizó la inspección Interna"
                    + ", con acta N° " + numActaInsInt + " de " + horaIniciaInsInt + " a " + horaFinaInsInt 
                    + (flagInpInt ? (
                    "," + unidadesUsoDescripcionInsInt + cantidadUnidadesUsoInsInt + " unidad(es) de uso (" + unidadesUsoInsInt + "), el estado del abastecimiento durante la inspección fue " + estadoAbastecimientoInsInt
                    + (canTotalInstalacionesSanitarias > 0 ? ". El predio cuenta con las siguientes instalaciones sanitarias: " + instalacionesSanitariasInsInt : "")
                    + ". Se observó durante inspección " + observacionInstalacionesInsInt + "."
                    + (flagInpInt ? (" Estuvo presente en la inspección " + nombrePersonaPresenteInpInt + " quien es "+  tipoPersonaPresenteInpInt +" con DNI N°" + dniPersonaPresenteInpInt + (personaPresenteObservacionesInsInt == null ? ".":" quién manifestó " + personaPresenteObservacionesInsInt + ".")) : "")
                    ) : ".");
            
            // INSPECCION EXTERNA                    
            String fechaInsExt = Fecha.cambiarFormatoInmediato(tbReclamoInspeccionExterna.getFecha(), Fecha.DATE_FORMAT_DEFAULT);            
            Integer numActaInsExt  = tbReclamoInspeccionExterna.getNumActa();            
            String horaIniciaInsExt = Fecha.cambiarFormatoInmediato(tbReclamoInspeccionExterna.getHoraInicio(), Fecha.HORA_FORMAT_LOCALE);            
            String horaFinaInsExt = Fecha.cambiarFormatoInmediato(tbReclamoInspeccionExterna.getHoraFin(), Fecha.HORA_FORMAT_LOCALE);            
            
            String personaPresenteObservacionesInsExt = "", ubicacionCajaAguaInsExt = "", estadoSuministroInsExt = "", siNoHayFugaInsExt = "", tipoFugaCajaInsExt = "";
            String estadoMedidorInsExt = "", numeroMedidorInsExt = "", nombrePersonaPresenteInpExt = "", dniPersonaPresenteInpExt = "", tipoPersonaPresenteInpExt = "", personaPresenteObservacionesInpExt = "";
            Integer lecturaInsExt = 0;
            if(flagInpExt){
                personaPresenteObservacionesInsExt = tbReclamoInspeccionExterna.getPersonaPresenteObservaciones();                                            
                estadoSuministroInsExt = Parametro.getEstadoSuministroInspeccion(tbReclamoInspeccionExterna.getIdEstadoSuministroInspeccionT()).getDescripcion();            
                siNoHayFugaInsExt = Boolean.TRUE.equals(tbReclamoInspeccionExterna.getFlagFugaEnCaja()) ? "SÍ": "NO";           
                tipoFugaCajaInsExt = Boolean.TRUE.equals(tbReclamoInspeccionExterna.getFlagFugaEnCaja()) ? " " + Parametro.getTipoFugaCajaMedidor(tbReclamoInspeccionExterna.getIdTipoFugaCajaMedidorT()).getDescripcion(): "";            
                estadoMedidorInsExt = Boolean.TRUE.equals(tbReclamoInspeccionExterna.getFlagFunciona()) ? "FUNCIONA": "NO FUNCIONA";            
                numeroMedidorInsExt = tbReclamoInspeccionExterna.getIdMedidor();
                lecturaInsExt = tbReclamoInspeccionExterna.getMedidorLectura();
                ubicacionCajaAguaInsExt = Parametro.getTipoUbicacionCajaAgua(tbReclamoInspeccionExterna.getIdUbicacionCajaAguaT()).getDescripcion();             
                nombrePersonaPresenteInpExt = tbReclamoInspeccionExterna.getPersonaPresenteNombres();
                dniPersonaPresenteInpExt = tbReclamoInspeccionExterna.getPersonaPresenteDni();
                tipoPersonaPresenteInpExt = Parametro.getTipoPersonaInspeccionIntExt(tbReclamoInspeccionExterna.getIdPersonaPresenteTipoT()).getDescripcion();
                personaPresenteObservacionesInpExt = tbReclamoInspeccionExterna.getPersonaPresenteObservaciones();
            }
       
            /*
            inspeccionExt = "\n\nQue con fecha " + fechaInsExt + (flagInpExt ? "SÍ " : "NO ") + "se realizó el acta de inspección Externa N° _______"
                    + (flagInpExt ? ", se constató que " : ", dado que ") + ": "
                    + (flagInpExt ? ((observacionesSuministroInsExt == null || ("").equals(observacionesSuministroInsExt.trim())) && (observacionesMedidorInsExt == null || ("").equals(observacionesMedidorInsExt.trim())) ? "NO PRESENTÓ OBSERVACIONES."
                                    : ((observacionesSuministroInsExt == null || ("").equals(observacionesSuministroInsExt.trim()) ? "" : observacionesSuministroInsExt + " ") + (observacionesMedidorInsExt == null || ("").equals(observacionesMedidorInsExt.trim()) ? "" : observacionesMedidorInsExt) + "."))
                            : personaPresenteObservacionesInsExt);               
            */
            
            inspeccionExt = "\n\nQue con fecha " + fechaInsExt + (flagInpExt ? " SÍ " : " NO ") + "se realizó la inspección Externa" 
                    + ", con acta N° " + numActaInsExt + " de " + horaIniciaInsExt + " a " + horaFinaInsExt
                    + (flagInpInt ? (
                    ", se constató que: la caja del medidor está ubicada en " + ubicacionCajaAguaInsExt + ". El estado del suministro es " + estadoSuministroInsExt
                    + ". En cuanto al estado de la caja de conexion de agua  " + siNoHayFugaInsExt + " hay fuga" + tipoFugaCajaInsExt + ". El estado del medidor " + estadoMedidorInsExt + (numeroMedidorInsExt == null ? "":", N° medidor "+ numeroMedidorInsExt) + (lecturaInsExt == null ? "":", con lectura" + lecturaInsExt + " m3") + "."
                    + (flagInpExt ? " Estuvo presente en la inspección " + nombrePersonaPresenteInpExt + " quien es " + tipoPersonaPresenteInpExt + " con DNI N° " + dniPersonaPresenteInpExt + (personaPresenteObservacionesInsExt == null ? ".":", manifestó "  + personaPresenteObservacionesInsExt + ".") : "")
                    ):".");
         }
        inspeccionIntExt = inspeccionInt + inspeccionExt;
        //NumeroNotificacionAudiencia, puede ser de tb_recurso_reconsideracion o de tb_reclamo, se considera siempre el último
        String fechaReclamoReconsideracion = ((tbReclamo == null) ? Fecha.cambiarFormatoInmediato(tbRecursoReconsideracion.getFechaRecursoReconsideracion(), "dd/MM/yyyy") : reclamoParaNegociacion.getFechaReclamo());
        String estadoCliente = "EL CLIENTE ESTÁ DE ACUERDO"; // "estado_cliente"        
        
        return "Que, conforme consta en el expediente el recurrente presentó con fecha " + reclamoParaNegociacion.getFechaReclamo() + " un reclamo por "
        + reclamoParaNegociacion.getDescTipoReclamoProblema() + "." + inspeccionIntExt + "\n\nQue, con notificación N° "
        + (reclamoParaNegociacion.getNumeroNotificacionAudiencia() == null ? "____" : reclamoParaNegociacion.getNumeroNotificacionAudiencia()) + " de fecha " + fechaReclamoReconsideracion + " en garantía del derecho del declarante, se invitó al recurrente para el día "
        + (reclamoParaNegociacion.getFechaNegociacion() == null || ("").equals(reclamoParaNegociacion.getFechaNegociacion()) ? "_________" : reclamoParaNegociacion.getFechaNegociacion()) + " a la Reunión de Negociación a la misma que " + estadoCliente + ", procediéndose a levantar el Acta de Negociación N° " + "AUTOGENERADO"
        + ", EN CONTROVERSIA, cumpliendo estrictamente lo estipulado en el artículo 19 de la RCD N° 066-2006-SUNASS-CD.\nQue, en concordancia a lo estipulado en el Inciso (A), Numeral (1), Artículo 87 (f) y Art. (88,1). De la RCD N° 011-2007-SUNASS-CD.\n\nY conforme con el Artículo (2,1) de la RCD N° 066-2006-SUNASS-CD,"
        + " el mismo que se contempla en el Anexo N° 1 modificado por la RCD N° 088-2007-SUNASS-CD, el Coordinador Comercial, procede a emitir la presente resolución del plazo de ley.\n\nCon la visación del Jefe del Proceso de Atención al Cliente.";

    }
    
    public static String resolucionNegociacion_RESOLUCION(ReclamoParaNegociacion reclamoParaNegociacion){
        
        String resultadoReclamo = "FUNDADO"; // "resultado_reclamo"
        String predio = reclamoParaNegociacion.getNumInscripcion() == null ? "" : ", conductor del predio sito en " + reclamoParaNegociacion.getDireccionSuministro();
        String suministro = reclamoParaNegociacion.getNumInscripcion() == null ? "": ", con código de suministro " + reclamoParaNegociacion.getNumInscripcion();
        return "ARTÍCULO 01\n\nDeclarar " + resultadoReclamo + " el reclamo presentado por el señor (a) " + reclamoParaNegociacion.getSolicitante() + predio + suministro + ", por lo siguiente: "
                + "\n\nARTÍCULO 02\n\nEl recurrente podrá interponer recurso impugnativo de reconsideración o apelación en el término máximo de quince días hábiles, después de notificada la presente de acuerdo a Ley.";
    }
    
    public static String cartaDesestimiento(String localidad, TbReclamo tbReclamo ) throws ParseException{     
        String desestimiento = 
        //"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;MODELO DE DESESTIMIENTO"
        Utiles_Varios.getEspaciosEnBlancoHTML(73) + "MODELO DE DESISTIMIENTO"
        + "<br><br><br>" + Utiles_Varios.getEspaciosEnBlancoHTML(1) + (new Fecha().getFechaDescritaConHora())
        + "<br><br>"+ Utiles_Varios.getEspaciosEnBlancoHTML(74) +"SUMILLA: " + "Desistimiento de Reclamo por los Servicios de Saneamiento"
        + "<br><br>" + "Señor"
        + "<br>" + "Gerente General de EPS Grau S.A."
        + "<br>" + localidad + ".-"
        + "<br><br>" + "Referencia: " + "Solicitud de Reclamo N° " + tbReclamo.getIdCorrReclamo()
        + "<br><br>" + "De nuestra consideracion: " 
        + "<br><br>" + (tbReclamo.getTbReclamoSolicitante().getNombres() + " " +  tbReclamo.getTbReclamoSolicitante().getApPaterno() + " " + tbReclamo.getTbReclamoSolicitante().getApMaterno()) + " identificada con DNI/RUC " +  tbReclamo.getTbReclamoSolicitante().getIdCliente() + " "
        + "domiciliada en " + tbReclamo.getTbReclamoSolicitante().getDireccionPredio() + ","
        //+ "debidamente representada por " + "NOMBRE_REPRESENTANTE" + " con DNI N° " + "NUM_DOC_REPRESENTANTE" + " "
        + " por medio del presente me desisto de continuar con el reclamo interpuesto mediante el documento de la referencia, sobre "
        + " " + tbReclamo.getTbTipoReclamoProblema().getDescripcion() + " (" + tbReclamo.getBreveDescripcion()+  ") "
        + (tbReclamo.getTbSuministro() == null ? "." : "correspondiente al suministro N° " + tbReclamo.getTbSuministro().getNumInscripcion() + ".")
        + "<br><br>El presente lo emito en base a la disposición prevista en el artículo 20° de la Resolución de Consejo Directivo N° 066-2006-SUNASS-CD."
        + "<br><br>Atentamente,"
        + "<br><br><br>"+Utiles_Varios.getEspaciosEnBlancoHTML(80)+"_________________"
        + "<br>"+ Utiles_Varios.getEspaciosEnBlancoHTML(84) +"Firma y huella";
        
        return desestimiento;
    }
}
