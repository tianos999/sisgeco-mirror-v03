<%-- 
    Document   : fac_desafiliarReciboDigital
    Created on : 26/08/2024, 11:10:09 AM
    Author     : jacos
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreDesafiReciDigital_FAC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DESAFILIAR AL RECIBO DIGITAL</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionDesafiReciDigital_FAC" name="txtNumInscripcionDesafiReciDigital_FAC" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarDesafiReciDigital_FAC" name="btnBuscarDesafiReciDigital_FAC" title="BUSQUE SUMINISTRO">BUSCAR</button>
                <button type="button" id="btnBuscarAvanzadaDesafiReciDigital_FAC" name="btnBuscarAvanzadaDesafiReciDigital_FAC" title="BUSQ. AVANZ.">BUSQ. AVANZ.</button>
            </div>
            <hr>
            <div id="mensajeDesafiReciDigital_FAC" class="mensaje ">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr>
            <br/>
            <br/>
            <div id="divDatosDesafiReciDigital_FAC">
                <table width="90%" align="center">
                    <thead>
                        <tr>
                            <th class="w15"></th><th class="w20"></th>
                            <th class="w15"></th><th class="w15"></th>
                            <th class="w15"></th><th class="w25"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td >Cliente </td>
                            <td colspan="3">
                                <label id="lblClienteDesafiReciDigital_FAC" class="txtLabel clDesafiReciboDigital_FAC" />
                            </td>
                            <td>Suministro </td><td> <label id="lblNumInscripcionDesafiReciDigital_FAC" class="txtLabel clDesafiReciboDigital_FAC"/></td>                            
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n cliente</td>
                            <td colspan="5">
                                <label  id="lblDireccionDesafiReciDigital_FAC" class="txtLabel clDesafiReciboDigital_FAC" />
                            </td>
                        </tr>
                        <tr>
                            <td>Solicitante</td>
                            <td colspan="3">
                                <label  id="lblSolicitanteDesafiReciDigital_FAC" class="txtLabel clDesafiReciboDigital_FAC" />
                            </td>
                            <td>Tipo Solicitante </td><td> <label id="lblTipoSolicitanteDesafiReciDigital_FAC" class="txtLabel clDesafiReciboDigital_FAC"/></td>
                        </tr>
                        <tr>
                            <td>Fecha Afiliaci&oacute;n</td><td> <label id="lblFechaAfili_DesafiReciDigital_FAC" class="txtLabel clDesafiReciboDigital_FAC" /></td>
                            <td>Hora Afiliaci&oacute;n</td><td> <label id="lblHoraAfili_DesafiReciDigital_FAC" class="txtLabel clDesafiReciboDigital_FAC"/></td>                            
                            <td>Correo Electr&oacute;nico</td><td class="tdIzq"> <label id="lblCorreoElec_DesafiReciDigital_FAC" class="txtLabel lblBold clDesafiReciboDigital_FAC"/></td>
                        </tr>
                        <tr id="trHidden_DesafiReciDigital_FAC">
                            <td>Id Afiliaci&oacute;n</td><td> <label id="lblIdAfiliacion_DesafiReciDigital_FAC" class="txtLabel clDesafiReciboDigital_FAC" /></td>
                            <td>Token Desafiliaci&oacute;n</td><td colspan="3"> <label id="lblTokenDesafiliacion_DesafiReciDigital_FAC" class="txtLabel clDesafiReciboDigital_FAC"/></td> 
                        </tr>
                    </tbody>
                </table>
                <table class="w75 tdCent" style="padding-top: 20px">
                    <thead>
                        <tr>
                            <th class="w40"></th><th class="w10"></th><th class="w30"></th><th class="w20"></th>
                        </tr>	 
                    </thead>
                    <tbody> 
                        <tr>
                            <td  class="tdIzq tdMid" >(*)MOTIVO: </td>
                            <td colspan="2"><textarea tabindex="3" id="txtMotivoDesafiReciDigital_FAC" rows="5" cols="90" maxlength="200"  onblur="maximalongitud2(this,200);" name="txtMotivoDesafiReciDigital_FAC" class="textUpper " onkeydown="return permiteOnkeyDown(event,'all');" disabled></textarea>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <br/>
            <div>
                <table class="w100"> 
                    <tr>
                        <td class="tdMid">
                            <div class="tdCent w100">
                                <button type="button" id="btnRecargarDesafiReciDigital_FAC" name="btnRecargarDesafiReciDigital_FAC">NUEVO</button>&nbsp;&nbsp;&nbsp;
                                <button type="button" id="btnRegistrarDesafiReciDigital_FAC" name="btnRegistrarDesafiReciDigital_FAC">DESAFILIAR</button>&nbsp;&nbsp;&nbsp;
                                <button type="button" id="btnCerrarDesafiReciDigital_FAC" name="btnCerrarDesafiReciDigital_FAC" >CERRAR</button>
                            </div>
                        </td> 
                    </tr>
                </table>
            </div>
            <input type="hidden" id="idFlujoDesafiReciDigital_FAC" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog-registrarDesafiReciDigital_FAC"></div>
    <div id="dialog-cerrarDesafiReciDigital_FAC"></div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        inicializar_fac_desafiliarReciboDigital();
    });
</script>
