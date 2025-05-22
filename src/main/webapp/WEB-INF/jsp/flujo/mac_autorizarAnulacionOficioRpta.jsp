
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAAOR_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR ANULACIÓN DE OFICIO DE RESPUESTA</p>
            <div class="tdCent h30px">
                N° SOLICITUD&nbsp;
                <input type="text" id="txtNumSolicitudAAOR_Mac" name="txtNumSolicitudAAOR_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" placeholder="BUSQ. AVANZ. F3" />
                &nbsp;
                <button type="button" id="btnBuscarAAOR_Mac" name="btnBuscarAAOR_Mac" >BUSCAR</button>
                <br/>
            </div>
            <hr/>
            <div id="mensajeAAOR_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N° SOLICITUD</span>
            </div>
            <hr/> 
            <div>
                <table class="w95" cellspacing="3" id="tablaDatosAAOR_Mac">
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
                            <td>N° Solicitud</td>
                            <td><label id="lblNumSolicitudAAOR_Mac" class="txtLabel"></label></td>
                            <td>Servicios</td>
                            <td><label id="lblServiciosAAOR_Mac" class="txtLabel"></label></td>
                            <td>Fecha Solicitud</td>
                            <td><label id="lblFechaSolicitudAAOR_Mac" class="txtLabel"></label></td>
                        </tr>
                        <tr>                       
                            <td>Estado Solicitud</td>
                            <td><label id="lblEstadoSolicitudAAOR_Mac" class="txtLabel"></label></td>
                            <td>N° Factibilidad</td>
                            <td><label id="lblNumFactibilidadAAOR_Mac" class="txtLabel"></label></td>
                            <td>Fecha Factibilidad</td>
                            <td><label id="lblFechaFactibilidadAAOR_Mac" class="txtLabel"></label></td>
                        </tr>

                        <tr>
                            <td>N° Oficio Respuesta</td>
                            <td><label id="lblNumOficioRptaAAOR_Mac" class="txtLabel  textUpper"></label></td>
                            <td>N° Pre-Contrato</td>
                            <td><label id="lblNumPreContratoAAOR_Mac" class="txtLabel"></label></td>
                            <td>Fecha Oficio Rpta.</td>
                            <td><label id="lblFechaOficioRptaAAOR_Mac" class="txtLabel textUpper"></label></td>
                        </tr>
                        <tr>
                            <td>Área Actual</td>
                            <td><label id="lblAreaActualSolicitudAAOR_Mac" class="txtLabel  textUpper"></label></td>
                            <td>Solicitante</td>
                            <td colspan="3">
                                <label id="lblSolicitanteAAOR_Mac" class="txtLabel textUpper"></label>
                            </td> 
                            <!--                            <td>Última autorización</td>
                                                        <td colspan="3">
                                                            <label id="lblUltimaAutorizacionAAOR_Mac" class="txtLabel textUpper"></label>
                                                        </td>-->
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAAOR_Mac" cols="60" rows="5" maxlength="300" class="textUpper"></textarea></td></tr>
            </table>
            <br/>
            <div>
                <button id="btnNuevoAAOR_Mac">NUEVO</button>           
                <button id="btnAutorizarAAOR_Mac">AUTORIZAR</button>           
                <button id="btnCerrarAAOR_Mac">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHFlujoAAOR_Mac" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHNumOficioRptaAAOR_Mac"/>
    <input type="hidden" id="txtHFlagSolicitudCambioTitularAAOR_Mac"/>
    <div id="dialog-confirmarAAOR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAAOR_Mac"></div>
</div>
<script type="text/javascript">
    $("#btnNuevoAAOR_Mac").click(function () {
        cargaDinamicoComercial($("#txtHFlujoAAOR_Mac").val(), 'recargar', '#divPadreAAOR_Mac');
    });
    $(document).ready(function () {
        inicializar_mac_autorizarAnulacionOficioRpta();
    });
</script>