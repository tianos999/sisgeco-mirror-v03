<%-- 
    Document   : mac_registrarProblemaDesdeReclamoDireccionPredio
    Created on : 05/06/2013, 12:08:56 AM
    Author     : pk
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="tdCent">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="10%"></th><th width="15%"></th><th width="20%"></th></tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq">(*)PROVINCIA</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdProvinciaRRDPDP_Mac" name="txtIdProvinciaRRDPDP_Mac" class="w15 tdCent textUpper clDirPredioSuministroRRDPDP_Mac" readonly>
                    <input type="text" id="txtDescProvinciaRRDPDP_Mac" name="txtDescProvinciaRRDPDP_Mac" class="w75 textUpper clDirPredioSuministroRRDPDP_Mac" readonly  >
                </td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq"><input type="text" id="txtMznRRDPDP_Mac" name="txtMznRRDPDP_Mac" maxlength="6" class="w80 textUpper clDirPredioSuministroRRDPDP_Mac" readonly></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoRRDPDP_Mac" name="txtIdDistritoRRDPDP_Mac"  class="w15 tdCent textUpper clDirPredioSuministroRRDPDP_Mac" readonly>
                    <input type="text" id="txtDescDistritoRRDPDP_Mac" name="txtDescDistritoRRDPDP_Mac" class="w75 textUpper clDirPredioSuministroRRDPDP_Mac" readonly >
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteRRDPDP_Mac" name="txtLoteRRDPDP_Mac" maxlength="6" class="w80 textUpper clDirPredioSuministroRRDPDP_Mac" readonly></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq"><input type="text" id="txtNumZonaRRDPDP_Mac" name="txtNumZonaRRDPDP_Mac" class="w15 tdCent textUpper clDirPredioSuministroRRDPDP_Mac"  readonly>
                    <input type="text" id="txtTipoZonaRRDPDP_Mac" name="txtTipoZonaRRDPDP_Mac" class="w15 textUpper clDirPredioSuministroRRDPDP_Mac" readonly >
                    <input type="text" id="txtDescZonaRRDPDP_Mac" name="txtDescZonaRRDPDP_Mac" class="w57 textUpper clDirPredioSuministroRRDPDP_Mac" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroRRDPDP_Mac" name="txtNumeroRRDPDP_Mac" maxlength="6" class="w80 clDirPredioSuministroRRDPDP_Mac" readonly></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaRRDPDP_Mac" name="txtNumViaRRDPDP_Mac" class="w15 tdCent textUpper clDirPredioSuministroRRDPDP_Mac" readonly>
                    <input type="text" id="txtTipoViaRRDPDP_Mac" name="txtTipoViaRRDPDP_Mac" class="w15 clDirPredioSuministroRRDPDP_Mac" readonly >
                    <input type="text" id="txtDescViaRRDPDP_Mac" name="txtDescViaRRDPDP_Mac" class="w57 clDirPredioSuministroRRDPDP_Mac" readonly >
                </td>
            </tr>
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirRRDPDP_Mac" name="txtDirRRDPDP_Mac" class="w100 textUpper clDirPredioSuministroRRDPDP_Mac" readonly></td>                
            </tr>            
        </tbody>
    </table>
</div>