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
                    <td class="etiqueta tdIzq">(*)TIPO RECLAMO</td>
                    <td colspan="3" align="left">
                        <input type="radio"  id="rdoRelativoFactu_RRI"  name="rdoReclamoComercial_RRI" checked value="1" class="clReclamoInformacion_RR" /><label for="rdoRelativoFactu_RRI" class="etiqueta">RELATIVO A LA FACTURACION</label>                        
                        &nbsp;&nbsp;                                    
<!--                        <input type="radio" id="rdoNoRelativoFactu_RRI" name="rdoReclamoComercial_RRI" value="2" class="clReclamoInformacion_RR"><label for="rdoNoRelativoFactu_RRI" class="etiqueta">NO RELATIVO A LA FACTURACION</label>                        -->
                        <input type="radio"  id="rdoRelativoVMA_RRI"  name="rdoReclamoComercial_RRI"  value="3" class="clReclamoInformacion_RR" /><label for="rdoRelativoVMA_RRI" class="etiqueta">RELATIVO A VMA</label>
                    </td>
                </tr>
                <tr>
                    <td  class="tituloDatosCenter tdIzq tdTop">(*)RECLAMO</td>
                    <td colspan="4" align="left">
                        <input class="tdTop clReclamoInformacion_RR" type="text" id="txtIdReclamo_RRI" name="txtIdReclamo_RRI" size="4">
                        <textarea class="tdTop clReclamoInformacion_RR" type="text" id="txtDesReclamo_RRI" cols="51" rows="2" name="txtDesReclamo_RRI" readonly="true"></textarea>
                    </td>
                </tr>
                <tr>
                    <td class="etiqueta tdIzq" >PLAZO DE ATENCIÓN</td>
                    <td class="tdIzq" colspan="3">
                        <label type="text" id="lblPlazoAtencion_RR" name="lblPlazoAtencion_RR" class="lbinfo clReclamoInformacion_RR"></label>
                    </td>
                </tr>
                <tr>
                    <td class="etiqueta tdIzq" >REQUIERE INSPECCIÓN</td>
                    <td class="tdIzq" colspan="3">                        
                        <label type="text" id="lblInspeccion_RR" name="lblInspeccion_RR" class="lbinfo clReclamoInformacion_RR"></label>
                    </td>
                </tr>
                <tr>
                    <td class="etiqueta tdIzq" >(*)MODALIDAD DE PRESENTACI&Oacute;N</td>
                    <td colspan="4" class="tdIzq">
                        <input type="text" id="txtIdModAtencion_RR" name="txtIdModAtencion_RR" size="4" class="clReclamoInformacion_RR">
                        <input type="text" id="txtDesModAtencion_RR" name="txtDesModAtencion_RR" size="25" readonly class="clReclamoInformacion_RR">
                    </td>
                </tr>
                <tr>
                <td class="etiqueta tdIzq" colspan="4">(*)FUNDAMENTO DEL RECLAMO PRESENTADO</td>
            </tr>
            <tr>
                <td colspan="5" class="tdIzq">
                    <textarea class="textUpper clReclamoInformacion_RR" id="txtFundamentoReclamo_RR" name="txtFundamentoReclamo_RR" cols="114" ></textarea>
                </td>
            </tr>
            <tr>
                <td colspan="5">
                <table  cellspacing="4"><tr>
                    <td class="tdIzq css_entregaCartilla_RR"><input type="checkbox" id="chkCartilla_RR" name="chkCartilla_RR"  class="clReclamoInformacion_RR clReclamoInformacionCheck_RR"><label for="chkCartilla_RR">ENTREGA CARTILLA</label></td>
                    <td class="tdIzq css_contrastacion clReclamoInformacionTDCheck_RR"><input type="checkbox" class="clReclamoInformacion_RR clReclamoInformacionCheck_RR clReclamoInformacionCheckVariables_RR" id="chkSolicitaContrastacion_RR" name="chkSolicitaContrastacion_RR"><label for="chkSolicitaContrastacion_RR">SOLICITA VERIFICACI&Oacute;N POSTERIOR (PRUEBA DE CONTRASTACI&Oacute;N)</label></td>                
                    <td class="tdIzq css_inspeccion clReclamoInformacionTDCheck_RR"><input type="checkbox" class="clReclamoInformacion_RR clReclamoInformacionCheck_RR clReclamoInformacionCheckVariables_RR" id="chkSolicitaInspeccion_RR" name="chkSolicitaInspeccion_RR" ><label for="chkSolicitaInspeccion_RR">SOLICITA INSPECCION</label></td>
                    <td class="tdIzq css_imprimir_formatos_adicionales clReclamoInformacionTDCheck_RR"><input type="checkbox" class="clReclamoInformacion_RR clReclamoInformacionCheck_RR clReclamoInformacionCheckVariables_RR" id="chkImprimirFormatosAdicionales_RR" name="chkImprimirFormatosAdicionales_RR"><label for="chkImprimirFormatosAdicionales_RR">IMPRIMIR FORMATOS 5 Y 6</label></td>
                </tr></table>
                </td>
            </tr>
        </tbody>
    </table>
</div>
