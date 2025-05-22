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
                    <input type="text" id="txtIdProvinciaRRDOPR_Mac" name="txtIdProvinciaRRDOPR_Mac" class="w15 tdCent textUpper clDirPredioSuministroRRDP_Mac clDirDomicilioProcesalRRDOPR_Mac" readonly>
                    <input type="text" id="txtDescProvinciaRRDOPR_Mac" name="txtDescProvinciaRRDOPR_Mac" class="w75 textUpper clDirPredioSuministroRRDP_Mac clDirDomicilioProcesalRRDOPR_Mac" readonly >
                </td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq"><input type="text" id="txtMznRRDOPR_Mac" name="txtMznRRDOPR_Mac" maxlength="6" class="w80  textUpper clDirDomicilioProcesalRRDOPR_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car')" ></td>                                    
                <td colspan="2" class="tdIzq"><input type="checkbox" id="chkMismaProvDistRRDOPR_Mac" name="chkMismaProvDistRRDOPR_Mac"  ><label for="chkMismaProvDistRRDOPR_Mac">MISMA DEL SUMINISTRO</label></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoRRDOPR_Mac" name="txtIdDistritoRRDOPR_Mac"  class="w15 tdCent textUpper clDirPredioSuministroRRDP_Mac clDirDomicilioProcesalRRDOPR_Mac">
                    <input type="text" id="txtDescDistritoRRDOPR_Mac" name="txtDescDistritoRRDOPR_Mac" class="w75 textUpper clDirPredioSuministroRRDP_Mac clDirDomicilioProcesalRRDOPR_Mac" readonly>
                </td>
                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteRRDOPR_Mac" name="txtLoteRRDOPR_Mac" maxlength="6" class="w80 textUpper clDirDomicilioProcesalRRDOPR_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq"><input type="text" id="txtNumZonaRRDOPR_Mac" name="txtNumZonaRRDOPR_Mac" class="w15 tdCent textUpper clDirDomicilioProcesalRRDOPR_Mac" >
                    <input type="text" id="txtTipoZonaRRDOPR_Mac" name="txtTipoZonaRRDOPR_Mac" class="w15 textUpper clDirDomicilioProcesalRRDOPR_Mac" readonly >
                    <input type="text" id="txtDescZonaRRDOPR_Mac" name="txtDescZonaRRDOPR_Mac" class="w55 textUpper clDirDomicilioProcesalRRDOPR_Mac" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroRRDOPR_Mac" name="txtNumeroRRDOPR_Mac" maxlength="6" class="w80 clDirDomicilioProcesalRRDOPR_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" ></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaRRDOPR_Mac" name="txtNumViaRRDOPR_Mac" class="w15 tdCent textUpper clDirDomicilioProcesalRRDOPR_Mac" >
                    <input type="text" id="txtTipoViaRRDOPR_Mac" name="txtTipoViaRRDOPR_Mac" class="w15 clDirDomicilioProcesalRRDOPR_Mac" readonly >
                    <input type="text" id="txtDescViaRRDOPR_Mac" name="txtDescViaRRDOPR_Mac" class="w55 clDirDomicilioProcesalRRDOPR_Mac" readonly >
                </td>
            </tr>
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirRRDOPR_Mac" name="txtDirRRDOPR_Mac" class="w100 textUpper clDirDomicilioProcesalRRDOPR_Mac" readonly></td> 
                <td><button type="button" id="btnAceptarDirRRDOPR_Mac" name="btnAceptarDirRRDOPR_Mac" class="w95" tabindex="25">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>
</div>
