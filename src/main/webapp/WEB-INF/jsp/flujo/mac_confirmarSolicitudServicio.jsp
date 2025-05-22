<%-- 
    Document   : mac_confirmarSolicitudServicio
    Created on : 16/08/2013, 11:18:22 AM
    Author     : pjatoche
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreCSS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONFIRMACI&Oacute;N DE SOLICITUD DE SERVICIO</p>                    
            <div class="tdCent h30px">
                <label for="txtNumSolicitudCSS_Mac">N&Uacute;MERO DE SOLICITUD &nbsp;</label>
                <input  type="text" id="txtNumSolicitudCSS_Mac" name="txtNumSolicitudCSS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="40" class="tdCent" maxlength="15" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3" />
                <button  type="button" id="btnBuscarCSS_Mac" name="btnBuscarCSS_Mac" >BUSCAR</button>
            </div>
            <hr/>
            <div id="mensajeCSS_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE SOLICITUD</span>
            </div>
            <hr/> 
            <div>
                <table class="w90 tdCent" cellspacing="3">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w35"></th>
                            <th class="w15"></th>
                            <th class="w35"></th>
                        </tr>
                    </thead>
                    <tr>
                        <td class="tdIzq">N&uacute;m. solicitud</td>
                        <td class="tdIzq"><span id="txtNumSolCSS_Mac" class="tdIzq txtLabel" ></span></td>
                        <td class="tdIzq">Estado solicitud</td>
                        <td class="tdIzq"><span id="txtEstadoSolCSS_Mac" class="tdIzq txtLabel" ></span></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">Servicio solicitado</td>
                        <td class="tdIzq" colspan="3"><span id="txtServicioCSS_Mac" class="txtLabel" ></span></td>                    
                    </tr>
                </table>
            </div>
            <br/>
            <div>
                <button id="btnNuevoCSS_Mac">NUEVO</button>           
                <button id="btnConfirmaCSS_Mac">CONFIRMAR</button>           
                <button id="btnImpSolCSS_Mac">IMPRIMIR SOLICITUD</button>           
                <button id="btnImpRecCSS_Mac">IMPRIMIR RECIBO</button>           
                <button id="btnCerrarCSS_Mac">CERRAR</button>           
            </div>
        </div>
        
    </div>   
    <input type="hidden" id="txtHFlujoCSS_Mac" value="${flowExecutionUrl}"/>
    <input type="hidden" id="hidNumSolicitudConfirmar"/>
    <input type="hidden" id="hidTipoSolicitudServicioAImprimir"/>
    <div id="dialog-confirmaSolicitudServicioCSS_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper' />
</div>
<script type="text/javascript">
    $("#btnNuevoCSS_Mac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoCSS_Mac").val(), 'recargar', '#divPadreCSS_Mac');
    });
    $(document).ready(function(){          
        var listas = {          
        }        
        inicializar_mac_confirmarSolicitudServicio();
    });
</script>