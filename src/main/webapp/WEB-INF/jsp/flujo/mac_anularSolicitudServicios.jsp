<%-- 
    Document   : mac_anularSolicitudServicio
    Created on : 22/03/2013, 08:30:31 AM
    Author     : pjatoche
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreASS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR SOLICITUD DE SERVICIOS</p>                    
            <div>
                N&Uacute;MERO DE SOLICITUD &emsp;
                <input type="text" class="tdCent" id="txtNumSolicitudASS_Mac" maxlength="12" size="40" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                &emsp;
                <button id="btnBuscarASS_Mac" >BUSCAR</button>&emsp;&emsp;&emsp;                
            </div>
            <br/>            
            <hr/>
            <div id="mensajeASS_Mac" class="mensaje">
                <span class="lbinfo">INGRESE UN N&Uacute;MERO DE SOLICITUD</span>
            </div>            
            <hr/>        
            <br/>
            <div id="divDatosASS_Mac" class="w95">                
                <table cellspacing="5" class="w100">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w25"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>                            
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>N&uacute;mero solicitud</td>
                            <td>
                                <label id="lblNumSolicitudASS_Mac" class="textUpper txtLabel"></label>
                            </td>
                            <td>Estado solicitud</td>
                            <td>
                                <label id="lblEstadoSolicitudASS_Mac" class="textUpper txtLabel"></label>
                            </td>
                            <td>Fecha emisi&oacute;n </td>
                            <td>
                                <label id="lblFechaSolicitudASS_Mac" class="textUpper txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Recibo colateral</td>
                            <td>
                                <label id="lblReciboColateralASS_Mac" class="textUpper txtLabel"></label>
                            </td>
                            <td>Estado recibo</td>
                            <td>
                                <label id="lblEstadoReciboASS_Mac" class="textUpper txtLabel"></label>
                            </td>
                            <td>Fecha vencimiento</td>
                            <td>
                                <label id="lblFechaReciboASS_Mac" class="textUpper txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Solicitante</td>                            
                            <td colspan="5">
                                <label id="lblSolicitanteASS_Mac" class="textUpper txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n solicitante</td>
                            <td colspan="5">
                                <label id="lblDirSolicitanteASS_Mac" class="textUpper txtLabel"></label>
                            </td>
                        </tr>                        
                        <tr>
                            <td colspan="6">
                                (*)Motivo
                                <textarea class="w100 textUpper" rows="2" id="txtMotivoASS_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></textarea>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>            
            <br/>
            <div>
                <button id="btnNuevoASS_Mac">NUEVO</button>&emsp;
                <button id="btnAnularASS_Mac">ANULAR </button>&emsp;
                <button id="btnCerrarASS_Mac">CERRAR</button>        
            </div>
        </div>
    </div>   
    <input type="hidden" id="txtHFlujoASS_Mac" value="${flowExecutionUrl}"/>
    <div id="dialog-cerrarASS_Mac"/>
    <div id="dialog-nuevoASS_Mac"/>
    <div id="dialog-anularASS_Mac"/>
</div>
<script type="text/javascript">
    $(document).ready(function(){          
        var listas = {          
        }        
        inicializar_mac_anularSolicitudServicios();
    });
</script>