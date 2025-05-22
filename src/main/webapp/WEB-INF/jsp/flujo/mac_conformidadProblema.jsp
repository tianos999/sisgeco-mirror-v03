<%-- 
    Document   : mac_conformidadProblema
    Created on : 2012, 09:10:17 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreCP_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all"> CONFORMIDAD A PROBLEMA</p>                    
            <br/><hr/>
            <div id="mensajeCP_Mac" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE PROBLEMA A CONSULTAR</span></div>            
            <hr/><br/>
            <div>
                N&Uacute;MERO DE PROBLEMA&nbsp;&nbsp;<input type="text" class="tdCent" id="txtNumProblemaCP_Mac" name="txtNumProblemaCP_Mac" maxlength="12" size="40" onkeydown=" return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                &nbsp;&nbsp;<button type="button" id="btnBuscarCP_Mac" >CONSULTAR</button>
            </div>
            <br/>            
            <div style="width: 97%">
                <table class="w100" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w10"></th><th class="w10"></th><th class="w15"></th><th class="w15"></th><th class="w10"></th><th class="w20"></th><th class="w10"></th><th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>SOLICITANTE:</td>
                            <td colspan="5">
                                <label class="txtLabel" id="lblDniCP_Mac"></label >&nbsp;-&nbsp;
                                <label class="txtLabel textUpper" id="lblNombreCP_Mac"></label>
                            </td>
                            <td>SUMINISTRO:</td>
                            <td><label class="txtLabel textUpper" id="lblNumSuministroCP_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>DIRECCI&Oacute;N:</td>
                            <td colspan="5"><label class="txtLabel textUpper" id="lblDireccionCP_Mac"></label></td>
                            <td>PROBLEMA:</td>
                            <td><label class="txtLabel textUpper" id="lblNumProblemaCP_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>PENDIENTE:</td>
                            <td><label class="txtLabel textUpper" id="lblPendienteCP_Mac"></label></td>
                            <td class="tdDer">MODO RECLAMO:&nbsp;</td>
                            <td><label class="txtLabel textUpper" id="lblModoReclamoCP_Mac"></label></td>
                            <td class="tdDer">FECHA:&nbsp;</td>
                            <td><label class="txtLabel textUpper" id="lblFechaCP_Mac"></label>                         </td>
                            <td >DIAS PLAZO:&nbsp;</td>
                            <td><label class="txtLabel textUpper" id="lblPlazoCP_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>DESCRIPCI&Oacute;N:</td>
                            <td colspan="7"><label class="txtLabel textUpper" id="lblDescripcionCP_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>TIPO PROOBLEMA:</td>
                            <td colspan="7"><label class="txtLabel textUpper" id="lblTipoReclamoCP_Mac"></label></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <hr>
            <br/>
            <div class="w60">
                <table>
                    <thead>
                        <tr>
                            <th class="w50"></th><th class="w50"></th><th class="w5"></th><th class="w50"></th><th class="w50"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>N° ORDEN SERVICIO&nbsp;&nbsp;</td>
                            <td><input type="text" id="txtNumOrdSerCP_Mac" class="clConformidadProblema tdCent" name="txtNumOrdSerCP_Mac"></td>
                        </tr> 
                        <tr>
                            <td>(*)FECHA SOLUCIONADO&nbsp;&nbsp;</td>
                            <td><input type="text" id="txtFechaSolucionadoCP_Mac" class="clConformidadProblema tdCent" name="txtFechaSolucionadoCP_Mac" readonly="" size="17" ></td>
                            <td></td>
                            <td>(*)HORA SOLUCIONADO&nbsp;&nbsp;</td>                    
                            <td><input type="text" id="txtHoraSolucionadoCP_Mac" name="txtHoraSolucionadoCP_Mac" class="tdCent"></td>
                        <tr/>
                        <tr>
                            <td>(*)DNI OPERADOR&nbsp;&nbsp;</td>
                            <td><input id="txtDniCP_Mac" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" class="clConformidadProblema tdCent"></td>
                            <td></td>
                            <td>(*)NOMBRES OPERADOR&nbsp;&nbsp;</td>
                            <td><input id="txtNombreCP_Mac" maxlength="50" class="textUpper tdCent clConformidadProblema"></td>
                        </tr>
                        <tr>
                            <td><label class="clHidrojet">(*)PLACA DE HIDROJET</label></td>
                            <td><input id="txtPlacaHidrojetCP_Mac" maxlength="10" class="textUpper tdCent clHidrojet"></td>
                            <td></td>
                            <td><label class="clHidrojet">(*)METRAJE (ML)</label></td>
                            <td><input id="txtMetrajeCP_Mac" class="textUpper clHidrojet" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                        </tr>
                        <tr >
                            <td><label class ="clHidrojet">(*)TIPO CONDUCTO</label></td>
                            <td>
                                <input type="text" id="txtIdTipoConductoAlcantarilladoCP_Mac" name="txtIdTipoConductoAlcantarilladoCP_Mac"  size="1" class="tdCent clHidrojet"  maxlength=""/>
                                <input type="text" id="txtDescTipoConductoAlcantarilladoCP_Mac" name="txtDescTipoConductoAlcantarilladoCP_Mac" disabled size = "13" maxlength="" class="clHidrojet" readonly/>
                            </td>
                            <td></td>
                            <td><label class="clHidrojet">(*)DI&Aacute;METRO RED</label></td>
                            <td>
                                <input type="text" id="txtIdDiametroCodesaCP_Mac" name="txtIdDiametroCodesaCP_Mac" size="1" class="tdCent clHidrojet"  maxlength=""/>
                                <input type="text" id="txtDescDiametroCodesaCP_Mac" name="txtDescDiametroCodesaCP_Mac" disabled size = "12" maxlength="" class="clHidrojet" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td><label class="clHidrojet">(*)NÚMERO DE BUZONES</label></td>
                            <td><input id="txtNumBuzonesCP_Mac" class="textUpper tdCent clHidrojet" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                        </tr>
                        <tr>
                            <td> <label class ="clHidrojet">(*)MATERIAL DE RED</label></td>
                            <td  colspan="4"><textarea rows="3" id="txtMaterialCP_Mac" name="txtMaterialCP_Mac" class="textUpper clHidrojet" cols="60"></textarea></td>
                        </tr>
                        <tr >
                            <td>OBSERVACIÓN&nbsp;&nbsp;</td>
                            <td  colspan="4"><textarea rows="3" id="txtObservacionCP_Mac" name="txtObservacionCP_Mac" class="textUpper clConformidadProblema" cols="60"></textarea></td>
                        </tr>
                        <tr>
                            <td>CAUSA INCUMPLIMIENTO DE PLAZO&nbsp;&nbsp;</td>                        
                            <td  colspan="4"><textarea rows="3" id="txtCausaCP_Mac" name="txtCausaCP_Mac" class="textUpper clConformidadProblema" cols="60"></textarea></td>
                        </tr>
                        <tr>
                            <td>JUSTIFICACIÓN POR INCUMPLIMIENTO DE PLAZO&nbsp;&nbsp;</td>                        
                            <td  colspan="4"><textarea rows="3" id="txtJustificacionCP_Mac" name="txtJustificacionCP_Mac" class="textUpper clConformidadProblema" cols="60"></textarea></td>
                        </tr>
                        <tr>
                            <td>RESPUESTA&nbsp;&nbsp;</td>
                            <td  colspan="4"><textarea rows="3" id="txtRptCP_Cat" name="txtRptCP_Cat" class="textUpper" cols="60" disabled=""></textarea></td>
                        </tr>                    
                    </tbody>
                </table>
            </div>
            <br/><br/>            
            <div>
                <button type="button" id="btnNuevoCP_Mac" >NUEVO</button>&nbsp;&nbsp;
                <button type="button" id="btnConformidadCP_Mac" hidden="">DAR CONFORMIDAD</button>&nbsp;&nbsp;
                <button type="button" id="btnNotEmaCP_Mac" hidden="">NOTIFICAR A CLIENTE POR EMAIL</button>
                <button type="button" id="btnCancelarCP_Mac" >CERRAR</button>
            </div>
            <!--            <button id="btnRecargarCP_Mac" >RECARGAR</button>-->
            <input type="hidden" id="idFlujoCP_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="codAccion_Mac" name="codAccion_Mac">
            <input type="hidden" id="idTipoProblemaReclamo" name="idTipoProblemaReclamo">

        </div>
    </div>        
</div>
<div id="dialog-NuevoCP_Mac"></div>
<div id="dialog-ConformidadCP_Mac"></div>
<div id="dialog-CancelarCP_Mac"></div>
<script type="text/javascript">
    $(document).ready(function () {
//        $("#btnRecargarCP_Mac").click(function(){
//            cargaDinamicoComercial($("#idFlujoCP_Mac").val(),"recargar","#divPadreCP_Mac"); 
//        });   
        inicializar_mac_conformidadProblema('${fechaActual.getFecha()}',${listaDiametroCondesa},${listaTipoConductoAlcantarillado});
    });
</script>