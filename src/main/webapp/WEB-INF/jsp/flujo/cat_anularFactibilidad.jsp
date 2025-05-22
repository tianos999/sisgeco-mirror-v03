
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAnularFact_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR FACTIBILIDAD</p>
            <div class="tdCent h30px">
                N° SOLICITUD&nbsp;
                <input type="text" id="txtNumSolicitudAnularFact_Cat" name="txtNumSolicitudAnularFact_Cat" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" placeholder="BUSQ. AVANZ. F3" />
                &nbsp;
                <button type="button" id="btnBuscarAnularFact_Cat" name="btnBuscarAnularFact_Cat" >BUSCAR</button>
                <br/>
            </div>
            <hr/>
            <div id="mensajeAnularFact_Cat" class="mensaje">
                <span class="lbinfo">INGRESE N° SOLICITUD</span>
            </div>
            <hr/> 
            <div>
                <table class="w95" cellspacing="3" id="tablaDatosAnularFact_Cat">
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
                            <td><label id="lblNumSolicitudAnularFact_Cat" class="txtLabel"></label></td>
                            <td>Servicios</td>
                            <td><label id="lblServiciosAnularFact_Cat" class="txtLabel"></label></td>
                            <td>Fecha Solicitud</td>
                            <td><label id="lblFechaSolicitudAnularFact_Cat" class="txtLabel"></label></td>
                        </tr>
                        <tr>                       
                            <td>Estado Solictud</td>
                            <td><label id="lblEstadoSolicitudAnularFact_Cat" class="txtLabel"></label></td>
                            <td>N° Factibilidad</td>
                            <td><label id="lblNumFactibilidadAnularFact_Cat" class="txtLabel"></label></td>
                            <td>Fecha Factibilidad</td>
                            <td><label id="lblFechaFactibilidadAnularFact_Cat" class="txtLabel"></label></td>
                        </tr>

                        <tr>
                            <td>Solicitante</td>
                            <td colspan="3">
                                <label id="lblSolicitanteAnularFact_Cat" class="txtLabel  textUpper"></label>
                            </td>
                            <td>Suministro</td>
                            <td>
                                <label id="lblSuministroAnularFact_Cat" class="txtLabel textUpper"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Área Actual</td>
                            <td colspan="3">
                                <label id="lblAreaActualSolicitudAnularFact_Cat" class="txtLabel textUpper"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAnularFact_Cat" cols="60" rows="5" maxlength="300" class="textUpper"></textarea></td></tr>
            </table>            
            <br/>
            <div>
                <button id="btnNuevoAnularFact_Cat">NUEVO</button>           
                <button id="btnAnularAnularFact_Cat">ANULAR</button>           
                <button id="btnCerrarAnularFact_Cat">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHFlujoAnularFact_Cat" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmarAnularFact_Cat" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAnularFact_Cat"></div>
</div>
<script type="text/javascript">
    $("#btnNuevoAnularFact_Cat").click(function () {
        cargaDinamicoComercial($("#txtHFlujoAnularFact_Cat").val(), 'recargar', '#divPadreAnularFact_Cat');
    });
    $(document).ready(function () {
        inicializar_cat_anularFactibilidad();
    });
</script>