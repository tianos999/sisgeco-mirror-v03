
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAMP_VMA">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AMPLIACION DE PLAZO UND</p>
            <div class="tdCent h30px">
                N° ASIGNACION PLAZO
                <input type="text" id="txtNumAsignacionAMP_VMA" name="txtNumAsignacionAMP_VMA" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15"/>
                &nbsp;
                <button type="button" id="btnBuscarAMP_VMA" name="btnBuscarAMP_VMA" >BUSCAR</button>
            </div>
            <hr/>
            <div id="mensajeAMP_VMA" class="mensaje">
                <span class="lbinfo">INGRESE N° DE ASIGNACION PLAZO</span>
            </div>
            <hr/> 
            <div>
                <table class="w70" cellspacing="2" id="tablaDatosEcoeficienciaAMP_VMA">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w25"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>                        
                            <td>N&deg; UND :</td>
                            <td><label id="lblNumUndAMP_VMA" class="txtLabel fieldAPUND"></label></td>
                            <td>N&deg; CARTA :</td>
                            <td><label id="lblNumCartaAMP_VMA" class="txtLabel fieldAPUND"></label></td>
                        </tr>
                        <tr>                        
                            <td>Fecha notificaci&oacute;n :</td>
                            <td><label id="lblFechaNotificacionAMP_VMA" class="txtLabel fieldAPUND"></label></td>
                            <td>Fecha plazo maximo</td>
                            <td><label id="lblFechaPlazoMaximoAMP_VMA" class="txtLabel fieldAPUND"></label></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <br/>
            <table class="w70" cellspacing="2">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w20"></th>
                    </tr>
                </thead>       
                <tbody>
                    <tr>
                        <td><strong>FECHA AMPLIACI&Oacute;N(*): </strong></td>
                        <td ><input type="text" id="txtFechaAmpliacionAMP_VMA" class="w30 tdCent fieldAPUND" name="txtFechaAmpliacionAMP_VMA" readonly=""></td>
                    </tr>
                    <tr>
                        <td><strong>(*) OBSERVACI&Oacute;N </strong></td>   
                        <td><textarea id="txtObservacionAMP_VMA" cols="60" rows="1" class="textUpper fieldAPUND"></textarea></td>
                    </tr>
                <tbody>
            </table>
            <br/>
            <div>
                <button id="btnNuevoAMP_VMA" name="btnNuevoAMP_VMA">NUEVO</button>           
                <button id="btnAutorizarAMP_VMA">AMPLIAR</button>           
                <button id="btnCerrarAMP_VMA">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHFlujoAMP_VMA" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHNumAmpliacionAMP_VMA"/>
    <div id="dialog-confirmarAMP_VMA" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAMP_VMA"></div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_ampliacion_plazos_vma();
    });
</script>