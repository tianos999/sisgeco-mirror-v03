<%-- 
    Document   : cmed_envioMedidorLaboratorio
    Created on : 26/12/2013, 11:38:27 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<div id="enviarMedidorLaboratorio_EML">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ENVIAR MEDIDOR A LABORATORIO</p>

            <table width="100%" cellspacing="3" align="center">
                <tr>
                    <td></td>
                    <td align="center">
                        C&Oacute;DIGO DEL MEDIDOR
                        &nbsp;&nbsp;
                        <input type="text" id="txtCodMedidor_EML" name="txtCodMedidor_EML" onkeydown="return permiteOnkeyDown(event,'num_car');" maxlength="20" size="40"  style="text-align:center;" title="INGRESE C&Oacute;DIGO DEL MEDIDOR" />
                        &nbsp;&nbsp;
                        <button type="button" id="buscar_EML" name="buscar_EML" title="BUSCAR EL MEDIDOR">BUSCAR</button>
                    </td>
                </tr>
            </table>
            <hr><div id="mensa_EML" class="mensaje" ><span class="lbinfo">LOS CAMPOS CON (*) SON OBLIGATORIOS</span></div><hr>
            <br/>
            <div>
                <table  align="center" width="95%" cellspacing="3">
                    <tr><td colspan="7"><div align="left"><b> DATOS DEL SUMINISTRO</b></div><hr><br></td></tr>
                    <tr>
                        <td>SUMINISTRO</td>
                        <td colspan="6"><input type="text"  class="txtLabel" id="txtNumInsccripcion_EML" name="txtNumInsccripcion_EML"  disabled /></td>
                    </tr>
                    <tr class="etiquetasSuministroOcultar_EML">
                        <td>CLIENTE</td>
                        <td colspan="6"><input type="text"  class="txtLabel" id="txtNombreUsuario_EML" name="txtNombreUsuario_EML"  disabled /></td>
                    </tr>
                    <tr class="etiquetasSuministroOcultar_EML">
                        <td >DIRECCI&Oacute;N</td>
                        <td colspan="6"><input type="text"  class="txtLabel"  id="txtDirUsuario_EML" name="txtDirUsuario_EML" disabled /></td>
                    </tr>
                    <tr><td></br></td></tr>
                    <tr><td colspan="7"><div align="left"><b> DATOS DEL MEDIDOR</b></div><hr><br></td></tr>
                    <tr>
                        <td>C&Oacute;DIGO MEDIDOR </td>
                        <td colspan="6" ><input type="text" class="txtLabel"  id="txtIdMedidor_EML" name="txtIdMedidor_EML" disabled /></td></tr>                        
                    <tr>
                        <td>MARCA</td>
                        <td><input type="text"  class="txtLabel" id="txt_marca_EML" name="txt_marca_EML" disabled /></td>
                        <td></td>
                        <td>FECH. FABRICACI&Oacute;N</td>
                        <td><input type="text"  class="txtLabel" id="txt_fec_frab_EML" name="txt_fec_frab_EML" disabled  /></td>
                        <td>CAPACIDAD</td>
                        <td><input type="text"  class="txtLabel" id="txt_capacidad_EML" name="txt_capacidad_EML" disabled /></td>
                    </tr>
                    <tr>
                        <td>MODELO</td>
                        <td><input type="text"  class="txtLabel" id="txt_modelo_EML" name="txt_modelo_EML" disabled /></td>
                        <td></td>
                        <td>DI&Aacute;METRO</td>
                        <td><input type="text"  class="txtLabel" id="txt_diametro_EML" name="txt_diametro_EML" disabled /></td>
                        <td>CONDICI&Oacute;N</td>
                        <td><input type="text"  class="txtLabel" id="txt_condicion_EML" name="txt_condicion_EML" disabled /></td>
                    </tr>
                    <tr>
                        <td><br/></td>
                    </tr>
                </table>
                <div align="left"><b> DATOS DE ENVIO</b></div>
                <hr>
                <br/>
                <table  align="center" width="95%" cellspacing="3">
                    <thead>
                        <tr><th class="w20"></th><th class="w30"></th><th class="w10"></th><th class="w30"></th></tr>
                    </thead>
                    <tr>
                        <td>(*)MOTIVO</td>
                        <td>
                            <input type="text" id="txtIdMotivoCambio_EML" name="txtIdMotivoCambio_EML" class="tdCent componentes_EML " size="4" maxlength="3">
                            <input type="text" id="txtDescMotivoCambio_EML" name="txtDescMotivoCambio_EML"  class="w70" readonly>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)FECHA</td>
                        <td ><input type="text" id="fecha_EML" name="fecha_EML" maxlength="10"  class="w50 componentes_EML"/><label class="lbFracaso" for="fecha_EML"/></td>
                    </tr>
                    <tr>
                        <td>(*)HORA CITACI&Oacute;N</td>
                        <td ><input type="text" id="horaCitacion_EML" name="horaCitacion_EML" maxlength="10"  class="w50 componentes_EML textUpper" placeholder="hh:mm tt"/><label class="lbFracaso" for="horaCitacion_EML"/></td>
                    </tr>
                    <tr>
                        <td>(*)LECTURA</td>
                        <td ><input type="text" id="lectura_EML" name="lectura_EML" maxlength="6"  class="w50 componentes_EML textUpper" /><label class="lbFracaso" for="lectura_EML"/></td>
                    </tr>
                    <tr>
                        <td align="center" colspan="4">
                            <button type="button" id="btnNuevo_EML" name="btnNuevo_EML" title="NUEVO">NUEVO</button>
                            <button type="button" id="btnEnviar_EML" name="btnEnviar_EML" title="ENVIAR MEDIDOR A LABORATORIO">ENVIAR</button>
                        </td>
                    </tr>
                </table>
            </div>
            <br/>
        </div>
    </div>
    <div>
        <input id='idFlujo_EML' type="hidden" value="${flowExecutionUrl}" />
    </div>
</div>
<div id="dialog-enviarMedidorLaboratorio_EML">    
</div>
<script>
    iniciar_cmed_envioMedidorLaboratorio('${fechaActual.getFecha()}',${listaMotivoEnvioHM});
    $(document).ready(function(){
        $("#txtCodMedidor_EML").focus();
    });
</script>
