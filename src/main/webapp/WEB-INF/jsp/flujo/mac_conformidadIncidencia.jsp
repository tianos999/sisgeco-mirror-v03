<%-- 
    Document   : mac_conformidadIncidencia
    Created on : 2012, 09:10:17 AM
    Author     : pk
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreCI_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all"> CONFORMIDAD A INCIDENCIA</p>                    
            <br/><hr/>
            <div id="mensajeCI_Mac" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE INCIDENCIA A CONSULTAR</span></div>            
            <hr/><br/>
            <div>
                N&Uacute;MERO DE INCIDENCIA&nbsp;&nbsp;<input type="text" class="tdCent" id="txtNumIncidenciaCI_Mac" name="txtNumIncidenciaCI_Mac" maxlength="12" size="40" onkeydown=" return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                &nbsp;&nbsp;<button type="button" id="btnBuscarCI_Mac" >CONSULTAR</button>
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
                                <label class="txtLabel" id="lblDniCI_Mac"></label >&nbsp;-&nbsp;
                                <label class="txtLabel textUpper" id="lblNombreCI_Mac"></label>
                            </td>
                            <td>SUMINISTRO:</td>
                            <td><label class="txtLabel textUpper" id="lblNumSuministroCI_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>DIRECCI&Oacute;N:</td>
                            <td colspan="5"><label class="txtLabel textUpper" id="lblDireccionCI_Mac"></label></td>
                            <td>INCIDENCIA:</td>
                            <td><label class="txtLabel textUpper" id="lblNumIncidenciaCI_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>PENDIENTE:</td>
                            <td><label class="txtLabel textUpper" id="lblPendienteCI_Mac"></label></td>
                            <td class="tdDer">MODO RECLAMO:&nbsp;</td>
                            <td><label class="txtLabel textUpper" id="lblModoReclamoCI_Mac"></label></td>
                            <td class="tdDer">FECHA:&nbsp;</td>
                            <td>                        <label class="txtLabel textUpper" id="lblFechaCI_Mac"></label>                         </td>
                            <td >DIAS PLAZO:&nbsp;</td>
                            <td><label class="txtLabel textUpper" id="lblPlazoCI_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>DESCRIPCI&Oacute;N:</td>
                            <td colspan="7"><label class="txtLabel textUpper" id="lblDescripcionCI_Mac"></label></td>
                        </tr>
                        <tr>
                            <td>TIPO PROOBLEMA:</td>
                            <td colspan="7"><label class="txtLabel textUpper" id="lblTipoReclamoCI_Mac"></label></td>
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
                  <th class="w50"></th><th class="w50"></th>
                </tr>
              </thead>
              <tbody>
                    <tr>
                        <td>N° ORDEN SERVICIO&nbsp;&nbsp;</td>
                        <td><input type="text" id="txtNumOrdSerCI_Mac" class="clConformidadIncidencia tdCent" name="txtNumOrdSerCI_Mac"></td>
                    </tr>                    
                    <tr>
                        <td>(*)FECHA SOLUCIONADO&nbsp;&nbsp;</td>
                        <td><input type="text" id="txtFechaSolucionadoCI_Mac" class="clConformidadIncidencia tdCent" name="txtFechaSolucionadoCI_Mac" readonly="" size="17"></td>
                    </tr>                                        
                    <tr>
                        <td>(*)HORA SOLUCIONADO&nbsp;&nbsp;</td>                    
                        <td><input type="text" id="txtHoraSolucionadoCI_Mac" name="txtHoraSolucionadoCI_Mac" class="tdCent"></td>
                    </tr>                    
                    <tr>
                        <td>(*)DNI OPERADOR&nbsp;&nbsp;</td>
                        <td><input id="txtDniCI_Mac" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" class="clConformidadIncidencia tdCent"></td>
                    </tr>
                    <tr>
                        <td>(*)NOMBRES OPERADOR&nbsp;&nbsp;</td>
                        <td><input id="txtNombreCI_Mac" maxlength="50" class="textUpper tdCent clConformidadIncidencia" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');"></td>
                    </tr>
                    <tr>
                        <td>OBSERVACIÓN&nbsp;&nbsp;</td>
                        <td><textarea rows="3" id="txtObservacionCI_Mac" name="txtObservacionCI_Mac" class="textUpper clConformidadIncidencia" cols="50"></textarea></td>
                    </tr>
                    <tr>
                        <td>CAUSA INCUMPLIMIENTO DE PLAZO&nbsp;&nbsp;</td>                        
                        <td><textarea rows="3" id="txtCausaCI_Mac" name="txtCausaCI_Mac" class="textUpper clConformidadIncidencia" cols="50"></textarea></td>
                    </tr>
                    <tr>
                        <td>JUSTIFICACIÓN POR INCUMPLIMIENTO DE PLAZO&nbsp;&nbsp;</td>                        
                        <td><textarea rows="3" id="txtJustificacionCI_Mac" name="txtJustificacionCI_Mac" class="textUpper clConformidadIncidencia" cols="50"></textarea></td>
                    </tr>
                    <tr>
                        <td>RESPUESTA&nbsp;&nbsp;</td>
                        <td><textarea rows="3" id="txtRptCP_Cat" name="txtRptCP_Cat" class="textUpper" cols="50" disabled=""></textarea></td>
                    </tr>                    
                </tbody>
            </table>
            </div>
            <br/><br/>            
            <div>
                <button type="button" id="btnNuevoCI_Mac" >NUEVO</button>&nbsp;&nbsp;
                <button type="button" id="btnConformidadCI_Mac" hidden="">DAR CONFORMIDAD</button>&nbsp;&nbsp;
                <button type="button" id="btnNotEmaCI_Mac" hidden="">NOTIFICAR A CLIENTE POR EMAIL</button>
                <button type="button" id="btnCancelarCI_Mac" >CERRAR</button>
            </div>
<!--            <button id="btnRecargarCI_Mac" >RECARGAR</button>-->
            <input type="hidden" id="idFlujoCI_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="codAccion_Mac" name="codAccion_Mac">
        </div>
    </div>        
</div>
<div id="dialog-NuevoCI_Mac"></div>
<div id="dialog-ConformidadCI_Mac"></div>
<div id="dialog-CancelarCI_Mac"></div>
<script type="text/javascript">
    $(document).ready(function(){
//        $("#btnRecargarCI_Mac").click(function(){
//            cargaDinamicoComercial($("#idFlujoCI_Mac").val(),"recargar","#divPadreCI_Mac"); 
//        });          
        inicializar_mac_conformidadIncidencia('${fechaActual.getFecha()}');
    });
</script>