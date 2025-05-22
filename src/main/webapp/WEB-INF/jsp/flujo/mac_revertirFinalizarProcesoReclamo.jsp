
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRFPR_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REVERTIR FINALIZACI&Oacute;N DEL PROCESO DE RECLAMO</p>
            <div class="tdCent h30px">
                <label for="txtNumReclamoRFPR_Mac">N° DE RECLAMO</label>                
                <input type="text" id="txtNumReclamoRFPR_Mac" name="txtNumReclamoRFPR_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15"/>
                &nbsp;
                <button type="button" id="btnBuscarRFPR_Mac" name="btnBuscarRFPR_Mac" >BUSCAR</button>
                <br/>
            </div>
            <br/>
            <hr/>
            <div id="mensajeRFPR_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N° DE RECLAMO</span>
            </div>
            <hr/> 
            <div>
            <table class="w95" cellspacing="3" id="tablaDatosReclamoRFPR_Mac">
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
                        <td><label id="lblNumReclamoRFPR_Mac" class="txtLabel"></label></td>
                        <td>Estado reclamo</td>
                        <td><label id="lblEstadoReclamoRFPR_Mac" class="txtLabel"></label></td>
                        <td>Fecha reclamo</td>
                        <td><label id="lblFechaReclamoRFPR_Mac" class="txtLabel"></label></td>                        
                    </tr>                    
                    <tr>                                               
                        <td>N° negociaci&oacute;n</td>
                        <td><label id="lblNumNegociacionReclamoRFPR_Mac" class="txtLabel"></label></td>                        
                        <td>N° resolución</td>
                        <td><label id="lblNumResolucionReclamoRFPR_Mac" class="txtLabel textUpper"></label></td>
                        <td>Fecha negociaci&oacute;n</td>
                        <td><label id="lblFechaNegociacionReclamoRFPR_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>                                               
                        <td>Resultado</td>
                        <td><label id="lblResultadoNegociacionReclamoRFPR_Mac" class="txtLabel"></label></td>                        
                        <td>Notificado</td>
                        <td><label id="lblNotificadoResolucionNegociacionReclamoRFPR_Mac" class="txtLabel textUpper"></label></td>
                        <td>Fecha notificación</td>
                        <td><label id="lblFechaNotificacionResolucionNegociacionReclamoRFPR_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>                                                
                        <td>N° reconsideración</td>
                        <td><label id="lblNumReconsideracionRFPR_Mac" class="txtLabel"></label></td>
                        <td>Estado reconsideración</td>
                        <td><label id="lblEstadoReconsideracionRFPR_Mac" class="txtLabel"></label></td>
                        <td>Fecha reconsideración</td>
                        <td><label id="lblFechaReconsideracionRFPR_Mac" class="txtLabel"></label></td>                        
                    </tr>
                    <tr>                                               
                        <td>N° negociación</td>
                        <td><label id="lblNumNegociacionReconsideracionRFPR_Mac" class="txtLabel"></label></td>                        
                        <td>N° Resolución</td>
                        <td><label id="lblNumResolucionReconsideracionRFPR_Mac" class="txtLabel textUpper"></label></td>
                        <td>Fecha negociación</td>
                        <td><label id="lblFechaNegociacionReconsideracionRFPR_Mac" class="txtLabel"></label></td>
                    </tr>                    
                    <tr>                                               
                        <td>Resultado</td>
                        <td><label id="lblResultadoNegociacionReconsideracionRFPR_Mac" class="txtLabel"></label></td>                        
                        <td>Notificado</td>
                        <td><label id="lblNotificadoResolucionNegociacionReconsideracionRFPR_Mac" class="txtLabel textUpper"></label></td>
                        <td>Fecha notificación</td>
                        <td><label id="lblFechaNotificacionResolucionNegociacionReconsideracionRFPR_Mac" class="txtLabel"></label></td>
                    </tr>
                    
                    <tr>
                        <td>Tipo reclamo</td>
                        <td colspan="3">
                            <label id="lblTipoReclamoRFPR_Mac" class="txtLabel  textUpper"></label>
                        </td>
                        <td>Suministro</td>
                        <td><label id="lblNumInscripcionRFPR_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>Solicitante</td>
                        <td colspan="3">
                            <label id="lblSolicitanteRFPR_Mac" class="txtLabel textUpper"></label>
                        </td>                        
                        <td>Area actual</td>
                        <td><label id="lblAreaActualRFPR_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>Provincia</td>
                        <td><label id="lblProvinciaRFPR_Mac" class="txtLabel"></label></td>
                        <td>Distrito</td>
                        <td><label id="lblDistritoRFPR_Mac" class="txtLabel"></label></td></td>                        
                        <td>Tiempo transcurrido</td>
                        <td><label id="lblTiempoTranscurridoRFPR_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>Recibos</td>
                        <td colspan="5">
                            <label id="lblRecibosRFPR_Mac" class="txtLabel textUpper"></label>
                        </td>                                                
                    </tr>
                    <tr>
                        <td>Tipo Finalizaci&oacute;n</td>
                        <td colspan="5">
                            <label id="lblTipoFinalizacionRFPR_Mac" class="txtLabel textUpper"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            </div>            
            <br/>
<!--            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionRFPR_Mac" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table>-->
            <br/>
            <div>
                <button id="btnNuevoRFPR_Mac">NUEVO</button>           
                <button id="btnRevertirFinalizarRFPR_Mac">REVERTIR FINALIZAR</button>           
                <button id="btnCerrarRFPR_Mac">CERRAR</button>           
            </div>
        </div>
        
    </div>   
    <input type="hidden" id="txtHFlujoRFPR_Mac" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHNumReclamoRFPR_Mac"/>
    <div id="dialog-confirmarRFPR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarRFPR_Mac"></div>
</div>
<script type="text/javascript">
    $(document).ready(function(){            
        inicializar_mac_revertirFinalizarProcesoReclamo();        
    });
</script>