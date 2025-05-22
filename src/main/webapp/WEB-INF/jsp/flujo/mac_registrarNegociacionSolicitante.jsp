<%-- 
    Document   : mac_registrarNegociacionSolicitante
    Created on : 06/02/2013, 03:03:10 PM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<table class="w100" cellspacing="5">
    <thead>
        <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
    </thead>
    <tbody>
        <tr>
            <td class="tdIzq">(*)TIPO DOC.</td>
            <td class="tdIzq">
                <input type="text" id="txtIdTipoDocSoliNego_Mac" name="txtIdTipoDocSoliNego_Mac" class="w25 tdCent textUpper clDocCliSoliNego_Mac tdCent"  readonly disabled>
                <input type="text" id="txtDescTipoDocSoliNego_Mac" name="txtDescTipoDocSoliNego_Mac"  class="w65 textUpper clDocCliSoliNego_Mac" readonly disabled ="2">
            </td>
            <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
            <td ><input type="text" id="txtDocSoliNego_Mac" name="txtDocSoliNego_Mac" class="w100 tdCent clDocCliSoliNego_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15"  readonly disabled></td>
            <!--<td class="tdCent "><button type="button" id="btnBuscarClienteSoliNego_Mac" >BUSCAR</button></td>-->
        </tr>                                
        <tr class="trPersonaSoliNego_Mac">
            <td class="tdIzq">(*)NOMBRES</td>
            <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliNego_Mac" name="txtNombresSoliNego_Mac" maxlength="50" class="w100 textUpper clDatCliSoliNego_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" readonly disabled></td>                
            <td></td>
        </tr>
        <tr class="trPersonaSoliNego_Mac">                
            <td class="tdIzq">(*)AP. PATERNO</td>
            <td class="tdIzq"><input type="text" id="txtApePatSoliNego_Mac" name="txtApePatSoliNego_Mac" maxlength="20" class="w95 textUpper clDatCliSoliNego_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" readonly disabled></td>
            <td class="tdIzq">(*)AP. MATERNO</td>
            <td class="tdIzq"><input type="text" id="txtApeMatSoliNego_Mac" name="txtApeMatSoliNego_Mac" maxlength="20" class="w100 textUpper clDatCliSoliNego_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" readonly disabled></td>
            <td></td>
        </tr>
        <tr class="trInstitucionSoliNego_Mac">
            <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
            <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliNego_Mac" name="txtRazSocialSoliNego_Mac" maxlength="50" class="w100 textUpper clDatCliSoliNego_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" readonly disabled></td>                
            <td></td>
        </tr>
    </tbody>
</table>