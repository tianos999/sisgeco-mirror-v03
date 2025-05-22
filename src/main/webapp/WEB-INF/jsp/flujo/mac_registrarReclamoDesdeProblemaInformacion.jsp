<%-- 
    Document   : ac_registrarProblemaDesdeReclamoInformacion
    Created on : 05/06/2013, 12:07:40 AM
    Author     : pk
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="tdCent">
    <table>
        <thead class="w95">
            <tr>
                <th class="w40"></th>
                <th class="w30"></th>
                <th class="w15"></th>
                <th class="w15"></th>
                <th class="w15"></th>
            </tr>
        </thead>
        <tbody>                
                <tr>
                    <td  class="tituloDatosCenter tdIzq tdTop">(*)TIPO DE PROBLEMA</td>
                    <td colspan="4" align="left">
                        <input class="tdCent tdTop infoReclamo_RRDPI_Mac" type="text" id="txtIdTipoProblema_RRDPI_Mac" name="txtIdTipoProblema_RRDPI_Mac" size="4" readonly>
                        <textarea class="tdTop" type="text" id="txtDesTipoProblema_RRDPI_Mac" cols="50" rows="2" name="txtDesTipoProblema_RRDPI_Mac" disabled=""></textarea>
                    </td>
                </tr>
                <tr>
                    <td class="etiqueta tdIzq">(*)PROBLEMA</td>
                    <td colspan="3" align="left">
                        <input type="text" id="txtIdProblema_RRDPI_Mac" name="txtIdProblema_RRDPI_Mac" size="4" class="tdCent infoReclamo_RRDPI_Mac" readonly>
                        <input type="text" id="txtDesProblema_RRDPI_Mac" name="txtDesProblema_RRDPI_Mac" size="53" readonly>
                        <!--<input type="radio"  id="rdoRelativoFactu_RRDPI_Mac"  name="rdoReclamoComercial_RRDPI_Mac" checked="true" value="1" class="infoReclamo_RRDPI_Mac"><label for="rdoRelativoFactu_RRDPI_Mac" class="etiqueta">RELATIVO A LA FACTURACION</label>
                        &nbsp;&nbsp;                                    
                        <input type="radio" id="rdoNoRelativoFactu_RRDPI_Mac" name="rdoReclamoComercial_RRDPI_Mac" value="2" class="infoReclamo_RRDPI_Mac"><label for="rdoNoRelativoFactu_RRDPI_Mac" class="etiqueta">NO RELATIVO A LA FACTURACION</label>                        -->
                    </td>
                </tr>
                <tr>
                    <td class="etiqueta tdIzq" >PLAZO DE ATENCIÓN</td>
                    <td class="tdIzq">
                        <label type="text" id="lblPlazoAtencion_RRDPI_Mac" name="lblPlazoAtencion_RRDPI_Mac" class="lbinfo"></label>
                    </td>
<!--                    <td class="tdIzq" colspan="3">
                        <label type="text" id="lblCaracteristica_RRDPI_Mac" name="lblCaracteristica_RRDPI_Mac" class="lbinfo"></label>
                    </td>-->
                </tr>
                <tr>
                    <td class="etiqueta tdIzq" >REQUIERE INSPECCIÓN</td>
                    <td class="tdIzq" colspan="3">                        
                        <label type="text" id="lblInspeccion_RRDPI_Mac" name="lblInspeccion_RRDPI_Mac" class="lbinfo infoReclamo_RRDPI_Mac"></label>
                    </td>
                </tr>
                <tr>
                    <td class="etiqueta tdIzq" >(*)MODALIDAD DE PRESENTACION</td>
                    <td colspan="4" class="tdIzq">
                        <input type="text" id="txtIdModAtencion_RRDPI_Mac" name="txtIdModAtencion_RRDPI_Mac" size="4" class="infoReclamo_RRDPI_Mac" readonly>
                        <input type="text" id="txtDesModAtencion_RRDPI_Mac" name="txtDesModAtencion_RRDPI_Mac" size="25" readonly>
                    </td>
                </tr>
                <tr>
                <td class="etiqueta tdIzq" colspan="4">(*)FUNDAMENTO DEL RECLAMO PRESENTADO</td>
            </tr>
            <tr>
                <td colspan="5" class="tdIzq">
                    <textarea class="textUpper infoReclamo_RRDPI_Mac" id="txtFundamentoReclamo_RRDPI_Mac" name="txtFundamentoReclamo_RRDPI_Mac" cols="100" rows="5"></textarea>
                </td>
            </tr>
            <tr>
                <td colspan="5">
                <table  cellspacing="4"><tr>
                    <td class="tdIzq"><input type="checkbox" id="chkCartilla_RRDPI_Mac" name="chkCartilla_RRDPI_Mac"  class="infoReclamo_RRDPI_Mac"><label for="chkCartilla_RRDPI_Mac">ENTREGA CARTILLA</label></td>
                    <td class="tdIzq css_contrastacion_RRDP_Mac clReclamoInformacionTDCheck_RRDP_Mac"><input type="checkbox" class="infoReclamo_RRDPI_Mac clReclamoInformacionCheckVariables_RRDP_Mac" id="chkSolicitaContrastacion_RRDPI_Mac" name="chkSolicitaContrastacion_RRDPI_Mac"  ><label for="chkSolicitaContrastacion_RRDPI_Mac">SOLICITA VERIFICACI&Oacute;N POSTERIOR (PRUEBA DE CONTRASTACI&Oacute;N)</label></td>
                    <td class="tdIzq css_inspeccion_RRDP_Mac clReclamoInformacionTDCheck_RRDP_Mac"><input type="checkbox" class="infoReclamo_RRDPI_Mac clReclamoInformacionCheckVariables_RRDP_Mac" id="chkSolicitaInspeccion_RRDPI_Mac" name="chkSolicitaInspeccion_RRDPI_Mac" ><label for="chkSolicitaInspeccion_RRDPI_Mac">SOLICITA INSPECCION</label></td>
                    <td class="tdIzq css_imprimir_formatos_adicionales_RRDP_Mac clReclamoInformacionTDCheck_RRDP_Mac" hidden="true"><input type="checkbox" class="infoReclamo_RRDPI_Mac clReclamoInformacionCheckVariables_RRDP_Mac" id="chkImprimirFormatosAdicionales_RRDPI_Mac" name="chkImprimirFormatosAdicionales_RRDPI_Mac"><label for="chkImprimirFormatosAdicionales_RRDPI_Mac">IMPRIMIR FORMATOS 5 Y 6</label></td>
                </tr></table>
                </td>
            </tr>
        </tbody>
    </table>
</div>