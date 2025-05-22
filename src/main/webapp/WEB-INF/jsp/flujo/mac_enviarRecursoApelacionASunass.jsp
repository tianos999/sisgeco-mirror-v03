<%-- 
    Document   : mac_enviarRecursoApelacionASunass
    Created on : Dec 16, 2013, 4:55:29 PM
    Author     : christian
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divEnviarApelacionASunassEAS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ENVIAR EXPEDIENTE DE RECURSO DE APELACI&Oacute;N A SUNASS</p>
            <div>
                <div class="tdCent h30px">N&deg; APELACI&Oacute;N &nbsp;
                    <input type="text" id="txtNumApelacionBuscarEAS_Mac" name="txtNumApelacionBuscarEAS_Mac" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="10" size="40" class="tdCent" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                    <button type="button" id="btnBuscarEAS_Mac" name="btnBuscarEAS_Mac">BUSCAR</button>
                </div>
                <hr/><div id="mensajeEAS_Mac" class="mensaje "><span class="lbinfo">Ingrese n&uacute;mero de Apelaci&oacute;n</span></div><hr/>
                <table class="w85" align="center"  id="divDataEAS_Mac">
                    <thead>
                        <tr><th class="w25"></th><th class="w30"></th> <th class="w20"></th><th class="w25"></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left">N&deg; APELACI&Oacute;N</td>
                            <td><input tabindex="1" type="text" id="txtNumApelacionEAS_Mac" name="txtNumApelacionEAS_Mac"  style="font-weight: bold" class="txtLabel"  disabled /></td>  
                            <td align="left">N&deg; RECLAMO</td>
                            <td><input tabindex="1" type="text" id="txtNumReclamoEAS_Mac" name="txtNumReclamoEAS_Mac"  style="font-weight: bold" class="txtLabel"  disabled /></td>                              
                        </tr>
                        <tr>
                            <td align="left">SUMINISTRO</td>
                            <td><input tabindex="1" type="text" id="txtNumInscripcionEAS_Mac" name="txtNumInscripcionEAS_Mac"  style="font-weight: bold" class="txtLabel"  disabled /></td>  
                            <td align="left">COD. CATASTRAL</td>
                            <td><input type="text"  id="codCatastralEAS_Mac" name="codCatastralEAS_Mac"  class="txtLabel" disabled /></td>                                                        
                        </tr>
                        <tr>
                            <td align="left">DESCRIPCI&Oacute;N DEL RECLAMO </td>
                            <td colspan="3"><input type="text" id="desApelacionEAS_Mac" name="desApelacionEAS_Mac" class="txtLabel"  disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">CLIENTE </td>
                            <td colspan="3"><input type="text" id="nomClienteEAS_Mac" name="nomClienteEAS_Mac" align="left" class="txtLabel"  disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">DIRECCI&Oacute;N DEL PREDIO </td>
                            <td colspan="3"><input type="text" id="direccionEAS_Mac" name="direccionEAS_Mac" align="left" class="txtLabel"  disabled /></td>
                        </tr>
                    </tbody>
                </table>
                <br>
                <table>
                    <tr>
                        <td align="left">FECHA DE ENVIO </td>
                        <td>
                            <input type="text" id="txtFechaEAS_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car');" disabled class="tdCent"/>
                        </td>
                    </tr>
                </table>
                <br>
                <div><p></p>
                    <button type="button" id="btnEnviarApelacionASunassEAS_Mac" name="btnEnviarApelacionASunassEAS_Mac">ENVIAR</button>
                    <p></p>
                </div>
            </div>
        </div>
    </div>
</div>
<input type="hidden" id="hddIdAreaEAS_Mac" name="hddIdAreaEAS_Mac" value="${idArea}" />
<div id="dialog-EnviarApelacionASunassEAS_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<script type="text/javascript">
    inicializar_mac_enviarRecursoApelacionASunass();    
    $(document).ready(function() {
        $("#txtNumApelacionBuscarEAS_Mac").focus();
        adcoui("#btnEnviarApelacionASunassEAS_Mac",false);
    });
</script>