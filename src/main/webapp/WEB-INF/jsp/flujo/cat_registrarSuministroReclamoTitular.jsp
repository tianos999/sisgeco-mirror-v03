<%-- 
    Document   : cat_registrarSuministroReclamo.jsp
    Created on : 19/05/2016, 09:38:11 AM
    Author     : Nilson Pk
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<div class="tdCent">
    <table cellspacing="3">
        <thead>
            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocSoliRSRT_Cat" name="txtIdTipoDocSoliRSRT_Cat" class="w25 tdCent textUpper clDocCliSoliISS_RSRT_Cat tdCent clSolicitanteRSRT_Cat" >
                    <input type="text" id="txtDescTipoDocSoliRSRT_Cat" name="txtDescTipoDocSoliRSRT_Cat"  class="w65 textUpper clDocCliSoliISS_RSRT_Cat clSolicitanteRSRT_Cat" readonly >
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliRSRT_Cat" name="txtDocSoliRSRT_Cat" class="w100 tdCent clDocCliSoliISS_RSRT_Cat clSolicitanteRSRT_Cat" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15"  ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliRSRT_Cat" name="btnBuscarClienteSoliRSRT_Cat" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaSoliRSRT_Cat">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliRSRT_Cat" name="txtNombresSoliRSRT_Cat" maxlength="50" class="w100 textUpper clDatCliSoliISS_RSRT_Cat clSolicitanteRSRT_Cat" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliRSRT_Cat">
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliRSRT_Cat" name="txtApePatSoliRSRT_Cat" maxlength="20" class="w95 textUpper clDatCliSoliISS_RSRT_Cat clSolicitanteRSRT_Cat" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliRSRT_Cat" name="txtApeMatSoliRSRT_Cat" maxlength="20" class="w100 textUpper clDatCliSoliISS_RSRT_Cat clSolicitanteRSRT_Cat" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliRSRT_Cat">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliRSRT_Cat" name="txtRazSocialSoliRSRT_Cat" maxlength="50" class="w100 textUpper clDatCliSoliISS_RSRT_Cat clSolicitanteRSRT_Cat" onkeypress="return permiteOnkeyPress(event, 'num_car')" ></td>
                <td></td>
            </tr>
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliRSRT_Cat" name="txtTelCellSoliRSRT_Cat" maxlength="10" class="w95 clDatCliSoliISS_RSRT_Cat clSolicitanteRSRT_Cat" onkeydown="return permiteOnkeyDown(event, 'num')"  ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliRSRT_Cat" name="txtTelFijoSoliRSRT_Cat" maxlength="10" class="w100 clDatCliSoliISS_RSRT_Cat clSolicitanteRSRT_Cat" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
            </tr>            
            <tr>
                <td class="tdIzq">CORREO ELECTR&Oacute;NICO</td>
                <td class="tdIzq"><input type="text" id="txtEmailRSRT_Cat" name="txtEmailRSRT_Cat" size="49" maxlength="100" class="w95 clDatCliSoliISS_RSRT_Cat clSolicitanteRSRT_Cat"></td>
                <td class="tdIzq" colspan="2"><label id="lblMsjeEmailRSRT_Cat" class="lbFracaso"></label></td>
            </tr>
        </tbody>
    </table>
</div>