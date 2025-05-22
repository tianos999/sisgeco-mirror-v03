
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAnularSS_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR SUMINISTRO SUBSIDIADO</p>
            <div class="tdCent h30px">
                N° SUMINISTRO;
                <input type="text" id="txtNumInscripcionAnularSS_Cat" name="txtNumInscripcionAnularSS_Cat" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" />
                &nbsp;
                <button type="button" id="btnBuscarAnularSS_Cat" name="btnBuscarAnularSS_Cat" >BUSCAR</button>
                <br/>
            </div>
            <hr/>
            <div id="mensajeAnularSS_Cat" class="mensaje">
                <span class="lbinfo">INGRESE N° SUMINISTRO</span>
            </div>
            <hr/> 
            <div>
                <table class="w75" cellspacing="3" id="tablaDatosAnularSS_Cat">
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
                            <td>N° Subsidio</td>
                            <td><label id="lblNumSubsidioAnularSS_Cat" class="txtLabel"></label></td>
                            <td>Fecha Subsidio</td>
                            <td><label id="lblFechaSubsidioSS_Catt" class="txtLabel"></label></td>
                            <td>Suministro</td>
                            <td><label id="lblNumInscripcionSS_Catt" class="txtLabel"></label></td>
                        </tr>

                        <tr>
                            <td>Titular</td>
                            <td colspan="3">
                                <label id="lblTitularAnularSS_Cat" class="txtLabel  textUpper"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Direccion Predio</td>
                            <td colspan="3">
                                <label id="lblDireccionPredioAnularSS_Cat" class="txtLabel textUpper"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAnularSS_Cat" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table>            
            <br/>
            <div>
                <button id="btnNuevoAnularSS_Cat">NUEVO</button>           
                <button id="btnAnularAnularSS_Cat">ANULAR</button>           
                <button id="btnCerrarAnularSS_Cat">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHFlujoAnularSS_Cat" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHFechaRegistroAnularSS_Cat"/>
    <div id="dialog-confirmarAnularSS_Cat" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAnularSS_Cat"></div>
</div>
<script type="text/javascript">
    $("#btnNuevoAnularSS_Cat").click(function () {
        cargaDinamicoComercial($("#txtHFlujoAnularSS_Cat").val(), 'recargar', '#divPadreAnularSS_Cat');
    });
    $(document).ready(function () {
        inicializar_cat_anularSuministroSubsidiado();
    });
</script>