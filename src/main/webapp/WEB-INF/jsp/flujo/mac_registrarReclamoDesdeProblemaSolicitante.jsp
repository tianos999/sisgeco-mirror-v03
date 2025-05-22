<%-- 
    Document   : mac_registrarProblemaDesdeReclamoSolicitante
    Created on : 05/06/2013, 12:08:22 AM
    Author     : pk
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<div class="tdCent">
    <table cellspacing="3">
        <thead>
            <tr>
                <th class="w15"></th>
                <th class="w25"></th>
                <th class="w15"></th>
                <th class="w25"></th>
                <th class="w15"></th>
            </tr>               
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)SUMINISTRO</td>
                <td class="tdIzq">
                    <input type="text" id="txtNumInsRRDPS_Mac" name="txtNumInsRRDPS_Mac" maxlength="12" class="w50 textUpper tdCent" onkeypress="return permiteOnkeyPress(event, 'num')" placeholder="BUSQ. AVANZ. F3"/>
                    <input type="button" id="btnBuscarSuministroRRDPS_Mac" name="btnBuscarSuministroRRDPS_Mac" value="VERIFICAR" class="w40"/>
                </td>
                <td class="tdIzq">(*)SOLICITANTE</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoSolicitanteRRDPS_Mac" name="txtIdTipoSolicitanteRRDPS_Mac"  maxlength="5" class="tdCent w25"/>
                    <input type="text" id="txtDescTipoSolicitanteRRDPD_Mac" name="txtDescTipoSolicitanteRRDPD_Mac" size="20" readonly class="w65"/>
                </td>
<!--                <td class="tdCent "><input type="button" id="btnBuscarSumininistroRRDPS_Mac" name="btnBuscarSumininistroRRDPS_Mac" value="VERIFICAR"/></td>-->
            </tr>
            <tr>
                <td class="tdIzq">(*)TIPO DOC.</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdTipoDocSoliRRDPS_Mac" name="txtIdTipoDocSoliRRDPS_Mac" class="w25 tdCent textUpper clDocCliSoliISS_RRDPS_Mac" >
                    <input type="text" id="txtDescTipoDocSoliRRDPS_Mac" name="txtDescTipoDocSoliRRDPS_Mac"  class="w65 textUpper clDocCliSoliISS_RRDPS_Mac" readonly >
                </td>
                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                <td ><input type="text" id="txtDocSoliRRDPS_Mac" name="txtDocSoliRRDPS_Mac" class="w100 tdCent clDocCliSoliISS_RRDPS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15"  ></td>
                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliRRDPS_Mac" name="btnBuscarClienteSoliRRDPS_Mac" >BUSCAR</button></td>
            </tr>
            <tr class="trPersonaSoliRRDPS_Mac">
                <td class="tdIzq">(*)NOMBRES</td>
                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliRRDPS_Mac" name="txtNombresSoliRRDPS_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_RRDPS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>                
                <td></td>
            </tr>
            <tr class="trPersonaSoliRRDPS_Mac">
                <td class="tdIzq">(*)AP. PATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApePatSoliRRDPS_Mac" name="txtApePatSoliRRDPS_Mac" maxlength="20" class="w95 textUpper clDatCliSoliISS_RRDPS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td class="tdIzq">(*)AP. MATERNO</td>
                <td class="tdIzq"><input type="text" id="txtApeMatSoliRRDPS_Mac" name="txtApeMatSoliRRDPS_Mac" maxlength="20" class="w100 textUpper clDatCliSoliISS_RRDPS_Mac" onkeypress="return permiteOnkeyPress(event, 'car')" ></td>
                <td></td>
            </tr>
            <tr class="trInstitucionSoliRRDPS_Mac">
                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliRRDPS_Mac" name="txtRazSocialSoliRRDPS_Mac" maxlength="50" class="w100 textUpper clDatCliSoliISS_RRDPS_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" ></td>
                <td></td>
            </tr>
            <tr>
                <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                <td class="tdIzq"><input type="text" id="txtTelCellSoliRRDPS_Mac" name="txtTelCellSoliRRDPS_Mac" maxlength="10" class="w95 clDatCliSoliISS_RRDPS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"  ></td>
                <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                <td class="tdIzq"><input type="text" id="txtTelFijoSoliRRDPS_Mac" name="txtTelFijoSoliRRDPS_Mac" maxlength="10" class="w100 clDatCliSoliISS_RRDPS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
            </tr>            
            <tr>
                <td class="tdIzq">CORREO ELECTR&Oacute;NICO</td>
                <td class="tdIzq"><input type="text" id="txtEmailRRDPS_Mac" name="txtEmailRRDPS_Mac" maxlength="100" class="w95 clDatCliSoliISS_RRDPS_Mac"></td>
                <td colspan="2" class="tdIzq"><label id="lblMsjeEmailRRDPS_Mac" class="lbFracaso"></label></td>
            </tr>
        </tbody>
    </table>
</div>
