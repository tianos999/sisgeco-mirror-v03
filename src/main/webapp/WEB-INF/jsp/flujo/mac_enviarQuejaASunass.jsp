<%-- 
    Document   : mac_registrarQueja
    Created on : 14/11/2020, 2:34:58 PM
    Author     : EYLER CRUZ
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divEnviarQuejaASunassEQS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ENVIAR QUEJA A SUNASS</p>
            <div>
                <div class="tdCent h30px">N&deg; QUEJA;
                    <input type="text" id="txtNumQuejaBuscarEQS_Mac" name="txtNumQuejaBuscarEQS_Mac" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="10" size="40" class="tdCent" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                    <button type="button" id="btnBuscarEQS_Mac" name="btnBuscarEQS_Mac">BUSCAR</button>
                </div>
                <hr/><div id="mensajeEQS_Mac" class="mensaje "><span class="lbinfo">Ingrese n&uacute;mero de Queja</span></div><hr/>
                <table class="w85" align="center"  id="divDataEQS_Mac">
                    <thead>
                        <tr><th class="w25"></th><th class="w30"></th> <th class="w20"></th><th class="w25"></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left">N&deg; QUEJA</td>
                            <td><input tabindex="1" type="text" id="txtNumQuejaEQS_Mac" name="txtNumQuejaEQS_Mac"  class="txtLabel"  disabled /></td>  
                            <td align="left" id="txtNumRecPro">N&deg; RECLAMO</td>
                            <td><input tabindex="1" type="text" id="txtNumReclamoProblemaEQS_Mac" name="txtNumReclamoProblemaEQS_Mac"   class="txtLabel"  disabled /></td>                              
                        </tr>
                        <tr>
                            <td align="left">SUMINISTRO</td>
                            <td><input tabindex="1" type="text" id="txtNumInscripcionEQS_Mac" name="txtNumInscripcionEQS_Mac"   class="txtLabel"  disabled /></td>  
                        </tr>
                        <tr>
                            <td align="left">CLIENTE </td>
                            <td colspan="3"><input type="text" id="nomClienteEQS_Mac" name="nomClienteEQS_Mac" align="left" class="txtLabel"  disabled /></td>
                        </tr>
                        <tr>
                            <td align="left" >DIRECCI&Oacute;N DEL CLIENTE </td>
                            <td colspan="3"><input type="text" id="direccionClienteEQS_Mac" name="direccionClienteEQS_Mac" align="left" class="txtLabel"  disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">FUNDAMENTO QUEJA</td>
                            <td ><input type="text"  id="argumentoEQS_Mac" name="argumentoEQS_Mac"  class="txtLabel" disabled /></td>                                                        
                        </tr>
                        <tr>
                            <td align="left" id="txtDesRecPro">DESCRIPCI&Oacute;N DEL RECLAMO </td>
                            <td colspan="3"><input type="text" id="desReclamoProblemaEQS_Mac" name="desReclamoProblemaEQS_Mac" class="txtLabel"  disabled /></td>
                        </tr>
                        <tr>
                            <td>
                                <div class="w45 inLine">
                                    <label>FECHA DE ENVIO</label>   
                                </div>                                                            
                            </td>
                            <td>
                                <div class="w55 inLine">
                                        <input type="Text" id="txt_fechaEnvioEQS_Mac" size="23"   class="tdCent" name="txt_fechaEnvioEQS_Mac" placeholder="dd/mm/yyyy"/>
                                </div>
                            </td>
                        </tr>
                    </tbody>
                </table>
                <div><p></p>
                    <button type="button" id="btnEnviarQuejaASunassEQS_Mac" name="btnEnviarQuejaASunassEQS_Mac">ENVIAR</button>
                    <p></p>
                </div>

            </div>
        </div>
    </div>
</div>
<input type="hidden" id="hddIdAreaEQS_Mac" name="hddIdAreaEQS_Mac" value=${idArea} />
<div id="dialog-EnviarQuejaASunassEQS_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<script type="text/javascript">
    inicializar_mac_enviarQuejaASunass('${fechaActual.getFecha()}');
    $(document).ready(function () {
        $("#txtNumQuejaBuscarEQS_Mac").focus();
        adcoui("#btnEnviarQuejaASunassEQS_Mac", false);
    });
</script>