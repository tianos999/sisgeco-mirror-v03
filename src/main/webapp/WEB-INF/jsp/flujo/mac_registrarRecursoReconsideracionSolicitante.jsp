<%-- 
    Document   : mac_registrarRecursoReconsideracionSolicitante
    Created on : 23/11/2012, 04:42:25 PM
    Author     : pablojesus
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
                <input type="text" id="txtIdTipoDocSoliRRR_Mac" name="txtIdTipoDocSoliRRR_Mac" class="w25 tdCent textUpper clDocCliSoliRRR_Mac tdCent solicitante"  disabled="true">
                <input type="text" id="txtDescTipoDocSoliRRR_Mac" name="txtDescTipoDocSoliRRR_Mac"  class="w65 textUpper clDocCliSoliRRR_Mac solicitante" readonly ="2">
            </td>
            <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
            <td ><input type="text" id="txtDocSoliRRR_Mac" name="txtDocSoliRRR_Mac" class="w100 tdCent clDocCliSoliRRR_Mac solicitante" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" disabled="true" ></td>
            <td class="tdCent "><button type="button" id="btnBuscarClienteSoliRRR_Mac" >BUSCAR</button></td>
        </tr>                                
        <tr class="trPersonaSoliRRR_Mac">
            <td class="tdIzq">(*)NOMBRES</td>
            <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliRRR_Mac" name="txtNombresSoliRRR_Mac" maxlength="50" class="w100 textUpper clDatCliSoliRRR_Mac solicitante" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>                
            <td></td>
        </tr>
        <tr class="trPersonaSoliRRR_Mac">                
            <td class="tdIzq">(*)AP. PATERNO</td>
            <td class="tdIzq"><input type="text" id="txtApePatSoliRRR_Mac" name="txtApePatSoliRRR_Mac" maxlength="20" class="w95 textUpper clDatCliSoliRRR_Mac solicitante" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
            <td class="tdIzq">(*)AP. MATERNO</td>
            <td class="tdIzq"><input type="text" id="txtApeMatSoliRRR_Mac" name="txtApeMatSoliRRR_Mac" maxlength="20" class="w100 textUpper clDatCliSoliRRR_Mac solicitante"  onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
            <td></td>
        </tr>
         <tr class="trPersonaSoliRRR_Mac">                
            <td class="tdIzq">TELEFONO</td>
            <td class="tdIzq"><input type="text" id="txtTelefonoSoliRRR_Mac" name="txtTelefonoSoliRRR_Mac" maxlength="20" class="w95 textUpper  solicitante" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
            <td class="tdIzq">EMAIL</td>
            <td class="tdIzq"><input type="text" id="txtEmailSoliRRR_Mac" name="txtEmailSoliRRR_Mac" maxlength="20" class="w100 textUpper solicitante"  ></td>
            <td></td>
        </tr>
        <tr class="trInstitucionSoliRRR_Mac">
            <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
            <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliRRR_Mac" name="txtRazSocialSoliRRR_Mac" maxlength="50" class="w100 textUpper clDatCliSoliRRR_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" ></td>                
            <td></td>
        </tr>
    </tbody>
</table>