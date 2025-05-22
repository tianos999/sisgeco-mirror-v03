
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreFPR_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">FINALIZAR PROCESO DE RECLAMO</p>
            <div class="tdCent h30px">
                <label for="txtNumReclamoFPR_Mac">N° DE RECLAMO</label>                
                <input type="text" id="txtNumReclamoFPR_Mac" name="txtNumReclamoFPR_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15"/>
                &nbsp;
                <button type="button" id="btnBuscarFPR_Mac" name="btnBuscarFPR_Mac" >BUSCAR</button>
                <br/>
            </div>
            <br/>            
            <hr/>
            <div id="mensajeFPR_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N° DE RECLAMO</span>
            </div>
            <hr/> 
            <div>
            <table class="w95" cellspacing="3" id="tablaDatosReclamoFPR_Mac">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w20"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>                                                
                        <td>N&deg; reclamo</td>
                        <td><label id="lblNumReclamoFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                        <td>Estado reclamo</td>
                        <td><label id="lblEstadoReclamoFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                        <td>Fecha reclamo</td>
                        <td><label id="lblFechaReclamoFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>                        
                    </tr>                    
                    <tr>                                               
                        <td>N° negociaci&oacute;n</td>
                        <td><label id="lblNumNegociacionReclamoFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>                        
                        <td>N° resolución</td>
                        <td><label id="lblNumResolucionReclamoFPR_Mac" class="txtLabel textUpper clDatosFPR_Mac"></label></td>
                        <td>Fecha negociaci&oacute;n</td>
                        <td><label id="lblFechaNegociacionReclamoFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                    </tr>
                    <tr>                                               
                        <td>Resultado</td>
                        <td><label id="lblResultadoNegociacionReclamoFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>                        
                        <td>Notificado</td>
                        <td><label id="lblNotificadoResolucionNegociacionReclamoFPR_Mac" class="txtLabel textUpper clDatosFPR_Mac"></label></td>
                        <td>Fecha notificación</td>
                        <td><label id="lblFechaNotificacionResolucionNegociacionReclamoFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                    </tr>
                    <tr>                                                
                        <td>N° reconsideración</td>
                        <td><label id="lblNumReconsideracionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                        <td>Estado reconsideración</td>
                        <td><label id="lblEstadoReconsideracionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                        <td>Fecha reconsideración</td>
                        <td><label id="lblFechaReconsideracionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>                        
                    </tr>
                    <tr>                                               
                        <td>N° negociación</td>
                        <td><label id="lblNumNegociacionReconsideracionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>                        
                        <td>N° Resolución</td>
                        <td><label id="lblNumResolucionReconsideracionFPR_Mac" class="txtLabel textUpper clDatosFPR_Mac"></label></td>
                        <td>Fecha negociación</td>
                        <td><label id="lblFechaNegociacionReconsideracionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                    </tr>                    
                    <tr>                                               
                        <td>Resultado</td>
                        <td><label id="lblResultadoNegociacionReconsideracionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>                        
                        <td>Notificado</td>
                        <td><label id="lblNotificadoResolucionNegociacionReconsideracionFPR_Mac" class="txtLabel textUpper clDatosFPR_Mac"></label></td>
                        <td>Fecha notificación</td>
                        <td><label id="lblFechaNotificacionResolucionNegociacionReconsideracionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                    </tr>
                    <tr>                                                
                        <td>N° Apelacion</td>
                        <td><label id="lblNumApelacionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                        <td>Estado Apelacion</td>
                        <td><label id="lblEstadoApelacionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                        <td>Fecha Apelacion</td>
                        <td><label id="lblFechaApelacionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>                        
                    </tr>
                    <tr>
                        <td>Tipo reclamo</td>
                        <td colspan="3">
                            <label id="lblTipoReclamoFPR_Mac" class="txtLabel textUpper clDatosFPR_Mac"></label>
                        </td>
                        <td>Suministro</td>
                        <td><label id="lblNumInscripcionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                    </tr>
                    <tr>
                        <td>Solicitante</td>
                        <td colspan="3">
                            <label id="lblSolicitanteFPR_Mac" class="txtLabel textUpper clDatosFPR_Mac"></label>
                        </td>                        
                        <td>Area actual</td>
                        <td><label id="lblAreaActualFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                    </tr>
                    <tr>
                        <td>Provincia</td>
                        <td><label id="lblProvinciaFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                        <td>Distrito</td>
                        <td><label id="lblDistritoFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td></td>                        
                        <td>Tiempo transcurrido</td>
                        <td><label id="lblDiasTranscurridosNotificacionUltimaResolucionFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                    </tr>
                    <tr>
                        <td>Cantidad recibos reclamo</td>
                        <td><label id="lblCantidadRecibosReclamadosFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                        <td>Monto recibos</td>
                        <td><label id="lblMontoRecibosReclamadosFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                        <td>Cantidad Recibos en otros reclamos</td>
                        <td><label id="lblCantidadRecibosEnOtroReclamoFPR_Mac" class="txtLabel clDatosFPR_Mac"></label></td>
                    </tr> 
                    <tr>
                        <td>Recibos</td>
                        <td colspan="3">
                            <label id="lblRecibosFPR_Mac" class="txtLabel textUpper clDatosFPR_Mac"></label>
                        </td>
                        <td>Fecha finalizado</td>
                        <td>
                            <label id="lblFechaReclamoFinalizadoFPR_Mac" class="txtLabel textUpper clDatosFPR_Mac"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            </div>            
            <br/>
<!--            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionFPR_Mac" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table>-->
            <br/>
            <div>
                <button id="btnNuevoFPR_Mac">NUEVO</button>           
                <button id="btnFinalizarFPR_Mac" disabled="true">FINALIZAR</button>           
                <button id="btnCerrarFPR_Mac">CERRAR</button>           
            </div>
        </div>
        
    </div>   
    <input type="hidden" id="txtHFlujoFPR_Mac" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHNumReclamoFPR_Mac"/>
    <input type="hidden" id="txtHDiasTranscurridosNotificacionUltimaResolucionFPR_Mac"/>
    <input type="hidden" id="txtHFlagReclamoParaFinalizarFPR_Mac"/>
    <div id="dialog-confirmarFPR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarFPR_Mac"></div>
</div>
<script type="text/javascript">
    $(document).ready(function(){            
        inicializar_mac_finalizarProcesoReclamo();        
    });
</script>