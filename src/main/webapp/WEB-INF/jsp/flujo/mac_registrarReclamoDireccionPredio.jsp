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
                    <input type="text" id="txtIdProvinciaRRDP_Mac" name="txtIdProvinciaRRDP_Mac" class="w15 tdCent textUpper clDirPredioSuministroRRDP_Mac" readonly>
                    <input type="text" id="txtDescProvinciaRRDP_Mac" name="txtDescProvinciaRRDP_Mac" class="w75 textUpper clDirPredioSuministroRRDP_Mac" readonly  >
                </td>
                <td class="tdIzq">MANZANA</td>
                <td class="tdIzq"><input type="text" id="txtMznRRDP_Mac" name="txtMznRRDP_Mac" maxlength="6" class="w80 textUpper clDirPredioSuministroRRDP_Mac" readonly></td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DISTRITO</td>
                <td class="tdIzq">
                    <input type="text" id="txtIdDistritoRRDP_Mac" name="txtIdDistritoRRDP_Mac"  class="w15 tdCent textUpper clDirPredioSuministroRRDP_Mac" readonly>
                    <input type="text" id="txtDescDistritoRRDP_Mac" name="txtDescDistritoRRDP_Mac" class="w75 textUpper clDirPredioSuministroRRDP_Mac" readonly >
                </td>

                <td class="tdIzq">LOTE</td>
                <td class="tdIzq"><input type="text" id="txtLoteRRDP_Mac" name="txtLoteRRDP_Mac" maxlength="6" class="w80 textUpper clDirPredioSuministroRRDP_Mac" readonly></td>
            </tr>
            <tr>
                <td class="tdIzq" >(*)ZONA</td>
                <td class="tdIzq"><input type="text" id="txtNumZonaRRDP_Mac" name="txtNumZonaRRDP_Mac" class="w15 tdCent textUpper clDirPredioSuministroRRDP_Mac"  readonly>
                    <input type="text" id="txtTipoZonaRRDP_Mac" name="txtTipoZonaRRDP_Mac" class="w15 textUpper clDirPredioSuministroRRDP_Mac" readonly >
                    <input type="text" id="txtDescZonaRRDP_Mac" name="txtDescZonaRRDP_Mac" class="w55 textUpper clDirPredioSuministroRRDP_Mac" readonly >

                </td>
                <td class="tdIzq">N&Uacute;MERO</td>
                <td class="tdIzq"><input type="text" id="txtNumeroRRDP_Mac" name="txtNumeroRRDP_Mac" maxlength="6" class="w80 clDirPredioSuministroRRDP_Mac" readonly></td>
            </tr>  
            <tr>
                <td class="tdIzq">(*)V&Iacute;A</td>
                <td class="tdIzq"><input type="text" id="txtNumViaRRDP_Mac" name="txtNumViaRRDP_Mac" class="w15 tdCent textUpper clDirPredioSuministroRRDP_Mac" readonly>
                    <input type="text" id="txtTipoViaRRDP_Mac" name="txtTipoViaRRDP_Mac" class="w15 clDirPredioSuministroRRDP_Mac" readonly >
                    <input type="text" id="txtDescViaRRDP_Mac" name="txtDescViaRRDP_Mac" class="w55 clDirPredioSuministroRRDP_Mac" readonly >
                </td>
            </tr>
            <tr>
                <td class="tdIzq">DIRECCI&Oacute;N</td>
                <td colspan="4" class="tdIzq"><input type="text" id="txtDirRRDP_Mac" name="txtDirRRDP_Mac" class="w100 textUpper clDirPredioSuministroRRDP_Mac" readonly></td>                
            </tr>            
        </tbody>
    </table>
</div>