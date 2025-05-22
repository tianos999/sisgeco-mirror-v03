<%-- 
    Document   : mac_autorizarVentaAguaCredito
    Created on : Feb 18, 2014, 10:12:19 AM
    Author     : christian
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divPadreAVAC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR VENTA DE AGUA AL CR&Eacute;DITO</p>
            <div class="tdCent h30px">
                <label for="txtNumInscripAVAC_Mac">SUMINISTRO</label>
                <input  type="text" id="txtNumInscripAVAC_Mac" name="txtNumInscripAVAC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="40" class="tdCent" maxlength="15" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button  type="button" id="btnBuscarAVAC_Mac" name="btnBuscarAVAC_Mac" >BUSCAR</button>
            </div>
            <hr/>
            <div id="mensajeAVAC_Mac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr/> 
            <div>
                <table class="w75 tdCent" cellspacing="3">
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w30"></th>
                            <th class="w20"></th>
                            <th class="w30"></th>
                        </tr>
                    </thead>
                    <tr>
                        <td class="tdIzq">SUMINISTRO</td>
                        <td class="tdIzq" colspan="3"><input type="text" id="txtNumInscripcionAVAC_Mac" name="txtNumInscripcionAVAC_Mac" class="tdIzq txtLabel" disabled/></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">NOMBRE TITULAR</td>
                        <td class="tdIzq" colspan="3"><input type="text" id="txtTitularSuministroAVAC_Mac" name="txtTitularSuministroAVAC_Mac" class="tdIzq txtLabel" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">TIPO SUMINISTRO</td>
                        <td class="tdIzq"><input type="text" id="txtTipoSuministroAVAC_Mac" name="txtTipoSuministroAVAC_Mac" class="tdIzq txtLabel" disabled /></td>
                        <td class="tdIzq">TIPO SERVICIO</td>
                        <td class="tdIzq"><input type="text" id="txtTipoServicioAVAC_Mac" name="txtTipoServicioAVAC_Mac" class="tdIzq txtLabel" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">DIRECCI&Oacute;N</td>
                        <td class="tdIzq" colspan="3"><input type="text" id="txtDireccionPredioAVAC_Mac" name="txtDireccionPredioAVAC_Mac" class="tdIzq txtLabel" disabled /></td>
                    </tr>
                </table>                
            </div>
            <br/>
            <div>
                <table class="w75 tdCent" cellspacing="3">
                    <thead>
                        <tr>
                            <th class="w100"></th>
                        </tr>
                    </thead>                    
                    <tr>
                        <td class="tdCent">
                            <input type="checkbox" id="chkAutorizarCreditoVentaAgua" name="chkAutorizarCreditoVentaAgua" disabled/>
                            <label for="chkAutorizarCreditoVentaAgua">AUTORIZAR CR&Eacute;DITO</label>
                       &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                            M<sup>3</sup> M&Iacute;NIMO
                            &nbsp;
                            <input type="text" size="10" id="txtVolMinAVAC_Mac" disabled="" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="8" placeholder=""/>
                            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                            M<sup>3</sup> M&Aacute;XIMO
                            &nbsp;
                            <input type="text" size="10" id="txtVolMaxAVAC_Mac" disabled="" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="8" placeholder=""/>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdCent h15px">
                            <label id="lblMensajeAVAC_Mac" ></label>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdIzq">
                            <label for="txtObservacionesAVAC_Mac">OBSERVACIONES:</label>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdIzq">
                            <textarea id="txtObservacionesAVAC_Mac" class="w100" rows="3" title="SE&Ntilde;ALE LAS OBSERVACIONES DE NO AUTORIZAR LA VENTA DE AGUA AL CR&Eacute;DITO" disabled ></textarea>
                        </td>
                    </tr>
                </table>                
            </div>
            <br/>            
            <div>
                <button id="btnNuevoAVAC_Mac">NUEVO</button>           
                <button id="btnAceptaAVAC_Mac">GUARDAR</button>           
                <button id="btnCerrarAVAC_Mac">CERRAR</button>           
            </div>
        </div>
    </div>
    <input type="hidden" id="txtHFlujoAVAC_Mac" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmaAVAC_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-CancelarAVAC_Mac"></div>
</div>
<script type="text/javascript">
    $("#btnNuevoAVAC_Mac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoAVAC_Mac").val(), 'recargar', '#divPadreAVAC_Mac');
    });
    $().ready(function(){            
        inicializar_mac_autorizarVentaAguaCredito();
    });
</script>