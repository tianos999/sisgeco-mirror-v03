<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_MAC')">
    <security:authorize access="hasAuthority('PERFIL_MAC_INGSOL')">
        <security:authorize access="hasAnyRole('PERFIL_MAC_INGSOLACCSER','PERFIL_MAC_INGSOLSERVFACT')">                    
            <!--                    <script src="js/jsp/mac_ingresoSolicitudServicioInicial.js?1.0.9" type="text/javascript"></script>-->
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_INGSOLSERVFACT')">
            <script src="js/jsp/mac_ingresoSolicitudServicioFactInicial.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_ingresoSolicitudServicioFact.js?1.0.9" type="text/javascript"></script>                                        
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_INGSOLSERVCOLA')">
            <script src="js/jsp/mac_ingresoSolicitudServicioColateralInicial.js?1.0.9" type="text/javascript"></script>                                        
            <script src="js/jsp/mac_ingresoSolicitudServicioColateral.js?1.0.9" type="text/javascript"></script>                                        
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_INGSOLACCSER')">
            <script src="js/jsp/mac_ingresoSolicitudServicio.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_INGSOLSINCOSTO')">
            <script src="js/jsp/mac_ingresoSolicitudServicioSinCosto.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_ingresoSolicitudServicioSinCostoInicial.js?1.0.9" type="text/javascript"></script>                    
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_INGSOLCONCOSTO')">
            <script src="js/jsp/mac_ingresoSolicitudServicioConCosto.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_ingresoSolicitudServicioConCostoInicial.js?1.0.9" type="text/javascript"></script>                    
        </security:authorize>    
        <security:authorize access="hasAuthority('PERFIL_MAC_INGSOLCAMTIT')">
            <script src="js/jsp/mac_ingresoSolicitudServicioCambioTitular.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_SOLREC')">
            <script src="js/jsp/mac_solicitudReclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_SOLIMP')">
            <script src="js/jsp/mac_solicitudImpugnacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_CONSOLSER')">
            <script src="js/jsp/mac_confirmarSolicitudServicio.js?1.0.9" type="text/javascript"></script>
        </security:authorize>                
        <security:authorize access="hasAnyRole('PERFIL_MAC_SOLDOCADJ','PERFIL_MAC_SOLMODDOCAJU')">
            <script src="js/jsp/mac_solDocAdjuntos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>            

    <security:authorize access="hasAuthority('PERFIL_MAC_GENOFIRES')">
        <security:authorize access="hasAuthority('PERFIL_MAC_GENOFIFAC')">
            <script src="js/jsp/mac_generarOficioRpta.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_GENOFIRESCAMTIT')">
            <script src="js/jsp/mac_generarOficioRespuestaCambioTitular.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_REGRESROTPAV')">
            <script src="js/jsp/mac_registrarRespuestaRoturaPavimento.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_AUTORIZAR_ANULACION_OFICIORPTA')">
            <script src="js/jsp/mac_autorizarAnulacionOficioRpta.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_ANULAR_OFICIORPTA')">
            <script src="js/jsp/mac_anularOficioRpta.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAnyRole('PERFIL_MAC_SIMULADOR_PRESUPUESTO_CONEXION')">
            <script src="js/jsp/mac_simuladorPresupuestoConexion.js?1.0.9" type="text/javascript"></script>
        </security:authorize> 
        <security:authorize access="hasAnyRole('PERFIL_MAC_SIMULADORPRESUPUESTO_FACT')">
            <!--<script src="js/jsp/mac_simularPresupuestoFactibilidad.js?1.0.9" type="text/javascript"></script>-->
        </security:authorize> 
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_ADMSOL')">                
        <security:authorize access="hasAuthority('PERFIL_MAC_ANUSOLSER')">
            <script src="js/jsp/mac_anularSolicitudServicios.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_DERSOLDESCUAARE')">
            <script src="js/jsp/mac_derivarSolicitudesDesdeCualquierArea.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>

    <security:authorize access="hasAuthority('PERFIL_MAC_GENCONNUESUM')">
        <script src="js/jsp/mac_generarContrato.js?1.0.9" type="text/javascript"></script>
    </security:authorize>

    <security:authorize access="hasAuthority('PERFIL_MAC_REP')">
        <script src="js/jsp/mac_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_SOLPEN')">
        <script src="js/jsp/mac_solicitudesPendientes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_MANTAB')">

        <security:authorize access="hasAuthority('PERFIL_MAC_BASES_VENTA')">
            <script src="js/jsp/mac_mantenimientoBasesVenta.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoBasesVentaDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANTSERV')">
            <script src="js/jsp/mac_mantenimientoServicio.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoServicioDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANTPOZOAGUA')">
            <script src="js/jsp/mac_mantenimientoPozoAgua.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoPozoAguaDetalle.js?1.0.9" type="text/javascript"></script> 
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANTCISTE')">
            <script src="js/jsp/mac_mantenimientoCisternaPlacas.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoCisternaPlacasDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANTCHOF')">
            <script src="js/jsp/mac_mantenimientoChofer.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoChoferDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>  
        <security:authorize access="hasAuthority('PERFIL_MAC_MANT_PROBLEMA_RESPONSABLE')">
            <script src="js/jsp/mac_mantenimientoProblemaResponsable.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoProblemaResponsableDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANTMEDIO_PROBATORIO')">
            <script src="js/jsp/mac_mantenimientoMediosProbatorios.js?1.0.9" type="text/javascript"></script>
        </security:authorize>        
        <security:authorize access="hasAuthority('PERFIL_MAC_MANTNOTIFICADOR_LISTA')">
            <script src="js/jsp/mac_mantenimientoNotificadores.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoNotificadoresDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANT_TASAS_MUNICIPALES')">
            <script src="js/jsp/mac_mantenimientoTasasMunicipales.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoTasasMunicipalesDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REGISTRAR_NOTIFICACION')">
        <script src="js/jsp/mac_registrarNotificacion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>            
    <security:authorize access="hasAuthority('PERFIL_MAC_ADMCON')">
        <security:authorize access="hasAuthority('PERFIL_MAC_GENCON')">
            <script src="js/jsp/mac_generarConvenio.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_REFINCONVENIO')">
            <script src="js/jsp/mac_refinanciamientoConvenio.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_PAGADECON')">
            <script src="js/jsp/mac_pagarAdelantadoConvenio.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_REGPROCON')">
            <script src="js/jsp/mac_registroProyectoConvenio.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_CARCUOCONENC')">
            <script src="js/jsp/mac_cargarCuotasConvenioEncargado.js?1.0.9" type="text/javascript"></script>
        </security:authorize>

        <security:authorize access="hasAuthority('PERFIL_MAC_ANUCONIND')">
            <script src="js/jsp/mac_anularConvenioIndividual.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MOD_PARAM_CONV_NCONEX')">
            <script src="js/jsp/mac_parametrizarConvenioConexion.js?1.0.9" type="text/javascript"></script>    
        </security:authorize>

        <security:authorize access="hasAuthority('PERFIL_MAC_MOD_PARAM_POR_DEUDA')">
            <script src="js/jsp/mac_parametrizarConvenioPorDeuda.js?1.0.9" type="text/javascript"></script>    
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_ADMCON_SIMULADOR')">
            <script src="js/jsp/mac_simuladorConvenio.js?1.0.9" type="text/javascript"></script>    
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_SUSPENDER_CONVENIO')">
            <script src="js/jsp/mac_suspenderConvenio.js?1.0.9" type="text/javascript"></script>    
        </security:authorize>

    </security:authorize>

    <security:authorize access="hasAuthority('PERFIL_MAC_ADMVEN')">
        <security:authorize access="hasAuthority('PERFIL_MAC_ADMSOLVEN')">
            <script src="js/jsp/mac_ventaAguaInicial.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_ventaAgua.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_EMIVALVENAGU')">
            <script src="js/jsp/mac_emisionVales.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_EMIVALVENDEP')">
            <script src="js/jsp/mac_emisionValesDespacho.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_APLREC')">
            <script src="js/jsp/mac_ventaAguaRecuperoPendiente.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_APLRECMASIVO')">
            <script src="js/jsp/mac_ventaAguaRecuperoMasivo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_CONRECPEN')">
            <script src="js/jsp/mac_ventaAguaConsultarRecuperoPendiente.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_AUTVTAAGUCRE')">
            <script src="js/jsp/mac_autorizarVentaAguaCredito.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_LIQDESPAGUA')">
            <script src="js/jsp/mac_liquidarDespachoAgua.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <%--<security:authorize access="hasAuthority('PERFIL_CARTAS_USUARIO')">--%>
    <security:authorize access="hasAuthority('PERFIL_REDACTAR_CARTAS_USUARIO')">
        <script src="js/jsp/mac_redactarCartaUsuario.js?1.0.9" type="text/javascript"></script>
        <script src="js/jsp/mac_ingresoRedactarCartaUsuario.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <%--</security:authorize>--%>
    <security:authorize access="hasAuthority('PERFIL_MAC_ADMREC')">
        <security:authorize access="hasAuthority('PERFIL_MAC_REGRECLAMO')">
            <script src="js/jsp/mac_registrarReclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_REGRECDESDEPRO')">
            <script src="js/jsp/mac_registrarReclamoDesdeProblema.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_FINPROREC')">  
            <script src="js/jsp/mac_finalizarProcesoReclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANRECPRO')">
            <script src="js/jsp/mac_mantenimientoTipoReclamoProblema.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimiento_TipoReclamoProblema_detalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANNEG')">
            <script src="js/jsp/mac_mantenimientoNegociadores.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoNegociadoresDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANDIANEG')">
            <script src="js/jsp/mac_mantenimientoDiasNegociacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_MANLOCPAR')">
            <script src="js/jsp/mac_mantenimientoLocalidadParametros.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_mantenimientoLocalidadParametrosDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize> 
        <security:authorize access="hasAuthority('PERFIL_MAC_SOLICITUDAPLICACION')">
            <script src="js/jsp/mac_solicitud_aplicacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_REGISTRAR_ACTA_EXTRAJUDICIAL')">
            <script src="js/jsp/mac_registrarActaExtrajudicial.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_INSP_INTERNA_EXTERNA')">
            <script src="js/jsp/mac_mantenimientoInspeccionInternaExterna.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_REGRECAPE')">
            <script src="js/jsp/mac_registrarRecursoApelacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize> 
        <security:authorize access="hasAuthority('PERFIL_MAC_REGSOLAPESUNASS')">
            <script src="js/jsp/mac_registrarRecursoApelacionResolucionSunass.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_registrarArticulosSolicitudApelacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize> 
        <security:authorize access="hasAuthority('PERFIL_MAC_ENVREAPEASUN')">
            <script src="js/jsp/mac_enviarRecursoApelacionASunass.js?1.0.9" type="text/javascript"></script>
        </security:authorize> 
        <security:authorize access="hasAuthority('PERFIL_MAC_REGRECREC')">
            <script src="js/jsp/mac_registrarRecursoReconsideracion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_REGNEGOCIACION')">
            <script src="js/jsp/mac_registrarNegociacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_AUTEDINEGOCIACION')">
            <script src="js/jsp/mac_autorizarEdicionNegociacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>        
        <security:authorize access="hasAuthority('PERFIL_MAC_FINALIZAR_PROCESO_RECLAMO')">
            <script src="js/jsp/mac_finalizarProcesoReclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_REVERTIR_FINALIZAR_PROCESO_RECLAMO')">
            <script src="js/jsp/mac_revertirFinalizarProcesoReclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_AUTORIZAR_ELIMINAR_RECLAMO')">
            <script src="js/jsp/mac_autorizarEliminarReclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_ELIMINAR_RECLAMO')">
            <script src="js/jsp/mac_eliminarReclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_AUTORIZAR_REVERTIR_FINALIZAR_RECLAMO')">
            <script src="js/jsp/mac_autorizarRevertirFinalizarProcesoReclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_ADMSOLATEPRO')">
        <security:authorize access="hasAuthority('PERFIL_MAC_SOLATEPRO')">
            <script src="js/jsp/mac_registrarProblema.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_CONATEPRO')">
            <script src="js/jsp/mac_conformidadProblema.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_DERPRODESCUAARE')">
            <script src="js/jsp/mac_derivarProblemasDesdeCualquierArea.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_INCIDENCIAS')">
        <security:authorize access="hasAuthority('PERFIL_MAC_REGISTRAR_INCIDENCIA')">
            <script src="js/jsp/mac_registrarIncidencia.js?1.0.0" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_CONFORMIDAD_INCIDENCIA')">
            <script src="js/jsp/mac_conformidadIncidencia.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_REGISTRAR_ACCION_INCIDENCIA')">
            <script src="js/jsp/mac_accionIncidenciaRegistrar.js?1.0.0" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_CONSULTAR_INCIDENCIAS')">
            <script src="js/jsp/mac_consultarIncidencias.js?1.0.0" type="text/javascript"></script>
        </security:authorize>        
        <security:authorize access="hasAuthority('PERFIL_MAC_ADMINISTRAR_INCIDENCIA')">
            <script src="js/jsp/mac_administrarIncidencia.js?1.0.0" type="text/javascript"></script>
        </security:authorize>        
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_DUP')" >    
        <script src="js/jsp/mac_duplicados.js?1.0.9" type="text/javascript"></script>
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_MAC_QUEJAS')">
        <security:authorize access="hasAuthority('PERFIL_MAC_SOLQUEJAS')">
            <script src="js/jsp/mac_registrarQueja.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_ENVIAR_QUEJA_SUNASS')">
            <script src="js/jsp/mac_enviarQuejaASunass.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MAC_DERIVARQUEJA')">
            <script src="js/jsp/mac_derivarQuejas.js?1.0.9" type="text/javascript"></script>
        </security:authorize> 
        <security:authorize access="hasAuthority('PERFIL_MAC_REG_QUEJA_RESOL_SUNASS')">
            <script src="js/jsp/mac_registrarQuejaResolucionSunass.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/mac_registrarArticulosSolicitudQueja.js?1.0.9" type="text/javascript"></script> 
            <script src="js/jsp/mac_registrarRefacturacionesQueja.js?1.0.9" type="text/javascript"></script> 
        </security:authorize>     
    </security:authorize>    
</security:authorize>