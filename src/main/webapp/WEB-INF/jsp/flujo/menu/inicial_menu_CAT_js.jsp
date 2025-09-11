<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_CAT')">
    <script src="resources/js/funcionesAjaxCatastro.js?1.0.9" type="text/javascript"></script>
    <security:authorize access="hasAnyAuthority('PERFIL_CAT_ADMSUM')">
        <security:authorize access="hasAuthority('PERFIL_CAT_REGSUM')">
            <script src="resources/js/jsp/cat_registrarSuministroInicial.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_registrarSuministro.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_registrarSuministroPredio.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_registrarSuministroReclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAnyAuthority('PERFIL_CAT_ADMCON','PERFIL_CAT_MODCONFISSUM')">
            <script src="resources/js/jsp/cat_adminAguaDesague.js?1.0.9" type="text/javascript"></script> 
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ADMUNIUSO')">
            <script src="resources/js/jsp/cat_adminUnidadUso.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_adminUnidadUsoDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAnyAuthority('PERFIL_CAT_ADMUSUSUM','PERFIL_CAT_REGRESSUM')">
            <script src="resources/js/jsp/cat_adminSumiUsuario.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_adminSumiUsuarioDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ADMCICSUM')">
            <script src="resources/js/jsp/cat_cambiarCicloSuministro.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_SECSUM')">
            <script src="resources/js/jsp/cat_rutaRepartoSuministros.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ASIGRUIND')">
            <script src="resources/js/jsp/cat_asignaGrupoIndividual.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ASIGRUMAS')">
            <script src="resources/js/jsp/cat_asignaGrupoMasivo.js?1.0.9" type="text/javascript"></script>                    
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ADMSERSUM')">
            <script src="resources/js/jsp/cat_adminServSuministro.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_adminServAgua.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_adminServDesague.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ANUSUM')">
            <script src="resources/js/jsp/cat_anularSuministro.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ACTSUMANU')">
            <script src="resources/js/jsp/cat_activarSuministro.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_SUMISINSECUENCIAREPARTO')">
            <script src="resources/js/jsp/cat_sumistrosSinSecuenciaReparto.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_EMINSVMA')">
            <script src="resources/js/jsp/cat_emitirInspeccionVMA.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_REGVMADESIND')">
            <script src="resources/js/jsp/cat_adminDesagueIndustrialSuministro.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_adminDesagueIndustrialSuministro_detalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_RECDESINDNOFAC')">
            <script src="resources/js/jsp/cat_recuperoDesIndNoFacturado.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ADMINISTRAR_ESTABLECIMIENTO_SUMINISTRO')">
            <script src="resources/js/jsp/cat_administrarClienteRucEstablecimiento.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ADM_FIC_CAT')">
            <script src="resources/js/jsp/cat_fichaCatastralInicio.js?1.0.9" type="text/javascript"></script>
            <security:authorize access="hasAuthority('PERFIL_CAT_REG_FIC_CAT')">
                <script src="resources/js/jsp/cat_registrarFichaCatastral.js?1.0.9" type="text/javascript"></script>
                <link rel="stylesheet" type="text/css" href="resources/css/croquis/jquery.ui.resizable.css" />
                <link rel="stylesheet" type="text/css" href="resources/css/croquis/croquis.css"/>
                <script type="text/javascript" src="resources/js/croquis/html2canvas.js"></script>
                <script type="text/javascript" src="resources/js/croquis/jQueryRotate.js"></script>
                <script type="text/javascript" src="resources/js/croquis/croquis.js"></script>
            </security:authorize>
        </security:authorize>  
        <security:authorize access="hasAuthority('PERFIL_CAT_ACT_DIR_REP')">
            <script src="resources/js/jsp/cat_actualizarDireccionReparto.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_ACT_TITULAR_SUMINISTRO')">
            <script src="resources/js/jsp/cat_cambiarTitularSuministro.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MAN_SUMINISTRO_SUBSIDIADO')">
            <script src="resources/js/jsp/cat_mantenimientoSuministroSubsidiado.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoSuministroSubsidiadoDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>  
        <security:authorize access="hasAnyAuthority('PERFIL_CAT_ANULAR_SUMINISTRO_SUBSIDIADO')">
            <script src="resources/js/jsp/cat_anularSuministroSubsidiado.js?1.0.9" type="text/javascript"></script>
        </security:authorize>       
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_RESCAMTIT')">
        <script src="resources/js/jsp/cat_respuestaCambioTitular.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_CAT_REGFACPRE')">
        <script src="resources/js/jsp/cat_asignarFactibilidadAPredio.js?1.0.9" type="text/javascript"></script>
    </security:authorize>            
    <security:authorize access="hasAnyAuthority('PERFIL_CAT_AUTORIZAR_ANULACION_FACTIBILIDAD')">
        <script src="resources/js/jsp/cat_autorizarAnulacionFactibilidad.js?1.0.9" type="text/javascript"></script>
    </security:authorize>            
    <security:authorize access="hasAnyAuthority('PERFIL_CAT_ANULAR_FACTIBILIDAD')">
        <script src="resources/js/jsp/cat_anularFactibilidad.js?1.0.9" type="text/javascript"></script>
    </security:authorize>            
    <security:authorize access="hasAnyAuthority('PERFIL_CAT_EMITFORFAC')">
        <script src="resources/js/jsp/cat_emitirFormatoFactibilidad.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_ADMDOC')">
        <script src="resources/js/jsp/cat_adjuntardocumentos.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_ACTPRE')">
        <script src="resources/js/jsp/cat_administrarPredio.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsp/cat_administrarPredio_detalle.js?1.0.9" type="text/javascript"></script>
    </security:authorize>


    <security:authorize access="hasAuthority('PERFIL_CAT_MANTAB')">
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTSECAGUA')"> 
            <script src="resources/js/jsp/cat_mantenimientoSectorAgua.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoSectorAguaCatastroImportar.js" type="text/javascript"></script>
            
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTSECCALAGUA')"> 
            <script src="resources/js/jsp/cat_mantenimientoSectorCalidadAgua.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTSECDESA')"> 
            <script src="resources/js/jsp/cat_mantenimientoSectorDesague.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTCLIENTE')">
            <script src="resources/js/jsp/cat_mantenimientoCliente.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoClienteDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTCICLO')">
            <script src="resources/js/jsp/cat_mantenimiento_ciclos.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoCicloDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTGRUPO')">
            <script src="resources/js/jsp/cat_mantenimiento_grupos.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimiento_grupo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTSECCOMER')">
            <script src="resources/js/jsp/cat_mantenimientoSectorComercial.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoSectorComercialDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTMANZ')">
            <script src="resources/js/jsp/cat_mantenimientoManzanas.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoManzanasDetalle.js?1.0.9" type="text/javascript"></script> 
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTZONA')"> 
            <script src="resources/js/jsp/cat_mantenimientoZonas.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoZonasCatastroDetalle.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoZonasCatastroImportar.js" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTVIA')"> 
            <script src="resources/js/jsp/cat_mantenimientoVias.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoViasCatastroDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANTRUTAREP')">
            <script src="resources/js/jsp/cat_mantenimientoRutaReparto.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoRutaRepartoDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAT_MANPROCON')">
            <script src="resources/js/jsp/cat_mantenimientoProyectoConexiones.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cat_mantenimientoProyectoConexionDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_CONSUMOS_EPS')">
        <script src="resources/js/jsp/cat_consumosEps.js?1.0.9" type="text/javascript"></script>
    </security:authorize>           
    <security:authorize access="hasAuthority('PERFIL_CAT_REGPRE')">
        <script src="resources/js/jsp/cat_registrarPredioInicial.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsp/cat_registrarPredio.js?1.0.9" type="text/javascript"></script>
    </security:authorize>


    <security:authorize access="hasAuthority('PERFIL_CAT_VER_CON_AGUA')">
        <script src="resources/js/jsp/cat_conexionesAgua.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REP')">
        <script src="resources/js/jsp/cat_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REGSUM')">
        <script src="resources/js/jsp/cat_registrarSuministroFinal.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsp/cat_registrarSuministroDatComp.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_ACTCODCAT')">
        <script src="resources/js/jsp/cat_cambiarCodigoCatastral.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_DESDOC')">
        <script src="resources/js/jsp/cat_descargarDocumentos.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_ADMDESCPLANILLA')">
        <security:authorize access="hasAuthority('PERFIL_CAT_ACTDESA_DESCPLANILLA')">
            <script src="resources/js/jsp/cat_activar_desactivar_descuento_planilla.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_RECUPUSUARIOS')">
        <security:authorize access="hasAuthority('PERFIL_CAT_REGNOTIFRECUPUSUARIOS')">
            <script src="resources/js/jsp/cat_registrar_notificacion_recupero_usuario.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
</security:authorize>
