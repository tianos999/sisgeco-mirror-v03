<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<!DOCTYPE html>
<div id="divPadreRegistrarAccionIncidenciaAIR_MAC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR ACCI&OacuteN DE INCIDENCIA</p>
            <div class="tdCent h30px">
                <label for="txtNumIncidenciaBuscarAIR_Mac"> N&Uacute;MERO DE INCIDENCIA &nbsp;</label>
                <input type="text" id="txtNumIncidenciaBuscarAIR_Mac" name="txtNumIncidenciaBuscarAIR_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="8" size="40" placeholder="N&Uacute;MERO DE INCIDENCIA"/>
                <button type="button" tabindex="2" id="btnBuscarIncidenciaAIR_Mac" name="btnBuscarIncidenciaAIR_Mac">Buscar</button>                    
            </div>
            <hr><div id="mensajeAIR_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE INCIDENCIA</span></div><hr>
            <table class="w90" align="center"  id="divDataAIR_Mac">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tbody>
                    <tr><td align="left">N&ordm; incidencia</td>
                        <td><input tabindex="1" type="text" id="txtNumIncidenciaAIR_Mac" name="txtNumIncidenciaAIR_Mac"  style="font-weight: bold" class="txtLabel"  /></td>                             
                    </tr>
                    <tr>
                        <td align="left">Descripci&oacute;n incidencia</td>
                        <td colspan="3"><input type="text" id="desIncidenciaAIR_Mac" name="desIncidenciaAIR_Mac" class="txtLabel"  /></td>
                    </tr>
                </tbody>
            </table>
            <table width="70%" align="center" style="padding-top: 20px">

                <thead>
                    <tr>
                        <th width="40%"></th>
                        <th width="10%"></th>
                        <th width="30%"></th>
                    </tr>	 
                </thead>
                <tbody> 
                    <tr>
                        <td  align="left" class="tdMid" >(*)ACCI&OacuteN REALIZADA: </td>
                        <td colspan="2"><textarea tabindex="3" id="txtAccionRealizadaAIR_Mac" rows="3" cols="53" name="txtAccionRealizadaAIR_Mac" class="textUpper" onkeypress="return permite(event, 'num_car');" ></textarea>
                        </td>
                    </tr>
                    <tr><td align="left" >(*)FECHA DE ACCI&OacuteN REALIZADA: </td>
                        <td colspan="2"><input tabindex="4" type="text" id="txtfechaAccionRealizadaAIR_Mac" style="width:98%" name="txtfechaAccionRealizadaAIR_Mac" style="font-weight: bold" readonly  /></td>  
                    </tr>    
                    <tr>
                        <td align="left"></td>
                        <td colspan="2"><input type="checkbox" id="chkIncidenciaSolucionadaAIR_MAC" name="chkIncidenciaSolucionadaAIR_MAC" value="0" /><label for="chkIncidenciaSolucionadaAIR_MAC"> INCIDENCIA SOLUCIONADA</label></td>
                    </tr>
                    <tr><td><p></p></td></tr>
                    <tr>
                        <td align="center" colspan="3">
                            <button type="button" id="btnNuevoAccionIncidenciaAIR_Mac" name="btnNuevoAccionIncidenciaAIR_Mac" tabindex="7">NUEVO</button>
                            <button type="button" id="btnRegistrarAccionIncidenciaAIR_Mac" name="btnRegistrarAccionIncidenciaAIR_Mac" tabindex="8">Registrar Acci&oacuten</button></td>
                <input type="hidden" id="idFlujoAccionIncidencia_Mac" name="idFlujoAccionIncidencia_Mac" value="${flowExecutionUrl}" />  
                </tr>
                </tbody>
            </table>
        </div>
    </div>
    <div id="dialog-RegistrarAccionIncidenciaAIR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-NuevoAccionIncidenciaAIR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>   
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_Mac_registrarAccionIncidencia('${fechaActual.getFecha()}');
    });
</script>
