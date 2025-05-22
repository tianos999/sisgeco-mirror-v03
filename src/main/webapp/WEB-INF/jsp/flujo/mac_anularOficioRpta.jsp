
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAnularOR_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR OFICIO DE RESPUESTA</p>
            <div class="tdCent h30px">
                N° SOLICITUD&nbsp;
                <input type="text" id="txtNumSolicitudAnularOR_Mac" name="txtNumSolicitudAnularOR_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" placeholder="BUSQ. AVANZ. F3" />
                &nbsp;
                <button type="button" id="btnBuscarAnularOR_Mac" name="btnBuscarAnularOR_Mac" >BUSCAR</button>
                <br/>
            </div>
            <hr/>
            <div id="mensajeAnularOR_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N° SOLICITUD</span>
            </div>
            <hr/> 
            <div>
                <table class="w95" cellspacing="3" id="tablaDatosAnularOR_Mac">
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
                            <td><label id="lblNumSolicitudAnularOR_Mac" class="txtLabel"></label></td>
                            <td>Servicios</td>
                            <td><label id="lblServiciosAnularOR_Mac" class="txtLabel"></label></td>
                            <td>Fecha Solicitud</td>
                            <td><label id="lblFechaSolicitudAnularOR_Mac" class="txtLabel"></label></td>
                        </tr>
                        <tr>                       
                            <td>Estado Solicitud</td>
                            <td><label id="lblEstadoSolicitudAnularOR_Mac" class="txtLabel"></label></td>
                            <td>N° Factibilidad</td>
                            <td><label id="lblNumFactibilidadAnularOR_Mac" class="txtLabel"></label></td>
                            <td>Fecha Factibilidad</td>
                            <td><label id="lblFechaFactibilidadAnularOR_Mac" class="txtLabel"></label></td>
                        </tr>

                        <tr>
                            <td>N° Oficio Respuesta</td>
                            <td><label id="lblNumOficioRptaAnularOR_Mac" class="txtLabel  textUpper"></label></td>
                            <td>N° Pre-Contrato</td>
                            <td><label id="lblNumPreContratoAnularOR_Mac" class="txtLabel"></label></td>
                            <td>Fecha Oficio Rpta.</td>
                            <td><label id="lblFechaOficioRptaAnularOR_Mac" class="txtLabel textUpper"></label></td>
                        </tr>
                        <tr>
                            <td>Área Actual</td>
                            <td><label id="lblAreaActualSolicitudAnularOR_Mac" class="txtLabel  textUpper"></label></td>
                            <td>Solicitante</td>
                            <td colspan="3">
                                <label id="lblSolicitanteAnularOR_Mac" class="txtLabel textUpper"></label>
                            </td> 
                            <!--                            <td>Última autorización</td>
                                                        <td colspan="3">
                                                            <label id="lblUltimaAutorizacionAnularOR_Mac" class="txtLabel textUpper"></label>
                                                        </td>-->
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAnularOR_Mac" cols="60" rows="5" maxlength="300" class="textUpper"></textarea></td></tr>
            </table>
            <br/>
            <div>
                <button id="btnNuevoAnularOR_Mac">NUEVO</button>           
                <button id="btnAnularAnularOR_Mac">ANULAR</button>           
                <button id="btnCerrarAnularOR_Mac">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHFlujoAnularOR_Mac" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHNumOficioRptaAnularOR_Mac"/>
    <div id="dialog-confirmarAnularOR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAnularOR_Mac"></div>
</div>
<script type="text/javascript">
    $("#btnNuevoAnularOR_Mac").click(function () {
        cargaDinamicoComercial($("#txtHFlujoAnularOR_Mac").val(), 'recargar', '#divPadreAnularOR_Mac');
    });
    $(document).ready(function () {
        inicializar_mac_anularOficioRpta();
    });
</script>