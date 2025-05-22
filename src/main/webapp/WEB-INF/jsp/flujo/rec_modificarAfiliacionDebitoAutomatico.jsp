<%-- 
    Document   : rec_modificarAfiliacionDebitoAutomatico
    Created on : 18/09/2020, 12:40:57 PM
    Author     : LuisGabriel
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divModificarAfiliacionDebitoAutomaticoMADA_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MODIFICAR AFILIACI&Oacute;N D&Eacute;BITO AUTOM&Aacute;TICO</p>
            <div class="tdCent w80">
                <label for="txtSuministroMADA_Rec">N&deg; SUMINISTRO</label>&ensp;&ensp;
                <input type="text" id="txtSuministroMADA_Rec" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent w25" name="txtSuministroMADA_Rec" />&ensp;&ensp;
                <button type="button" id="btnBuscarAfiliacionMADA_Rec" name="btnBuscarAfiliacionMADA_Rec" title="BUSCAR AFILIACIÓN DÉBITO AUTOMÁTICO">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeMADA_Rec" class="mensaje">
                <span class="lbinfo">INGRESE EL N&deg; DE SUMINISTRO</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosAfiliacionMADA_Rec">
                <table class="w80" cellspacing="2">
                    <thead>
                        <tr>
                            <th class="w25"></th>
                            <th class="w25"></th>
                            <th class="w25"></th>
                            <th class="w25"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="txtNumInscripcionMADA_Rec">N&deg; SUMINISTRO</label></td>
                            <td><input type="text" id="txtNumInscripcionMADA_Rec" class="txtLabel lblBold datosAfiliacionMADA_Rec" name="txtNumInscripcionMADA_Rec" disabled/></td>
                            <td><label for="txtDiaPagoMADA_Rec">D&Iacute;A DE D&Eacute;BITO</label></td>
                            <td><input type="text" id="txtDiaPagoMADA_Rec" class="txtLabel lblBold datosAfiliacionMADA_Rec" name="txtDiaPagoMADA_Rec" disabled onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="2"/></td>
                        </tr>
                        <tr>
                            <td><label for="txtTarjetaAfiliadaMADA_Rec">TARJETA AFILIADA</label></td>
                            <td><input type="text" id="txtTarjetaAfiliadaMADA_Rec" class="txtLabel datosAfiliacionMADA_Rec" name="txtTarjetaAfiliadaMADA_Rec" disabled/></td>
                            <td><label for="txtMontoMaximoMADA_Rec">MONTO M&Aacute;XIMO (S/) </label></td>
                            <td><input type="text" id="txtMontoMaximoMADA_Rec" class="txtLabel lblBold datosAfiliacionMADA_Rec" name="txtMontoMaximoMADA_Rec" disabled onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="6"/></td>
                        </tr>
                        <tr>
                            <td><label for="txtClienteMADA_Rec">CLIENTE</label></td>
                            <td colspan="3"><input type="text" id="txtClienteMADA_Rec" class="txtLabel datosAfiliacionMADA_Rec" name="txtClienteMADA_Rec" disabled/></td>                            
                        </tr>                        
                        <tr>
                            <td><label for="txtVencimientoTarjetaMADA_Rec">MES/A&Ntilde;O VENCIMIENTO</label></td>
                            <td><input type="text" id="txtVencimientoTarjetaMADA_Rec" class="txtLabel datosAfiliacionMADA_Rec" name="txtVencimientoTarjetaMADA_Rec" disabled/></td>                            
                            <td><label for="txtFechaAfiliacionMADA_Rec">FECHA AFILIACI&Oacute;N</label></td>
                            <td colspan="3"><input type="text" id="txtFechaAfiliacionMADA_Rec" class="txtLabel datosAfiliacionMADA_Rec" name="txtFechaAfiliacionMADA_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtCelularMADA_Rec">CELULAR</label></td>
                            <td><input type="text" id="txtCelularMADA_Rec" class="txtLabel lblBold datosAfiliacionMADA_Rec" name="txtCelularMADA_Rec" disabled onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="9" /></td>                            
                            <td><label for="txtCorreoMADA_Rec">CORREO ELECTR&Oacute;NICO</label></td>
                            <td colspan="3"><input type="text" id="txtCorreoMADA_Rec" class="txtLabel lblBold datosAfiliacionMADA_Rec" name="txtCorreoMADA_Rec" disabled/></td>
                        </tr>
                        <tr><td colspan="4">&ensp;</td></tr>
                        <tr>
                            <td colspan="4">
                                <input type="checkbox" id="chkDesafiliarMADA_Rec" name="chkDesafiliarMADA_Rec" />
                                <label for="chkDesafiliarMADA_Rec">DESAFILIAR DE D&Eacute;BITO AUTOM&Aacute;TICO</label>
                            </td>
                        </tr>
                        <tr><td colspan="4">&ensp;</td></tr>
                        <tr id="tdMotivoDesafiliacionMADA_Rec">
                            <td>(*) DESCRIPCI&Oacute;N DESAFILIACI&Oacute;N <br>(Será enviado por correo electrónico al cliente)</td>
                            <td colspan="3"><textarea id="txtDescripcionDesafiliacionMADA_Rec" cols="60" rows="2" maxlength="1024" class="textUpper"></textarea></td>
                        </tr>
                    </tbody>
                </table>
            </div>           
            <br/>
            <div>
                <button id="btnGuardarMADA_Rec">GUARDAR</button>           
                <button id="btnCerrarMADA_Rec">CERRAR</button>           
            </div>
        </div>
    </div>
    <input type="hidden" id="txtHNumAfiliacionMADA_Rec" name="txtHNumAfiliacionMADA_Rec"/>
    <input type="hidden" id="txtHDiaPagoMADA_Rec" name="txtHDiaPagoMADA_Rec"/>
    <input type="hidden" id="txtHMontoMaximoMADA_Rec" name="txtHMontoMaximoMADA_Rec"/>
    <input type="hidden" id="txtHCelularMADA_Rec" name="txtHCelularMADA_Rec"/>
    <input type="hidden" id="txtHCorreoMADA_Rec" name="txtHCorreoMADA_Rec"/>
    <input type="hidden" id="txtHFlujoMADA_Rec" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmarMADA_Rec" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarMADA_Rec"></div>
</div>

<script>
    $().ready(function () {
        iniciar_rec_modificarAfiliacionDebitoAutomatico();
    });
</script>
