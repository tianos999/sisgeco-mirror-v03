
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAAF_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR ANULACIÓN DE FACTIBILIDAD</p>
            <div class="tdCent h30px">
                N° SOLICITUD&nbsp;
                <input type="text" id="txtNumSolicitudAAF_Cat" name="txtNumSolicitudAAF_Cat" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" placeholder="BUSQ. AVANZ. F3" />
                &nbsp;
                <button type="button" id="btnBuscarAAF_Cat" name="btnBuscarAAF_Cat" >BUSCAR</button>
                <br/>
            </div>
            <hr/>
            <div id="mensajeAAF_Cat" class="mensaje">
                <span class="lbinfo">INGRESE N° SOLICITUD</span>
            </div>
            <hr/> 
            <div>
                <table class="w95" cellspacing="3" id="tablaDatosAAF_Cat">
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
                            <td><label id="lblNumSolicitudAAF_Cat" class="txtLabel"></label></td>
                            <td>Servicios</td>
                            <td><label id="lblServiciosAAF_Cat" class="txtLabel"></label></td>
                            <td>Fecha Solicitud</td>
                            <td><label id="lblFechaSolicitudAAF_Cat" class="txtLabel"></label></td>
                        </tr>
                        <tr>                       
                            <td>Estado Solictud</td>
                            <td><label id="lblEstadoSolicitudAAF_Cat" class="txtLabel"></label></td>
                            <td>N° Factibilidad</td>
                            <td><label id="lblNumFactibilidadAAF_Cat" class="txtLabel"></label></td>
                            <td>Fecha Factibilidad</td>
                            <td><label id="lblFechaFactibilidadAAF_Cat" class="txtLabel"></label></td>
                        </tr>

                        <tr>
                            <td>Solicitante</td>
                            <td colspan="3">
                                <label id="lblSolicitanteAAF_Cat" class="txtLabel  textUpper"></label>
                            </td>
                            <td>Suministro</td>
                            <td>
                                <label id="lblSuministroAAF_Cat" class="txtLabel textUpper"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Área Actual</td>
                            <td colspan="3">
                                <label id="lblAreaActualSolicitudAAF_Cat" class="txtLabel textUpper"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAAF_Cat" cols="60" rows="5" maxlength="300" class="textUpper"></textarea></td></tr>
            </table>            
            <br/>
            <div>
                <button id="btnNuevoAAF_Cat">NUEVO</button>           
                <button id="btnAutorizarAAF_Cat">AUTORIZAR</button>           
                <button id="btnCerrarAAF_Cat">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHFlujoAAF_Cat" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmarAAF_Cat" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAAF_Cat"></div>
</div>
<script type="text/javascript">
    $("#btnNuevoAAF_Cat").click(function () {
        cargaDinamicoComercial($("#txtHFlujoAAF_Cat").val(), 'recargar', '#divPadreAAF_Cat');
    });
    $(document).ready(function () {
        inicializar_cat_autorizarAnulacionFactibilidad();
    });
</script>