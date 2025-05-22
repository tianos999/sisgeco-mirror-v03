<%-- 
    Document   : mac_registrarRecursoApelacionSolicitante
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
                <input type="text" id="txtIdTipoDocSoliRRA_Mac" name="txtIdTipoDocSoliRRA_Mac" class="w25 tdCent textUpper clDocCliSoliRRA_Mac tdCent"  >
                <input type="text" id="txtDescTipoDocSoliRRA_Mac" name="txtDescTipoDocSoliRRA_Mac"  class="w65 textUpper clDocCliSoliRRA_Mac" readonly ="2">
            </td>
            <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
            <td ><input type="text" id="txtDocSoliRRA_Mac" name="txtDocSoliRRA_Mac" class="w100 tdCent clDocCliSoliRRA_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15"  ></td>
            <td class="tdCent "><button type="button" id="btnBuscarClienteSoliRRA_Mac" >BUSCAR</button></td>
        </tr>                                
        <tr class="trPersonaSoliRRA_Mac">
            <td class="tdIzq">(*)NOMBRES</td>
            <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliRRA_Mac" name="txtNombresSoliRRA_Mac" maxlength="50" class="w100 textUpper clDatCliSoliRRA_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>                
            <td></td>
        </tr>
        <tr class="trPersonaSoliRRA_Mac">                
            <td class="tdIzq">(*)AP. PATERNO</td>
            <td class="tdIzq"><input type="text" id="txtApePatSoliRRA_Mac" name="txtApePatSoliRRA_Mac" maxlength="20" class="w95 textUpper clDatCliSoliRRA_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
            <td class="tdIzq">(*)AP. MATERNO</td>
            <td class="tdIzq"><input type="text" id="txtApeMatSoliRRA_Mac" name="txtApeMatSoliRRA_Mac" maxlength="20" class="w100 textUpper clDatCliSoliRRA_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
            <td></td>
        </tr>
        <tr class="trInstitucionSoliRRA_Mac">
            <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
            <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliRRA_Mac" name="txtRazSocialSoliRRA_Mac" maxlength="50" class="w100 textUpper clDatCliSoliRRA_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" ></td>                
            <td></td>
        </tr>
    </tbody>
</table>