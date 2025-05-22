<%-- 
    Document   : mac_registrarProblemaDesdeReclamoDomicilioProcesal
    Created on : 05/06/2013, 12:09:43 AM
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
                    <input type="text" id="txtIdProvinciaRRDPDOPR_Mac" name="txtIdProvinciaRRDPDOPR_Mac" class="w15 tdCent textUpper clDirPredioSuministroRRDP_Mac" readonly>
                    <input type="text" id="txtDescProvinciaRRDPDOPR_Mac" name="txtDescProvinciaRRDPDOPR_Mac" class="w75 textUpper clDirPredioSuministroRRDP_Mac" readonly >
                </td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq"><input type="text" id="txtMznRRDPDOPR_Mac" name="txtMznRRDPDOPR_Mac" maxlength="6" class="w80  textUpper clDirDomicilioProcesalRRDPDOPR_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car')" list ="datalistManzanasMuniRRDP_Mac"></td>                                    
                <td colspan="2" class="tdIzq"><input type="checkbox" id="chkMismaProvDistRRDPDOPR_Mac" name="chkMismaProvDistRRDPDOPR_Mac"  ><label for="chkMismaProvDistRRDPDOPR_Mac">MISMA DEL SUMINISTRO</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoRRDPDOPR_Mac" name="txtIdDistritoRRDPDOPR_Mac"  class="w15 tdCent textUpper clDirPredioSuministroRRDP_Mac" readonly>
                    <input type="text" id="txtDescDistritoRRDPDOPR_Mac" name="txtDescDistritoRRDPDOPR_Mac" class="w75 textUpper clDirPredioSuministroRRDP_Mac" readonly>
                </td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteRRDPDOPR_Mac" name="txtLoteRRDPDOPR_Mac" maxlength="6" class="w80 textUpper clDirDomicilioProcesalRRDPDOPR_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq"><input type="text" id="txtNumZonaRRDPDOPR_Mac" name="txtNumZonaRRDPDOPR_Mac" class="w15 tdCent textUpper clDirDomicilioProcesalRRDPDOPR_Mac" >
                    <input type="text" id="txtTipoZonaRRDPDOPR_Mac" name="txtTipoZonaRRDPDOPR_Mac" class="w15 textUpper clDirDomicilioProcesalRRDPDOPR_Mac" readonly >
                    <input type="text" id="txtDescZonaRRDPDOPR_Mac" name="txtDescZonaRRDPDOPR_Mac" class="w55 textUpper clDirDomicilioProcesalRRDPDOPR_Mac" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroRRDPDOPR_Mac" name="txtNumeroRRDPDOPR_Mac" maxlength="6" class="w80 clDirDomicilioProcesalRRDPDOPR_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" ></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaRRDPDOPR_Mac" name="txtNumViaRRDPDOPR_Mac" class="w15 tdCent textUpper clDirDomicilioProcesalRRDPDOPR_Mac" >
                    <input type="text" id="txtTipoViaRRDPDOPR_Mac" name="txtTipoViaRRDPDOPR_Mac" class="w15 clDirDomicilioProcesalRRDPDOPR_Mac" readonly >
                    <input type="text" id="txtDescViaRRDPDOPR_Mac" name="txtDescViaRRDPDOPR_Mac" class="w55 clDirDomicilioProcesalRRDPDOPR_Mac" readonly >
                </td>
            </tr>
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirRRDPDOPR_Mac" name="txtDirRRDPDOPR_Mac" class="w100 textUpper clDirDomicilioProcesalRRDPDOPR_Mac" readonly></td> 
                <td><button type="button" id="btnAceptarDirRRDPDOPR_Mac" name="btnAceptarDirRRDPDOPR_Mac" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>
</div>

